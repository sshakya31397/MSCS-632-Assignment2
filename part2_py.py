def outer():
    x = "Python"
    def inner():
        nonlocal x
        x = 42
        return x
    return inner()

print(outer())