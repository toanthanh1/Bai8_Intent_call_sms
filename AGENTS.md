# Agent File
[cite_start]Dưới đây là toàn bộ nội dung văn bản và mã nguồn (code) của **Nội dung 1** được trích dẫn chi tiết từ tài liệu[cite: 7]:

## II. [cite_start]Nội dung 1: [cite: 7]
[cite_start]**Yêu cầu:** [cite: 8]
[cite_start]Xây dựng ứng dụng gồm 2 chức năng: Gọi điện và gửi SMS có giao diện chính như sau: [cite: 9]
* [cite_start]**Màn hình chính:** Có hai nút **CALL PHONE** và **SEND SMS**[cite: 12, 13].
* [cite_start]**Khi click vào nút Call Phone:** Màn hình thứ 2 được gọi với tiêu đề "Input Phone Number"[cite: 15, 17]. [cite_start]Khi nhập số điện thoại và nhấn nút Call Phone (biểu tượng hình điện thoại), cuộc gọi sẽ được thực hiện[cite: 23]. [cite_start]Nhấn nút **BACK** để quay về màn hình chính[cite: 22, 24].
* [cite_start]**Khi click vào nút Send SMS:** Cửa sổ thứ 3 hiện ra[cite: 25]. [cite_start]Nhập địa chỉ SMS và Input Message, nhấn Send SMS để gửi[cite: 26]. [cite_start]Nhấn nút **BACK** để quay về màn hình chính[cite: 26, 27].

---

### [cite_start]Các bước thực hiện: [cite: 35]

**1. [cite_start]Tạo một Project mới có tên My_Contact**[cite: 36].

**2. [cite_start]Mở file activity_main.xml trong thư mục /res/layout để xây dựng giao diện chính:** [cite: 37, 38]
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/activity_main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:paddingBottom="@dimen/activity_vertical_margin"
    android:paddingLeft="@dimen/activity_horizontal_margin"
    android:paddingRight="@dimen/activity_horizontal_margin"
    android:paddingTop="@dimen/activity_vertical_margin"
    android:orientation="vertical"
    tools:context="com.example.lenovo.bai8_intent_call_sms.MainActivity">

    <Button
        android:text="Call Phone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/btncallphone"
        android:textColor="@android:color/holo_green_dark"
        android:textStyle="normal|bold"
        android:textSize="30sp" />

    <Button
        android:text="send sms"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/btnsendsms"
        android:textSize="30sp"
        android:textColor="@android:color/holo_green_dark"
        android:textStyle="normal|bold" />
</LinearLayout>
```
[cite_start][cite: 39-66]

**3. Tạo mới Activity thứ 2:** Kích chuột phải vào App/New/Activity/Empty Activity, đặt tên là **CallPhoneActivity**. [cite_start]Xây dựng giao diện thứ 2: [cite: 67, 68]
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:orientation="vertical"
    android:layout_height="match_parent">

    <TextView
        android:text="Input Phone Number"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/textView"
        android:textSize="30sp"
        android:gravity="center"
        android:textStyle="normal|bold"
        android:textColor="@android:color/holo_green_dark" />

    <LinearLayout
        android:orientation="horizontal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <EditText
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:inputType="textPersonName"
            android:ems="10"
            android:id="@+id/edtcall"
            android:layout_weight="1"
            android:textSize="40sp" />

        <ImageButton
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            app:srcCompat="@drawable/phone"
            android:id="@+id/btncall" />
    </LinearLayout>

    <Button
        android:text="Back"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/btnback1"
        android:textSize="24sp"
        android:textStyle="normal|bold" />
</LinearLayout>
```
[cite_start][cite: 69-106]

**4. Tạo mới Activity thứ 3:** Kích chuột phải vào App/New/Activity/Empty Activity, đặt tên là **SendSMSActivity**. [cite_start]Xây dựng giao diện thứ 3: [cite: 107, 108]
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:orientation="vertical"
    android:layout_height="match_parent">

    <TextView
        android:text="Input Phone Number"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/textView2"
        android:gravity="center"
        android:textSize="30sp"
        android:textColor="@android:color/holo_green_dark"
        android:textStyle="normal|bold" />

    <LinearLayout
        android:orientation="horizontal"
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <EditText
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:inputType="textPersonName"
            android:ems="10"
            android:id="@+id/edtsms"
            android:layout_weight="1"
            android:textSize="40sp" />

        <ImageButton
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            app:srcCompat="@drawable/sms"
            android:id="@+id/btnsms" />
    </LinearLayout>

    <Button
        android:text="Back"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:id="@+id/btnback2"
        android:textSize="24sp"
        android:textStyle="normal|bold" />
</LinearLayout>
```
[cite_start][cite: 109-144]

**5. [cite_start]Mở tập tin MainActivity.java trong thư mục src, khai báo và tạo sự kiện cho các Button Call Phone và Send SMS:** [cite: 145, 146]

* [cite_start]**Button Call Phone:** [cite: 147]
```java
btnCall.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        // Tạo mới một đối tượng intent
        Intent intent1 = new Intent(MainActivity.this, CallPhoneActivity.class);
        // Thực thi Intent1
        startActivity(intent1);
    }
});
```
[cite_start][cite: 148-157]

* [cite_start]**Button Send_SMS:** [cite: 158]
```java
btnSend.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        // Tạo mới một đối tượng intent
        Intent intent2 = new Intent(MainActivity.this, SendSMSActivity.class);
        // Thực thi Intent2
        startActivity(intent2);
    }
});
```
[cite_start][cite: 159-167]

> [cite_start]**Ghi chú:** Intent là một thông điệp bất đồng bộ của hệ thống Android[cite: 168]. [cite_start]Để hiển thị một Activity khác, chúng ta phải thực hiện gửi thông điệp này đến hệ thống để yêu cầu thực hiện công việc thông qua phương thức `startActivity()`[cite: 169, 170].

**6. [cite_start]Mở các file CallPhoneActivity.java và SendSMSActivity.java, thực hiện code:** [cite: 171]

* [cite_start]**Lớp CallPhoneActivity:** [cite: 171]
```java
public class CallPhoneActivity extends AppCompatActivity {
    EditText edtcall;
    ImageButton btncallphone;
    Button btnback1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.call_layout);
        edtcall = (EditText) findViewById(R.id.edtcall);
        btnback1 = (Button) findViewById(R.id.btnback1);
        btncallphone = (ImageButton) findViewById(R.id.btncallphone);

        btncallphone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent callintent = new Intent(Intent.ACTION_CALL,
                        Uri.parse("tel:" + edtcall.getText().toString()));
                // Yêu cầu người dùng đồng ý quyền truy cập vào tính năng gọi điện
                if (ActivityCompat.checkSelfPermission(CallPhoneActivity.this,
                        android.Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(CallPhoneActivity.this, new
                            String[]{android.Manifest.permission.CALL_PHONE}, 1);
                    return;
                }
                startActivity(callintent);
            }
        });

        btnback1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
```
[cite_start][cite: 172-198]

* [cite_start]**Activity SendSMSActivity (được viết là smsactivity trong code):** [cite: 199, 200]
```java
public class smsactivity extends AppCompatActivity {
    EditText edtsms;
    Button btnback2;
    ImageButton btnsendsms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sms_layout);
        edtsms = (EditText) findViewById(R.id.edtsms);
        btnback2 = (Button) findViewById(R.id.btnback2);
        btnsendsms = (ImageButton) findViewById(R.id.btnsendsms);

        btnsendsms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent callintent = new Intent(Intent.ACTION_SENDTO,
                        Uri.parse("smsto:" + edtsms.getText().toString()));
                startActivity(callintent);
            }
        });

        btnback2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
```
[cite_start][cite: 201-221]

**7. [cite_start]Khai báo các quyền và Activity trong tập tin AndroidManifest.xml:** [cite: 222, 223]
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.example.lenovo.bai8_intent_call_sms">
    
    <uses-permission android:name="android.permission.CALL_PHONE" />
    <uses-permission android:name="android.permission.SEND_SMS"/>

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="Bai8 Intent call sms"
        android:supportsRtl="true"
        android:theme="@style/AppTheme">

        <activity android:name=".MainActivity">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity android:name=".callactivity"/>
        <activity android:name=".smsactivity"/>
    </application>
</manifest>
```
[cite_start][cite: 224-243]

[cite_start]**Cuối cùng:** Chạy chương trình, kiểm tra kết quả và nhận xét[cite: 244].