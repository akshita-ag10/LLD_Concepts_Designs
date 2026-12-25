/*
Composite is a structural design pattern that lets us treat individual objects (Leaf)
and groups of objects (Composite) uniformly through a common interface.

Problem it solves:
It eliminates the need to handle individual objects and groups of objects separately.
If we handle separately then we would have to manintain 2 lists in Folder class, one of Files and other of Folders
and then call openAll() method on both lists. This voilates the OCP principle,
b/c if in future other file system item is introduced, Folder class would have to be modified
It simplifies working with hierarchical, tree-like structures by allowing clients to interact with both uniformly.

Examples: File systems (Files & Folders), UI components (Buttons & Panels),
Organization hierarchy (Employees & Managers).
* */


import java.util.*;

public class CompositeDesignPattern {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        File details = new File("details.txt");
        Folder photos = new Folder("photos");
        Folder docs = new Folder("docs");
        root.addItem(details);
        root.addItem(photos);
        root.addItem(docs);

        File formalPhoto = new File("formal.png");
        File aadhar = new File("aadhar.pdf");
        Folder casualPhotos = new Folder("casualPhotos");
        photos.addItem(formalPhoto);
        photos.addItem(casualPhotos);
        docs.addItem(aadhar);

        File beachPhoto = new File("beachPhoto.png");
        casualPhotos.addItem(beachPhoto);

        root.openAll("");
    }
}

abstract class FileSystemItem{

    protected String name;
    //if you don't want the subclasses to access this field directly, make it private and have getName() method
    //implemented here in this class - this is actually recommended.

    FileSystemItem(String name){
        this.name = name;
    }
    public abstract void openAll(String indent);
}

class File extends FileSystemItem{
    File(String name){
        super(name);
    }

    @Override
    public void openAll(String indent){
        System.out.println(indent + this.name);
    }
}
class Folder extends FileSystemItem{
    private final List<FileSystemItem> items = new ArrayList<>();

    Folder(String name){
        super(name);
    }

    public void addItem(FileSystemItem item){
        items.add(item);
    }

    @Override
    public void openAll(String indent){
        System.out.println(indent + "(+)" + this.name);
        for(FileSystemItem fsi: items){
            fsi.openAll(indent + "    ");
        }
    }
}

