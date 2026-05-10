import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        String hoTen = "";
        String email = "";
        String sdt = "";
        String matKhau = "";
        boolean daNhap = false;
        int choice;

        do {
            System.out.println("****************QUẢN LÝ NGƯỜI DÙNG****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = s.nextInt();
            s.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Nhập họ và tên: ");
                    hoTen = s.nextLine();

                    System.out.print("Nhập email: ");
                    email = s.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    sdt = s.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    matKhau = s.nextLine();

                    daNhap = true;
                    System.out.println("Đã nhập thông tin thành công!");
                    break;

                case 2:
                    if (!daNhap) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        String chuanHoa = hoTen.trim();

                        while (chuanHoa.contains("  ")) {
                            chuanHoa = chuanHoa.replace("  ", " ");
                        }

                        String[] tu = chuanHoa.split(" ");
                        String ketQua = "";

                        for (int i = 0; i < tu.length; i++) {

                            String chuCai = tu[i].substring(0, 1).toUpperCase();
                            String conLai = tu[i].substring(1).toLowerCase();

                            ketQua += chuCai + conLai;

                            if (i < tu.length - 1) {
                                ketQua += " ";
                            }
                        }

                        hoTen = ketQua;
                        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
                    }
                    break;

                case 3:
                    if (!daNhap) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        boolean hopLe = true;

                        int viTriA = email.indexOf("@");
                        int viTriCuoiA = email.lastIndexOf("@");
                        int viTriCham = email.lastIndexOf(".");

                        if (viTriA == -1 || viTriA != viTriCuoiA) {
                            hopLe = false;
                        }

                        if (viTriCham == -1 || viTriCham < viTriA) {
                            hopLe = false;
                        }

                        if (viTriA <= 0 || viTriCham == email.length() - 1) {
                            hopLe = false;
                        }

                        if (viTriCham - viTriA <= 1) {
                            hopLe = false;
                        }

                        if (email.contains(" ")) {
                            hopLe = false;
                        }

                        if (hopLe) {
                            System.out.println("Email hợp lệ");
                        } else {
                            System.out.println("Email không hợp lệ");
                        }
                    }
                    break;

                case 4:
                    if (!daNhap) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        boolean hopLe = true;

                        if (sdt.length() != 10) {
                            hopLe = false;
                        }

                        if (hopLe && sdt.charAt(0) != '0') {
                            hopLe = false;
                        }

                        if (hopLe) {
                            for (int i = 0; i < sdt.length(); i++) {

                                if (sdt.charAt(i) < '0' || sdt.charAt(i) > '9') {
                                    hopLe = false;
                                    break;
                                }
                            }
                        }

                        if (hopLe) {
                            String dauSo = sdt.substring(0, 3);
                            boolean dauSoHopLe = false;

                            String[] dauSoVN = {"032", "033", "034", "035", "036", "037", "038", "039",
                                    "070", "079", "077", "076", "078",
                                    "083", "084", "085", "081", "082",
                                    "056", "058",
                                    "059",
                                    "086", "096", "097", "098",
                                    "089", "090", "093",
                                    "088", "091", "094",
                                    "092",
                                    "087",
                                    "099"};

                            for (int i = 0; i < dauSoVN.length; i++) {

                                if (dauSo.equals(dauSoVN[i])) {
                                    dauSoHopLe = true;
                                    break;
                                }
                            }

                            if (!dauSoHopLe) {
                                hopLe = false;
                            }
                        }

                        if (hopLe) {
                            System.out.println("Số điện thoại hợp lệ");
                        } else {
                            System.out.println("Số điện thoại không hợp lệ");
                        }
                    }
                    break;

                case 5:
                    if (!daNhap) {
                        System.out.println("Chưa có dữ liệu");
                    } else {

                        boolean hopLe = true;

                        if (matKhau.length() < 8) {
                            hopLe = false;
                        }

                        boolean coChuThuong = false;
                        boolean coChuHoa = false;
                        boolean coChuSo = false;
                        boolean coKyTuDacBiet = false;

                        for (int i = 0; i < matKhau.length(); i++) {

                            char c = matKhau.charAt(i);

                            if (c >= 'a' && c <= 'z') {
                                coChuThuong = true;
                            } else if (c >= 'A' && c <= 'Z') {
                                coChuHoa = true;
                            } else if (c >= '0' && c <= '9') {
                                coChuSo = true;
                            } else {
                                coKyTuDacBiet = true;
                            }
                        }

                        if (!coChuThuong || !coChuHoa || !coChuSo || !coKyTuDacBiet) {
                            hopLe = false;
                        }

                        if (hopLe) {
                            System.out.println("Mật khẩu hợp lệ");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ");
                            System.out.println("Mật khẩu phải có tối thiểu 8 ký tự, gồm chữ thường, chữ hoa, chữ số và ký tự đặc biệt");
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