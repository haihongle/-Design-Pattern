package CreationalDesignPattern;

import java.util.HashMap;
import java.util.Map;

public class Singleton {
    //Singleton : Đảm bảo cả chương trình chỉ có 1 instance của class đó.
    private static Singleton instance;
    private Map<String, String> configs;

    //contructor private để chặn việc tạo đối tượng từ bên ngoài
    private Singleton(){
        //khởi tạo mặc định để Load cấu hình cơ bản khi instance đầu tiên được tạo
        configs = new HashMap<>();

        configs.put("database.url", "jdbc:mysql://localhost:3306/mydb");
        configs.put("database.user", "root");
        configs.put("database.password", "161298b");
        configs.put("app.name", "MyApp");
    }

    public static synchronized Singleton getInstance(){
        //synchronized khóa Class object
        //synchronized giúp các thread không vào cùng lúc
        //
        //Các thread phải chờ nhau khi có synchronized
        if(instance == null){
            instance = new Singleton(); // "Tạo instance nếu chưa có"
        }
        return instance;
    }

    public String getConfigs(String key){
        return configs.get(key);
    }
    public String setConfigs(String key, String value){
        return configs.put(key, value);
    }
}
