package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: NativeHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0oOO {
    public static boolean OooO00o(MotionEvent motionEvent, FrameLayout frameLayout, o000O00O o000o00o) {
        if (o000o00o != null && frameLayout != null && motionEvent != null) {
            try {
                o000O0o o000o0o = o000o00o.getBaseAdConfig().OooOOOO;
                if (oo00oO.OooO00o(o000o0o) && oo00oO.OooO0OO(o000o00o.getBaseAdConfig().OooO00o, o000o0o)) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (motionEvent.getAction() != 0) {
                        return true;
                    }
                    oO00o00O.OooO0O0("----dispatchTE outer down x", motionEvent.getX() + " outer down y" + motionEvent.getY());
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, motionEvent.getX(), motionEvent.getY(), 0);
                    frameLayout.dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    long j = jUptimeMillis + 5;
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(j, j, 1, motionEvent.getX(), motionEvent.getY(), 0);
                    frameLayout.dispatchTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    return true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }
}
