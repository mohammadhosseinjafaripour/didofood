package co.silverpath.didofood.utils;


import android.view.MotionEvent;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/**
 * Created by android_sp on 6/19/2018.
 */

public class SpOnItemTouchListener implements RecyclerView.OnItemTouchListener {

    ArrayList<Float> f1 = new ArrayList<>();
    ArrayList<Float> f2 = new ArrayList<>();

    @Override
    public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {

        if (e.getAction() == MotionEvent.ACTION_UP) {
            f1.clear();
            f2.clear();
        } else {
            try {
                f1.add(e.getY());
                f2.add(e.getX());

                /*Log.d("getY:",Math.round(e.getY())+"");
                Log.d("getX:",Math.round(e.getX())+"");
*/

                for (int i = 0; i < f1.size() - 1; i++) {
                    if (f1.get(i) < (f1.get(i + 1) - 5) && f2.get(i) > (f2.get(i + 1) + 5)) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (f1.get(i) > (f1.get(i + 1) + 5) && f2.get(i) < (f2.get(i + 1) - 5)) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    }else if (f1.get(i) > (f1.get(i + 1) + 5) && f2.get(i) > (f2.get(i + 1) + 5)) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    }else if (f1.get(i) < (f1.get(i + 1) - 5) && f2.get(i) < (f2.get(i + 1) - 5)) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        rv.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            } catch (Exception exc) {
                f1.clear();
                f2.clear();
            }

        }

        return false;
    }

    @Override
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {

    }

    @Override
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {

    }
}
