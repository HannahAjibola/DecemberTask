def isFactor(number):
    counter = 0
    for item in range(1):
        if number % item == 0:
            counter += 1
    return counter
print(isFactor(10))
