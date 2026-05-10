import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        String[] bienSo = new String[100];
        int n = 0;
        int choice;

        do {
            System.out.println("****************QUẢN LÝ BIỂN SỐ XE****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = s.nextInt();
            s.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhập số lượng biển số xe muốn thêm: ");
                    int soLuong = s.nextInt();
                    s.nextLine();

                    for (int i = 0; i < soLuong; i++) {
                        String bs = "";
                        boolean hopLe;

                        do {
                            hopLe = true;

                            System.out.print("Nhập biển số xe thứ " + (n + 1) + ": ");
                            bs = s.nextLine();

                            if (bs.length() != 10) {
                                hopLe = false;
                            }

                            if (hopLe) {

                                if (bs.charAt(0) < '0' || bs.charAt(0) > '9'
                                        || bs.charAt(1) < '0' || bs.charAt(1) > '9') {
                                    hopLe = false;
                                }
                            }

                            if (hopLe) {

                                if (!(bs.charAt(2) >= 'A' && bs.charAt(2) <= 'Z')) {
                                    hopLe = false;
                                }
                            }

                            if (hopLe && bs.charAt(3) != '-') {
                                hopLe = false;
                            }

                            if (hopLe) {

                                if (bs.charAt(4) < '0' || bs.charAt(4) > '9'
                                        || bs.charAt(5) < '0' || bs.charAt(5) > '9'
                                        || bs.charAt(6) < '0' || bs.charAt(6) > '9') {
                                    hopLe = false;
                                }
                            }

                            if (hopLe && bs.charAt(7) != '.') {
                                hopLe = false;
                            }

                            if (hopLe) {

                                if (bs.charAt(8) < '0' || bs.charAt(8) > '9'
                                        || bs.charAt(9) < '0' || bs.charAt(9) > '9') {
                                    hopLe = false;
                                }
                            }

                            if (!hopLe) {
                                System.out.println("Biển số không hợp lệ! Định dạng đúng: 30F-123.45");
                            }

                        } while (!hopLe);

                        bienSo[n] = bs;
                        n++;
                    }
                    break;

                case 2:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.println("Danh sách biển số xe:");
                        for (int i = 0; i < n; i++) {
                            System.out.println((i + 1) + ". " + bienSo[i]);
                        }
                    }
                    break;

                case 3:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        System.out.print("Nhập biển số cần tìm: ");
                        String bsTim = s.nextLine();

                        boolean timThay = false;

                        for (int i = 0; i < n; i++) {

                            if (bienSo[i].equals(bsTim)) {
                                System.out.println("Tìm thấy biển số " + bsTim + " ở vị trí thứ " + (i + 1));
                                timThay = true;
                                break;
                            }
                        }

                        if (!timThay) {
                            System.out.println("Không tìm thấy biển số " + bsTim);
                        }
                    }
                    break;

                case 4:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        System.out.print("Nhập mã tỉnh cần tìm: ");
                        String maTinh = s.nextLine();

                        boolean timThay = false;
                        int dem = 0;

                        System.out.println("Danh sách biển số thuộc mã tỉnh " + maTinh + ":");

                        for (int i = 0; i < n; i++) {

                            String maCuaBienSo = bienSo[i].substring(0, 2);

                            if (maCuaBienSo.equals(maTinh)) {
                                dem++;
                                System.out.println(dem + ". " + bienSo[i]);
                                timThay = true;
                            }
                        }

                        if (!timThay) {
                            System.out.println("Không có biển số nào thuộc mã tỉnh " + maTinh);
                        }
                    }
                    break;

                case 5:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        for (int i = 0; i < n - 1; i++) {
                            for (int j = i + 1; j < n; j++) {

                                if (bienSo[i].compareTo(bienSo[j]) > 0) {
                                    String temp = bienSo[i];
                                    bienSo[i] = bienSo[j];
                                    bienSo[j] = temp;
                                }
                            }
                        }

                        System.out.println("Danh sách biển số sau khi sắp xếp tăng dần:");

                        for (int i = 0; i < n; i++) {
                            System.out.println((i + 1) + ". " + bienSo[i]);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (true);
    }
}