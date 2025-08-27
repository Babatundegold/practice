def to_upercase(input_string):
	uppercase_string = ""
for char in input_string:
	if 'a' <= char <= 'z':
		uppercase_string += chr(ord(char) - 32)
        else:
            	uppercase_string += char
    	return uppercase_string

my_string = "babatundegold"
result = to_uppercase(my_string)
print(result)
