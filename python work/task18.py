number = 12345
total_sum = 0
num_str = str(number)

for digit in num_str:
	total_sum += int(digit)
print(f"The sum of the digits of {number} is: {total_sum}")
 