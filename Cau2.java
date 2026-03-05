import java.util.*;

public class Cau2 {
    private Map<String, Integer> words;
    public Cau2() {
        words = new HashMap<>();
    }

    public void xuLyVanBan(String document) {
        document = document.toLowerCase();
        document = document.replaceAll("[.,]", "");

        String[] cacTu = document.split("\\s+");

        for (String tu : cacTu) {
            if (!tu.isEmpty()) {
                words.put(tu, words.getOrDefault(tu, 0) + 1);
            }
        }
    }

    public List<String> timTuXuatHienNhieuNhat() {
        if (words.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = 0;
        for (int count : words.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : words.entrySet()) {
            if (entry.getValue() == maxCount) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    public void hienThiKetQua() {
        System.out.println("\nKẾT QUẢ THỐNG KÊ:");
        System.out.println("Danh sách từ và tần suất xuất hiện:");

        List<String> tuNhieuNhat = timTuXuatHienNhieuNhat();
        if (!tuNhieuNhat.isEmpty()) {
            int soLan = words.get(tuNhieuNhat.get(0));
            System.out.println("\nTừ xuất hiện nhiều nhất: " + tuNhieuNhat + " (" + soLan + " lần)");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cau2 mapTheWord = new Cau2();

        System.out.println("NHẬP ĐOẠN VĂN BẢN:");
        while (true) {
            String vanBan = scanner.nextLine();

            if (vanBan.equalsIgnoreCase("exit")) {
                break;
            }
            mapTheWord.xuLyVanBan(vanBan);
            mapTheWord.hienThiKetQua();
            System.out.println();
        }
        scanner.close();
    }
}
