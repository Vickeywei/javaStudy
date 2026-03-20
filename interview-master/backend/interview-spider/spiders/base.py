import requests
from abc import ABC, abstractmethod
from typing import List, Dict

class BaseSpider(ABC):
    def __init__(self, name: str, config: dict):
        self.name = name
        self.config = config
        self.session = requests.Session()
        self.session.headers.update({
            'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36'
        })
    
    @abstractmethod
    def get_questions(self) -> List[Dict]:
        """获取题目列表"""
        pass
    
    @abstractmethod
    def parse_question(self, data: dict) -> Dict:
        """解析单个题目"""
        pass
    
    def fetch(self, url: str) -> requests.Response:
        """发送HTTP请求"""
        return self.session.get(url, timeout=30)
