numbers = [1, 2, 3, 4, 5, 6]
squares = list(map(lambda x: x * x, numbers))
evens = list(filter(lambda x: x % 2 == 0, numbers))
print("Squares:", squares)
print("Evens:", evens)
