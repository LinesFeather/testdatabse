package com.example.databasetest

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.widget.Toast

class MyDatabaseHelper(val context: Context,name: String,version: Int): SQLiteOpenHelper(context,name,null,version) {

    private val createBook="create table Book("+
            "id integer primary key autoincrement,"+
            "author text,"+
            "price real,"+
            "pages integer,"+
            "name text)"

    private val createCategory="create table Category("+
            "id integer primary key autoincrement,"+
            "category_name text,"+
            "category_code integer)"

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(createBook)
//        db?.execSQL(createCategory)
//        Toast.makeText(context,"DB create succeeded!", Toast.LENGTH_SHORT).show()
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
//        db?.execSQL("drop table if exists Book")
//        db?.execSQL("drop table if exists Category")
//        onCreate(db)
        //进行版本控制，如果版本小于等于一，就在已经创建Book表的基础上再新建category表
        if(oldVersion<=1){
            db?.execSQL(createCategory)
        }
//        如果版本在2以及2以上就在book表里增加字段，创建book表和category表的关联
        if (oldVersion<=2){
            db?.execSQL("alter table Book add column category_id integer")
        }


    }


}