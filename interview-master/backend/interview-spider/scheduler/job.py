from apscheduler.schedulers.blocking import BlockingScheduler
from apscheduler.triggers.cron import CronTrigger

def daily_crawl_job():
    """每日爬取任务"""
    import sys
    sys.path.insert(0, '.')
    from config import Config
    from spiders.leetcode import LeetCodeSpider
    from spiders.niuke import NiukeSpider
    from storage.mysql import QuestionStorage
    from parser.parser import format_question
    
    print("开始爬取任务...")
    
    storage = QuestionStorage(Config)
    saved_count = 0
    
    # 爬取 LeetCode
    if Config.SOURCES.get('leetcode', {}).get('enabled'):
        spider = LeetCodeSpider(Config.SOURCES['leetcode'])
        questions = spider.get_questions()
        print(f"LeetCode 获取到 {len(questions)} 条题目")
        
        for q in questions:
            parsed = spider.parse_question(q)
            formatted = format_question(parsed)
            if not storage.check_exists(formatted['title']):
                storage.save_question(formatted)
                saved_count += 1
    
    # 爬取牛客网
    if Config.SOURCES.get('niuke', {}).get('enabled'):
        spider = NiukeSpider(Config.SOURCES['niuke'])
        questions = spider.get_questions()
        print(f"牛客网获取到 {len(questions)} 条题目")
    
    storage.close()
    print(f"爬取完成！新增 {saved_count} 条题目")

def start_scheduler():
    """启动定时任务"""
    scheduler = BlockingScheduler()
    # 每天早上8点执行
    scheduler.add_job(
        daily_crawl_job,
        CronTrigger(hour=8, minute=0),
        id='daily_crawl',
        replace_existing=True
    )
    print("定时爬虫已启动，每天8点执行")
    scheduler.start()

if __name__ == '__main__':
    start_scheduler()
