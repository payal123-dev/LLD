package CompositeDesignPattern;

import java.util.List;

public class FileSystemDemo {

    public static void main(String[] args) {

//
//        FileSystem fileSystem=new File("Border");
//        FileSystem comedy1=new File("abc");
//        FileSystem comdeyDir=new Directory("ComedyMovies", List.of(comedy1));
//        FileSystem movie=new Directory("Movie",List.of(fileSystem,comdeyDir));
//        movie.ls();


        Expression expression=new Number(5);
        Expression expression1=new ArithmethicExpression(Operation.ADD,new Number(1),new Number(7));
        Expression parent=new ArithmethicExpression(Operation.MULTIPLY,expression,expression1);
        System.out.println(parent.evaluate());


    }
}
