package com.example.musiclibrary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PlaylistFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Простой layout для проверки
        TextView textView = new TextView(getActivity());
        textView.setText("Плейлист работает!");
        textView.setTextColor(0xFFFFFFFF);
        textView.setTextSize(24);
        textView.setPadding(50, 50, 50, 50);
        return textView;
    }
}