package com.mycompany.module4.database;

import java.sql.Connection;

public class TESTDB {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if(con != null){

            System.out.println("DATABASE CONNECTED");

        }else{

            System.out.println("DATABASE FAILED");

        }
    }
}