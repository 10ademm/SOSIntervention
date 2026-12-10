package com.example.sosintervention;

import android.content.Context;
import android.widget.ArrayAdapter;

import java.util.ArrayList;


public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, android.R.layout.simple_list_item_1, experts);
    }
}