package com.example.labthuchanhbuoi4; // sửa lại đúng package của bạn

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class M002StoryFrg extends Fragment {

    private Context mContext;
    private String topicName;                    // tên chủ đề (congai, hocduong,...)
    private ArrayList<StoryEntity> listStory;    // danh sách truyện
    private RecyclerView rvStory;

    // MainActivity sẽ gọi hàm này trước khi show fragment
    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;                      // lưu context để dùng mở assets
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.m002_frg_story, container, false);

        // 1. ánh xạ RecyclerView
        rvStory = v.findViewById(R.id.rv_story);

        // 2. đọc dữ liệu truyện từ file txt trong assets/story
        listStory = readStory();

        // 3. tạo adapter và gắn vào RecyclerView
        StoryAdapter adapter = new StoryAdapter(listStory, mContext);
        rvStory.setLayoutManager(new LinearLayoutManager(mContext));
        rvStory.setAdapter(adapter);

        return v;
    }

    //  CHÍNH Ở ĐÂY MỚI DÙNG ĐẾN DÒNG reader = new BufferedReader(...)
    private ArrayList<StoryEntity> readStory() {
        ArrayList<StoryEntity> list = new ArrayList<>();

        try {
            // MỞ FILE: assets/story/<topicName>.txt
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            mContext.getAssets().open("story/" + topicName + ".txt"),
                            "UTF-8"));

            String mLine = "";
            do {
                // đọc 1 dòng làm TIÊU ĐỀ TRUYỆN
                String title = reader.readLine();
                if (title == null) break;    // hết file

                // đọc tiếp nội dung truyện
                String content = "";
                do {
                    mLine = reader.readLine();
                    content += mLine + "\n";
                } while (!mLine.contains("','0');")); // tới khi gặp dấu kết thúc 1 truyện

                // bỏ đoạn đánh dấu ở cuối
                content = content.replace("','0');", "");

                // tạo 1 object StoryEntity và thêm vào list
                StoryEntity story = new StoryEntity(topicName, title, content);
                list.add(story);

            } while (mLine != null);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }
}
