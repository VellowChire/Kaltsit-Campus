package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.adtype.banner.api.UMNBannerAd;
import com.ubixnow.adtype.banner.api.UMNBannerListener;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNAdInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: compiled from: BannerExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class OooO extends o000OO0O {
    public UMNBannerListener OooOOOO;
    private long OooOOOo = 0;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.OooO$OooO, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class RunnableC26318OooO implements Runnable {
        public final /* synthetic */ ErrorInfo OooO00o;
        public final /* synthetic */ o000O0 OooO0O0;

        public RunnableC26318OooO(ErrorInfo errorInfo, o000O0 o000o0) {
            this.OooO00o = errorInfo;
            this.OooO0O0 = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            ErrorInfo errorInfo = this.OooO00o;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO00o.platFormCode)) {
                uMNError.platFormCode = this.OooO00o.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO00o.platFormMsg)) {
                uMNError.platFormMsg = this.OooO00o.platFormMsg;
            }
            ErrorInfo errorInfo2 = this.OooO00o;
            Object obj = errorInfo2.object;
            if (obj instanceof o000O00O) {
                OooO.this.OooO00o(this.OooO0O0.OooOOo, (o000O00O) obj, errorInfo2);
            } else {
                OooO.this.OooO00o(this.OooO0O0.OooOOo, (o000O00O) null, errorInfo2);
            }
            OooO.this.OooOOOO.showError(uMNError);
        }
    }

    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO00o(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO.this.OooOOO0.add(2);
            OooO.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0, false);
            OooO.this.OooOOOO.onAdExposure();
        }
    }

    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;
        public final /* synthetic */ o000O0 OooO0O0;

        public OooO0O0(o000O00O o000o00o, o000O0 o000o0) {
            this.OooO00o = o000o00o;
            this.OooO0O0 = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO.this.OooOOO0.add(3);
            oo00oO.OooO00o(this.OooO00o);
            OooO.this.OooO00o(this.OooO0O0.OooOOo, this.OooO00o, 0);
            OooO.this.OooOOOO.onAdClicked();
        }
    }

    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO.this.OooOOO0.add(4);
            OooO.this.OooOOOO.onAdDismiss();
        }
    }

    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO0o(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO.this.OooO0O0(this.OooO00o, this.OooO0O0);
            OooO.this.OooOOO0.add(1);
            UMNAdInfo uMNAdInfo = new UMNAdInfo();
            uMNAdInfo.extraMap.put("platform_name", o0OO000.o0OO00O.OooO00o(this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO));
            uMNAdInfo.extraMap.put("platform_slot_id", this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0);
            if (OooO.this.OooO00o(this.OooO00o)) {
                OooO.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000O, o0O0o.o0000OO0));
                return;
            }
            if (o0OO000.o000oOoO.OooO00o != 0) {
                OooO.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000OO, o0O0o.o0000OOO));
                return;
            }
            oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：onAdLoadSuccess： " + this.OooO0O0.getBaseAdConfig().OooO00o.OooO + " SlotId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + o0OO000.o0OO00O.OooO00o(this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO));
            OooO.this.OooO0O0(this.OooO00o.OooOOo, this.OooO0O0);
            OooO.this.OooOOOO.onAdLoadSuccess(uMNAdInfo);
        }
    }

    /* JADX INFO: compiled from: BannerExportCallBack.java */
    public class OooOO0 implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ ErrorInfo OooO0O0;

        public OooOO0(o000O0 o000o0, ErrorInfo errorInfo) {
            this.OooO00o = o000o0;
            this.OooO0O0 = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO.this.OooOOO0.add(5);
            OooO.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0);
            ErrorInfo errorInfo = this.OooO0O0;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO0O0.platFormCode)) {
                uMNError.platFormCode = this.OooO0O0.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.platFormMsg)) {
                uMNError.platFormMsg = this.OooO0O0.platFormMsg;
            }
            OooO.this.OooOOOO.onError(uMNError);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
        try {
            if (!OooO00o(1) && this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0o(o000o0, o000o00o));
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, ErrorInfo errorInfo) {
        oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：showError:" + errorInfo.toString());
        if (!OooO00o(6) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new RunnableC26318OooO(errorInfo, o000o0));
        }
    }

    public synchronized void OooO0OO(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：onAdClicked： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0O0(o000o00o, o000o0));
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void OooO0Oo(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：onAdDismiss： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (!OooO00o(4) && this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0OO());
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void OooO0o0(o000O0 o000o0, o000O00O o000o00o) {
        try {
            if (System.currentTimeMillis() - this.OooOOOo < 29000) {
                return;
            }
            this.OooOOOo = System.currentTimeMillis();
            oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：onAdExposure： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO00o(o000o0, o000o00o));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        oO00o00O.OooO0O0(UMNBannerAd.TAG, "回调开发者：onError：" + errorInfo.toString());
        if (!OooO00o(5) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooOO0(o000o0, errorInfo));
        }
    }
}
