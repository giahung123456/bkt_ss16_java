import java.util.List;

public interface IRepository <T>{
    boolean add(T Titem);
    boolean removeById(String id);
    T findById(String id);
    List<T> findAll();
}
