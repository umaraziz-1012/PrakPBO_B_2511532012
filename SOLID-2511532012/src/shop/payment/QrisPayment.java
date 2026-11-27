package shop.payment;

import shop.exception.InsufficientBalanceException;

public class QrisPayment implements PaymentMethod{

    @Override 
    public String name(){
        return "QRIS";
    }

    @Override
    public void pay(long amount) throws InsufficientBalanceException{
        if (amount > 10000000){
            throw new InsufficientBalanceException ("transaksi QRIS maksimal Rp10.000.000");
        }

    }

}
