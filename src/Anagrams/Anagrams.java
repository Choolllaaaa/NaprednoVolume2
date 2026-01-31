package Anagrams;

import java.io.InputStream;
import java.util.*;

public class Anagrams {
    public static void main(String[] args) {
        findAll(System.in);
    }

    public static void findAll(InputStream inputStream) {
        Scanner sc = new Scanner(inputStream);
        List<String> words = new ArrayList<>();


        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                break;
            }
            words.add(line);
        }




        Map<String, List<String>> anagramGroups = new LinkedHashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            anagramGroups.putIfAbsent(key, new ArrayList<>());
            anagramGroups.get(key).add(word);
        }




        for (List<String> group : anagramGroups.values()) {
            if (group.size() >= 5) {
                Collections.sort(group);

                for (int i = 0; i < group.size(); i++) {
                    System.out.print(group.get(i));
                    if (i < group.size() - 1) {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
}






//
//import java.io.InputStream;
//import java.util.*;
//
//public class Anagrams {
//
//    public static void main(String[] args) {
//        findAll(System.in);
//    }
//
//    public static void findAll(InputStream inputStream) {
//        Scanner sc = new Scanner(inputStream);
//
//        List<String> list = new ArrayList<>();
//
//        while (sc.hasNextLine()) {
//            String line = sc.nextLine();
//            if (line.isEmpty()) {
//                break;
//            }
//            list.add(line);
//        }
//
//        for (String w : list){
//            List<String> tmp_list = new ArrayList<>();
//            tmp_list.add(w);
//
//            String ascii_w;
//            int n = 0;
//
//            for (int i = 0; i < w.length(); i++) {
//                n += w.codePointAt(i);
//            }
//
//            ascii_w = String.valueOf(n);
//
//            for (int i = 0; i < list.size(); i++) {
//                String tmp_w = list.get(i);
//
//                String ascii_w_tmp;
//                int n_tmp = 0;
//
//                for (int j = 0; j < tmp_w.length(); j++) {
//                    n_tmp += w.codePointAt(j);
//                }
//                ascii_w_tmp = String.valueOf(n_tmp);
//
//                if (ascii_w.equals(ascii_w_tmp)){
//                    tmp_list.add(tmp_w);
//                }
//            }
//
//            if (tmp_list.size() >= 5){
//                for (String s : tmp_list){
//                    System.out.print(s + " ");
//                }
//                System.out.print("\n");
//            }
//        }
//    }
//}
