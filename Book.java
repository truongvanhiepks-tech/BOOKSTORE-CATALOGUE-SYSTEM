class Book extends Product {
    private String tacGia, theLoai, nhaXuatBan;

    public Book(String id, String name, double price, int quantity, String tacGia, String theLoai, String nhaXuatBan) {
        super(id, name, price, quantity);
        this.tacGia = tacGia; this.theLoai = theLoai; this.nhaXuatBan = nhaXuatBan;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("| %-5s | %-15s | %-8.2f | %-5d | Sách: Tác giả %s, Thể loại %s, NXB %s%n",
                id, name, price, quantity, tacGia, theLoai, nhaXuatBan);
    }
}