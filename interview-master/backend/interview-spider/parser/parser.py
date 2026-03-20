import re
from typing import Dict

def clean_html(text: str) -> str:
    """清理HTML标签"""
    text = re.sub(r'<[^>]+>', '', text)
    text = re.sub(r'\s+', ' ', text)
    return text.strip()

def format_question(data: Dict) -> Dict:
    """格式化题目数据"""
    return {
        'title': clean_html(data.get('title', '')),
        'content': clean_html(data.get('content', '')),
        'type': data.get('type', 1),
        'difficulty': map_difficulty(data.get('difficulty', 1)),
        'answer': data.get('answer', ''),
        'score': data.get('score', 10),
        'source': data.get('source', ''),
        'tags': ','.join(data.get('tags', [])),
        'status': 1
    }

def map_difficulty(level: int) -> int:
    """映射难度等级"""
    mapping = {1: 1, 2: 2, 3: 3}
    return mapping.get(level, 1)
