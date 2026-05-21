package com.example.mydataapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Student> dataSource;
    private LayoutInflater inflater;

    public StudentAdapter(Context context, ArrayList<Student> dataSource) {
        this.context = context;
        this.dataSource = dataSource;
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return dataSource.size();
    }

    @Override
    public Object getItem(int position) {
        return dataSource.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_student, parent, false);
        }

        TextView tvNama = convertView.findViewById(R.id.tvItemNama);
        TextView tvNimProdi = convertView.findViewById(R.id.tvItemNimProdi);
        TextView tvDetail = convertView.findViewById(R.id.tvItemDetail);

        Student student = (Student) getItem(position);

        tvNama.setText(student.getName());
        tvNimProdi.setText(student.getNim() + " - " + student.getProdi());
        tvDetail.setText("Kelas: " + student.getKelas() + " | " + student.getEmail() + " | " + student.getAlamat());

        return convertView;
    }
}
