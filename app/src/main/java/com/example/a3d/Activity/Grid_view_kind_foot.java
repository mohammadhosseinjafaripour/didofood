package com.example.a3d.Activity;

import android.app.Activity;
import java.util.ArrayList;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.a3d.R;

import java.util.ArrayList;

public class Grid_view_kind_foot extends BaseAdapter{

        private ArrayList<String> listCountry;
        private ArrayList<Integer> listFlag;
        private Activity activity;

        public Grid_view_kind_foot(Activity activity,ArrayList<String> listCountry, ArrayList<Integer> listFlag) {
            super();
            this.listCountry = listCountry;
            this.listFlag = listFlag;
            this.activity = activity;
        }

        @Override
        public int getCount() {
            // TODO Auto-generated method stub
            return listCountry.size();
        }

        @Override
        public String getItem(int position) {
            // TODO Auto-generated method stub
            return listCountry.get(position);
        }

        @Override
        public long getItemId(int position) {
            // TODO Auto-generated method stub
            return 0;
        }

        public static class ViewHolder
        {
            public ImageView imgViewFlag;
            public TextView txtViewTitle;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // TODO Auto-generated method stub
            ViewHolder view;
            LayoutInflater inflator = activity.getLayoutInflater();

            if(convertView==null)
            {
                view = new ViewHolder();
                convertView = inflator.inflate(R.layout.row_kind_food_list, null);

                view.txtViewTitle = (TextView) convertView.findViewById(R.id.kind_foot_name);
                view.imgViewFlag = (ImageView) convertView.findViewById(R.id.imageview_kind_food);

                convertView.setTag(view);
            }
            else
            {
                view = (ViewHolder) convertView.getTag();
            }

            view.txtViewTitle.setText(listCountry.get(position));
            view.imgViewFlag.setImageResource(listFlag.get(position));

            return convertView;
        }

}
