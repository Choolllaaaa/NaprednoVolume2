package LibraryTester;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;


class LibrarySystem{
    String name;
    Map<String,Member> registeredMembers;
    Map<String,Book> books;

    public LibrarySystem(String name){
        this.name = name;
        registeredMembers = new LinkedHashMap<>();
        books = new LinkedHashMap<>();
        Queue<String> queue = new LinkedList<>();
    }
    void registerMember(String id, String fullName){
        registeredMembers.put(id,new Member(id,fullName));
    }
    void addBook(String isbn, String title, String author, int year){
        Book book = books.get(isbn);
        if(book == null){
            book = new Book(isbn,title,author,year);
            books.put(isbn,book);
        }
        else{
            book.availableCopies++;
        }
    }
    void borrowBook(String memberId,String isbn){
        Member member = registeredMembers.get(memberId);
        Book book = books.get(isbn);

        if (member == null || book == null) return;
//        Integer bookAvailable = books.get(isbn);
        else if(book.getAvailableCopies()>0){
            book.borrowedNow++;
            member.totalBorrowed++;
            member.borrowedNow++;
            book.setAvailableCopies(book.getAvailableCopies()-1);
            book.currentBorrowerIds.add(memberId);
        }
        else{
            book.queue.add(memberId);
        }
    }
    void returnBook(String memberId,String isbn){
        Member member = registeredMembers.get(memberId);
        Book book = books.get(isbn);
        book.setAvailableCopies(book.getAvailableCopies()+1);
        book.currentBorrowerIds.remove(memberId);
        member.borrowedNow--;
        if(!book.queue.isEmpty()){
            String memId = book.queue.poll();

            registeredMembers.get(memId).borrowedNow++;
            registeredMembers.get(memId).totalBorrowed++;
            book.setAvailableCopies(book.getAvailableCopies()-1);
            book.borrowedNow++;
            book.currentBorrowerIds.add(memId);

        }
    }
    void printMembers(){
        Map<String,Member> sortedMembers = new LinkedHashMap<>();
        sortedMembers.putAll(registeredMembers);
        sortedMembers.values().stream().
                sorted(Comparator.comparing(Member::getBorrowedNow).
                        reversed().
                        thenComparing(Member::getName)).
                collect(Collectors.toList()).
                forEach(System.out::println);
    }
    void printBooks(){
        books.values().
                stream().
                sorted(Comparator.comparing(Book::getBorrowedNow).
                        reversed().
                        thenComparing(Book::getYear)).
                collect(Collectors.toList()).
                forEach(System.out::println);
    }

    public void printBookCurrentBorrowers(String isbn) {
        Book book = books.get(isbn);
        if (book == null) {
            System.out.println();
            return;
        }

        List<String> borrowers = new ArrayList<>(book.getCurrentBorrowerIds());
        Collections.sort(borrowers);

        System.out.println(String.join(", ", borrowers));
    }

    public void printTopAuthors() {
        Map<String, Integer> authorBorrows = new HashMap<>();

        for (Book b : books.values()) {
            authorBorrows.merge(b.getAuthor(), b.getBorrowedNow(), Integer::sum);
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(authorBorrows.entrySet());

        list.sort((e1, e2) -> {
            int cmp = Integer.compare(e2.getValue(), e1.getValue());
            if (cmp != 0) return cmp;
            return e1.getKey().compareTo(e2.getKey());
        });

        for (Map.Entry<String, Integer> e : list) {
            System.out.printf("%s - %d%n", e.getKey(), e.getValue());
        }
    }
}
class Book{
    String isbn;
    String title;
    String author;
    int year;
    Integer borrowedNow;
    Integer availableCopies;
    Set<String> currentBorrowerIds;
    Queue<String> queue = new LinkedList<>();

    public Book(String isbn, String title,String author, int year){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.availableCopies = 1;
        this.borrowedNow = 0;
        this.currentBorrowerIds = new HashSet<>();
        this.queue = new LinkedList<>();
    }

    public String getAuthor() {
        return author;
    }

    public Integer getBorrowedNow() {
        return borrowedNow;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }

    public int getYear() {
        return year;
    }

    public Set<String> getCurrentBorrowerIds() {
        return currentBorrowerIds;
    }

    @Override
    public String toString() {
        return String.format("%s - \"%s\" by %s (%d), available: %d, total borrows: %d", isbn, title,author,year, availableCopies,borrowedNow);
    }
}
class Member{
    String id;
    String name;
    Integer borrowedNow;
    Integer totalBorrowed;
    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        borrowedNow = 0;
        totalBorrowed = 0;
    }

    public Integer getBorrowedNow() {
        return borrowedNow;
    }

    public Integer getTotalBorrowed() {
        return totalBorrowed;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - borrowed now: %d, total borrows: %d", name, id, borrowedNow,totalBorrowed);
    }
}

public class LibraryTester {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            String libraryName = br.readLine();
            //   System.out.println(libraryName); //test
            if (libraryName == null) return;

            libraryName = libraryName.trim();
            LibrarySystem lib = new LibrarySystem(libraryName);

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equals("END")) break;
                if (line.isEmpty()) continue;

                String[] parts = line.split(" ");

                switch (parts[0]) {

                    case "registerMember": {
                        lib.registerMember(parts[1], parts[2]);
                        break;
                    }

                    case "addBook": {
                        String isbn = parts[1];
                        String title = parts[2];
                        String author = parts[3];
                        int year = Integer.parseInt(parts[4]);
                        lib.addBook(isbn, title, author, year);
                        break;
                    }

                    case "borrowBook": {
                        lib.borrowBook(parts[1], parts[2]);
                        break;
                    }

                    case "returnBook": {
                        lib.returnBook(parts[1], parts[2]);
                        break;
                    }

                    case "printMembers": {
                        lib.printMembers();
                        break;
                    }

                    case "printBooks": {
                        lib.printBooks();
                        break;
                    }

                    case "printBookCurrentBorrowers": {
                        lib.printBookCurrentBorrowers(parts[1]);
                        break;
                    }

                    case "printTopAuthors": {
                        lib.printTopAuthors();
                        break;
                    }

                    default:
                        break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.util.*;
//import java.util.stream.Collectors;
//
//class Book{
//    String isbn;
//    String title;
//    String author;
//    int year;
//    int totalBorrows;
//    List<Member> currentBorrowers;
//
//    public Book(String isbn, String title, String author, int year){
//        this.isbn = isbn;
//        this.title = title;
//        this.author = author;
//        this.year = year;
//        this.totalBorrows = 0;
//        currentBorrowers = new ArrayList<>();
//    }
//
//    public void addCurrentBorrower(Member m){
//        currentBorrowers.add(m);
//    }
//
//    public void removeCurrentBorrower(Member m){
//        currentBorrowers.remove(m);
//    }
//
//    public void setTotalBorrows(int totalBorrows) {
//        this.totalBorrows = totalBorrows;
//    }
//
//    public String getAuthor() {
//        return author;
//    }
//
//    public List<Member> getCurrentBorrowers() {
//        return currentBorrowers;
//    }
//
//    public int getTotalBorrows() {
//        return totalBorrows;
//    }
//
//    public String getIsbn() {
//        return isbn;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public int getYear() {
//        return year;
//    }
//}
//
//class Member{
//    String id;
//    String name;
//    int totalBorrows;
//
//    public Member(String id, String name){
//        this.id = id;
//        this.name = name;
//        this.totalBorrows = 0;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setTotalBorrows(int totalBorrows) {
//        this.totalBorrows = totalBorrows;
//    }
//
//    public int getTotalBorrows() {
//        return totalBorrows;
//    }
//}
//
//class LibrarySystem {
//    String name;
//    Map<Member, Integer> members;
//    Map<Book, Integer> books;
//    Queue<Member> queue;
//
//    public LibrarySystem(String name){
//        this.name = name;
//        members = new HashMap<>();
//        books = new HashMap<>();
//        queue = new LinkedList<Member>();
//    }
//
//    public void registerMember(String id, String fullName){
//        members.put(new Member(id, fullName), 0);
//    }
//
//    public void addBook(String isbn, String title, String author, int year){
//        Book b = new Book(isbn, title, author, year);
//        books.putIfAbsent(b, 0);
//        books.put(b, books.get(b)+1);
//    }
//
//    public void borrowBook(String memberId, String isbn){
//        Book book = null;
//        Member member = null;
//
//        for (Member m : members.keySet()){
//            if (m.getId().equals(memberId)){
//                member = m;
//            }
//        }
//
//        for (Book b : books.keySet()){
//            if (b.getIsbn().equals(isbn)){
//                book = b;
//            }
//        }
//
//        if (book == null){
//            return;
//        }
//        if (books.get(book) == 0){
//            queue.add(member);
//        }
//        else{
//            members.put(member, members.get(member) + 1);
//            member.setTotalBorrows(member.getTotalBorrows() + 1);
//            books.put(book, books.get(book) - 1);
//            book.setTotalBorrows(book.getTotalBorrows() + 1);
//            book.addCurrentBorrower(member);
//        }
//    }
//
//    public void returnBook(String memberId, String isbn){
//        Book book = null;
//        Member member = null;
//
//        for (Member m : members.keySet()){
//            if (m.getId().equals(memberId)){
//                member = m;
//            }
//        }
//
//        for (Book b : books.keySet()){
//            if (b.getIsbn().equals(isbn)){
//                book = b;
//            }
//        }
//
//        book.removeCurrentBorrower(member);
//        books.put(book, books.get(book) + 1);
//
//
//        if (!queue.isEmpty()){
//            Member m  = queue.poll();//pop ako ne fakja skros
//            borrowBook(m.getId(), isbn);
//        }
//
//    }
//
//    public void printMembers(){
//        members.entrySet().stream()
//                .sorted(Map.Entry.comparingByValue())
//                .forEach(entry -> {
//                    Member m = entry.getKey();
//                    Integer count = entry.getValue();
//                    System.out.println(m.getName() + " (" + m.getId() + ") - borrowed now: " + count + ", total borrows: " + m.totalBorrows);
//                });
//    }
//
//    public void printBooks(){
//        books.entrySet().stream()
//                .sorted(Map.Entry.comparingByValue())
//                .forEach(entry -> {
//                    Book b = entry.getKey();
//                    Integer count = entry.getValue();
//                    System.out.println(b.isbn + " - \"" + b.title + "\" by " + b.author + " (" + b.year + "), available: " + count + ", total borrows: " + b.getTotalBorrows());
//                });
//    }
//
//    public void printBookCurrentBorrowers(String isbn){
//        Book book = null;
//
//        for (Book b : books.keySet()){
//            if (b.getIsbn().equals(isbn)){
//                book = b;
//            }
//        }
//        if (book != null) {
//            for (Member m : book.getCurrentBorrowers()){
//                System.out.println(String.join(", ", m.id ));;
//            }
//        }
//    }
//
//    public void printTopAuthors(){
//        System.out.println("DA MI JAJTE KURO CELO FINKI EBATI ZADACATA GNASNA SO 982734 SRANJA DODAVANJE");
//    }
//
//
//}
//
//
//public class LibraryTester {
//    public static void main(String[] args) {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        try {
//            String libraryName = br.readLine();
//            //   System.out.println(libraryName); //test
//            if (libraryName == null) return;
//
//            libraryName = libraryName.trim();
//            LibrarySystem lib = new LibrarySystem(libraryName);
//
//            String line;
//            while ((line = br.readLine()) != null) {
//                line = line.trim();
//                if (line.equals("END")) break;
//                if (line.isEmpty()) continue;
//
//                String[] parts = line.split(" ");
//
//                switch (parts[0]) {
//
//                    case "registerMember": {
//                        lib.registerMember(parts[1], parts[2]);
//                        break;
//                    }
//
//                    case "addBook": {
//                        String isbn = parts[1];
//                        String title = parts[2];
//                        String author = parts[3];
//                        int year = Integer.parseInt(parts[4]);
//                        lib.addBook(isbn, title, author, year);
//                        break;
//                    }
//
//                    case "borrowBook": {
//                        lib.borrowBook(parts[1], parts[2]);
//                        break;
//                    }
//
//                    case "returnBook": {
//                        lib.returnBook(parts[1], parts[2]);
//                        break;
//                    }
//
//                    case "printMembers": {
//                        lib.printMembers();
//                        break;
//                    }
//
//                    case "printBooks": {
//                        lib.printBooks();
//                        break;
//                    }
//
//                    case "printBookCurrentBorrowers": {
//                        lib.printBookCurrentBorrowers(parts[1]);
//                        break;
//                    }
//
//                    case "printTopAuthors": {
//                        lib.printTopAuthors();
//                        break;
//                    }
//
//                    default:
//                        break;
//                }
//            }
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
