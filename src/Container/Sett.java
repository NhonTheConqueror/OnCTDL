package Container;

import java.awt.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class Sett {

	
	public static void main(String[] args) {
		ArrayList<String> inputData = new ArrayList<>(Arrays.asList("banana", "Apple", "cherry", "apple", "10", "2"));

        // 1. Khởi tạo 3 loại Set
        // HashSet: có thể truyền initialCapacity và loadFactor (mặc định: 16 và 0.75f)
        Set<String> hSet = new HashSet<>(16, 0.75f);

        // LinkedHashSet: giữ thứ tự thêm vào (insertion order) bằng doubly-linked list
        Set<String> lSet = new LinkedHashSet<>();

        // TreeSet: tự sắp xếp theo thứ tự tự nhiên (Comparable) hoặc Comparator tùy chỉnh
        TreeSet<String> tSet = new TreeSet<>();

        // 2. Thêm dữ liệu (chú ý phần tử trùng lặp "apple" và phân biệt hoa/thường)
        for (String item : inputData) {
            boolean addedH = hSet.add(item);
            boolean addedL = lSet.add(item);
            boolean addedT = tSet.add(item);
            System.out.printf("Them '%-6s' -> HashSet: %-5b | LinkedHashSet: %-5b | TreeSet: %-5b%n",
                    item, addedH, addedL, addedT);
        }

        System.out.println("\n--- 3. THỨ TỰ DUYỆT PHẦN TỬ ---");
        System.out.println("Input gốc     : " + inputData);
        System.out.println("HashSet       : " + hSet + " (khong dam bao thu tu)");
        System.out.println("LinkedHashSet : " + lSet + " (giu dung thu tu them vao, loai trung)");
        System.out.println("TreeSet       : " + tSet + " (sap xep theo ASCII: '10','2','Apple','apple','banana','cherry')");

        // 4. Xử lý giá trị null
        System.out.println("\n--- 4. XỬ LÝ GIÁ TRỊ NULL ---");
        hSet.add(null); // Hợp lệ (tối đa 1 phần tử null)
        lSet.add(null); // Hợp lệ (tối đa 1 phần tử null)
        System.out.println("HashSet sau khi them null       : " + hSet);
        System.out.println("LinkedHashSet sau khi them null : " + lSet);
        try {
            tSet.add(null); // Ném NullPointerException vì TreeSet gọi compareTo/compare
        } catch (NullPointerException e) {
            System.out.println("TreeSet khong cho phep null -> Nem NullPointerException!");
        }

        // 5. Các phương thức điều hướng đặc trưng của NavigableSet / SortedSet (chỉ TreeSet có)
        System.out.println("\n--- 5. TÍNH NĂNG ĐẶC TRƯNG CỦA TREESET (NAVIGABLESET) ---");
        System.out.println("Phan tu nho nhat (first) : " + tSet.first());
        System.out.println("Phan tu lon nhat (last)  : " + tSet.last());
        System.out.println("Nho hon hoac bang 'banana' (floor)  : " + tSet.floor("banana"));
        System.out.println("Lon hon hoac bang 'banana' (ceiling): " + tSet.ceiling("banana"));
        System.out.println("Tap con tu 'Apple' den 'cherry' (subSet): " + tSet.subSet("Apple", true, "cherry", true));


    }
}
