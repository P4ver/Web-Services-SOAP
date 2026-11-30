package clients;

import proxy.BankAccount;
import proxy.EBank;
import proxy.EBankService;

public class ClientWS {
    public static void main(String[] args) {
        EBankService middleware = new EBank().getEBankServicePort();
        System.out.println(middleware.convertEuroToDH(6500));
        BankAccount bankAccount = middleware.getAccount(1);
        System.out.println(bankAccount.getAccountId());
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getCreatedAt());
    }
}
