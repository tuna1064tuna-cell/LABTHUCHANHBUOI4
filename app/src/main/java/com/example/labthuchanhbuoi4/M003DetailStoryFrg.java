package com.example.labthuchanhbuoi4;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;

public class M003DetailStoryFrg extends Fragment {

    private Context mContext;
    private ArrayList<StoryEntity> listStory;
    private StoryEntity currentStory;
    private String topicName;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.m003_frg_detail_story, container, false);
        initViews(v);
        return v;
    }

    private void initViews(View v) {
        // nút back
        View ivBack = v.findViewById(R.id.iv_back);
        ivBack.setVisibility(View.VISIBLE);
        ivBack.setOnClickListener(view ->
                ((MainActivity) getActivity()).gotoM002Screen(topicName));

        // title = tên chủ đề
        TextView tvTitle = v.findViewById(R.id.tv_name);
        tvTitle.setText(topicName);

        // ViewPager
        ViewPager vp = v.findViewById(R.id.vp_story);
        DetailStoryAdapter adapter = new DetailStoryAdapter(listStory, mContext);
        vp.setAdapter(adapter);

        int index = listStory.indexOf(currentStory);
        if (index >= 0) {
            vp.setCurrentItem(index, false);
        }
    }

    // MainActivity sẽ gọi hàm này để truyền dữ liệu
    public void setData(String topicName, ArrayList<StoryEntity> listStory,
                        StoryEntity currentStory) {
        this.topicName = topicName;
        this.listStory = listStory;
        this.currentStory = currentStory;
    }
}
