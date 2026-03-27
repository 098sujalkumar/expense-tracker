package model;

import java.sql.Date;

public class Transaction {
    public int userId, categoryId;
    public double amount;
    public String type, description;
    public Date date;

    public Transaction(int userId, int categoryId, double amount, String type, Date date, String description) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.description = description;
    }
}

