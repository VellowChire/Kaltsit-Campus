package com.taobao.android.dinamicx.widget.recycler;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerLayoutOnTouchListener implements View.OnTouchListener {
    GestureDetector gestureDetector = new GestureDetector(DinamicXEngine.getApplicationContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.taobao.android.dinamicx.widget.recycler.DXRecyclerLayoutOnTouchListener.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (DXRecyclerLayoutOnTouchListener.this.recyclerLayout != null) {
                DXRecyclerLayoutOnTouchListener.this.recyclerLayout.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
            }
            return super.onSingleTapUp(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (DXRecyclerLayoutOnTouchListener.this.recyclerLayout != null) {
                DXRecyclerLayoutOnTouchListener.this.recyclerLayout.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONLONGTAP));
            }
        }
    });
    private DXRecyclerLayout recyclerLayout;

    public DXRecyclerLayoutOnTouchListener(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayout = dXRecyclerLayout;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.gestureDetector.onTouchEvent(motionEvent);
        return false;
    }

    public void setRecyclerLayout(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayout = dXRecyclerLayout;
    }
}
