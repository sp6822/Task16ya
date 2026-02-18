package com.example.task16ya;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class CostumeAdapter extends BaseAdapter {
    Context context;
    ArrayList<Costume> costumes;
    LayoutInflater inflater;

    public CostumeAdapter(Context context, ArrayList<Costume> costumes) {
        this.context = context;
        this.costumes = costumes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return costumes.size();
    }

    @Override
    public Object getItem(int i) {
        return costumes.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view = inflater.inflate(R.layout.custom_layout, null);

        ImageView img = view.findViewById(R.id.imgCostume);
        TextView name = view.findViewById(R.id.tvName);
        TextView cat = view.findViewById(R.id.tvCategory);

        Costume current = costumes.get(i);
        img.setImageResource(current.image);
        name.setText(current.name + " (" + current.level + ")");
        cat.setText(current.category);

        return view;
    }
}