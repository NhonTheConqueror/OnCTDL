package Tree;

import java.util.List;
import java.util.StringTokenizer;

public abstract class Tree {

    protected abstract void insert(int x);

    public void insert(int[] arr){
        for(int x: arr){
            this.insert(x);
        }
    }
    public void insert(List<Integer> arr){
        for(int x: arr){
            this.insert(x);
        }
    }
    public void insert(String str){
        StringBuilder delimiters;
        delimiters = new StringBuilder(" _-[]{}`~+=)(*&^%$#!/.,\\;':\"@");
        for (char c = 'a'; c <= 'z'; c++) delimiters.append(c);
        for (char c = 'A'; c <= 'Z'; c++) delimiters.append(c);
        StringTokenizer sTokenizer = new StringTokenizer(str
                                        ,delimiters.toString());
        while (sTokenizer.hasMoreTokens()) {
            int num = Integer.parseInt(sTokenizer.nextToken());
            this.insert(num);
        }


    }


}
