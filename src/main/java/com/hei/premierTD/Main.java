package com.hei.premierTD;

import javax.xml.transform.Source;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String URL = "jdbc:postgresql://localhost:5432/product_management_db";
        String USER = "product_management_user";
        String PASSWORD = "123456";
        DataRetriever dr = new DataRetriever();
        try {
            Connection connexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connecté !");
            System.out.println("===Tous les categories===");
            dr.getAllCategories()
                    .forEach(cat -> System.out.println(cat.getId() + " -> " + cat.getName()));

            connexion.close();
        }
        catch ( SQLException e) {
            System.out.println("Erreur connexion ou requete : " + e.getMessage());
            e.printStackTrace();

        }
    }
}

