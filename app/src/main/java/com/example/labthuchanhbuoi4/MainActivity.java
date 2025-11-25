package com.example.labthuchanhbuoi4;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // lưu tên chủ đề hiện tại (congai, hocduong,...)
    private String topicName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mở màn Splash đầu tiên
        showFrg(new M000SplashFrg());
    }

    // Hàm dùng chung để đổi fragment trong activity_main
    private void showFrg(Fragment frg) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.ln_main, frg, null)
                .commit();
    }

    //  Từ Splash -> vào thẳng danh sách truyện "congai"
    // (đang bỏ qua màn chọn chủ đề M001 cho dễ test)
    public void gotoM001Screen() {
        gotoM002Screen("congai");
    }

    //  Từ topic (hoặc M001 giả lập) -> màn danh sách truyện
    public void gotoM002Screen(String topicName) {
        this.topicName = topicName;
        M002StoryFrg frg = new M002StoryFrg();
        frg.setTopicName(topicName);   // truyền tên chủ đề qua cho fragment
        showFrg(frg);
    }

    //  Từ danh sách truyện -> màn chi tiết (ViewPager)
    public void gotoM003Screen(ArrayList<StoryEntity> listStory, StoryEntity currentStory) {
        M003DetailStoryFrg frg = new M003DetailStoryFrg();
        // truyền dữ liệu: tên chủ đề, list truyện, truyện đang được chọn
        frg.setData(topicName, listStory, currentStory);
        showFrg(frg);
    }

    public void backToM001Screen() {
        gotoM001Screen();
    }
}
