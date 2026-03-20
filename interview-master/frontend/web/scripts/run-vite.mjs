import { existsSync } from 'node:fs';
import { spawn, spawnSync } from 'node:child_process';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const projectRoot = path.resolve(__dirname, '..');
const viteCliPath = path.join(projectRoot, 'node_modules', 'vite', 'bin', 'vite.js');
const rollupDir = path.join(projectRoot, 'node_modules', '@rollup');
const viteArgs = process.argv.slice(2);

if (!existsSync(viteCliPath)) {
  console.error(`Cannot find Vite CLI at ${viteCliPath}. Run "npm install" first.`);
  process.exit(1);
}

const currentRollupPackage = path.join(rollupDir, `rollup-darwin-${process.arch}`);
const fallbackTargets = [
  { arch: 'arm64', packagePath: path.join(rollupDir, 'rollup-darwin-arm64'), flag: '-arm64' },
  { arch: 'x64', packagePath: path.join(rollupDir, 'rollup-darwin-x64'), flag: '-x86_64' }
];

function canRunArch(flag) {
  const check = spawnSync('arch', [flag, '/usr/bin/true'], { stdio: 'ignore' });
  return check.status === 0;
}

function listNodeCandidates() {
  const paths = [process.execPath];
  const which = spawnSync('zsh', ['-lc', 'which -a node 2>/dev/null'], { encoding: 'utf8' });
  if (which.status === 0) {
    for (const line of which.stdout.split('\n')) {
      const candidate = line.trim();
      if (candidate) {
        paths.push(candidate);
      }
    }
  }
  return [...new Set(paths)].filter(candidate => existsSync(candidate));
}

function findNodeForArch(flag) {
  for (const candidate of listNodeCandidates()) {
    const check = spawnSync('arch', [flag, candidate, '-p', 'process.arch'], {
      encoding: 'utf8',
      stdio: ['ignore', 'pipe', 'ignore']
    });
    if (check.status === 0) {
      return candidate;
    }
  }
  return null;
}

function runNode(args, archFlag, nodePath = process.execPath) {
  const command = archFlag ? 'arch' : nodePath;
  const commandArgs = archFlag ? [archFlag, nodePath, ...args] : args;
  const child = spawn(command, commandArgs, {
    stdio: 'inherit',
    env: {
      ...process.env,
      CODEX_VITE_ARCH_RELAUNCHED: archFlag ? '1' : process.env.CODEX_VITE_ARCH_RELAUNCHED
    }
  });

  child.on('exit', code => {
    process.exit(code ?? 0);
  });

  child.on('error', error => {
    console.error(error);
    process.exit(1);
  });
}

if (
  process.platform === 'darwin' &&
  !process.env.CODEX_VITE_ARCH_RELAUNCHED &&
  !existsSync(currentRollupPackage)
) {
  const fallback = fallbackTargets.find(target => {
    return target.arch !== process.arch && existsSync(target.packagePath) && canRunArch(target.flag);
  });

  if (fallback) {
    const fallbackNode = findNodeForArch(fallback.flag);
    if (!fallbackNode) {
      console.error(
        `Found Rollup package for darwin-${fallback.arch}, but no Node executable on PATH can run as ${fallback.arch}.`
      );
      process.exit(1);
    }
    runNode([viteCliPath, ...viteArgs], fallback.flag, fallbackNode);
  } else {
    const installedPackages = existsSync(rollupDir)
      ? fallbackTargets.filter(target => existsSync(target.packagePath)).map(target => target.arch)
      : [];
    console.error(
      `Missing Rollup native package for darwin-${process.arch}. Installed Rollup architectures: ${
        installedPackages.length > 0 ? installedPackages.join(', ') : 'none'
      }. Run "npm install" again in the architecture you plan to use.`
    );
    process.exit(1);
  }
} else {
  runNode([viteCliPath, ...viteArgs]);
}
