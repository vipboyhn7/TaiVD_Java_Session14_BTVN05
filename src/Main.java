import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<BankAccount> accountList = new ArrayList<>();
    private static final BankService bankService = new BankService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        accountList.add(new BankAccount("TK001", 1000000));
        accountList.add(new BankAccount("TK002", 500000));
        accountList.add(new BankAccount("TK003", 2000000));

        int choice = -1;

        do {
            System.out.println("\n================ HỆ THỐNG NGÂN HÀNG ================");
            System.out.println("1. Hiển thị danh sách tài khoản");
            System.out.println("2. Gửi tiền (Deposit)");
            System.out.println("3. Rút tiền (Withdraw)");
            System.out.println("4. Chuyển tiền (Transfer)");
            System.out.println("0. Thoát");
            System.out.println("====================================================");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Lựa chọn menu phải là số nguyên!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    displayAccounts();
                }
                case 2 -> {
                    handleDeposit();
                }
                case 3 -> {
                    handleWithdraw();
                }
                case 4 -> {
                    handleTransfer();
                }
                case 0 -> System.out.println("Chương trình kết thúc. Cảm ơn bạn đã sử dụng dịch vụ!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static void handleTransfer() {
        BankAccount sourceAcc;
        String sourceId;
        while (true) {
            System.out.print("Nhập tài khoàn nguồn: ");
            sourceId = scanner.nextLine().trim();
            sourceAcc = bankService.getBankAccountById(sourceId, accountList);
            if (sourceAcc == null) {
                printError("Tài khoản nguồn không tồn tại trong hệ thống !!!");
                continue;
            }
            System.out.println("Tài khoản hiện tại");
            System.out.println(sourceAcc);
            break;
        }

        BankAccount targetAcc;
        String targetId;
        while (true) {
            System.out.print("Nhập tài khoản đích: ");
            targetId = scanner.nextLine().trim();
            targetAcc = bankService.getBankAccountById(targetId, accountList);
            if (targetAcc == null) {
                printError("Tài khoản đích không tồn tại trong hệ thống !!!");
                continue;
            }
            if (sourceId.equals(targetId)) {
                printError("không được chuyển khoản cho bản thân !!!");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập số tiền muốn chuyển:");
            try {
                bankService.transfer(sourceId, targetId, Double.parseDouble(scanner.nextLine().trim()), accountList);
                break;
            } catch (NumberFormatException e) {
                printError("Lỗi: Số tiền nhập vào không hợp lệ !!!");
            } catch (IllegalArgumentException e) {
                printError("Lỗi nghiệp vụ: " + e.getMessage());
            }
        }
        System.out.println("Cảm ơn bạn đã sử dụng dịch vụ !!!");
    }

    private static void handleWithdraw() {
        BankAccount acc;
        while (true) {
            System.out.print("Nhập số tài khoản: ");
            String accId = scanner.nextLine().trim();
            acc = bankService.getBankAccountById(accId, accountList);
            if (acc == null) {
                printError("Tài khoản không tồn tại trên hệ thống !");
                continue;
            }
            System.out.println("tài khoản hiện tại!!!");
            printInfo(acc.toString());
            break;
        }

        while (true) {
            System.out.print("Nhập số tiền muốn rút: ");
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                bankService.withdraw(acc, amount);
                break;
            } catch (NumberFormatException e) {
                printError("Lỗi: Số tiền nhập vào không hợp lệ !!!");
            } catch (IllegalArgumentException e) {
                printError("Lỗi nghiệp vụ: " + e.getMessage());
            }
        }
        System.out.println("Cảm ơn quý khách đã sử dụng dịch vụ !!!");
    }

    private static void handleDeposit() {
        BankAccount acc;
        System.out.print("Nhập số tài khoản cần gửi tiền: ");
        while (true) {
            String accId = scanner.nextLine().trim();
            acc = bankService.getBankAccountById(accId, accountList);
            if (acc == null) {
                printError("Tài khoản không tồn tại trên hệ thống !");
                continue;
            }
            System.out.println("Tài khoàn hiện tại!!!");
            System.out.println(acc);
            break;
        }

        while (true) {
            try {
                System.out.print("Nhập số tiền muốn gửi: ");
                double amount = Double.parseDouble(scanner.nextLine().trim());
                bankService.deposit(acc, amount);
                break;
            } catch (NumberFormatException e) {
                printError("Lỗi: Số tiền nhập vào không hợp lệ!");
            } catch (IllegalArgumentException e) {
                printError("Lỗi nghiệp vụ: " + e.getMessage());
            }
        }
        System.out.println("Cảm ơn quý khách đã sử dụng dịch vụ !!!");
    }

    private static void displayAccounts() {
        System.out.println("\n===========DANH SÁCH TÀI KHOẢN================");
        for (BankAccount account : accountList) {
            System.out.println(account);
        }
    }

    private static void printError(String message) {
        System.out.println("\u001B[31m" + message + "\n\u001B[0m");
    }

    private static void printInfo(String message) {
        System.out.println("\u001B[32m" + message + "\u001B[0m");
    }

}