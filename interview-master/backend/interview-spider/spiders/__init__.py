"""
Spiders package - 爬虫模块

提供各种来源的面试题爬虫：
- LeetCode 爬虫
- 牛客网爬虫
"""

from .leetcode import LeetCodeSpider
from .niuke import NiukeSpider

# 爬虫注册表
_SPIDERS = {
    'leetcode': LeetCodeSpider,
    'niuke': NiukeSpider,
}


def get_spider(name: str):
    """
    根据名称获取爬虫实例
    
    Args:
        name: 爬虫名称 (leetcode, niuke)
    
    Returns:
        爬虫实例，如果名称无效返回 None
    """
    from config import Config
    
    spider_class = _SPIDERS.get(name.lower())
    if spider_class:
        config = Config.SOURCES.get(name.lower(), {})
        return spider_class(config)
    return None


def get_all_spiders():
    """获取所有可用的爬虫"""
    return _SPIDERS.copy()


__all__ = [
    'LeetCodeSpider',
    'NiukeSpider',
    'get_spider',
    'get_all_spiders',
]
