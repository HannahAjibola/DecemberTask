function isPalindrome(number){
    let firstDigit = Math.floor(number / 10000)
    let secondDigit = Math.floor((number % 10000) / 1000)
    let thirdDigit = Math.floor((number % 1000) / 100)
    let fourthDigit = Math.floor((number % 100) / 10)
    let fifthDigit = Math.floor((number % 10))
    return (firstDigit == fifthDigit) && (secondDigit == fourthDigit)
}
console.log(isPalindrome(54145))
