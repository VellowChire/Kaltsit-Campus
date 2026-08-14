package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O000;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BiddingSourceControl.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00O0OOO extends o00O0OO0 {
    private o000O00O OooO;
    public WeakReference<Context> OooO0o;
    private int OooO0oO;
    private o00O OooO0oo;
    private String OooO0o0 = "----ubix_in_biddingControl:";
    private final o000O00 OooOO0 = new OooO0o();

    /* JADX INFO: compiled from: BiddingSourceControl.java */
    public class OooO00o extends o000O00 {
        public final /* synthetic */ AtomicInteger OooO00o;
        public final /* synthetic */ o000O000.OooO00o OooO0O0;

        public OooO00o(AtomicInteger atomicInteger, o000O000.OooO00o oooO00o) {
            this.OooO00o = atomicInteger;
            this.OooO0O0 = oooO00o;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            this.OooO00o.getAndAdd(1);
            o00O0OOO.this.OooO = o000o00o;
            if (this.OooO00o.get() == o00O0OOO.this.OooO0O0.OooO0oO) {
                this.OooO0O0.OooO0O0.cancle();
                o00O0OOO.this.OooOO0.onCallbackAdLoaded(o000o00o);
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            this.OooO00o.getAndAdd(1);
            int i = this.OooO00o.get();
            o00O0OOO o00o0ooo = o00O0OOO.this;
            if (i == o00o0ooo.OooO0O0.OooO0oO && o00o0ooo.OooO != null) {
                this.OooO0O0.OooO0O0.cancle();
                o00O0OOO.this.OooOO0.onCallbackAdLoaded(o00O0OOO.this.OooO);
            } else if (o00O0OOO.OooO0OO(o00O0OOO.this) == o00O0OOO.this.OooO0O0.OooO0oO) {
                this.OooO0O0.OooO0O0.cancle();
                o00O0OOO.this.OooOO0.onCallbackNoAdError(TextUtils.isEmpty(errorInfo.platFormMsg) ? new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_no_ad_return_msg, errorInfo.code, errorInfo.msg) : new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_no_ad_return_msg, errorInfo.platFormCode, errorInfo.platFormMsg));
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
            try {
                o00O0OOO o00o0ooo = o00O0OOO.this;
                o00o0ooo.OooO00o(o00o0ooo.OooO0o0, oO00o00O.OooO0OO("g3"));
                if (o00O0OOO.this.OooO != null) {
                    o00O0OOO.this.OooOO0.onCallbackAdLoaded(o00O0OOO.this.OooO);
                } else {
                    o00O0OOO.this.OooOO0.onCallbackNoAdError(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: BiddingSourceControl.java */
    public class OooO0O0 extends o000O00 {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ o000O00 OooO0O0;
        public final /* synthetic */ o0O0ooO OooO0OO;

        public OooO0O0(o0000O o0000o, o000O00 o000o00, o0O0ooO o0o0ooo) {
            this.OooO00o = o0000o;
            this.OooO0O0 = o000o00;
            this.OooO0OO = o0o0ooo;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oO00o00O.OooO0O0(o00O0OOO.this.OooO0o0, oO00o00O.OooO0OO("g5") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + oO00o00O.OooO0OO("k8") + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00O0OOO o00o0ooo = o00O0OOO.this;
            o00o0ooo.OooO00o(o00o0ooo.OooO0O0, this.OooO00o, o000o00o);
            if (o00O0OOO.this.OooO00o(o000o00o)) {
                return;
            }
            int i = o000o00o.checkMaterialStatus;
            if (i == 3) {
                o00O0OOO o00o0ooo2 = o00O0OOO.this;
                o00o0ooo2.OooO00o(o00o0ooo2.OooO0O0, o000o00o, o0O0o.o000000o);
            } else if (i == 5) {
                o00O0OOO o00o0ooo3 = o00O0OOO.this;
                o00o0ooo3.OooO00o(o00o0ooo3.OooO0O0, o000o00o, o0O0o.o000000);
            } else if (i == 6) {
                o00O0OOO o00o0ooo4 = o00O0OOO.this;
                o00o0ooo4.OooO00o(o00o0ooo4.OooO0O0, o000o00o, o0O0o.o000000O);
            } else if (i == 7) {
                o00O0OOO o00o0ooo5 = o00O0OOO.this;
                o00o0ooo5.OooO00o(o00o0ooo5.OooO0O0, o000o00o, o0O0o.o00000);
            } else if (i == 9) {
                o00O0OOO o00o0ooo6 = o00O0OOO.this;
                o00o0ooo6.OooO00o(o00o0ooo6.OooO0O0, o000o00o, o0O0o.o00000O0);
            } else if (i > 0 && !o000o00o.isMaterialTypeVideo) {
                o00O0OOO o00o0ooo7 = o00O0OOO.this;
                o00o0ooo7.OooO00o(o00o0ooo7.OooO0O0, o000o00o, o0O0o.oo0o0Oo);
            } else if (o000o00o.nativeException == 3) {
                o00O0OOO o00o0ooo8 = o00O0OOO.this;
                o00o0ooo8.OooO00o(o00o0ooo8.OooO0O0, o000o00o, o0O0o.o000OOo);
            }
            if (o000o00o.checkMaterialStatus <= 0 && o000o00o.getBaseAdConfig().OooO00o.OooOO0O == 1 && o00O0OOO.this.OooO0O0.OooO0OO.OooO0OO > o000o00o.getBaseAdConfig().OooO0o) {
                oO00o00O.OooO0O0(o00O0OOO.this.OooO0o0, oO00o00O.OooO0OO("g6") + o000o00o.getBaseAdConfig().OooO0o + "floorPrice:  " + o00O0OOO.this.OooO0O0.OooO0OO.OooO0OO);
                if (o000o00o.checkMaterialStatus == 0) {
                    o00O0OOO o00o0ooo9 = o00O0OOO.this;
                    o00o0ooo9.OooO0OO(o00o0ooo9.OooO0O0, o000o00o);
                }
                o00O0OOO o00o0ooo10 = o00O0OOO.this;
                o00o0ooo10.OooO00o(o00o0ooo10.OooO0O0, o000o00o, o0O0o.o0O0O00);
                o0O0ooO o0o0ooo = this.OooO0OO;
                o000O0 o000o0 = o00O0OOO.this.OooO0O0;
                o00O00O.OooO00o(o0o0ooo, o000o0.OooO0OO.OooO0OO, o000o0);
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_bidding_filter_price, oO00o00.ubix_bidding_filter_price_msg));
                return;
            }
            int i2 = o000o00o.checkMaterialStatus;
            if (i2 == 1) {
                o00O0OOO o00o0ooo11 = o00O0OOO.this;
                o00o0ooo11.OooO00o(o00o0ooo11.OooO0o0, "【过滤原因】 素材审核中");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_material, oO00o00.ubix_img_check_material_msg));
                return;
            }
            if (i2 == 2) {
                o00O0OOO o00o0ooo12 = o00O0OOO.this;
                o00o0ooo12.OooO00o(o00o0ooo12.OooO0o0, "【过滤原因】 开启审核，视频直接过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_video, oO00o00.ubix_img_check_video_msg));
                return;
            }
            if (i2 == 3) {
                o00O0OOO o00o0ooo13 = o00O0OOO.this;
                o00o0ooo13.OooO00o(o00o0ooo13.OooO0o0, "【过滤原因】 素材审核接口异常");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_neterror, oO00o00.ubix_img_check_neterror_msg));
                return;
            }
            if (i2 == 4) {
                o00O0OOO o00o0ooo14 = o00O0OOO.this;
                o00o0ooo14.OooO00o(o00o0ooo14.OooO0o0, "【过滤原因】 审核拒绝 未通过");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_img_check_refuse_msg));
                return;
            }
            if (i2 == 5) {
                o00O0OOO o00o0ooo15 = o00O0OOO.this;
                o00o0ooo15.OooO00o(o00o0ooo15.OooO0o0, "【过滤原因】 isReady false");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_isready_false, "isReady false"));
                return;
            }
            if (i2 == 6) {
                o00O0OOO o00o0ooo16 = o00O0OOO.this;
                o00o0ooo16.OooO00o(o00o0ooo16.OooO0o0, "【过滤原因】 try catch 到 Exception");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_exception, oO00o00.material_exception_msg));
                return;
            }
            if (i2 == 7) {
                o00O0OOO o00o0ooo17 = o00O0OOO.this;
                o00o0ooo17.OooO00o(o00o0ooo17.OooO0o0, "【过滤原因】 素材物料有问题");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_problem, "素材物料异常"));
                return;
            }
            if (i2 == 9) {
                o00O0OOO o00o0ooo18 = o00O0OOO.this;
                o00o0ooo18.OooO00o(o00o0ooo18.OooO0o0, "【过滤原因】 功能暂不支持");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_problem, "素材物料异常"));
                return;
            }
            int i3 = o000o00o.nativeException;
            if (i3 == 1) {
                o00O0OOO o00o0ooo19 = o00O0OOO.this;
                o00o0ooo19.OooO00o(o00o0ooo19.OooO0o0, "【过滤原因】  信息流被全部底价过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_context_native_filter_error_msg));
                return;
            }
            if (i3 == 2) {
                o00O0OOO o00o0ooo20 = o00O0OOO.this;
                o00o0ooo20.OooO00o(o00o0ooo20.OooO0o0, "【过滤原因】 发生未知异常导致广告被过滤了");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1019", oO00o00.ubix_context_native_exception_error_msg));
                return;
            }
            if (i3 == 3) {
                o00O0OOO o00o0ooo21 = o00O0OOO.this;
                o00o0ooo21.OooO00o(o00o0ooo21.OooO0o0, "【过滤原因】 渲染方式不匹配导致广告被过滤了");
                o000O00 o000o00 = this.OooO0O0;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_TYPE_ERROR;
                o000o00.onNoAdError(new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0()));
                return;
            }
            if (o0oO0Ooo.OooO0O0 != 1 && i2 == 0) {
                o00O0OOO o00o0ooo22 = o00O0OOO.this;
                o00o0ooo22.OooO0OO(o00o0ooo22.OooO0O0, o000o00o);
            }
            o00O0OOO o00o0ooo23 = o00O0OOO.this;
            o00o0ooo23.OooO00o(o00o0ooo23.OooO0O0, o000o00o);
            o00O0OOO o00o0ooo24 = o00O0OOO.this;
            o000O0 o000o02 = o00o0ooo24.OooO0O0;
            if (o000o02.OooO0OO.OooOO0o) {
                oO00o00O.OooO0O0(o00o0ooo24.OooO0o0, oO00o00O.OooO0OO("g7") + o000o00o.checkMaterialStatus + "");
                o000O000 o000o000 = o00O0OOO.this.OooO0O0.OooO0OO;
                o000o000.OooO0Oo = Math.max(o000o000.OooO0Oo, o000o00o.getBaseAdConfig().OooO0o);
                ConcurrentHashMap<String, oo00o> concurrentHashMap = o00O0OOO.this.OooO0O0.OooO0OO.OooO;
                String str = o00O0OOO.this.OooO0O0.OooO0OO.OooOO0O + o000o00o.getBaseAdConfig().OooO00o.OooO0o0;
                o00O0OOO o00o0ooo25 = o00O0OOO.this;
                concurrentHashMap.put(str, o00o0ooo25.OooO00o(o00o0ooo25.OooO0O0, this.OooO0OO));
            } else {
                o00O0.OooO00o(o000o02, this.OooO0OO);
            }
            this.OooO0O0.onAdCacheSuccess(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
            oO00o00O.OooO0O0(o00O0OOO.this.OooO0o0, o00O0OOO.this.OooO0o0 + oO00o00O.OooO0OO("g4") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0);
            o00O0OOO o00o0ooo = o00O0OOO.this;
            o00o0ooo.OooO0O0(o00o0ooo.OooO0O0, o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
            o00O0OOO o00o0ooo = o00O0OOO.this;
            o00o0ooo.OooO00o(o00o0ooo.OooO0o0, "【wfAdSource】 onAdRenderFail: " + errorInfo.msg);
            o00O0OOO o00o0ooo2 = o00O0OOO.this;
            o00o0ooo2.OooO00o(o00o0ooo2.OooO0O0, this.OooO00o, errorInfo);
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            if (!o0O0o.OoooO.equals(errorInfo.code) && !o0O0o.o000oOoO.equals(errorInfo.code) && !o0O0o.OoooOOo.equals(errorInfo.code) && !o0O0o.OoooOoO.equals(errorInfo.code) && !"500041".equals(errorInfo.code)) {
                o00O0OOO o00o0ooo = o00O0OOO.this;
                o00o0ooo.OooO0O0(o00o0ooo.OooO0O0, this.OooO00o, errorInfo);
            }
            if (o00O0OOO.this.OooO00o(errorInfo)) {
                return;
            }
            o00O0OOO o00o0ooo2 = o00O0OOO.this;
            o00o0ooo2.OooO00o(o00o0ooo2.OooO0o0, "【requestAdSource】 onNoAdError:" + errorInfo.toString());
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: BiddingSourceControl.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ o0O0ooO OooO0O0;
        public final /* synthetic */ o000O00 OooO0OO;

        public OooO0OO(o0000O o0000o, o0O0ooO o0o0ooo, o000O00 o000o00) {
            this.OooO00o = o0000o;
            this.OooO0O0 = o0o0ooo;
            this.OooO0OO = o000o00;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(o00O0OOO.this.OooO0o0, oO00o00O.OooO0OO("g8") + o0OO000.o0OO00O.OooO00o(this.OooO00o.OooO00o.OooO0OO) + " slotId:" + this.OooO00o.OooO00o.OooO0o0);
            o0000O o0000o = this.OooO00o;
            o00O0OOO o00o0ooo = o00O0OOO.this;
            o0000o.OooOOO = o00o0ooo.OooO0O0.OooOOo;
            this.OooO0O0.innerLoad(o00o0ooo.OooO0o.get(), this.OooO00o, this.OooO0OO);
        }
    }

    /* JADX INFO: compiled from: BiddingSourceControl.java */
    public class OooO0o extends o000O00 {

        /* JADX INFO: compiled from: BiddingSourceControl.java */
        public class OooO00o implements Runnable {
            public final /* synthetic */ ErrorInfo OooO00o;

            public OooO00o(ErrorInfo errorInfo) {
                this.OooO00o = errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                o00O0OOO.this.OooO0oo.onCallbackNoAdError(this.OooO00o);
            }
        }

        public OooO0o() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oO00o00O.OooO0O0(o00O0OOO.this.OooO0o0, oO00o00O.OooO0OO("g9") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00O0OOO.this.OooO0oo.onCallbackAdLoaded(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            o00O0OOO o00o0ooo = o00O0OOO.this;
            o00o0ooo.OooO00o(o00o0ooo.OooO0o0, "B 请求失败：" + errorInfo.toString());
            BaseUtils.postDelayed(new OooO00o(errorInfo), 5L);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    public o00O0OOO(Context context, oo0o0O0 oo0o0o0) {
        this.OooO0o = new WeakReference<>(context);
    }

    public static /* synthetic */ int OooO0OO(o00O0OOO o00o0ooo) {
        int i = o00o0ooo.OooO0oO + 1;
        o00o0ooo.OooO0oO = i;
        return i;
    }

    public void OooO00o(o000O0 o000o0, o00O o00o) {
        try {
            this.OooO0O0 = o000o0;
            this.OooO0oo = o00o;
            OooO00o();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO00o() {
        AtomicInteger atomicInteger = new AtomicInteger();
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO00o(this.OooO0o0, oO00o00O.OooO0OO("g1"));
        this.OooO0O0.OooOOo.OooOo.OooO0OO.put("biddingFloor", Long.valueOf(SystemClock.elapsedRealtime()));
        o000O000.OooO00o oooO00o = this.OooO0O0.OooO0OO.OooO0o;
        if (oooO00o == null) {
            return;
        }
        oO00o00O.OooO0O0(this.OooO0o0, oO00o00O.OooO0OO("g2") + oooO00o.OooO00o.size());
        OooO00o oooO00o2 = new OooO00o(atomicInteger, oooO00o);
        oooO00o.OooO0O0 = oooO00o2;
        oooO00o2.startCountDown4Unite(this.OooO0O0.OooO0OO.OooO00o);
        Iterator<o0000O> it = oooO00o.OooO00o.iterator();
        while (it.hasNext()) {
            OooO00o(oooO00o, it.next());
        }
    }

    private void OooO00o(o000O000.OooO00o oooO00o, o0000O o0000o) {
        o0O0ooO o0o0oooOooO00o;
        int iOooO00o = OooO00o(o0000o.OooO00o.OooOOO0);
        if (this.OooO0O0.OooO0Oo.OooO0O0.equals("1") && iOooO00o == 2) {
            o0o0oooOooO00o = o00.OooO00o(OooO00o("7", o0000o.OooO00o.OooO0OO));
        } else {
            o0o0oooOooO00o = o00.OooO00o(OooO00o(this.OooO0O0.OooO0Oo.OooO0O0, o0000o.OooO00o.OooO0OO));
        }
        OooO00o(o0o0oooOooO00o, o0000o, oooO00o.OooO0O0);
    }

    private void OooO00o(o0O0ooO o0o0ooo, o0000O o0000o, o000O00 o000o00) {
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO0O0 oooO0O0 = new OooO0O0(o0000o, o000o00, o0o0ooo);
        if (this.OooO0o.get() == null) {
            return;
        }
        ErrorInfo errorInfoOooO00o = OooO00o(o0000o.OooO00o, this.OooO0O0);
        if (errorInfoOooO00o != null) {
            oooO0O0.onNoAdError(errorInfoOooO00o);
            return;
        }
        if (!OooO00o(this.OooO0O0, o0000o.OooO00o)) {
            oooO0O0.onNoAdError(new ErrorInfo(o0O0o.OoooO, o0O0o.OoooOO0));
            return;
        }
        if (o0o0ooo == null) {
            ErrorInfo errorInfo = new ErrorInfo(o0O0o.o000oOoO, o0O0o.OoooOOO);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo);
            oooO0O0.onNoAdError(errorInfo);
        } else {
            if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo)) {
                BaseUtils.runInMainThread(new OooO0OO(o0000o, o0o0ooo, oooO0O0));
                return;
            }
            ErrorInfo errorInfo2 = new ErrorInfo(o0O0o.OoooOoO, o0O0o.OoooOoo);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo2);
            oooO0O0.onNoAdError(errorInfo2);
        }
    }
}
