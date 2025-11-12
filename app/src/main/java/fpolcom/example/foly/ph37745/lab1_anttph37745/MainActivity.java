package fpolcom.example.foly.ph37745.lab1_anttph37745;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager; // <-- Import LayoutManager
import androidx.recyclerview.widget.RecyclerView;       // <-- Import RecyclerView

import java.util.ArrayList; // <-- Import ArrayList

import fpolcom.example.foly.ph37745.lab1_anttph37745.Adapter.CatAdapter; // <-- Import Adapter
import fpolcom.example.foly.ph37745.lab1_anttph37745.DAO.CatDAO;
import fpolcom.example.foly.ph37745.lab1_anttph37745.DTO.CatDTO;


public class MainActivity extends AppCompatActivity {

    // Khai báo ở đầu class
    CatDAO catDAO;
    static String TAG = "zzzzzzzzzzzzzz";

    // Khai báo thêm cho RecyclerView
    RecyclerView rc_cat;
    ArrayList<CatDTO> list;
    CatAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // <-- Giả sử layout của bạn là activity_main.xml

        //================= Phần code mới =================

        //ánh xạ view
        rc_cat = findViewById(R.id.rc_cat);

        // --- Bắt buộc phải có LayoutManager cho RecyclerView ---
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        rc_cat.setLayoutManager(linearLayoutManager);
        // ----------------------------------------------------

        catDAO = new CatDAO(this);

        // Lấy danh sách
        list = catDAO.getAllCat();

        // Khởi tạo Adapter
        adapter = new CatAdapter(this, list);

        // Gán Adapter cho RecyclerView
        rc_cat.setAdapter(adapter);


        // Đoạn code thêm dữ liệu mẫu (bạn có thể bỏ comment nếu muốn thêm)
        CatDTO catDTO = new CatDTO();
        catDTO.setName("Máy tinh");
        long kq = catDAO.addCat(catDTO);
        Log.d(TAG, "onCreate: kq = " + kq);

        if (kq > 0) {
            Log.d(TAG, "onCreate: Thêm thành công");
            // Sau khi thêm thành công, cần cập nhật lại danh sách và báo cho adapter
            list.clear();
            list.addAll(catDAO.getAllCat());
            adapter.notifyDataSetChanged();
        } else {
            Log.d(TAG, "onCreate: Thêm thất bại");
        }

    }
}
