# 第 7 题：高阶函数设计 Calc

def divide(a, b):
    if b == 0:
        return "除数不能为 0"
    return a / b


def calc(op):
    """根据运算符返回对应的二元运算函数（高阶函数）"""
    operations = {
        "+": lambda a, b: a + b,
        "-": lambda a, b: a - b,
        "*": lambda a, b: a * b,
        "/": divide,
        "**": lambda a, b: a ** b,
    }
    if op not in operations:
        raise ValueError(f"不支持的运算符：{op}")
    return operations[op]


if __name__ == "__main__":
    cases = [("+", 8, 3), ("-", 8, 3), ("*", 8, 3),
             ("/", 8, 3), ("/", 8, 0), ("**", 2, 10)]
    for op, a, b in cases:
        result = calc(op)(a, b)
        if op == "/" and isinstance(result, (int, float)):
            print(f"{a} {op} {b} = {result:.4f}")
        else:
            print(f"{a} {op} {b} = {result}")
