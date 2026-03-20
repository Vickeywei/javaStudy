import pymysql
from pymysql.cursors import DictCursor
from typing import Dict, Optional

class QuestionStorage:
    """MySQL存储"""
    
    def __init__(self, config):
        self.connection = pymysql.connect(
            host=config.DB_HOST,
            port=config.DB_PORT,
            user=config.DB_USER,
            password=config.DB_PASSWORD,
            database=config.DB_NAME,
            charset='utf8mb4',
            cursorclass=DictCursor
        )
    
    def check_exists(self, title: str) -> bool:
        """检查题目是否已存在"""
        with self.connection.cursor() as cursor:
            cursor.execute("SELECT id FROM questions WHERE title = %s", (title,))
            return cursor.fetchone() is not None
    
    def save_question(self, question: Dict) -> int:
        """保存题目，返回ID"""
        with self.connection.cursor() as cursor:
            sql = """INSERT INTO questions 
                     (title, content, type, difficulty, answer, score, source, tags, status, created_by)
                     VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, 1)"""
            cursor.execute(sql, (
                question.get('title', ''),
                question.get('content', ''),
                question.get('type', 1),
                question.get('difficulty', 1),
                question.get('answer', ''),
                question.get('score', 10),
                question.get('source', ''),
                question.get('tags', ''),
                question.get('status', 1)
            ))
            self.connection.commit()
            return cursor.lastrowid
    
    def close(self):
        """关闭连接"""
        self.connection.close()
