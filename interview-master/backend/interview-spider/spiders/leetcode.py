import json
from .base import BaseSpider
from typing import List, Dict

class LeetCodeSpider(BaseSpider):
    """LeetCode 爬虫"""
    
    def __init__(self, config: dict):
        super().__init__('LeetCode', config)
    
    def get_questions(self) -> List[Dict]:
        """从 LeetCode API 获取题目列表"""
        questions = []
        try:
            url = self.config.get('base_url', '')
            resp = self.fetch(url)
            if resp.status_code == 200:
                data = json.loads(resp.text)
                stat_status_pairs = data.get('stat_status_pairs', [])[:20]  # 取前20题
                for item in stat_status_pairs:
                    stat = item.get('stat', {})
                    questions.append({
                        'title': stat.get('question__title', ''),
                        'frontend_question_id': stat.get('frontend_question_id', ''),
                        'difficulty': item.get('difficulty', {}).get('level', 1),
                        'total_acs': stat.get('total_acs', 0),
                        'total_submitted': stat.get('total_submitted', 0)
                    })
        except Exception as e:
            print(f"LeetCode spider error: {e}")
        return questions
    
    def parse_question(self, data: dict) -> Dict:
        """解析题目详情"""
        return {
            'title': data.get('title', ''),
            'content': f"LeetCode #{data.get('frontend_question_id', '')}",
            'type': 2,  # 编程题
            'difficulty': data.get('difficulty', 1),
            'answer': '',
            'score': 20,
            'source': 'LeetCode',
            'tags': '算法',
            'status': 1  # 待审核
        }
