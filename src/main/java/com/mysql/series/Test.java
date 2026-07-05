package com.mysql.series;

import java.sql.Connection;

public class Test {

    public static void main(String[] args) {
    	//UpdateData d = new UpdateData();
    	//d.updateRating(22, 4);
    	/*Connection c=ConnectionProvider.getConnection();
    	if(c!=null)
    	{
    		System.out.println("connected");
    	}*/
    	GetDataByProcedures o=new GetDataByProcedures();
    	o.pro01();
    }
}