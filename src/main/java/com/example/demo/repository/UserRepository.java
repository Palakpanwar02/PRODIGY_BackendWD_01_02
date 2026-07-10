package com.example.demo.repository;
import com.example.demo.entity.User;
import com.example.demo.entity.homework;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class UserRepository  {
    private HashMap<UUID, User> map=new HashMap<>();
    @Autowired
    private DataSource dataSource;

    public homework createInDatabase(homework w)  {
    try {
        Connection con = dataSource.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO homework(name) VALUES(?)",
                Statement.RETURN_GENERATED_KEYS

        );

        ps.setString(1, w.getName());
         ps.executeUpdate();
         ResultSet rs= ps.getGeneratedKeys();
         if(rs.next())w.setId(rs.getInt(1));

    }catch (SQLException e){
        e.printStackTrace();
     }
     return w;
 }

public List<homework> readAllFromDatabase(){
        List<homework> list=new ArrayList<>();
        try{
            Connection con = dataSource.getConnection();
            PreparedStatement ps= con.prepareStatement(
                    "SELECT * FROM homework"
            );

            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                homework obj=new homework();
                obj.setId(rs.getInt("id"));
                obj.setName(rs.getString("name"));
                list.add(obj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
       return list;
}
    public homework readParticularFromDatabase(int id) {
        homework obj = null;//if id don't exist then only this will return
        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM homework WHERE id=?"
            );
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
               obj= new homework();
                obj.setId(rs.getInt("id"));
                obj.setName(rs.getString("name"));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }
    public homework UpdateInDatabase(int id,homework obj) {
        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE homework SET name=? WHERE id=?"
            );
            ps.setString(1, obj.getName());
            ps.setInt(2,id);
            int updatedmatter = ps.executeUpdate();
            if(updatedmatter>0)return readParticularFromDatabase(id);//for correct return of id
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }
    public boolean DeleteInDatabase(int id) {
        try {
            Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM homework WHERE id=?"
            );
            ps.setInt(1,id);
            int updatedmatter = ps.executeUpdate();
            if(updatedmatter>0)return true;//for correct return of id
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public User createInHashMap(User obj){
        UUID myUUID=UUID.randomUUID();
        obj.setId(myUUID);
        map.put(myUUID,obj);
        return obj;
    }
    public List<User> readAllFromHashMap(){
        List<User> list2=new ArrayList<>();

      list2.addAll(map.values());
      return list2;
    }
    public User readParticularFromHashMap(UUID id){
       return map.get(id);
    }
    public User UpdateInHashMap(UUID id,User obj){//only for Put
      if(map.containsKey(id)){
          obj.setId(id);
          map.replace(id,obj);
          return map.get(id);}
      return null;
    }
    public boolean DeleteInHashMap(UUID id){
    if(map.containsKey(id))
    {
        map.remove(id);
        return true;
    }
    return false;
    }


}
