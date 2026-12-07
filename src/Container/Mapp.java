package Container;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Mapp {

    public static void main(String[] args) {
        // 1. Cơ bản: put, putIfAbsent, getOrDefault, replace, remove
        Map<String, Integer> scores = new HashMap<>();
        scores.put("An", 8);
        scores.put("Binh", 7);
        Integer oldAn = scores.put("An", 9); // Ghi đè 'An' -> 9, trả về giá trị cũ (8)
        System.out.println("Gia tri cu cua An: " + oldAn);

        scores.putIfAbsent("An", 10); // 'An' đã có -> giữ nguyên 9
        scores.putIfAbsent("Chi", 8); // 'Chi' chưa có -> thêm 8

        System.out.println("Diem Binh: " + scores.getOrDefault("Binh", 0));
        System.out.println("Diem Dung (chua co): " + scores.getOrDefault("Dung", 0));

        scores.replace("Binh", 7, 8); // Đổi 7 -> 8 nếu đúng giá trị cũ là 7
        scores.remove("Chi", 99);     // Không xóa vì value không khớp (Chi đang là 8)
        System.out.println("Map sau khi cap nhat: " + scores);

        // 2. keySet() và values()
        System.out.println("Tap key (Set): " + scores.keySet());
        System.out.println("Tap value (Collection): " + scores.values());

        // 3. Ví dụ thực tế Java 8: Đếm tần suất từ bằng merge()
        List<String> words = Arrays.asList("java", "set", "map", "java", "map", "java");
        Map<String, Integer> freqMap = new HashMap<>();
        for (String w : words) {
            // Chưa có -> gán 1; đã có -> cộng dồn oldVal + val
            freqMap.merge(w, 1, Integer::sum);
        }
        System.out.println("Tan suat xuat hien: " + freqMap);

        // 4. computeIfAbsent & replaceAll
        Map<String, String> notes = new HashMap<>();
        notes.computeIfAbsent("k1", k -> "Gia tri khoi tao cho " + k);
        notes.replaceAll((k, v) -> v.toUpperCase());
        System.out.println("Notes sau replaceAll: " + notes);

        // 5. TreeMap sắp xếp theo key (tăng dần mặc định)
        Map<String, Integer> sortedByKey = new TreeMap<>(freqMap);
        System.out.println("TreeMap sap xep theo key: " + sortedByKey);
    }
}
