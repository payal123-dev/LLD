package CompositeDesignPattern;

import java.util.List;

public class Directory implements FileSystem{

    private String directoryName;
    List<FileSystem> fileSystemObjects;

    public Directory(String directoryName,List<FileSystem> fileSystem) {
        this.directoryName = directoryName;
        this.fileSystemObjects=fileSystem;
    }
    @Override
    public void ls() {
        System.out.println("Directory name "+directoryName);
        for(FileSystem fileSystem:fileSystemObjects)
            fileSystem.ls();
    }
}
