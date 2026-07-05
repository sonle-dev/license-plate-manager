package practice;

import java.util.Arrays;
import java.util.Scanner;

public class LicensePlateManagement {

    private static final String PLATE_REGEX = "^\\d{2}[A-Z]-\\d{3}\\.\\d{2}$";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] plates = new String[0];
        int choice;

        while (true) {
            System.out.println("\n******************** QUẢN LÝ BIỂN SỐ XE ********************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.println("Lựa chọn của bạn: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Vui lòng nhập một số nguyên hợp lệ từ 1 đến 6!");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 6) {
                System.out.println("Tạm biệt!");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số xe muốn thêm: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Số lượng phải là số nguyên!");
                        scanner.next();
                        break;
                    }
                    int count = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < count; i++) {
                        while (true) {
                            System.out.print("Nhập biển số xe thứ " + (i + 1) + " (VD: 30F-123.45): ");
                            String inputPlate = scanner.nextLine().trim().toUpperCase();

                            if (inputPlate.matches(PLATE_REGEX)) {
                                plates = Arrays.copyOf(plates, plates.length + 1);
                                plates[plates.length - 1] = inputPlate;
                                System.out.println("Đã thêm thành công biển số: " + inputPlate);
                                break;
                            } else {
                                System.out.println("Định dạng không hợp lệ! Vui lòng nhập lại (mẫu chuẩn: 30F-123.45).");
                            }
                        }
                    }
                    break;

                case 2:
                    if (plates.length == 0) {
                        System.out.println("Danh sách biển số xe hiện đang trống.");
                    } else {
                        System.out.println("--- DANH SÁCH BIỂN SỐ XE HIỆN CÓ ---");
                        for (int i = 0; i < plates.length; i++) {
                            System.out.println("   " + (i + 1) + ". " + plates[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số xe cần tìm kiếm chính xác: ");
                    String exactSearch = scanner.nextLine().trim().toUpperCase();
                    boolean exactFound = false;

                    for (int i = 0; i < plates.length; i++) {
                        if (plates[i].equals(exactSearch)) {
                            System.out.println("=> Tìm thấy chính xác biển số xe '" + exactSearch + "' tại vị trí số: " + (i + 1));
                            exactFound = true;
                            break;
                        }
                    }
                    if (!exactFound) {
                        System.out.println("Không tìm thấy biển số xe \"" + exactSearch + "\" trong hệ thống.");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm (2 chữ số đầu, VD: 29 hoặc 30): ");
                    String provinceCode = scanner.nextLine().trim();

                    if (provinceCode.length() != 2 || !Character.isDigit(provinceCode.charAt(0)) || !Character.isDigit(provinceCode.charAt(1))) {
                        System.out.println("Mã tỉnh không hợp lệ! Phải nhập đúng 2 chữ số.");
                        break;
                    }

                    System.out.println("Kết quả lọc biển số xe thuộc mã tỉnh [" + provinceCode + "]:");
                    boolean provinceFound = false;
                    for (String plate : plates) {
                        if (plate.startsWith(provinceCode)) {
                            System.out.println("   - " + plate);
                            provinceFound = true;
                        }
                    }
                    if (!provinceFound) {
                        System.out.println("   Không tìm thấy biển số xe nào thuộc mã tỉnh này.");
                    }
                    break;

                case 5:
                    if (plates.length > 0) {
                        Arrays.sort(plates);
                        System.out.println("Đã tiến hành sắp xếp danh sách biển số xe tăng dần thành công!");
                    } else {
                        System.out.println("Danh sách trống, không có phần tử để thực hiện sắp xếp.");
                    }
                    break;

                default:
                    System.out.println("Lựa chọn không nằm trong phạm vi menu (1-6). Vui lòng chọn lại!");
            }
        }
        scanner.close();
    }
}