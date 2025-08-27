number = 9238475

num_str = str(number)

smallest_digit = int(num_str[0])

for value in range(1, len(num_str)):
    current_digit = int(num_str[value])
    if current_digit < smallest_digit:
        smallest_digit = current_digit
print(f"The smallest digit in the number {number} is: {smallest_digit}")