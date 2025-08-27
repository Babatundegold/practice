def to_lowercase(input_string):
	lowercase_string = ""
for char in input_string:
	if 'a' <= char <= 'z':
		lowercase_string += chr(ord(char) + 32)
        else:
            	lowercase_string += char
    	return lowercase_string

my_string = "BABATUNDEGOLDS"
result = to_lowercase(my_string)
print(result)
