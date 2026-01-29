import java.util.Scanner;
import java.util.regex.Pattern;

public class HN_KS24_CNTT5_TranVanThang {
    private static final String MSSV_REGEX = "^B.{0,9}$";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mssvList = new String[100];
        int size = 0;
        int choice;

        do {
            System.out.println("\n====== QUẢN LÝ MSSV ======");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV (liên tục)");
            System.out.println("3. Cập nhật MSSV theo index");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    displayMssv(mssvList, size);
                    break;
                case 2:
                    size = addMssv(sc, mssvList, size);
                    break;
                case 3:
                    updateMssv(sc, mssvList, size);
                    break;
                case 4:
                    size = deleteMssv(sc, mssvList, size);
                    break;
                case 5:
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        sc.close();
    }

    public static void displayMssv(String[] mssvList, int size) {
        if (size == 0) {
            System.out.println("Danh sách hiện tại đang trống");
            return;
        }
        System.out.println("Danh sách MSSV :");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    private static int addMssv(Scanner sc , String[] mssvList , int size){
        while (true) {
            if (size >= 100) {
                System.out.println("Danh sách đã đầy!");
                break;
            }

            System.out.print("Nhập MSSV (Chữ cái đầu là B, tối đa 10 ký tự) hoặc 0 để thoát: ");
            String mssv = sc.nextLine().trim();

            if (mssv.equals("0")) {
                System.out.println("Kết thúc thêm MSSV.");
                break;
            }

            if (!Pattern.matches(MSSV_REGEX, mssv)) {
                System.out.println("Sai định dạng! Phải bắt đầu bằng B viết hoa và tối đa 10 ký tự.");
                continue;
            }

            mssvList[size] = mssv;
            size++;
            System.out.println("Thêm MSSV thành công!");
        }
        return size;
    }
    private static void updateMssv(Scanner sc, String[] mssvList, int size) {
        if (size == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.print("Nhập index cần sửa (0 - " + (size - 1) + "): ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 0 || index >= size) {
            System.out.println("Index không hợp lệ!");
            return;
        }

        String newMssv;
        do {
            System.out.print("Nhập MSSV mới: ");
            newMssv = sc.nextLine().trim();

            if (!Pattern.matches(MSSV_REGEX, newMssv)) {
                System.out.println("Sai định dạng! Phải bắt đầu bằng B viết hoa và tối đa 10 ký tự.");
            }
        } while (!Pattern.matches(MSSV_REGEX, newMssv));

        mssvList[index] = newMssv;
        System.out.println("Cập nhật thành công!");
    }

    private static int deleteMssv(Scanner sc, String[] mssvList, int size) {
        if (size == 0) {
            System.out.println("Danh sách trống!");
            return size;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String deleteMssv = sc.nextLine().trim();

        int index = -1;
        for (int i = 0; i < size; i++) {
            if (mssvList[i].equals(deleteMssv)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Không tìm thấy MSSV!");
            return size;
        }

        for (int i = index; i < size - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }

        size--;
        System.out.println("Xóa MSSV thành công!");
        return size;
    }
}

