package ObjectPoolDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class DBConnectionPoolManager {

    static volatile DBConnectionPoolManager dbConnectionPoolManager=null;
    int INITIAL_POOL_SIZE=1;
    int MAX_POOL_SIZE=3;
    List<DbConnection> freeList=new ArrayList<>();
    List<DbConnection> inUse=new ArrayList<>();

    private DBConnectionPoolManager()
    {
        for(int i=1;i<=INITIAL_POOL_SIZE;i++)
            freeList.add(new DbConnection());
    }
    public static DBConnectionPoolManager getInstance()
    {
        if(dbConnectionPoolManager==null)
        {
            synchronized(DBConnectionPoolManager.class)
            {
                if(dbConnectionPoolManager==null)
                {
                    dbConnectionPoolManager=new DBConnectionPoolManager();
                }
            }
        }

        return dbConnectionPoolManager;
    }
    public synchronized DbConnection getResource()
    {
        if(freeList.isEmpty() && inUse.size()<=MAX_POOL_SIZE)
        {
            freeList.add(new DbConnection());
            System.out.println("freeConnections size: " +
                    freeList.size());
            System.out.println("inUseConnections size: " +
                freeList.size());
        }else if(freeList.isEmpty() && inUse.size()>MAX_POOL_SIZE){
            System.out.println("Max size reached"+MAX_POOL_SIZE);
            return null;
        }

        DbConnection dbConnection=freeList.remove(freeList.size()-1);
        inUse.add(dbConnection);
        System.out.println("DBConnection retrieved from freeConnections list and added to inUseConnections list.");
        System.out.println("freeConnections size: " + freeList.size());
        System.out.println("inUseConnections size: " + inUse.size());
        return dbConnection;
    }

    public synchronized void releaseResource(DbConnection dbConnection)
    {
        if(dbConnection!=null)
        {
            inUse.remove(dbConnection);
            freeList.add(dbConnection);
            System.out.println("DBConnection released from inUseConnections list and added to freeConnections list.");
            System.out.println("freeConnections size: " +freeList.size());
            System.out.println("inUseConnections size: " + inUse.size());
        } else {
            System.out.println("DBConnection is null. Cannot release.");
        }

    }
}
