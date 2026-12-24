# 第 9 题：日志记录装饰器

import functools
from datetime import datetime


def log(func):
    @functools.wraps(func)
    def wrapper(*args, **kwargs):
        now = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
        print(f"[{now}] 调用函数：{func.__name__}")
        return func(*args, **kwargs)
    return wrapper


@log
def add(a, b):
    return a + b


@log
def greet(name):
    return f"你好，{name}"


if __name__ == "__main__":
    print("add(3, 5) =", add(3, 5))
    print("greet('') =", greet(""))
    print("装饰后 add.__name__ =", add.__name__)
