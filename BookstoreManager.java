import java.util.*;

public class BookstoreManager {
    private static int autoId;
    private static List<Product> danhSach = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static void khoiTaoDuLieu() {
        danhSach.add(new Book("1", "Dac Nhan Tam", 85000, 10, "Dale Carnegie", "Ky nang", "Tre"));
        danhSach.add(new Book("3", "Doi Ngan", 55000, 8, "Nguyen Nhat Anh", "Van hoc", "Tre"));
        danhSach.add(new Book("4", "Tu Duy Nhanh Va Cham", 120000, 3, "Daniel Kahneman", "Khoa hoc", "Lao dong"));
        danhSach.add(new Book("5", "Hanh Trinh Ve Phuong Dong", 95000, 6, "Baird T. Spalding", "Tam linh", "TGD"));
        danhSach.add(new Book("6", "Cay Cam Ngot Cua Toi", 110000, 4, "Jose Mauro", "Van hoc", "Hoi nha van"));
        danhSach.add(new Book("7", "Sapiens", 200000, 2, "Yuval Noah Harari", "Lich su", "Tre"));
        danhSach.add(new Book("8", "Doi Thay Doi", 65000, 7, "Nhiieu tac gia", "Ky nang", "Tre"));
        danhSach.add(new Book("9", "Hoang Tu Be", 45000, 15, "Antoine Saint", "Thieu nhi", "Kim Dong"));
        danhSach.add(new Book("10", "Cha Giau Cha Ngheo", 75000, 9, "Robert Kiyosaki", "Kinh te", "Tre"));
        int maxId = 0;
        for (Product p : danhSach) {
            try {
                int idNum = Integer.parseInt(p.id);
                if (idNum > maxId) maxId = idNum;
            } catch (NumberFormatException e) {
            }
        }
        autoId = maxId + 1;
    }
    public static void main(String[] args) {
        khoiTaoDuLieu();
        while (true) {
            System.out.println("\n--- HỆ THỐNG QUẢN LÝ NHÀ SÁCH ---");
            System.out.println("1. Thêm sản phẩm | 2. Danh sách | 3. Tìm kiếm | 4. Sắp xếp | 5. Xóa | 0. Thoát");
            System.out.print("Chọn chức năng: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: themSanPham(); break;
                case 2: hienThiDanhSach(danhSach); break;
                case 3: timKiemSanPham(); break;
                case 4: sapXepSanPham(); break;
                case 5: xoaSanPham(); break;
                case 0: System.exit(0);
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
    private static void timKiemSanPham() {
        System.out.println("1. Tìm theo tên | 2. Tìm theo khoảng giá");
        System.out.print("Lựa chọn: ");
        int chon = Integer.parseInt(sc.nextLine());

        if (chon == 1) {
            System.out.print("Nhập từ khóa tên: ");
            String key = sc.nextLine().toLowerCase();
            boolean found = false;
            for (Product p : danhSach) {
                if (p.name.toLowerCase().contains(key)) {
                    p.hienThiThongTin();
                    found = true;
                }
            }
            if (!found) System.out.println("Không tìm thấy sản phẩm!");
        } else {
            System.out.print("Nhập giá Min: "); double min = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập giá Max: "); double max = Double.parseDouble(sc.nextLine());

            boolean found = false;
            for (Product p : danhSach) {
                if (p.price >= min && p.price <= max) {
                    p.hienThiThongTin();
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không có sản phẩm nào trong khoảng giá này!");
            }
        }
    }

    private static void sapXepSanPham() {
        System.out.println("1. Tên (A-Z) | 2. Giá tăng | 3. Giá giảm");
        int chon = Integer.parseInt(sc.nextLine());

        switch (chon) {
            case 1: danhSach.sort(Comparator.comparing(p -> p.name)); break;
            case 2: danhSach.sort(Comparator.comparingDouble(p -> p.price)); break;
            case 3: danhSach.sort(Comparator.comparingDouble((Product p) -> p.price).reversed()); break;
            default: System.out.println("Lựa chọn không hợp lệ!"); return;
        }
        System.out.println("Đã sắp xếp xong danh sách.");
        hienThiDanhSach(danhSach);
    }

    private static void xoaSanPham() {
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        String id = sc.nextLine();

        Product found = null;
        for (Product p : danhSach) {
            if (p.id.equals(id)) {
                found = p;
                break;
            }
        }

        if (found != null) {
            System.out.print("Bạn có chắc muốn xóa " + found.name + " (Y/N): ");
            String confirm = sc.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                danhSach.remove(found);
                System.out.println("Đã xóa sản phẩm thành công!");
            } else {
                System.out.println("Đã hủy thao tác.");
            }
        } else {
            System.out.println("Không tìm thấy sản phẩm với ID: " + id);
        }
    }

    private static void themSanPham() {
        System.out.print("Chọn loại (1.Sách/2.VPP): ");
        int loai = Integer.parseInt(sc.nextLine());
        String id = String.valueOf(autoId++);
        System.out.println("ID sản phẩm mới là: " + id);
        System.out.print("Tên sản phẩm: "); String name = sc.nextLine();
        System.out.print("Giá: "); double price = Double.parseDouble(sc.nextLine());
        System.out.print("Số lượng: "); int qty = Integer.parseInt(sc.nextLine());
        if (loai == 1) {
            System.out.print("Nhập Tác giả: "); String tg = sc.nextLine();
            System.out.print("Nhập Thể loại: "); String tl = sc.nextLine();
            System.out.print("Nhập NXB: "); String nxb = sc.nextLine();
            danhSach.add(new Book(id, name, price, qty, tg, tl, nxb));
        } else {
            System.out.print("Nhập Chất liệu: "); String cl = sc.nextLine();
            System.out.print("Nhập Màu sắc: "); String ms = sc.nextLine();
            System.out.print("Nhập Thương hiệu: "); String th = sc.nextLine();
            danhSach.add(new Stationery(id, name, price, qty, cl, ms, th));
        }
        System.out.println("Đã thêm thành công!");
    }
    private static void hienThiDanhSach(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("| %-5s | %-15s | %-8s | %-5s | %-30s |%n", "ID", "Tên", "Giá", "SL", "Thông tin riêng");
        System.out.println("--------------------------------------------------------------------------------");
        for (Product p : list) p.hienThiThongTin();
    }
}