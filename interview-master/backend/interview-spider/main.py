#!/usr/bin/env python3
"""
Interview Master 爬虫服务
用法:
    python main.py --source leetcode    # 爬取 LeetCode
    python main.py --source niuke       # 爬取牛客网
    python main.py --schedule           # 启动定时任务
"""

import sys
import argparse
sys.path.insert(0, '.')

from config import Config
from spiders.leetcode import LeetCodeSpider
from spiders.niuke import NiukeSpider
from storage.mysql import QuestionStorage
from parser.parser import format_question
from scheduler.job import start_scheduler

def run_spider(source: str):
    """运行爬虫"""
    storage = QuestionStorage(Config)
    saved_count = 0
    
    if source == 'leetcode':
        spider = LeetCodeSpider(Config.SOURCES['leetcode'])
        questions = spider.get_questions()
        print(f"LeetCode 获取到 {len(questions)} 条题目")
        
        for q in questions:
            parsed = spider.parse_question(q)
            formatted = format_question(parsed)
            if not storage.check_exists(formatted['title']):
                storage.save_question(formatted)
                saved_count += 1
                
    elif source == 'niuke':
        spider = NiukeSpider(Config.SOURCES['niuke'])
        questions = spider.get_questions()
        print(f"牛客网获取到 {len(questions)} 条题目")
        
    elif source == 'all':
        for src in ['leetcode', 'niuke']:
            if Config.SOURCES.get(src, {}).get('enabled'):
                run_spider(src)
        return
    
    storage.close()
    print(f"爬取完成！新增 {saved_count} 条题目")

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description='Interview Master 爬虫')
    parser.add_argument('--source', choices=['leetcode', 'niuke', 'all'], 
                        help='指定爬取来源')
    parser.add_argument('--schedule', action='store_true', 
                        help='启动定时任务')
    args = parser.parse_args()
    
    if args.schedule:
        start_scheduler()
    elif args.source:
        run_spider(args.source)
    else:
        parser.print_help()
