import java.util.List;
import java.util.Optional;

public class BankService {
    public void deposit(BankAccount ba, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền cần gửi phải lớn hơn 0 !");
        }
        ba.setBalance(ba.getBalance() + amount);
        System.out.printf("Gửi tiền thành công! Số dư mới của TK %s: %,.0f VNĐ%n",
                ba.getAccountId(), ba.getBalance());

    }

    public void withdraw(BankAccount ba, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền cần rút phải lớn hơn 0 !");
        }
        if (ba.getBalance() < amount) {
            throw new IllegalArgumentException("Số tiền trong tài khoản không đủ để thực hiện giao dịch !");
        }
        ba.setBalance(ba.getBalance() - amount);
        System.out.printf("Rút tiền thaành công! Số dư mới của TK %s: %,.0f VNĐ%n", ba.getAccountId(), ba.getBalance());
    }

    public void transfer(String sourceAccId, String targetAccId, double amount, List<BankAccount> list) {
        BankAccount sourceAcc = getBankAccountById(sourceAccId, list);
        BankAccount targetAcc = getBankAccountById(targetAccId, list);

        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền chuyển phải lớn hơn 0 !");
        }
        if (sourceAcc.getBalance() < amount) {
            throw new IllegalArgumentException("Số tiền ở tài khoản '" + sourceAccId + "' Không đủ!");
        }

        sourceAcc.setBalance(sourceAcc.getBalance() - amount);
        targetAcc.setBalance(targetAcc.getBalance() + amount);
        System.out.printf("Chuyển khoản thành công: %,.0f VNĐ. Từ %s sang %s%n", amount, sourceAccId, targetAccId);
        System.out.printf("Số dư hiện tại của tài khoản %s: %,.0f VNĐ%n", sourceAccId, sourceAcc.getBalance());
    }


    public BankAccount getBankAccountById(String idAccount, List<BankAccount> bankAccounts) {
        return bankAccounts.stream().
                filter(a -> a.getAccountId().equals(idAccount))
                .findFirst().orElse(null);
    }
}