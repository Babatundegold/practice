number = 9238475

num_str = str(number)

largest_digit = int(num_str[0])

for value in range(1, len(num_str)):
    current_digit = int(num_str[value])
    if current_digit > largest_digit:
        largest_digit = current_digi
print(f"The largest digit in the number {number} is: {largest_digit}")