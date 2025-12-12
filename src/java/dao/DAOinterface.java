package dao;

import java.util.ArrayList;

public interface DAOinterface<T> {
    
    public ArrayList<T> selecAll();
    
    public T selecById(T t);
    
    public int insert(T t);
    
    public int update(T a, T b);
    
    public int delete(T t);
    
}
