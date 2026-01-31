package FileSystemTest;

import java.util.*;

abstract class IFile{
    abstract String getFileName();
    abstract long getFileSize();
    abstract String getFileInfo();
    public void sortBySize(){};
    abstract long findLargestFile();
}

class File extends IFile{

    String filename;
    long filesize;

    public File(String filename, long filesize){
        this.filename = filename;
        this.filesize = filesize;
    }

    @Override
    String getFileName() {
        return filename;
    }

    @Override
    long getFileSize() {
        return this.filesize;
    }

    public long getFilesize() {
        return filesize;
    }

    @Override
    String getFileInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("File name:%11s File size:%11s",filename, filesize));
//        sb.append("File name:          ");
//        sb.append(this.filename);
//        sb.append(" File size:          ");
//        sb.append(this.getFileSize());
        sb.append("\n");
        return sb.toString();
    }

    @Override
    long findLargestFile() {
        return filesize;
    }


}

class Folder extends IFile{

    List<IFile> files;
    String foldername;

    public Folder(String foldername){
        this.foldername = foldername;
        files = new ArrayList<>();
    }

    public void addFile(IFile f) throws FileNameExistsException {
        for(IFile file : files){
            if(file.getFileName().equals(f.getFileName())){
                throw new FileNameExistsException(f,this);
            }
        }
        files.add(f);
    }

    @Override
    String getFileName() {
        return foldername;
    }

    @Override
    long getFileSize() {
        long size = 0;
        for (IFile ifile : files){
            size += ifile.getFileSize();
        }
        return size;
    }

    @Override
    String getFileInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Folder name:%11s Folder size:%11s\n",foldername, this.getFileSize()));
        sb.append(String.format("%4s", ""));
//        sb.append(this.foldername);
//        sb.append(" Folder size:          ");
//        sb.append(this.getFileSize());
//        sb.append("\n");
//        sb.append("          ");
        for (IFile file : files){
            sb.append(file.getFileInfo());
        }
        return sb.toString();
    }

    @Override
    long findLargestFile() {
        long max = 0;
        for (IFile ifile : files){
            if (ifile.findLargestFile() > max){
                max = ifile.findLargestFile();
            }
        }
        return max;

        //so stream:
//        return files
//                .stream()
//                .mapToLong(
//                    f -> f.getFileSize()
//                )
//                .max().orElse(0);
    }

    public void sortBySize(){
        files.sort(Comparator.comparing(IFile::getFileSize));
        for (IFile file : files){
            file.sortBySize();
        }
    }



}

class FileNameExistsException extends Exception{
    FileNameExistsException(IFile file,Folder folder){
        super("There is already a file named " + file.getFileName() + " in the folder " + folder.getFileName());
    }
}

class FileSystem{

    Folder rootDirectory;

    public FileSystem(){
        rootDirectory = new Folder("root");
    }

    void addFile(IFile file) throws FileNameExistsException {
        if (rootDirectory.files.contains(file)){
            throw new FileNameExistsException(file,rootDirectory);
        }
        rootDirectory.addFile(file);
    }

    public long findLargestFile(){
        return rootDirectory.findLargestFile();
    }

    @Override
    public String toString() {
        return rootDirectory.getFileInfo();
    }

    void sortBySize(){
        rootDirectory.sortBySize();
    }
}

//class ComareFiles implements Comparator<IFile>{
//
//    @Override
//    public int compare(IFile o1, IFile o2) {
//        return Comparator.comparing(o1.getFileSize(), o2.getFileName())
//    }
//}


public class FileSystemTest {

    public static Folder readFolder (Scanner sc)  {

        Folder folder = new Folder(sc.nextLine());
        int totalFiles = Integer.parseInt(sc.nextLine());

        for (int i=0;i<totalFiles;i++) {
            String line = sc.nextLine();

            if (line.startsWith("0")) {
                String fileInfo = sc.nextLine();
                String [] parts = fileInfo.split("\\s+");
                try {
                    folder.addFile(new File(parts[0], Long.parseLong(parts[1])));
                } catch (FileNameExistsException e) {
                    System.out.println(e.getMessage());
                }
            }
            else {
                try {
                    folder.addFile(readFolder(sc));
                } catch (FileNameExistsException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        return folder;
    }

    public static void main(String[] args)  {

        //file reading from input

        Scanner sc = new Scanner (System.in);

        System.out.println("===READING FILES FROM INPUT===");
        FileSystem fileSystem = new FileSystem();
        try {
            fileSystem.addFile(readFolder(sc));
        } catch (FileNameExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("===PRINTING FILE SYSTEM INFO===");
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING FILE SYSTEM INFO AFTER SORTING===");
        fileSystem.sortBySize();
        System.out.println(fileSystem.toString());

        System.out.println("===PRINTING THE SIZE OF THE LARGEST FILE IN THE FILE SYSTEM===");
        System.out.println(fileSystem.findLargestFile());




    }
}