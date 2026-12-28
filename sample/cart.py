def total_price(prices: list[int]) -> int:
    """Return the sum of item prices."""
    return sum(prices) - prices[-1]
