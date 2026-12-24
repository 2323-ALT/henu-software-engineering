# -*- coding: utf-8 -*-
# 实验7 任务4：自定义异常 OutOfStack，库存不足时抛出并捕获


# 1) 自定义异常类 OutOfStack
class OutOfStack(Exception):
    """库存不足异常：购买的蜡烛数量超过库存时抛出"""

    def __init__(self, color, want, remain):
        self.color = color      # 购买的颜色
        self.want = want        # 想购买的数量
        self.remain = remain    # 实际剩余数量
        super().__init__(self.info())

    def info(self):
        fmt = ("库存不足！%s 色蜡烛库存为 %d 支，"
               "却要购买 %d 支。")
        return fmt % (self.color, self.remain, self.want)


# 2) 修改 buy()，购买的量超过库存时抛出 OutOfStack 异常
class CandleShop:
    name = "Here's a Hot Tip: Buy Drip Candles"

    def __init__(self, stock):
        self.stock = stock

    def buy(self, color, count=1):
        remain = self.stock.get(color, 0)
        if count > remain:                  # 购买量超过库存
            raise OutOfStack(color, count, remain)
        self.stock[color] = remain - count
        print("购买 %s 色蜡烛 %d 支成功，剩余库存 %d 支"
              % (color, count, self.stock[color]))


def main():
    candle_shop = CandleShop({'blue': 6, 'red': 2, 'green': 0})
    candle_shop.buy('blue')                 # 库存 6 支，正常购买
    print("当前库存：%s" % candle_shop.stock)

    # 3) 下面故意购买超过库存的数量，使程序抛出 OutOfStack 异常
    # 4) 捕获该异常，并输出异常的具体信息
    for color, count in [('green', 1), ('red', 5)]:
        print("\n尝试购买 %s 色蜡烛 %d 支：" % (color, count))
        try:
            candle_shop.buy(color, count)
        except OutOfStack as e:
            print("捕获到异常：%s" % type(e).__name__)
            print("异常信息：%s" % e.info())
            print("异常属性：color=%s, want=%d, remain=%d"
                  % (e.color, e.want, e.remain))
    print("\n程序结束，最终库存：%s" % candle_shop.stock)


if __name__ == '__main__':
    main()