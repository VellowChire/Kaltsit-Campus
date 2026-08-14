package com.ubixnow.ooooo;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.interstital.api.UMNInterstitalAd;
import com.ubixnow.adtype.interstital.api.UMNInterstitalListener;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNAdInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: InterstitalExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class OooOo extends o000OO0O {
    public UMNInterstitalListener OooOOOO;
    private boolean OooOOOo = false;
    private HashMap<String, String> OooOOo0 = new HashMap<>();

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooO implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOo.this.OooO0O0(this.OooO00o, this.OooO0O0);
            OooOo.this.OooOOO0.add(1);
            UMNAdInfo uMNAdInfo = new UMNAdInfo();
            uMNAdInfo.extraMap.put("platform_name", o0OO000.o0OO00O.OooO00o(this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO));
            uMNAdInfo.extraMap.put("platform_slot_id", this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0);
            if (OooOo.this.OooO00o(this.OooO00o)) {
                OooOo.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000O, o0O0o.o0000OO0));
                return;
            }
            if (o0OO000.o000oOoO.OooO00o != 0) {
                OooOo.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000OO, o0O0o.o0000OOO));
                return;
            }
            oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：onAdLoadSuccess： " + this.OooO0O0.getBaseAdConfig().OooO00o.OooO + " SlotId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO);
            OooOo.this.OooO0O0(this.OooO00o.OooOOo, this.OooO0O0);
            OooOo.this.OooOOOO.onAdLoadSuccess(uMNAdInfo);
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO00o(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOo.this.OooOOO0.add(2);
            OooOo.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0, false);
            OooOo.this.OooOOOO.onAdExposure();
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;
        public final /* synthetic */ int[] OooO0O0;

        public OooO0O0(o000O00O o000o00o, int[] iArr) {
            this.OooO00o = o000o00o;
            this.OooO0O0 = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OooOo.this.OooOOOo || OooOo.this.OooO00o(3)) {
                oO00o00O.OooO0O0(UMNInterstitalAd.TAG, oO00o00O.OooO0OO("d3"));
                return;
            }
            oO00o00O.OooO0O0(UMNInterstitalAd.TAG, oO00o00O.OooO0OO("d2"));
            int i = this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO;
            int[] iArr = this.OooO0O0;
            o00OOOOo.OooO00o(i, iArr[0], iArr[1], iArr[3], (HashMap<String, String>) this.OooO00o.extraInfo);
            if (this.OooO0O0[3] == 0) {
                this.OooO00o.extraInfo.put(o0O0o.o000oooO, "1");
            }
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ o000O0 OooO0OO;

        public OooO0OO(o000O00O o000o00o, boolean z, o000O0 o000o0) {
            this.OooO00o = o000o00o;
            this.OooO0O0 = z;
            this.OooO0OO = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOo.this.OooOOO0.add(3);
            oo00oO.OooO00o(this.OooO00o);
            if (this.OooO0O0) {
                OooOo.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 2);
            } else {
                OooOo.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 0);
                OooOo.this.OooOOOO.onAdClicked();
            }
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOo.this.OooOOO0.add(4);
            OooOo.this.OooOOOO.onAdDismiss();
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooOO0 implements Runnable {
        public final /* synthetic */ ErrorInfo OooO00o;
        public final /* synthetic */ o000O0 OooO0O0;

        public OooOO0(ErrorInfo errorInfo, o000O0 o000o0) {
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
                OooOo.this.OooO00o(this.OooO0O0.OooOOo, (o000O00O) obj, errorInfo2);
            } else {
                OooOo.this.OooO00o(this.OooO0O0.OooOOo, (o000O00O) null, errorInfo2);
            }
            OooOo.this.OooOOOO.showError(uMNError);
        }
    }

    /* JADX INFO: compiled from: InterstitalExportCallBack.java */
    public class OooOO0O implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ ErrorInfo OooO0O0;

        public OooOO0O(o000O0 o000o0, ErrorInfo errorInfo) {
            this.OooO00o = o000o0;
            this.OooO0O0 = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOo.this.OooOOO0.add(5);
            OooOo.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0);
            ErrorInfo errorInfo = this.OooO0O0;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO0O0.platFormCode)) {
                uMNError.platFormCode = this.OooO0O0.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.platFormMsg)) {
                uMNError.platFormMsg = this.OooO0O0.platFormMsg;
            }
            OooOo.this.OooOOOO.onError(uMNError);
        }
    }

    private void OooO0OO(o000O00O o000o00o) {
        try {
            String str = o000o00o.getBaseAdConfig().OooO00o.OooOOO0;
            int[] iArrOooO00o = o000O0o.OooO00o(str, this.OooOOo0);
            oO00o00O.OooO0O0(UMNInterstitalAd.TAG, oO00o00O.OooO0OO("d1") + iArrOooO00o.length + TextNode.PADDING_TEXT + str);
            o000o00o.extraInfo.put(o0O0o.o000oooO, "2");
            if (iArrOooO00o.length != 4) {
                oO00o00O.OooO0O0(UMNInterstitalAd.TAG, oO00o00O.OooO0OO("d4"));
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            OooO0O0 oooO0O0 = new OooO0O0(o000o00o, iArrOooO00o);
            int i = iArrOooO00o[2];
            handler.postDelayed(oooO0O0, i == 0 ? 300L : i);
        } catch (Exception unused) {
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, ErrorInfo errorInfo) {
        oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：showError:" + errorInfo.toString());
        if (!OooO00o(6) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooOO0(errorInfo, o000o0));
        }
    }

    public synchronized void OooO0Oo(o000O0 o000o0, o000O00O o000o00o) {
        oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：onAdDismiss： " + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
        this.OooOOOo = true;
        if (!OooO00o(4) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooO0o());
        }
    }

    public synchronized void OooO0o0(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：onAdExposure： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (OooO00o(2)) {
                OooO00o(o000o0.OooOOo, o000o00o, true);
            } else if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO00o(o000o0, o000o00o));
            }
            OooO0OO(o000o00o);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
        try {
            if (!OooO00o(1) && this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO(o000o0, o000o00o));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：onError：" + errorInfo.toString());
        if (!OooO00o(5) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooOO0O(o000o0, errorInfo));
        }
    }

    public synchronized void OooO0OO(o000O0 o000o0, o000O00O o000o00o) {
        try {
            boolean zOooO00o = OooO00o(o000o00o);
            oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "回调开发者：onAdClicked： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO) + TextNode.PADDING_TEXT + zOooO00o);
            if (!OooO00o(3)) {
                if (this.OooOOOO != null) {
                    BaseUtils.runInMainThread(new OooO0OO(o000o00o, zOooO00o, o000o0));
                }
            } else {
                if (this.OooOOOO != null && OooO0O0(o000o00o)) {
                    this.OooOOOO.onAdClicked();
                }
                o000o00o.extraInfo.put(o0O0o.o000oooO, "2");
                o000o00o.extraInfo.put(o000O00O.trackingExtraInfo, this.OooOOo0);
                OooO00o(o000o0.OooOOo, o000o00o, 1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
