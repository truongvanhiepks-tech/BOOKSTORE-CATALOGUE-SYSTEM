class Stationery extends Product {
    private String chatLieu, mauSac, thuongHieu;

    public Stationery(String id, String name, double price, int quantity, String chatLieu, String mauSac, String thuongHieu) {
        super(id, name, price, quantity);
        this.chatLieu = chatLieu; this.mauSac = mauSac; this.thuongHieu = thuongHieu;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("| %-5s | %-15s | %-8.2f | %-5d | VPP: Chất liệu %s, Màu sắc %s, Thương hiệu %s%n",
                id, name, price, quantity, chatLieu, mauSac, thuongHieu);
    }
}