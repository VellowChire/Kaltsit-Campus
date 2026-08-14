package com.ubixnow.ooooo;

import android.os.Handler;
import android.os.Looper;
import com.ubixnow.core.utils.error.ErrorInfo;

/* JADX INFO: compiled from: AbsInnerListener.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000O00 {
    public Handler mHandler;
    public boolean mHasReturn = false;
    public Runnable mTimerTask = new OooO00o();
    public Runnable uniteTimeTask = new OooO0O0();

    /* JADX INFO: compiled from: AbsInnerListener.java */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o000O00 o000o00 = o000O00.this;
            if (o000o00.mHasReturn) {
                return;
            }
            o000o00.mHasReturn = true;
            oO00o00O.OooO0O0(oO00o00O.OooO0O0, oO00o00O.OooO0OO("i8"));
            o000O00.this.onTimeout();
        }
    }

    /* JADX INFO: compiled from: AbsInnerListener.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o000O00.this.onTimeout();
        }
    }

    public void cancle() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void getTokenFail(ErrorInfo errorInfo) {
    }

    public void getTokenSucc(o000O00O o000o00o) {
    }

    public abstract void onAdCacheSuccess(o000O00O o000o00o);

    public abstract void onAdDataLoaded(o000O00O o000o00o);

    public abstract void onAdRenderFail(ErrorInfo errorInfo);

    public void onCallbackAdLoaded(o000O00O o000o00o) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onAdCacheSuccess(o000o00o);
    }

    public void onCallbackNoAdError(ErrorInfo errorInfo) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.mHasReturn) {
            return;
        }
        this.mHasReturn = true;
        onNoAdError(errorInfo);
    }

    public abstract void onNoAdError(ErrorInfo errorInfo);

    public abstract void onTimeout();

    public void startCountDown(int i, int i2) {
        if (i <= 0) {
            i = (i2 < 1000 || i2 > 30000) ? 3000 : i2;
        }
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        oO00o00O.OooO0O0(oO00o00O.OooO0O0, "设置超时时间：" + i);
        this.mHandler.postDelayed(this.mTimerTask, (long) i);
    }

    public void startCountDown4Unite(int i) {
        if (i <= 0) {
            i = 1000;
        }
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        oO00o00O.OooO0O0(oO00o00O.OooO0O0, "设置单元超时时间：" + i);
        this.mHandler.postDelayed(this.uniteTimeTask, (long) i);
    }
}
