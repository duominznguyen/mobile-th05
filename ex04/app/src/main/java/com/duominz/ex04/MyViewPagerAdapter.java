package com.duominz.ex04;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class MyViewPagerAdapter extends FragmentStateAdapter {

    private final CalculatorFragment calculatorFragment;
    private final HistoryFragment historyFragment;

    public MyViewPagerAdapter(@NonNull FragmentActivity fragmentActivity, CalculatorFragment calcFrag, HistoryFragment histFrag) {
        super(fragmentActivity);
        this.calculatorFragment = calcFrag;
        this.historyFragment = histFrag;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return calculatorFragment;
        }
        return historyFragment;
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}