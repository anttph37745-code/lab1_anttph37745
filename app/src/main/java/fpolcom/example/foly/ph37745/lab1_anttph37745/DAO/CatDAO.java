package fpolcom.example.foly.ph37745.lab1_anttph37745.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log; // <-- Import Log

import java.util.ArrayList;

import fpolcom.example.foly.ph37745.lab1_anttph37745.DTO.CatDTO;
import fpolcom.example.foly.ph37745.lab1_anttph37745.DbHelper.MyDbHelper;

public class CatDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;
    // Khai báo TAG để sử dụng trong Log
    static String TAG = "zzzzzzzzzzzzzz";

    public CatDAO(Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // viết hàm thêm dữ liệu
    public long addCat (CatDTO catDTO){ // <-- Sửa lại thành long để nhất quán với hàm insert
        ContentValues values = new ContentValues();
        values.put("name", catDTO.getName());
        // nếu return về giá trị >0 thì chính là ID tự động tăng của bảng tb_cat
        return db.insert("tb_cat", null, values);
    }

    //-- cần viết thêm: hàm lấy danh sách, lấy 1 bản ghi, sửa, xoá
    public ArrayList<CatDTO> getAllCat(){
        ArrayList<CatDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_cat ";
        Cursor cursor = db.rawQuery(sql, null);
        if(cursor.getCount() > 0){ // <-- Sửa điều kiện kiểm tra cursor
            // lấy được dữ liệu
            cursor.moveToFirst();
            // duyệt vòng lăp để lấy dữ liệu từng dòng cho vào list
            do {
                //thứ tự các cột: SELECT * FROM tb_cat câu lệnh sql sẽ lấy thứ tự từ trái sang phải
                //theo thư tự câu lệnh tạo bảng: CREATE TABLE tb_cat (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL)
                // cột id trước, sau đó đến cột name ==> thứ tự: id là 0, name là 1

                int id = cursor.getInt( 0); // lấy thứ tự cột 0 là ID

                String name = cursor.getString(1); // lấy thứ tự cột 1 là name

                CatDTO catDTO = new CatDTO(); // tạo đối tượng dto để lưu dữ liệu

                catDTO.setId(id);
                catDTO.setName(name);

                list.add(catDTO); // thêm vào list

            }while (cursor.moveToNext());
        }else {
            // không lấy được dữ liệu
            Log.d(TAG, "getAllCat: Không lấy được danh sách");
        }

        // Luôn đóng cursor sau khi dùng xong
        if(cursor != null){
            cursor.close();
        }

        return list;
    }

    // viết hàm lấy 1 bản ghi
    public CatDTO getCatById(int id) {
        CatDTO catDTO = null;
        String [] params = {String.valueOf(id)}; // tạo mảng tham số cho truy vấn
        String sql = "SELECT * FROM tb_cat WHERE id = ?"; // dấu ? dùng để ghép dữ liêu tham số vào câu lệnh sql
        Cursor cursor = db.rawQuery(sql, params);


        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            catDTO = new CatDTO();
            catDTO.setId(cursor.getInt(0));
            catDTO.setName(cursor.getString(1));
        }
        if (cursor != null) {
            cursor.close();
        }
        return catDTO;
    }

    // viet ham update
    public boolean updateRow (CatDTO catDTO) {
        ContentValues values = new ContentValues();

        values.put("name", catDTO.getName());

        String[] params = {String.valueOf(catDTO.getId())};

        // db.update trả về số dòng bị ảnh hưởng, > 0 là thành công
        return db.update("tb_cat", values, "id = ?", params) > 0;
    }


    //viet code xoá
    public boolean deleteRow (int id){
        String[] params = {String.valueOf(id)};
        // db.delete trả về số dòng bị ảnh hưởng, > 0 là thành công
        return db.delete("tb_cat", "id = ?", params)>0;
    }
}
