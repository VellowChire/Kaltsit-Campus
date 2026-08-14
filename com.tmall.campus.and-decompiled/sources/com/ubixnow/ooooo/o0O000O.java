package com.ubixnow.ooooo;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: UMNRelativeLayout.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O000O extends FrameLayout implements o0O000 {
    private List<o000OOo0> OooO00o;
    private OooO00o OooO0O0;
    private Rect OooO0OO;

    /* JADX INFO: compiled from: UMNRelativeLayout.java */
    public interface OooO00o {
        void OooO00o(boolean z);
    }

    public o0O000O(Context context) {
        super(context);
        this.OooO00o = new ArrayList();
        this.OooO0OO = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (getChildAt(getChildCount() - 1) != null && (getChildAt(getChildCount() - 1) instanceof o0O00OO)) {
                ((ImageView) getChildAt(getChildCount() - 1)).getGlobalVisibleRect(this.OooO0OO);
                if (motionEvent.getRawX() >= this.OooO0OO.left && motionEvent.getRawX() <= this.OooO0OO.right && motionEvent.getRawY() >= this.OooO0OO.top && motionEvent.getRawY() <= this.OooO0OO.bottom) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (this.OooO00o.size() > 0) {
                for (o000OOo0 o000ooo0 : this.OooO00o) {
                    if (o000ooo0 != null && o000ooo0.OooO00o(motionEvent, this)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.OooO0O0 = null;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        OooO00o oooO00o = this.OooO0O0;
        if (oooO00o != null) {
            oooO00o.OooO00o(z);
        }
    }

    @Override // com.ubixnow.ooooo.o0O000
    public void setDispatchListener(o000OOo0 o000ooo0) {
        this.OooO00o.add(o000ooo0);
    }

    public void setVisibleChangeListener(OooO00o oooO00o) {
        this.OooO0O0 = oooO00o;
    }

    public o0O000O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooO00o = new ArrayList();
        this.OooO0OO = new Rect();
    }

    public o0O000O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO00o = new ArrayList();
        this.OooO0OO = new Rect();
    }
}
