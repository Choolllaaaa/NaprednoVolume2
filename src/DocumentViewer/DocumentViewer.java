//package DocumentViewer;
//
//import java.util.*;
//
//class Document{
//    String id;
//    String text;
//
//    public Document(String id, String text){
//        this.id = id;
//        this.text = text;
//    }
//
//}
//
//public class DocumentViewer {
//
//    List<Document> documents;
//
//    public DocumentViewer(){
//        documents = new ArrayList<>();
//    }
//
//    public void addDocument(String id, String text){
//        documents.add(new Document(id, text));
//    }
//
//    public void enableLineNumbers(String id){
//
//        Document d = null;
//
//        for (int i = 0; i < documents.size(); i++) {
//            if (Objects.equals(documents.get(i).id, id)){
//                d = documents.get(i);
//            }
//        }
//
//        if (d != null){
//            String[] sentences = d.text.split("\n");
//            sentences
//        }
//    }
//
//    public void enableWordCount(String id){
//
//    }
//
//    public void enableRedaction(String id, List<String> forbiddenWords){
//
//    }
//
//    public void display(String id){
//
//    }
//
//    public static void main(String[] args) {
//    }
//}
