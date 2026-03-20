import os

class Config:
    DB_HOST = os.getenv('DB_HOST', 'localhost')
    DB_PORT = int(os.getenv('DB_PORT', 3306))
    DB_USER = os.getenv('DB_USER', 'root')
    DB_PASSWORD = os.getenv('DB_PASSWORD', '123456')
    DB_NAME = os.getenv('DB_NAME', 'interview_db')
    
    CRAWL_INTERVAL = 86400  # 每天爬取一次
    REQUEST_TIMEOUT = 30
    
    SOURCES = {
        'leetcode': {
            'enabled': True,
            'base_url': 'https://leetcode.cn/api/problems/',
            'list_url': 'https://leetcode.cn/problems/'
        },
        'niuke': {
            'enabled': True,
            'base_url': 'https://www.nowcoder.com'
        }
    }
