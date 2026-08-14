package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.splash.api.UMNSplashAd;
import com.ubixnow.adtype.splash.api.UMNSplashEyeAdHolder;
import com.ubixnow.adtype.splash.api.UMNSplashInfo;
import com.ubixnow.adtype.splash.api.UMNSplashListener;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: SplashExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0000Ooo extends o000OO0O {
    public UMNSplashListener OooOOOO;
    private long OooOOOo = 0;

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooO implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0000Ooo.this.OooO0O0(this.OooO00o, this.OooO0O0);
            o0000Ooo.this.OooOOO0.add(1);
            UMNSplashInfo uMNSplashInfo = new UMNSplashInfo();
            uMNSplashInfo.extraMap.put("platform_name", o0OO000.o0OO00O.OooO00o(this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO));
            uMNSplashInfo.extraMap.put("platform_slot_id", this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0);
            JSONObject jSONObject = this.OooO0O0.devMaterialInfo;
            if (jSONObject != null) {
                uMNSplashInfo.extraMap.put("material_info", jSONObject.toString());
            }
            if (o0000Ooo.this.OooO00o(this.OooO00o)) {
                o0000Ooo.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000O, o0O0o.o0000OO0));
                return;
            }
            if (o0OO000.o000oOoO.OooO00o != 0) {
                o0000Ooo.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000OO, o0O0o.o0000OOO));
                return;
            }
            oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：onAdLoadSuccess： " + this.OooO0O0.getBaseAdConfig().OooO00o.OooO + " SlotId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO);
            o0000Ooo o0000ooo = o0000Ooo.this;
            if (o0000ooo.OooOOOO != null) {
                o0000ooo.OooO0O0(this.OooO00o.OooOOo, this.OooO0O0);
                o0000Ooo.this.OooOOOO.onAdLoadSuccess(uMNSplashInfo);
            }
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000000O OooO00o;
        public final /* synthetic */ o000O0 OooO0O0;

        public OooO00o(o000000O o000000o, o000O0 o000o0) {
            this.OooO00o = o000000o;
            this.OooO0O0 = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0000Ooo.this.OooOOO0.add(2);
            UMNSplashEyeAdHolder.platformId = this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO;
            o0000Ooo o0000ooo = o0000Ooo.this;
            if (o0000ooo.OooOOOO != null) {
                o0000ooo.OooO00o(this.OooO0O0.OooOOo, (o000O00O) this.OooO00o, false);
                o0000Ooo.this.OooOOOO.onAdExposure();
            }
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o000000O OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ o000O0 OooO0OO;

        public OooO0O0(o000000O o000000o, boolean z, o000O0 o000o0) {
            this.OooO00o = o000000o;
            this.OooO0O0 = z;
            this.OooO0OO = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0000Ooo o0000ooo = o0000Ooo.this;
            if (o0000ooo.OooOOOO != null) {
                o0000ooo.OooOOO0.add(3);
                oo00oO.OooO00o(this.OooO00o);
                if (this.OooO0O0) {
                    o0000Ooo.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 2);
                } else {
                    o0000Ooo.this.OooOOOO.onAdClicked();
                    o0000Ooo.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ long OooO00o;
        public final /* synthetic */ o000000O OooO0O0;

        /* JADX INFO: compiled from: SplashExportCallBack.java */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                oO00o00O.OooO0O0(UMNSplashAd.TAG, "延迟dismiss 延迟时间：" + (2000 - OooO0OO.this.OooO00o) + " 回调开发者：onAdDismiss： " + OooO0OO.this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO + TextNode.PADDING_TEXT + OooO0OO.this.OooO0O0.hashCode());
                OooO0OO oooO0OO = OooO0OO.this;
                UMNSplashListener uMNSplashListener = o0000Ooo.this.OooOOOO;
                if (uMNSplashListener != null) {
                    uMNSplashListener.onAdDismiss(oooO0OO.OooO0O0.OooO00o);
                }
            }
        }

        public OooO0OO(long j, o000000O o000000o) {
            this.OooO00o = j;
            this.OooO0O0 = o000000o;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseUtils.runInMainThread(new OooO00o());
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ o000000O OooO00o;

        public OooO0o(o000000O o000000o) {
            this.OooO00o = o000000o;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：onAdDismiss： " + this.OooO00o.getBaseAdConfig().OooO00o.OooO0OO + TextNode.PADDING_TEXT + this.OooO00o.hashCode());
            UMNSplashListener uMNSplashListener = o0000Ooo.this.OooOOOO;
            if (uMNSplashListener != null) {
                uMNSplashListener.onAdDismiss(this.OooO00o.OooO00o);
            }
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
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
            oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：object:" + (this.OooO00o.object instanceof o000O00O));
            o0000Ooo o0000ooo = o0000Ooo.this;
            if (o0000ooo.OooOOOO != null) {
                ErrorInfo errorInfo2 = this.OooO00o;
                Object obj = errorInfo2.object;
                if (obj instanceof o000O00O) {
                    o0000ooo.OooO00o(this.OooO0O0.OooOOo, (o000O00O) obj, errorInfo2);
                } else {
                    o0000ooo.OooO00o(this.OooO0O0.OooOOo, (o000O00O) null, errorInfo2);
                }
                o0000Ooo.this.OooOOOO.showError(uMNError);
            }
        }
    }

    /* JADX INFO: compiled from: SplashExportCallBack.java */
    public class OooOO0O implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ ErrorInfo OooO0O0;

        public OooOO0O(o000O0 o000o0, ErrorInfo errorInfo) {
            this.OooO00o = o000o0;
            this.OooO0O0 = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0000Ooo.this.OooOOO0.add(5);
            o0000Ooo.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0);
            ErrorInfo errorInfo = this.OooO0O0;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO0O0.platFormCode)) {
                uMNError.platFormCode = this.OooO0O0.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.platFormMsg)) {
                uMNError.platFormMsg = this.OooO0O0.platFormMsg;
            }
            UMNSplashListener uMNSplashListener = o0000Ooo.this.OooOOOO;
            if (uMNSplashListener != null) {
                uMNSplashListener.onError(uMNError);
            }
        }
    }

    public synchronized void OooO00o(o000O0 o000o0, String str, o000000O o000000o) {
        try {
            boolean zOooO00o = OooO00o(o000000o);
            if ("1".equals(str)) {
                this.OooOOOo = System.currentTimeMillis();
                oO00o00O.OooO0O0("-------SplashExport", "----onAdClicked " + this.OooOOOo);
            }
            if (OooO00o(3)) {
                if (this.OooOOOO != null && OooO0O0(o000000o)) {
                    this.OooOOOO.onAdClicked();
                }
                OooO00o(o000o0.OooOOo, o000000o, 1);
            } else if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0O0(o000000o, zOooO00o, o000o0));
            }
            oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：onAdClicked： " + o000000o.getBaseAdConfig().OooO00o.OooO0OO);
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, o000000O o000000o) {
        try {
            if (OooO00o(2)) {
                OooO00o(o000o0.OooOOo, (o000O00O) o000000o, true);
            } else {
                if (this.OooOOOO != null) {
                    BaseUtils.runInMainThread(new OooO00o(o000000o, o000o0));
                }
                oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：onAdExposure： " + o0OO000.o0OO00O.OooO00o(o000000o.getBaseAdConfig().OooO00o.OooO0OO));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, ErrorInfo errorInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("回调开发者：showError:");
        sb.append(errorInfo.toString());
        sb.append(this.OooOOOO != null);
        oO00o00O.OooO0O0(UMNSplashAd.TAG, sb.toString());
        if (!OooO00o(6) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooOO0(errorInfo, o000o0));
        }
    }

    public synchronized void OooO00o(o000O0 o000o0, o000000O o000000o) {
        try {
            if (!OooO00o(4)) {
                this.OooOOO0.add(4);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.OooOOOo;
                if (jCurrentTimeMillis < 2000 && jCurrentTimeMillis > 0) {
                    BaseUtils.postDelayed(new OooO0OO(jCurrentTimeMillis, o000000o), 2000 - jCurrentTimeMillis);
                } else {
                    BaseUtils.runInMainThread(new OooO0o(o000000o));
                }
            }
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
        if (!OooO00o(5) && this.OooOOOO != null) {
            oO00o00O.OooO0O0(UMNSplashAd.TAG, "回调开发者：onError：" + errorInfo.toString());
            BaseUtils.runInMainThread(new OooOO0O(o000o0, errorInfo));
        }
    }
}
