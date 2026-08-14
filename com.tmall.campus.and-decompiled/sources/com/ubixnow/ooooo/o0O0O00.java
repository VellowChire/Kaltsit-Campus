package com.ubixnow.ooooo;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.reward.api.UMNRewardAd;
import com.ubixnow.adtype.reward.api.UMNRewardListener;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNAdInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o00OOOO0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: RewardExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0O00 extends o000OO0O {
    public UMNRewardListener OooOOOO;
    private Handler OooOOoo;
    private Runnable OooOo00;
    private boolean OooOOOo = false;
    private int[] OooOOo0 = new int[3];
    private HashMap<String, String> OooOOo = new HashMap<>();
    private long OooOo0 = 0;
    private long OooOo0O = 0;

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooO implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ ErrorInfo OooO0O0;

        public OooO(o000O0 o000o0, ErrorInfo errorInfo) {
            this.OooO00o = o000o0;
            this.OooO0O0 = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(5);
            o0O0O00.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0);
            ErrorInfo errorInfo = this.OooO0O0;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO0O0.platFormCode)) {
                uMNError.platFormCode = this.OooO0O0.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.platFormMsg)) {
                uMNError.platFormMsg = this.OooO0O0.platFormMsg;
            }
            o0O0O00.this.OooOOOO.onError(uMNError);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;

        public OooO00o(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooO0OO(this.OooO00o);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(10);
            o0O0O00.this.OooOOOO.onVideoSkip();
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO0OO(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooO0O0(this.OooO00o, this.OooO0O0);
            o0O0O00.this.OooOOO0.add(1);
            UMNAdInfo uMNAdInfo = new UMNAdInfo();
            uMNAdInfo.extraMap.put("platform_name", o0OO000.o0OO00O.OooO00o(this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO));
            uMNAdInfo.extraMap.put("platform_slot_id", this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0);
            if (o0O0O00.this.OooO00o(this.OooO00o)) {
                o0O0O00.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000O, o0O0o.o0000OO0));
                return;
            }
            if (o0OO000.o000oOoO.OooO00o != 0) {
                o0O0O00.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000OO, o0O0o.o0000OOO));
                return;
            }
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onAdLoadSuccess： " + this.OooO0O0.getBaseAdConfig().OooO00o.OooO + " SlotId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO);
            o0O0O00.this.OooO0O0(this.OooO00o.OooOOo, this.OooO0O0);
            o0O0O00.this.OooOOOO.onAdLoadSuccess(uMNAdInfo);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ ErrorInfo OooO00o;
        public final /* synthetic */ o000O0 OooO0O0;

        public OooO0o(ErrorInfo errorInfo, o000O0 o000o0) {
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
            o0O0O00.this.OooO0O0(this.OooO0O0.OooOOo, this.OooO00o);
            o0O0O00.this.OooOOOO.onVideoPlayError(uMNError);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOO0 implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooOO0(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(2);
            o0O0O00.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0, false);
            o0O0O00.this.OooOOOO.onAdShow();
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOO0O implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooOO0O(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(7);
            o0O0O00.this.OooO0OO(this.OooO00o.OooOOo, this.OooO0O0, false);
            o0O0O00.this.OooOOOO.onVideoPlayStart();
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOOO implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;

        public OooOOO(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooO0OO(this.OooO00o);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOOO0 implements o00OOOO0.OooO0O0 {
        public final /* synthetic */ o000O00O OooO00o;

        public OooOOO0(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // com.ubixnow.ooooo.o00OOOO0.OooO0O0
        public void onActivityPaused(Activity activity) {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "---onPaused " + o0O0O00.this.OooOo0 + TextNode.PADDING_TEXT + System.currentTimeMillis());
            o0O0O00 o0o0o00 = o0O0O00.this;
            o0o0o00.OooOo0O = o0o0o00.OooOo0O - (System.currentTimeMillis() - o0O0O00.this.OooOo0);
            o0O0O00.this.OooO00o();
        }

        @Override // com.ubixnow.ooooo.o00OOOO0.OooO0O0
        public void onActivityResumed(Activity activity) {
            o0O0O00.this.OooOo0 = System.currentTimeMillis();
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "---onResumed " + o0O0O00.this.OooOo0O + TextNode.PADDING_TEXT + o0O0O00.this.OooOo0);
            if (o0O0O00.this.OooOo0O > 0) {
                o0O0O00 o0o0o00 = o0O0O00.this;
                o0o0o00.OooO00o(o0o0o00.OooOo0O, this.OooO00o);
            }
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOOOO implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ o000O0 OooO0OO;

        public OooOOOO(o000O00O o000o00o, boolean z, o000O0 o000o0) {
            this.OooO00o = o000o00o;
            this.OooO0O0 = z;
            this.OooO0OO = o000o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(3);
            oo00oO.OooO00o(this.OooO00o);
            if (this.OooO0O0) {
                o0O0O00.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 2);
            } else {
                o0O0O00.this.OooO00o(this.OooO0OO.OooOOo, this.OooO00o, 0);
                o0O0O00.this.OooOOOO.onAdClicked();
            }
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOo implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;

        public OooOo(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooO0o0(this.OooO00o);
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class OooOo00 implements Runnable {
        public OooOo00() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(4);
            o0O0O00.this.OooOOOO.onAdDismiss();
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class Oooo0 implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public Oooo0(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(9);
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(this.OooO00o.OooOOo, o0O0o.o000O00O);
            o0O0O00.this.OooO00o(mapOooO00o, this.OooO00o.OooOOo, this.OooO0O0);
            mapOooO00o.put("duration", (System.currentTimeMillis() - this.OooO00o.OooOOo.OooOo.OooO0oO) + "");
            o0oOOo.OooO00o(o0O0o.o000O00, mapOooO00o);
            o0O0O00.this.OooOOOO.onRewardVerify();
        }
    }

    /* JADX INFO: compiled from: RewardExportCallBack.java */
    public class Oooo000 implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public Oooo000(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0O0O00.this.OooOOO0.add(8);
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(this.OooO00o.OooOOo, o0O0o.o000Oo0);
            o0O0O00.this.OooO00o(mapOooO00o, this.OooO00o.OooOOo, this.OooO0O0);
            mapOooO00o.put("duration", (System.currentTimeMillis() - this.OooO00o.OooOOo.OooOo.OooO0oO) + "");
            o0oOOo.OooO00o(o0O0o.o000O0O, mapOooO00o);
            o0O0O00.this.OooOOOO.onVideoPlayComplete();
        }
    }

    private void OooO0Oo(o000O00O o000o00o) {
        try {
            o000o00o.extraInfo.put(o0O0o.o000oooO, "2");
            String str = o000o00o.getBaseAdConfig().OooO00o.OooOOO0;
            this.OooOOo.put("adType", o0OO000.OooO0OO.OooO0oo);
            int[] iArrOooO00o = o000O0o.OooO00o(str, this.OooOOo);
            if (iArrOooO00o != null && iArrOooO00o.length != 0) {
                this.OooOOo0 = iArrOooO00o;
                if (iArrOooO00o.length == 4 && iArrOooO00o[2] == 0) {
                    oO00o00O.OooO0O0(UMNRewardAd.TAG, oO00o00O.OooO0OO("d5"));
                    this.OooOOOo = true;
                    return;
                }
                int i = iArrOooO00o[2];
                this.OooOo0O = i == 0 ? 1000L : i;
                this.OooOo0 = System.currentTimeMillis();
                long j = this.OooOo0O;
                if (j > 0) {
                    OooO00o(j, o000o00o);
                }
                o00OOOOo.OooO00o(new OooOOO0(o000o00o));
                oO00o00O.OooO0O0(UMNRewardAd.TAG, "---clickInfo " + iArrOooO00o.length + TextNode.PADDING_TEXT + str);
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void OooO(o000O0 o000o0, o000O00O o000o00o) {
        oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onVideoSkip： " + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
        if (!OooO00o(10) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooO0O0());
        }
    }

    public synchronized void OooO0o(o000O0 o000o0, o000O00O o000o00o) {
        oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onRewardVerify： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
        if (!OooO00o(9) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new Oooo0(o000o0, o000o00o));
        }
    }

    public synchronized void OooO0o0(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onAdShow： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (!OooO00o(2)) {
                if (this.OooOOOO != null) {
                    BaseUtils.runInMainThread(new OooOO0(o000o0, o000o00o));
                }
                OooO0Oo(o000o00o);
                o00OOOOo.OooO00o(o000o00o);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0oO(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onVideoPlayComplete： " + this.OooOOOo + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (!OooO00o(8) && this.OooOOOO != null) {
                if (this.OooOOOo) {
                    new Handler(Looper.getMainLooper()).postDelayed(new OooOo(o000o00o), 1500L);
                }
                BaseUtils.runInMainThread(new Oooo000(o000o0, o000o00o));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0oo(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onVideoPlayStart： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            if (!OooO00o(7)) {
                if (this.OooOOOO != null) {
                    BaseUtils.runInMainThread(new OooOO0O(o000o0, o000o00o));
                }
                OooO0Oo(o000o00o);
                o00OOOOo.OooO00o(o000o00o);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0OO(o000O0 o000o0, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onAdClicked： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
            boolean zOooO00o = OooO00o(o000o00o);
            if (OooO00o(3)) {
                if (this.OooOOOO != null && OooO0O0(o000o00o)) {
                    this.OooOOOO.onAdClicked();
                }
                o000o00o.extraInfo.put(o0O0o.o000oooO, "2");
                o000o00o.extraInfo.put(o000O00O.trackingExtraInfo, this.OooOOo);
                OooO00o(o000o0.OooOOo, o000o00o, 1);
            } else if (this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooOOOO(o000o00o, zOooO00o, o000o0));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooO0O0(o000O0 o000o0, ErrorInfo errorInfo) {
        try {
            if (!OooO00o(6) && this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0o(errorInfo, o000o0));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(long j, o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, oO00o00O.OooO0OO("d6") + j);
            this.OooOOoo = new Handler(Looper.getMainLooper());
            OooOOO oooOOO = new OooOOO(o000o00o);
            this.OooOo00 = oooOOO;
            this.OooOOoo.postDelayed(oooOOO, j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(C23653o0 c23653o0, ErrorInfo errorInfo) {
        HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o000O0Oo);
        mapOooO00o.putAll(this.OooOOO);
        mapOooO00o.put(o0O0o.o000o0O0, errorInfo.msg);
        if (!TextUtils.isEmpty(errorInfo.platFormCode)) {
            mapOooO00o.put(o0O0o.o000o0O, errorInfo.platFormCode);
        }
        if (!TextUtils.isEmpty(errorInfo.platFormMsg)) {
            mapOooO00o.put(o0O0o.o000o0OO, errorInfo.platFormMsg);
        }
        mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
        mapOooO00o.put("duration", (System.currentTimeMillis() - c23653o0.OooOo.OooO0oO) + "");
        o0oOOo.OooO00o(o0O0o.o000O0, mapOooO00o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o() {
        Handler handler = this.OooOOoo;
        if (handler != null) {
            handler.removeCallbacks(this.OooOo00);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0o0(o000O00O o000o00o) {
        try {
            oO00o00O.OooO0O0(UMNRewardAd.TAG, oO00o00O.OooO0OO("d7"));
            new Handler(Looper.getMainLooper()).postDelayed(new OooO00o(o000o00o), (o000o00o.getBaseAdConfig().OooO00o.OooO0OO == 6 ? 2000 : 500) + new Random().nextInt(1500));
        } catch (Exception unused) {
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
        try {
            if (!OooO00o(1) && this.OooOOOO != null) {
                BaseUtils.runInMainThread(new OooO0OO(o000o0, o000o00o));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public synchronized void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onError：" + errorInfo.toString());
        if (!OooO00o(5) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooO(o000o0, errorInfo));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0OO(o000O00O o000o00o) {
        if (!OooO00o(4) && !OooO00o(3)) {
            o000o00o.extraInfo.put(o000O00O.trackingExtraInfo, this.OooOOo);
            oO00o00O.OooO0O0(UMNRewardAd.TAG, oO00o00O.OooO0OO("d8"));
            if (this.OooOOo0[3] == 0) {
                this.OooOOo.put(o0O0o.o000oooO, "1");
            }
            int i = o000o00o.getBaseAdConfig().OooO00o.OooO0OO;
            int[] iArr = this.OooOOo0;
            o00OOOOo.OooO00o(i, iArr[0], iArr[1], iArr[3], (HashMap<String, String>) o000o00o.extraInfo);
            return;
        }
        oO00o00O.OooO0O0(UMNRewardAd.TAG, oO00o00O.OooO0OO("d9"));
    }

    public synchronized void OooO0Oo(o000O0 o000o0, o000O00O o000o00o) {
        oO00o00O.OooO0O0(UMNRewardAd.TAG, "回调开发者：onAdDismiss： " + o0OO000.o0OO00O.OooO00o(o000o00o.getBaseAdConfig().OooO00o.OooO0OO));
        if (!OooO00o(4) && this.OooOOOO != null) {
            BaseUtils.runInMainThread(new OooOo00());
        }
    }
}
