package com.hei.premierTD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    private final DBConnection dbConnection;

    public DataRetriever() {
        this.dbConnection = new DBConnection();
    }

    public List<Category> getAllCategories() throws SQLException {
        String sql = "SELECT * FROM Product_category ORDER BY id";
        List<Category> categories = new ArrayList<>();

        try(Connection con = dbConnection.getDBConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    Category cat = new Category(
                            rs.getInt("id"),
                            rs.getString("name")
                    );
                    categories.add(cat);
                }
        }
        return categories;
    }
}
