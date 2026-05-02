package com.fretdev.Repository;
import com.fretdev.Model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepo {
    @Autowired
    private DataSource dataSource;
    public List<Product> findAll(){
        List<Product> lists = new ArrayList<>();
        String sql = "Select * from products";
        try(Connection connect = dataSource.getConnection();PreparedStatement preparedStatement = connect.prepareStatement(sql)){
            try(ResultSet rs = preparedStatement.executeQuery()){
                while(rs.next()){
                    lists.add(new Product(rs.getInt(1),rs.getString(2),rs.getBigDecimal(3)));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return lists;
    }
    public Product getProductById(int id){
        String sql = "Select * from products where productId = ?";
        try(Connection connect = dataSource.getConnection();PreparedStatement preparedStatement = connect.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            try(ResultSet rs = preparedStatement.executeQuery()){
                if(rs.next()){
                    return new Product(rs.getInt(1),rs.getString(2),rs.getBigDecimal(3));
            }

            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    public void saveProduct(Product product){
        String sql = "Insert into products (productName,price) values(?,?)";
        try(Connection connect = dataSource.getConnection();PreparedStatement preparedStatement = connect.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){

            preparedStatement.setString(1,product.getProductName());
            preparedStatement.setBigDecimal(2,product.getPrice());
            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected  > 0){
               try(ResultSet rs = preparedStatement.getGeneratedKeys()){
                   if(rs.next()){
                       int id = rs.getInt(1);
                       System.out.println("Inserted into table with ID: "+id);
                   }
               }
            }
            else{
                System.out.println("Fail");
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateProduct(Product product){
        String sql = "update products set productName = ?,price = ? where productId = ?";
        try(Connection connect = dataSource.getConnection();PreparedStatement preparedStatement = connect.prepareStatement(sql)){
            preparedStatement.setString(1,product.getProductName());
            preparedStatement.setBigDecimal(2,product.getPrice());
            preparedStatement.setInt(3,product.getProductId());
            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected == 0){
                System.out.println("Fail");
            }
            else{
                System.out.println("Record with ID "+product.getProductId()+": has been updated");
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
    public void deleteProduct(int id){
        String sql = "Delete from products where productId = ?";
        try(Connection connect = dataSource.getConnection();PreparedStatement preparedStatement = connect.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            preparedStatement.executeUpdate();
            System.out.println("Record deleted successfully");
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
