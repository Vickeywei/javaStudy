import axios from 'axios'
import { ElMessage } from 'element-plus'

const utf8Decoder = new TextDecoder('utf-8')
const latin1Pattern = /[\u00C0-\u00FF]/
const suspiciousEncodingPattern = /[\u00C0-\u00FF\u0152\u0153\u0160\u0161\u0178\u017D\u017E\u2018\u2019\u201A\u201C\u201D\u201E\u2020\u2021\u2026\u2030\u20AC\u2122]/
const cjkPattern = /[\u3400-\u9FFF]/
const fullWidthPattern = /[\u3000-\u303F\uFF00-\uFFEF]/
const cp1252CharToByte: Record<string, number> = {
  '€': 0x80,
  '‚': 0x82,
  'ƒ': 0x83,
  '„': 0x84,
  '…': 0x85,
  '†': 0x86,
  '‡': 0x87,
  'ˆ': 0x88,
  '‰': 0x89,
  'Š': 0x8a,
  '‹': 0x8b,
  'Œ': 0x8c,
  'Ž': 0x8e,
  '‘': 0x91,
  '’': 0x92,
  '“': 0x93,
  '”': 0x94,
  '•': 0x95,
  '–': 0x96,
  '—': 0x97,
  '˜': 0x98,
  '™': 0x99,
  'š': 0x9a,
  '›': 0x9b,
  'œ': 0x9c,
  'ž': 0x9e,
  'Ÿ': 0x9f
}

const countMatches = (value: string, pattern: RegExp) => {
  const flags = pattern.flags.includes('g') ? pattern.flags : `${pattern.flags}g`
  const matcher = new RegExp(pattern.source, flags)
  return value.match(matcher)?.length || 0
}

const toLikelyUtf8Bytes = (value: string) => {
  const bytes: number[] = []

  for (const char of value) {
    const code = char.charCodeAt(0)

    if (code <= 0xff) {
      bytes.push(code)
      continue
    }

    const mapped = cp1252CharToByte[char]
    if (mapped !== undefined) {
      bytes.push(mapped)
      continue
    }

    return null
  }

  return Uint8Array.from(bytes)
}

const looksLikeMojibake = (value: string) => {
  return suspiciousEncodingPattern.test(value) && toLikelyUtf8Bytes(value) !== null
}

const isBetterDecodedText = (original: string, candidate: string) => {
  const originalCjk = countMatches(original, cjkPattern)
  const candidateCjk = countMatches(candidate, cjkPattern)
  const originalSuspicious = countMatches(original, suspiciousEncodingPattern)
  const candidateSuspicious = countMatches(candidate, suspiciousEncodingPattern)
  const hasReadableEastAsianText = cjkPattern.test(candidate) || fullWidthPattern.test(candidate)

  return hasReadableEastAsianText && (
    candidateCjk > originalCjk ||
    candidateSuspicious < originalSuspicious
  )
}

const repairStringEncoding = (value: string) => {
  let current = value

  for (let i = 0; i < 2; i += 1) {
    if (!looksLikeMojibake(current)) {
      break
    }

    const bytes = toLikelyUtf8Bytes(current)
    if (!bytes) {
      break
    }
    const decoded = utf8Decoder.decode(bytes)

    if (!isBetterDecodedText(current, decoded)) {
      break
    }

    current = decoded
  }

  return current
}

const normalizeEncoding = <T>(value: T): T => {
  if (typeof value === 'string') {
    return repairStringEncoding(value) as T
  }

  if (Array.isArray(value)) {
    return value.map(item => normalizeEncoding(item)) as T
  }

  if (value && typeof value === 'object') {
    return Object.fromEntries(
      Object.entries(value as Record<string, unknown>).map(([key, item]) => [key, normalizeEncoding(item)])
    ) as T
  }

  return value
}

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = token
  }
  return config
})

request.interceptors.response.use(
  res => normalizeEncoding(res.data),
  err => {
    if (err.response?.data) {
      err.response.data = normalizeEncoding(err.response.data)
    }
    ElMessage.error(err.response?.data?.message || '请求失败')
    return Promise.reject(err)
  }
)

export default request
