package com.ubixnow.ooooo;

import com.ubixnow.adtype.nativead.api.UMNNativeAd;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.nativead.api.UMNNativeMediaListener;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: compiled from: NativeExportEventCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00oO0o extends o000OO0O {
    public UMNNativeEventListener OooOOOO;
    public UMNNativeMediaListener OooOOOo;

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooO implements Runnable {
        public final /* synthetic */ o0OoOo0 OooO00o;

        public OooO(o0OoOo0 o0oooo0) {
            this.OooO00o = o0oooo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onVideoEnd： " + this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00oO0o.this.OooOOOo.onVideoEnd();
        }
    }

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o0OoOo0 OooO0O0;

        public OooO00o(o000O0 o000o0, o0OoOo0 o0oooo0) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o0oooo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00oO0o.this.OooOOO0.add(2);
            o00oO0o.this.OooO00o(this.OooO00o.OooOOo, (o000O00O) this.OooO0O0, false);
            o00oO0o.this.OooOOOO.onAdExposure();
        }
    }

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o0OoOo0 OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ o000O0 OooO0OO;

        public OooO0O0(o0OoOo0 o0oooo0, boolean z, o000O0 o000o0) {
            this.OooO00o = o0oooo0;
            this.OooO0O0 = z;
            this.OooO0OO = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00oO0o.this.OooOOO0.add(3);
            oo00oO.OooO00o(this.OooO00o);
            if (this.OooO0O0) {
                o00oO0o.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 2);
            } else {
                o00oO0o.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 0);
                o00oO0o.this.OooOOOO.onAdClicked();
            }
        }
    }

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ o0OoOo0 OooO00o;

        public OooO0OO(o0OoOo0 o0oooo0) {
            this.OooO00o = o0oooo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onAdDismiss： " + this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00oO0o.this.OooOOO0.add(4);
            o00oO0o.this.OooOOOO.onAdClose();
        }
    }

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ o0OoOo0 OooO00o;

        public OooO0o(o0OoOo0 o0oooo0) {
            this.OooO00o = o0oooo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onVideoStart： " + this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00oO0o.this.OooOOOo.onVideoStart();
        }
    }

    /* JADX INFO: compiled from: NativeExportEventCallBack.java */
    public class OooOO0 implements Runnable {
        public final /* synthetic */ o0OoOo0 OooO00o;

        public OooOO0(o0OoOo0 o0oooo0) {
            this.OooO00o = o0oooo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onVideoError： " + this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00oO0o.this.OooOOOo.onVideoError();
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
    }

    public synchronized void OooO00o(o000O0 o000o0, o0OoOo0 o0oooo0) {
        try {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onAdClicked： " + o0oooo0.getBaseAdConfig().OooO00o.OooO0OO);
            boolean zOooO00o = OooO00o(o0oooo0);
            if (OooO00o(3)) {
                if (this.OooOOOO != null && OooO0O0(o0oooo0)) {
                    this.OooOOOO.onAdClicked();
                }
                OooO00o(o000o0.OooOOo, o0oooo0, 1);
            } else if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0O0(o0oooo0, zOooO00o, o000o0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, o0OoOo0 o0oooo0) {
        if (!OooO00o(4) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooO0OO(o0oooo0));
        }
    }

    public synchronized void OooO0OO(o000O0 o000o0, o0OoOo0 o0oooo0) {
        try {
            oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onAdExposure： " + o0oooo0.getBaseAdConfig().OooO00o.OooO0OO);
            if (OooO00o(2)) {
                OooO00o(o000o0.OooOOo, (o000O00O) o0oooo0, true);
            } else if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO00o(o000o0, o0oooo0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0Oo(o000O0 o000o0, o0OoOo0 o0oooo0) {
        if (this.OooOOOo != null) {
            BaseUtils.runInMainThread(new OooO(o0oooo0));
        }
    }

    public synchronized void OooO0o(o000O0 o000o0, o0OoOo0 o0oooo0) {
        if (this.OooOOOo != null) {
            BaseUtils.runInMainThread(new OooO0o(o0oooo0));
        }
    }

    public synchronized void OooO0o0(o000O0 o000o0, o0OoOo0 o0oooo0) {
        if (this.OooOOOo != null) {
            BaseUtils.runInMainThread(new OooOO0(o0oooo0));
        }
    }
}
