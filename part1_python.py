# Python: Calculate the sum of an array (intentionally broken)
def calculate_sum(arr)            # ← missing colon
    total = 0
    for num in arr                # ← missing colon
        total += num
    return total

numbers = [1, 2, 3, 4, 5]
result = calculate_sum(numbers)
print("Sum in Python:", result)