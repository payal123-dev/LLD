package ObjectPoolDesignPattern;

public class ClientDemo {

    public static void main(String[] args) {
       DBConnectionPoolManager dbConnectionPoolManager= DBConnectionPoolManager.getInstance();
       DbConnection dbConnection1=dbConnectionPoolManager.getResource();
        DbConnection dbConnection2=dbConnectionPoolManager.getResource();
        DbConnection dbConnection3=dbConnectionPoolManager.getResource();
        DbConnection dbConnection4=dbConnectionPoolManager.getResource();
    }
}
