package main.java.javaCode.JavaCode.Day6;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class Test {
    public static String s = "Automation Tester for Web";
    public static String res = "";

    public static void main(String[] args) {
        Test d = new Test();
//        d.reverseString();
//        palindrome();
//        reverseWithCase();
//        reverseEachWord();
//        reverseCharWithSamePosition();
//        extractFirstChar();
//        countAllChar();
//        countEachWord();
//        d.occurrenceOfChar();
//        d.commonWord();
//        removeDuplicateChar();
//        duplicateChar();
//        countVowels();
//        removeVowels();
//        addStringAtIndex();
//        sortString();
//        sortListString();
//        changeCaseAtAlternateIndex();
//        reduceSpace();
//        mostFreqChar();
//        primeNumber();
//        primeNumberSeries();
//        swapNumber();
//        fibonacciSeries();
//        reverseNumber();
//        factorialOfNumber();
//        System.out.println(factorialWithRecursion(5));
//        oddEvenNumber();
//        minAndMaxValue();
//        sortOfArray();
//        secLargestValue();
//        moveToZero();
//        randomNumber();
        System.out.println(randomStringInt(10));

    }

    public static String randomStringInt(int len) {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        String randomString = "";
        char ch[] = new char[len];
        Random r = new Random();
        for (int i = 0; i < len; i++) {
            ch[i] = characters.charAt(r.nextInt(characters.length()));
        }
        for (int i = 0; i < ch.length; i++) {
            randomString = randomString + ch[i];
        }
        return randomString;
    }

    public static void randomNumber() {
        Random r = new Random();
        int num = r.nextInt(9999);
//        String name=
        System.out.println(num);
    }

    public static void writeExcelData() throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("");
        sheet.createRow(0);
        sheet.getRow(0).createCell(0).setCellValue("Vijay");
        sheet.getRow(0).createCell(1).setCellValue("Pune");
        FileOutputStream fis = new FileOutputStream("");
        workbook.write(fis);
        workbook.close();

    }

    public static void readExcelData() throws IOException {
        File src = new File("");
        FileInputStream fis = new FileInputStream(src);
        XSSFWorkbook workBook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workBook.getSheet("Data");
        XSSFRow row = sheet.getRow(1);
        XSSFCell cell = row.getCell(2);
        String res = cell.getStringCellValue();
        System.out.println(res);
    }

    public static void moveToZero() {
        int a[] = {0, 2, 40, 6, 0, 20, 0};
        int res[] = new int[a.length];
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                res[index++] = a[i];
            }
        }
        while (index > a.length) {
            res[index++] = 0;
        }
        System.out.println(Arrays.toString(res));
    }

    public static void secLargestValue() {
        int arr[] = {2, 3, 1, 7, 5, 6};
        int max = 0;
        int secMax = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secMax = max;
                max = arr[i];
            } else if (arr[i] > secMax && arr[i] != max) {
                secMax = arr[i];
            }
        }
        System.out.println(secMax);
    }

    public static void sortOfArray() {
        int a[] = {3, 4, 1, 8, 5};
        int temp;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }

            }
            System.out.print(a[i] + " ");


        }
        System.out.println();
        System.out.println(a[1]);
    }

    public static void minAndMaxValue() {
        int a[] = {2, 9, 4, 3, 8};
        int max = 0;
        int min = 10000;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println(max);
        System.out.println(min);
    }

    public void reverseString() {
        String res = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            res = res + ch;
        }
        System.out.println(res);
    }

    public static void palindrome() {
        String res = "";
        String s = "abba";
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            res = res + ch;
        }
        if (res.equals(s)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }

    public static void reverseWithCase() {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isUpperCase(ch)) {
                res = res + Character.toLowerCase(ch);
            } else {
                res = res + Character.toUpperCase(ch);
            }
        }
        System.out.println(res);
    }

    public static void reverseEachWord() {
        String split[] = s.split(" ");
        for (int i = split.length - 1; i >= 0; i--) {
            res = res + split[i] + " ";
        }
        System.out.println(res);
    }

    public static void reverseCharWithSamePosition() {
        String split[] = s.split(" ");
        for (int i = 0; i < split.length; i++) {
            String rev = split[i];//autom
            String nRes = "";
            for (int j = rev.length() - 1; j >= 0; j--) {
                char ch = rev.charAt(j);
                nRes = nRes + ch;
            }
            res = res + nRes + " ";
        }
        System.out.println(res);
    }

    public static void extractFirstChar() {
        String split[] = s.split(" ");
        for (int i = 0; i < split.length - 1; i++) {
            String word = split[i];//auta
            for (int j = 0; j < 1; j++) {
                char ch = word.charAt(j);
                System.out.print(ch + ".");
            }
        }
        System.out.println(split[split.length - 1]);
    }

    public static void countAllChar() {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                count++;
            }
        }
        System.out.println(count);
    }

    public static void countEachWord() {
        String split[] = s.split(" ");
        int count = 0;
        for (int i = 0; i < split.length; i++) {
            String word = split[i];//auto
            count = 0;
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                count++;
            }
            System.out.println(split[i] + "=" + count);
        }
    }

    public void occurrenceOfChar() {
        char ch[] = s.toCharArray();
        int count = 0;
        Map<Character, Integer> m = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            m.put(ch[i], count);
        }
        System.out.println(m);
    }

    public void commonWord() {
        String s1 = "Web Tester";
        String split1[] = s.split(" ");
        String split2[] = s1.split(" ");
        for (int i = 0; i < split1.length; i++) {
            for (int j = 0; j < split2.length; j++) {
                if (split1[i].equals(split2[j])) {
                    System.out.println("Commnon word is: " + split1[i]);
                }
            }
        }
    }

    public static void removeDuplicateChar() {
        s = s.toLowerCase();
        s = s.replaceAll(" ", "");
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            String ch = "" + s.charAt(i);
            if (res.contains(ch)) {
                continue;
            }
            res = res + ch;
        }
        System.out.println(res);
    }

    public static void duplicateChar() {
        int count[] = new int[256];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
        }
        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println((char) i + "=" + count[i]);
            }
        }
    }

    public static void countVowels() {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' | ch == 'e' | ch == 'i' | ch == 'o' | ch == 'u') {
//                System.out.println(ch);
                count++;
            }
        }
        System.out.println(count);
    }

    public static void removeVowels() {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' | ch == 'e' | ch == 'i' | ch == 'o' | ch == 'u') {
                continue;
            }
            res = res + ch;
        }
        System.out.println(res);
    }

    public static void addStringAtIndex() {
        String s1 = s.replace("Web", "API");
        System.out.println(s1);
    }

    public static void sortListString() {
        List<String> name = Arrays.asList("Vjay", "Seema", "Kuku");
        name.sort(String::compareTo);
        System.out.println(name);
    }

    public static void sortString() {
        String s1 = "zebra";
        int[] freq = new int[256];
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            freq[(int) ch]++;
        }
        String sorted = "";
        for (int i = 0; i < 256; i++) {
            while (freq[i] > 0) {
                sorted += (char) i;
                freq[i]--;
            }
        }
        System.out.println(sorted);
    }

    public static void changeCaseAtAlternateIndex() {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (i % 2 == 0) {
                res = res + Character.toUpperCase(ch);
            } else {
                res = res + Character.toLowerCase(ch);
            }
        }
        System.out.println(res);
    }

    public static void reduceSpace() {
        String s1 = "automation   tester   web";
        String s2 = s1.replaceAll("\\s+", " ").trim();
        System.out.println(s2);
    }

    public static void mostFreqChar() {
        int count[] = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            count[ch]++;
        }
        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println((char) i + "=" + count[i]);
            }
        }
    }

    public static void primeNumber() {
        int n = 16;
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        if (count > 1) {
            System.out.println("Not a Prime number");
        } else {
            System.out.println("Prime Number");
        }
    }

    public static void primeNumberSeries() {
        for (int i = 1; i < 100; i++) {
            int temp = 0;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    temp = temp + 1;
                }
            }
            if (temp == 0) {
                System.out.print(i + " ");
            }
        }
    }

    public static void swapNumber() {
        int a = 10;
        int b = 20;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(a);
        System.out.println(b);
    }

    public static void fibonacciSeries() {
        //0 1 1 2 3 5 8
        int a = 0, b = 1;
        int c = 0;
        System.out.print(a + " " + b);
        for (int i = 0; i < 10; i++) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
    }

    public static void reverseNumber() {
        int n = 123;
        int a = n;
        int rev = 0, rem;
        while (n > 0) {
            rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }
        System.out.println(rev);
        if (rev == a) {
            System.out.println("Number is Palindrome");
        } else {
            System.out.println("Number is not palindrome");
        }
    }

    public static void factorialOfNumber() {
        int n = 5;
        int num = 2;
        int fact = 1;
        int table = 1;
        while (n != 0) {
            fact = fact * n;
            n--;
        }
        System.out.println(fact);
        for (int i = 1; i <= 10; i++) {
            table = num * i;
            System.out.println(table);
        }
    }

    public static int factorialWithRecursion(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorialWithRecursion(n - 1);
    }

    public static void oddEvenNumber() {
        int num = 12;
        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
        Random randm = new Random();
        int number = randm.nextInt();
        System.out.println(number);
    }

    public void readData() throws IOException {
        File file = new File("");
        FileOutputStream fis = new FileOutputStream(file);
        XSSFWorkbook wb = new XSSFWorkbook();
        Sheet sheet = wb.getSheet("");
        Row r = sheet.getRow(1);
        Cell c = r.getCell(1);
        System.out.println(c.getStringCellValue());
    }
}
