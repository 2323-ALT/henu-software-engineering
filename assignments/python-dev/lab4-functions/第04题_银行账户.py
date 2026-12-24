# 第 4 题：nonlocal 综合应用——银行账户

def create_account(initial_balance):
    balance = initial_balance

    def operate(action, amount):
        nonlocal balance
        if action == "存款":
            if amount <= 0:
                return "存款金额必须大于 0"
            balance += amount
            return f"存款 {amount} 元，余额 {balance} 元"
        if action == "取款":
            if amount > balance:
                return f"余额不足（当前 {balance} 元），取款失败"
            balance -= amount
            return f"取款 {amount} 元，余额 {balance} 元"
        return "不支持的操作类型"

    return operate


if __name__ == "__main__":
    account = create_account(1000)
    print("开户，初始余额 1000 元")
    print(account("存款", 500))
    print(account("取款", 200))
    print(account("取款", 2000))
