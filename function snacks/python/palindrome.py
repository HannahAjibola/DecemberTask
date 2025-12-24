def isPalindrome(number):

    firstDigit = number // 10000
    secondDigit = (number % 10000) // 1000
    thirdDigit = (number % 1000) // 100
    fourthDigit = (number % 100) // 10
    fifthDigit = number % 10
    return (firstDigit == fifthDigit) and (secondDigit == fourthDigit)

print (isPalindrome(54145))
