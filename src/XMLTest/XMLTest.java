package XMLTest;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

interface XMLComponent{
    public void display();
    public void addAttribute(String type, String name);
//    public void addComponent(XMLLeaf leaf);
}

class XMLLeaf implements XMLComponent{

    String type;
    String name;
    Map<String,String> attributes;

    public XMLLeaf(String type, String name){
        this.type = type;
        this.name = name;
        attributes = new LinkedHashMap<>();
    }

    @Override
    public void display() {

    }


    @Override
    public void addAttribute(String key, String value) {
        attributes.put(key,value);
    }

//    @Override
//    public void addComponent(XMLLeaf leaf) {
//
//    }
}

class XMLComposite implements XMLComponent{

    String name;
    List<XMLComponent> list;
    Map<String,String> attributes;

    public XMLComposite(String name){
        this.name = name;
        list = new ArrayList<>();
        attributes = new LinkedHashMap<>();
    }

    @Override
    public void display() {

    }
    @Override
    public void addAttribute(String key, String value) {
        attributes.put(key,value);
    }

    public void addComponent(XMLComponent component) {
        list.add(component);
    }
}


public class XMLTest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testCase = sc.nextInt();
        XMLComponent component = new XMLLeaf("student", "Trajce Trajkovski");
        component.addAttribute("type", "redoven");
        component.addAttribute("program", "KNI");

        XMLComposite composite = new XMLComposite("name");
        composite.addComponent(new XMLLeaf("first-name", "trajce"));
        composite.addComponent(new XMLLeaf("last-name", "trajkovski"));
        composite.addAttribute("type", "redoven");
        component.addAttribute("program", "KNI");

        if (testCase==1) {
            //TODO Print the component object
            component.display();
        } else if(testCase==2) {
            //TODO print the composite object
            composite.display();
        } else if (testCase==3) {
            XMLComposite main = new XMLComposite("level1");
            main.addAttribute("level","1");
            XMLComposite lvl2 = new XMLComposite("level2");
            lvl2.addAttribute("level","2");
            XMLComposite lvl3 = new XMLComposite("level3");
            lvl3.addAttribute("level","3");
            lvl3.addComponent(component);
            lvl2.addComponent(lvl3);
            lvl2.addComponent(composite);
            lvl2.addComponent(new XMLLeaf("something", "blabla"));
            main.addComponent(lvl2);
            main.addComponent(new XMLLeaf("course", "napredno programiranje"));

            //TODO print the main object
            main.display();
        }
    }
}
