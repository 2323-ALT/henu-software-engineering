# 第 10 题：登录认证装饰器

import functools


def login_required(func):
    @functools.wraps(func)
    def wrapper(*args, **kwargs):
        for i in range(3):
            username = input("请输入用户名：")
            password = input("请输入密码：")
            if username == "admin" and password == "123456":
                print("登录成功，正在执行目标函数……")
                return func(*args, **kwargs)
            print(f"用户名或密码错误，还剩 {2 - i} 次机会")
        print("三次机会已用完，访问被拒绝。")
    return wrapper


@login_required
def query_score():
    print("目标函数执行：Python 成绩为 95 分")


if __name__ == "__main__":
    print("=== 测试一：前两次错误，第三次成功 ===")
    query_score()
    print("\n=== 测试二：连续三次错误 ===")
    query_score()
