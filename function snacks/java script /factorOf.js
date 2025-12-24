function isFactor(number){
    let counter = 0;
    for(let count = 1; count <= number; count++){
        if(number % count == 0){
            counter++
        }
    }
    return counter;

}
console.log(isFactor(10))
