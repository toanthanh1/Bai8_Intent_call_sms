package com.example.bai8_intent_call_mess;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class SendSMSActivity extends AppCompatActivity {
    // Khai báo các thành phần giao diện
    EditText edtsms;
    Button btnback2;
    ImageButton btnsendsms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sms_layout);
        
        // Ánh xạ các view từ file layout XML
        edtsms = (EditText) findViewById(R.id.edtsms);
        btnback2 = (Button) findViewById(R.id.btnback2);
        btnsendsms = (ImageButton) findViewById(R.id.btnsendsms);

        // Thiết lập sự kiện click cho nút gửi tin nhắn
        btnsendsms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Tạo Intent để mở ứng dụng nhắn tin với số điện thoại đã nhập
                Intent callintent = new Intent(Intent.ACTION_SENDTO,
                        Uri.parse("smsto:" + edtsms.getText().toString()));
                startActivity(callintent);
            }
        });

        // Thiết lập sự kiện click cho nút Back để quay lại màn hình chính
        btnback2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // Kết thúc Activity hiện tại
            }
        });
    }
}
