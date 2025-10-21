fun main(){

    Account(accountNumber = "ss", ownerName = "s")


}

open class Account(val accountNumber: String = "", val ownerName: String = ""){
    private var balance: Double = 0.0


    fun getBalance(): Double{
        return balance
    }

    fun deposit(amount: Double){
        if (amount>0){
            balance+=amount
            print("ბალანსი შეივსო $amount ლარით")
        }else{
            print("შეიყვანეთ დეპოზიტი თავიდან")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            print("ოპერაცია წარმატებით შესრულდა")
        } else {
            print("ოპერაცია ვერ შესრულდა")
        }
    }
}

private class SavingsAccount:Account(){
    override fun withdraw(amount: Double) {
        if (amount<500){
            super.withdraw(amount)
        }else{
            print("თანხა ნაკელბი უნდა იყოს 500-ზე.")
        }
    }

}

private class VIPAccount: Account(){
    private val transactionFee = 2.0
    override fun withdraw(amount: Double) {
        val totalAmount = amount+ transactionFee
        var balance = getBalance()
        if (balance>=totalAmount) {
            balance -= totalAmount
            print("$balance")
            super.getBalance()
        }else {
            print("ოპერაცია ვერ შესრულდა")
        }
    }
}








