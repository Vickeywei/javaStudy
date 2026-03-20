from bs4 import BeautifulSoup
from .base import BaseSpider
from typing import List, Dict

class NiukeSpider(BaseSpider):
    """牛客网爬虫"""
    
    def __init__(self, config: dict):
        super().__init__('Niuke', config)
    
    def get_questions(self) -> List[Dict]:
        """从牛客网获取题目"""
        questions = []
        try:
            url = self.config.get('base_url', '') + '/exam/oj'
            resp = self.fetch(url)
            if resp.status_code == 200:
                soup = BeautifulSoup(resp.text, 'lxml')
                # 简化示例：实际需要解析真实页面
                print(f"Niuke response length: {len(resp.text)}")
        except Exception as e:
            print(f"Niuke spider error: {e}")
        return questions
    
    def parse_question(self, data: dict) -> Dict:
        """解析题目"""
        return {
            'title': data.get('title', ''),
            'content': data.get('content', ''),
            'type': 1,
            'difficulty': 1,
            'answer': '',
            'score': 10,
            'source': '牛客网',
            'status': 1
        }
