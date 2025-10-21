package com.example.btuandroid_1




import Account
import org.junit.Test
import com.google.common.truth.Truth.assertThat
import org.junit.Before

class AccountTest {

    private lateinit var account: Account

    @Before
    fun setup() {
        account = Account("12345", "Test User")
    }
    @Test
    fun deposit_amount_LowerThanZero() {
        val currentBalance = account.getBalance()
        val depositAmount = -100.0
        account.deposit(depositAmount)

        val newBalance = account.getBalance()
        assertThat(newBalance).isEqualTo(currentBalance)
    }
    @Test
    fun deposit_amount_zero() {
        val currentBalance = account.getBalance()
        val depositAmount = 0.0
        account.deposit(depositAmount)

        val newBalance = account.getBalance()
        assertThat(newBalance).isEqualTo(currentBalance)
    }
    @Test
    fun deposit_amount_higherThanZero() {
        val currentBalance = account.getBalance()
        val depositAmount = 100.0
        account.deposit(depositAmount)

        val newBalance = account.getBalance()
        assertThat(newBalance).isGreaterThan(currentBalance)

    }

    @Test
    fun drawAmount_higherThanZero_and_lowerThanBalance_true() {
        val currentBalance = account.getBalance()+2
        val depositAmount = currentBalance - 1
        account.withdraw(amount = depositAmount)
        val newBalance = account.getBalance()

        assertThat(newBalance).isLessThan(currentBalance)
    }
    @Test
    fun drawAmount_lowerThanZero_false() {
        val currentBalance = account.getBalance()
        val depositAmount = -100.0
        account.withdraw(amount = depositAmount)
        val newBalance = account.getBalance()

        assertThat(newBalance).isEqualTo(currentBalance)
    }

    @Test
    fun drawAmount_higherThanBalance_false() {
        val currentBalance = account.getBalance()
        val depositAmount = currentBalance + 1.0
        account.withdraw(amount = depositAmount)
        val newBalance = account.getBalance()

        assertThat(newBalance).isEqualTo(currentBalance)
    }

}