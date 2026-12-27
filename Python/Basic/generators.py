def my_gen():
    yield "A"
    yield "B"
    yield "C"

g = my_gen()
print(next(g))  
print(next(g))  
print(next(g))  
