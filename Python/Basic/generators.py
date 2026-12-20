def even_numbers(limit):
    for number in range(0, limit + 1, 2):
        yield number

print(list(even_numbers(10)))
