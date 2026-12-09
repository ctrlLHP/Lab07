package it.unibo.bank.impl;

import it.unibo.bank.api.AccountHolder;
import it.unibo.bank.api.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Test class for the {@link StrictBankAccount} class.
 */
class TestStrictBankAccount {

    // Create a new AccountHolder and a StrictBankAccount for it each time tests are executed.
    private AccountHolder mRossi;
    private BankAccount bankAccount;

    /**
     * Prepare the tests.
     */
    @BeforeEach
    public void setUp() {
        mRossi = new AccountHolder("Mario", "Rossi",0);
        this.bankAccount = new StrictBankAccount(mRossi,0.0);
        // fail("To be implemented");  se lascio questa non parte proprio il test quindi la creazione.
    }

    /**
     * Test the initial state of the StrictBankAccount.
     */
    @Test
    public void testInitialization() {
        assertEquals(0, mRossi.getUserID());
        assertEquals(0.0,bankAccount.getBalance());
        assertEquals(mRossi, bankAccount.getAccountHolder());
        // fail("To be implemented");
    }

    /**
     * Perform a deposit of 100€, compute the management fees, and check that the balance is correctly reduced.
     */
    @Test 
    public void testManagementFees() {
        final int userId = mRossi.getUserID();
        bankAccount.deposit(userId, 100);
        bankAccount.chargeManagementFees(userId);
        final double expectedFee = SimpleBankAccount.MANAGEMENT_FEE + StrictBankAccount.TRANSACTION_FEE;
        assertEquals(100.0 - expectedFee, bankAccount.getBalance());
        assertEquals(0, bankAccount.getTransactionsCount());
    }

    /**
     * Test that withdrawing a negative amount causes a failure.
     */
    @Test
    public void testNegativeWithdraw() {
        final int userId = mRossi.getUserID();
        final int withdrawNegative = -1;
        bankAccount.deposit(userId, 100);
        try {
            bankAccount.withdraw(userId, withdrawNegative);
            fail("Expected IllegalArgumentException to be thrown");
        } catch (final IllegalArgumentException ex) {
            // Tutto ok: l'eccezione attesa è stata lanciata
        }
        //Si può fare cosi ma si potrebbe anche usaere assertThrow ma dovresti usare una lambda.
        
        // assertThrows(IllegalArgumentException.class,
        //     () -> bankAccount.withdraw(userId, withdrawNegative)
        //);
    }

    /**
     * Test that withdrawing more money than it is in the account is not allowed.
     */
    @Test
    public void testWithdrawingTooMuch() {
        final int userId = mRossi.getUserID();
        final double excessAmount = bankAccount.getBalance()+1;
        try{
            bankAccount.withdraw(userId, excessAmount);
            fail("Withdrawing more money than you have on the account is not allowed");
        } catch (final IllegalArgumentException ex) {
            //test ok.
        }
        //fail("To be implemented");
    }
}
