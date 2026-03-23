package com.duominz.a03;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class GalleryPagerAdapter extends FragmentStateAdapter {

    private final String[] titles = {"PHOTOS", "MUSIC", "VIDEOS"};

    public GalleryPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return GalleryFragment.newInstance(titles[position]);
    }

    @Override
    public int getItemCount() {
        return titles.length;
    }

    public String getTitle(int position) {
        return titles[position];
    }
}
