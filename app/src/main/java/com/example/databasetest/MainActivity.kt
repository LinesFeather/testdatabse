package com.example.databasetest

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.contentValuesOf


class MainActivity : AppCompatActivity() {
    @SuppressLint("Range")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //创建数据库
        val createDatabase=findViewById<Button>(R.id.createDatabase)
        val dbHelper= MyDatabaseHelper(this,"BookStore.db",1)
        createDatabase.setOnClickListener {
            dbHelper.writableDatabase
        }
        val addData=findViewById<Button>(R.id.addData)
        //增加数据
        addData.setOnClickListener {
            val db=dbHelper.writableDatabase
            val values1= ContentValues().apply {
                put("name","第一行代码 Android")
                put("author","郭霖")
                put("pages",810)
                put("price",49.99)
            }
            db.insert("Book",null,values1)
        //    val values2= ContentValues().apply {
//                put("name","This is a Book")
//                put("author","me")
//                put("pages",990)
//                put("price",79.9)
        //    }
            //使用ktx库进行简化代码
            val values2= contentValuesOf("name" to "This is a book","author" to "me","price" to 79.9,"pages" to 900)
            db.insert("Book",null,values2)
        }

        //更改数据
        val updateData=findViewById<Button>(R.id.updateData)
        updateData.setOnClickListener {
            val db=dbHelper.writableDatabase
            val values= ContentValues()
            values.put("price",40.99)
            db.update("Book", values, "name = ?", arrayOf("This is a Book"))
//            val rows = db.update("Book", values, "name = ?", arrayOf("This is a Book"))
//            Toast.makeText(this, "rows is $rows", Toast.LENGTH_SHORT).show()

        }
        //删除数据
        val deleteData=findViewById<Button>(R.id.deleteData)
        deleteData.setOnClickListener {
            val db=dbHelper.writableDatabase
            db.delete("Book","pages>?",arrayOf("899"))
            Toast.makeText(this,"Delete succeed!", Toast.LENGTH_SHORT).show()
        }
        //查询数据
        val queryData=findViewById<Button>(R.id.queryData)
        queryData.setOnClickListener {
            val db=dbHelper.writableDatabase
            //query(表名，列名，where的约束条件，where中占位符的值，指定需要groupby的列，对groupby后的结果做进一步约束，指定查询结果的排列方式)
            val cursor=db.query("Book",null,null,null,null,null,null)
            if(cursor.moveToFirst()){
                do {
                    val id=cursor.getInt(cursor.getColumnIndex("id"))
                    val name=cursor.getString(cursor.getColumnIndex("name"))
                    val author=cursor.getString(cursor.getColumnIndex("author"))
                    val price=cursor.getDouble(cursor.getColumnIndex("price"))
                    val pages=cursor.getInt(cursor.getColumnIndex("pages"))
                    Log.d("MainActivity","book's id is $id")
                    Log.d("MainActivity","book' s name is $name")
                    Log.d("MainActivity","book' s author is $author")
                    Log.d("MainActivity","book's price is $price")
                    Log.d("MainActivity","book's pages is $pages")
                }while (cursor.moveToNext())
            }
            cursor.close()
        }
        //SQLite的事务
        val replaceData=findViewById<Button>(R.id.replaceData)
        replaceData.setOnClickListener {
            val db=dbHelper.writableDatabase
            //事务开始
            db.beginTransaction()
            try {
                db.delete("Book",null,null)
                //假设事务失败了
//                if(true){
//                    throw NullPointerException()
//                }
                val values= ContentValues().apply {
                    put("name", "Game of Thrones")
                    put("author", "George Martin")
                    put("pages", 720)
                    put("price", 20.85)
                }
                db.insert("Book",null,values)
                //事务结束
                db.setTransactionSuccessful()
            }catch (e: Exception){
                e.printStackTrace()
            }finally {
                db.endTransaction()
            }
        }

    }
}