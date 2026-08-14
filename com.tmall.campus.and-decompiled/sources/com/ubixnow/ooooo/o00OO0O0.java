package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O000;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: WfAdSourceControl.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OO0O0 extends o00O0OO0 {
    public WeakReference<Context> OooO0o;
    private int OooO0oO;
    private int OooO0oo;
    private o00O OooOO0;
    private o000O00O OooOOO0;
    private String OooO0o0 = "----ubix_in_waterfall:";
    private final AtomicInteger OooO = new AtomicInteger(0);
    private List<Integer> OooOO0O = new ArrayList();
    private AtomicBoolean OooOO0o = new AtomicBoolean();
    private int OooOOO = 1;
    private final o000O00 OooOOOO = new OooO();

    /* JADX INFO: compiled from: WfAdSourceControl.java */
    public class OooO extends o000O00 {
        public OooO() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oO00o00O.OooO0O0(o00OO0O0.this.OooO0o0, oO00o00O.OooO0OO("f7") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00OO0O0.this.OooOO0.onCallbackAdLoaded(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            if (errorInfo != null) {
                oO00o00O.OooO0O0(o00OO0O0.this.OooO0o0, oO00o00O.OooO0OO("f8") + errorInfo.toString());
                o00OO0O0.this.OooOO0.onCallbackNoAdError(errorInfo);
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: WfAdSourceControl.java */
    public class OooO00o implements Comparator<Integer> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return num.intValue() - num2.intValue();
        }
    }

    /* JADX INFO: compiled from: WfAdSourceControl.java */
    public class OooO0O0 extends o000O00 {
        public final /* synthetic */ AtomicBoolean OooO00o;
        public final /* synthetic */ AtomicBoolean OooO0O0;
        public final /* synthetic */ AtomicInteger OooO0OO;
        public final /* synthetic */ o000O000.OooO00o OooO0Oo;

        public OooO0O0(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicInteger atomicInteger, o000O000.OooO00o oooO00o) {
            this.OooO00o = atomicBoolean;
            this.OooO0O0 = atomicBoolean2;
            this.OooO0OO = atomicInteger;
            this.OooO0Oo = oooO00o;
        }

        private boolean OooO00o(boolean z) {
            if (this.OooO00o.get() || this.OooO0O0.get() || o00OO0O0.this.OooOOO0 != null) {
                return false;
            }
            if (z) {
                this.OooO00o.set(true);
                return true;
            }
            if (this.OooO0OO.get() != this.OooO0Oo.OooO00o.size()) {
                return false;
            }
            this.OooO00o.set(true);
            return true;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            this.OooO0OO.getAndAdd(1);
            this.OooO0O0.set(true);
            o00OO0O0.this.OooOOO0 = o000o00o;
            this.OooO0Oo.OooO0O0.cancle();
            String str = o00OO0O0.this.OooO0o0;
            StringBuilder sb = new StringBuilder();
            sb.append(oO00o00O.OooO0OO("f4"));
            sb.append(this.OooO0OO.get() == this.OooO0Oo.OooO00o.size());
            oO00o00O.OooO0O0(str, sb.toString());
            if (this.OooO0OO.get() == this.OooO0Oo.OooO00o.size()) {
                o00OO0O0.this.OooOOOO.onCallbackAdLoaded(o000o00o);
            } else if (o00OO0O0.this.OooOO0o.get()) {
                o00OO0O0.this.OooOOOO.onCallbackAdLoaded(o000o00o);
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
            this.OooO0OO.getAndAdd(1);
            if (this.OooO0OO.get() == this.OooO0Oo.OooO00o.size() && this.OooO0O0.get() && o00OO0O0.this.OooOOO0 != null) {
                this.OooO0Oo.OooO0O0.cancle();
                o00OO0O0.this.OooOOOO.onCallbackAdLoaded(o00OO0O0.this.OooOOO0);
            } else if (o00OO0O0.OooO0o0(o00OO0O0.this) == o00OO0O0.this.OooO0O0.OooOO0) {
                this.OooO0Oo.OooO0O0.cancle();
                o00OO0O0.this.OooOOOO.onCallbackNoAdError(TextUtils.isEmpty(errorInfo.platFormMsg) ? new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_no_ad_return_msg, errorInfo.code, errorInfo.msg) : new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_no_ad_return_msg, errorInfo.platFormCode, errorInfo.platFormMsg));
            } else if (OooO00o(false)) {
                o00OO0O0.this.OooO00o();
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
            try {
                o00OO0O0 o00oo0o0 = o00OO0O0.this;
                o00oo0o0.OooO00o(o00oo0o0.OooO0o0, oO00o00O.OooO0OO("f5"));
                if (OooO00o(true)) {
                    o00OO0O0.this.OooO00o();
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: WfAdSourceControl.java */
    public class OooO0OO extends o000O00 {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ o000O00 OooO0O0;
        public final /* synthetic */ o0O0ooO OooO0OO;

        public OooO0OO(o0000O o0000o, o000O00 o000o00, o0O0ooO o0o0ooo) {
            this.OooO00o = o0000o;
            this.OooO0O0 = o000o00;
            this.OooO0OO = o0o0ooo;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            o00OO0O0 o00oo0o0 = o00OO0O0.this;
            o00oo0o0.OooO00o(o00oo0o0.OooO0o0, "【wfAdSource】 onAdLoaded:" + oO00o00O.OooO0OO("b7") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + oO00o00O.OooO0OO("k8") + o000o00o.getBaseAdConfig().OooO00o.OooO0OO + "auditType: " + o0oO0Ooo.OooO0O0 + " MaterialStatus:" + o000o00o.checkMaterialStatus);
            o00OO0O0 o00oo0o02 = o00OO0O0.this;
            o00oo0o02.OooO00o(o00oo0o02.OooO0O0, this.OooO00o, o000o00o);
            if (o00OO0O0.this.OooO00o(o000o00o)) {
                return;
            }
            int i = o000o00o.checkMaterialStatus;
            if (i == 3) {
                o00OO0O0 o00oo0o03 = o00OO0O0.this;
                o00oo0o03.OooO00o(o00oo0o03.OooO0O0, o000o00o, o0O0o.o000000o);
            } else if (i == 5) {
                o00OO0O0 o00oo0o04 = o00OO0O0.this;
                o00oo0o04.OooO00o(o00oo0o04.OooO0O0, o000o00o, o0O0o.o000000);
            } else if (i == 6) {
                o00OO0O0 o00oo0o05 = o00OO0O0.this;
                o00oo0o05.OooO00o(o00oo0o05.OooO0O0, o000o00o, o0O0o.o000000O);
            } else if (i == 7) {
                o00OO0O0 o00oo0o06 = o00OO0O0.this;
                o00oo0o06.OooO00o(o00oo0o06.OooO0O0, o000o00o, o0O0o.o00000);
            } else if (i == 9) {
                o00OO0O0 o00oo0o07 = o00OO0O0.this;
                o00oo0o07.OooO00o(o00oo0o07.OooO0O0, o000o00o, o0O0o.o00000O0);
            } else if (o0oO0Ooo.OooO0O0 != 1 && i > 0 && !o000o00o.isMaterialTypeVideo) {
                o00OO0O0 o00oo0o08 = o00OO0O0.this;
                o00oo0o08.OooO00o(o00oo0o08.OooO0O0, o000o00o, o0O0o.oo0o0Oo);
            } else if (o000o00o.nativeException == 3) {
                o00OO0O0 o00oo0o09 = o00OO0O0.this;
                o00oo0o09.OooO00o(o00oo0o09.OooO0O0, o000o00o, o0O0o.o000OOo);
            }
            if (o000o00o.getBaseAdConfig().OooO00o.OooOO0O == 1 && o00OO0O0.this.OooO0O0.OooO0OO.OooO0OO > o000o00o.getBaseAdConfig().OooO0o) {
                o00OO0O0 o00oo0o010 = o00OO0O0.this;
                o00oo0o010.OooO00o(o00oo0o010.OooO0o0, "【过滤原因】 bidding 底价过滤生效，该广告被过滤 biddingPrice: " + o000o00o.getBaseAdConfig().OooO0o + "floorPrice:  " + o00OO0O0.this.OooO0O0.OooO0OO.OooO0OO);
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_bidding_filter_price, oO00o00.ubix_bidding_filter_price_msg));
                return;
            }
            int i2 = o000o00o.checkMaterialStatus;
            if (i2 == 1) {
                o00OO0O0 o00oo0o011 = o00OO0O0.this;
                o00oo0o011.OooO00o(o00oo0o011.OooO0o0, "【过滤原因】 素材审核中");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_material, oO00o00.ubix_img_check_material_msg));
                return;
            }
            if (i2 == 2) {
                o00OO0O0 o00oo0o012 = o00OO0O0.this;
                o00oo0o012.OooO00o(o00oo0o012.OooO0o0, "【过滤原因】 开启审核，视频直接过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_video, oO00o00.ubix_img_check_video_msg));
                return;
            }
            if (i2 == 3) {
                o00OO0O0 o00oo0o013 = o00OO0O0.this;
                o00oo0o013.OooO00o(o00oo0o013.OooO0o0, "【过滤原因】 素材审核接口异常");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_neterror, oO00o00.ubix_img_check_neterror_msg));
                return;
            }
            if (i2 == 4) {
                o00OO0O0 o00oo0o014 = o00OO0O0.this;
                o00oo0o014.OooO00o(o00oo0o014.OooO0o0, "【过滤原因】 审核拒绝 未通过");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_img_check_refuse_msg));
                return;
            }
            if (i2 == 5) {
                o00OO0O0 o00oo0o015 = o00OO0O0.this;
                o00oo0o015.OooO00o(o00oo0o015.OooO0o0, "【过滤原因】 isReady false");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_isready_false, "isReady false"));
                return;
            }
            if (i2 == 6) {
                o00OO0O0 o00oo0o016 = o00OO0O0.this;
                o00oo0o016.OooO00o(o00oo0o016.OooO0o0, "【过滤原因】 try catch 到 Exception");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_exception, oO00o00.material_exception_msg));
                return;
            }
            if (i2 == 7) {
                o00OO0O0 o00oo0o017 = o00OO0O0.this;
                o00oo0o017.OooO00o(o00oo0o017.OooO0o0, "【过滤原因】 素材物料有问题");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_problem, "素材物料异常"));
                return;
            }
            if (i2 == 9) {
                o00OO0O0 o00oo0o018 = o00OO0O0.this;
                o00oo0o018.OooO00o(o00oo0o018.OooO0o0, "【过滤原因】 功能暂不支持");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_problem, "素材物料异常"));
                return;
            }
            int i3 = o000o00o.nativeException;
            if (i3 == 1) {
                o00OO0O0 o00oo0o019 = o00OO0O0.this;
                o00oo0o019.OooO00o(o00oo0o019.OooO0o0, "【过滤原因】  信息流被全部底价过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_context_native_filter_error_msg));
                return;
            }
            if (i3 == 2) {
                o00OO0O0 o00oo0o020 = o00OO0O0.this;
                o00oo0o020.OooO00o(o00oo0o020.OooO0o0, "【过滤原因】 发生未知异常导致广告被过滤了");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1019", oO00o00.ubix_context_native_exception_error_msg));
                return;
            }
            if (i3 == 3) {
                o00OO0O0 o00oo0o021 = o00OO0O0.this;
                o00oo0o021.OooO00o(o00oo0o021.OooO0o0, "【过滤原因】 渲染方式不匹配导致广告被过滤了");
                o000O00 o000o00 = this.OooO0O0;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_TYPE_ERROR;
                o000o00.onNoAdError(new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0()));
                return;
            }
            if (o0oO0Ooo.OooO0O0 != 1 && i2 == 0) {
                o00OO0O0 o00oo0o022 = o00OO0O0.this;
                o00oo0o022.OooO0OO(o00oo0o022.OooO0O0, o000o00o);
            }
            o00OO0O0 o00oo0o023 = o00OO0O0.this;
            o000O0 o000o0 = o00oo0o023.OooO0O0;
            if (o000o0.OooO0OO.OooOO0o) {
                oO00o00O.OooO0O0(o00oo0o023.OooO0o0, oO00o00O.OooO0OO("f9") + o000o00o.checkMaterialStatus);
                ConcurrentHashMap<String, oo00o> concurrentHashMap = o00OO0O0.this.OooO0O0.OooO0OO.OooO;
                String str = o00OO0O0.this.OooO0O0.OooO0OO.OooOO0O + o000o00o.getBaseAdConfig().OooO00o.OooO0o0;
                o00OO0O0 o00oo0o024 = o00OO0O0.this;
                concurrentHashMap.put(str, o00oo0o024.OooO00o(o00oo0o024.OooO0O0, this.OooO0OO));
            } else {
                o00O0.OooO00o(o000o0, this.OooO0OO);
            }
            this.OooO0O0.onAdCacheSuccess(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
            o00OO0O0 o00oo0o0 = o00OO0O0.this;
            o00oo0o0.OooO00o(o00oo0o0.OooO0o0, "【wfAdSource】 onAdDataLoaded:  " + oO00o00O.OooO0OO("b7") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0);
            o00OO0O0 o00oo0o02 = o00OO0O0.this;
            o00oo0o02.OooO0O0(o00oo0o02.OooO0O0, o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
            o00OO0O0 o00oo0o0 = o00OO0O0.this;
            o00oo0o0.OooO00o(o00oo0o0.OooO0o0, "【wfAdSource】 onAdRenderFail " + errorInfo.msg);
            o00OO0O0 o00oo0o02 = o00OO0O0.this;
            o00oo0o02.OooO00o(o00oo0o02.OooO0O0, this.OooO00o, errorInfo);
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            if (!o0O0o.OoooO.equals(errorInfo.code) && !o0O0o.o000oOoO.equals(errorInfo.code) && !o0O0o.OoooOOo.equals(errorInfo.code) && !o0O0o.OoooOoO.equals(errorInfo.code) && !"500041".equals(errorInfo.code)) {
                o00OO0O0 o00oo0o0 = o00OO0O0.this;
                o00oo0o0.OooO0O0(o00oo0o0.OooO0O0, this.OooO00o, errorInfo);
            }
            if (o00OO0O0.this.OooO00o(errorInfo)) {
                return;
            }
            o00OO0O0 o00oo0o02 = o00OO0O0.this;
            o00oo0o02.OooO00o(o00oo0o02.OooO0o0, "【wfAdSource】 onNoAdError:" + errorInfo.toString());
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: WfAdSourceControl.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ o0O0ooO OooO0O0;
        public final /* synthetic */ o000O00 OooO0OO;

        public OooO0o(o0000O o0000o, o0O0ooO o0o0ooo, o000O00 o000o00) {
            this.OooO00o = o0000o;
            this.OooO0O0 = o0o0ooo;
            this.OooO0OO = o000o00;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0(o00OO0O0.this.OooO0o0, oO00o00O.OooO0OO("f6") + o0OO000.o0OO00O.OooO00o(this.OooO00o.OooO00o.OooO0OO) + " slotId:" + this.OooO00o.OooO00o.OooO0o0);
            o0000O o0000o = this.OooO00o;
            o00OO0O0 o00oo0o0 = o00OO0O0.this;
            o0000o.OooOOO = o00oo0o0.OooO0O0.OooOOo;
            this.OooO0O0.innerLoad(o00oo0o0.OooO0o.get(), this.OooO00o, this.OooO0OO);
        }
    }

    public o00OO0O0(Context context, oo0o0O0 oo0o0o0) {
        this.OooO0o = new WeakReference<>(context);
    }

    public static /* synthetic */ int OooO0o0(o00OO0O0 o00oo0o0) {
        int i = o00oo0o0.OooO0oo + 1;
        o00oo0o0.OooO0oo = i;
        return i;
    }

    public void OooO00o(o000O0 o000o0, o00O o00o) {
        try {
            this.OooO0O0 = o000o0;
            this.OooOO0 = o00o;
            this.OooO0oO = o000o0.OooO0OO.OooO0o0.size();
            OooO00o(o000o0.OooO0OO.OooO0o0);
            OooO00o();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO00o(HashMap<Integer, o000O000.OooO00o> map) {
        try {
            ArrayList arrayList = new ArrayList(map.keySet());
            this.OooOO0O = arrayList;
            Collections.sort(arrayList, new OooO00o());
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO00o() {
        try {
            AtomicInteger atomicInteger = new AtomicInteger();
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            AtomicBoolean atomicBoolean2 = new AtomicBoolean();
            if (OooO00o(this.OooO0O0)) {
                return;
            }
            if (this.OooO.get() >= this.OooO0oO) {
                this.OooOO0o.set(true);
                OooO00o(this.OooO0o0, oO00o00O.OooO0OO("f1"));
                return;
            }
            this.OooO0O0.OooOOo.OooOo.OooO0OO.put(this.OooOOO + "", Long.valueOf(SystemClock.elapsedRealtime()));
            oO00o00O.OooO0O0(this.OooO0o0, oO00o00O.OooO0OO("f2") + this.OooOO0O.size() + TextNode.PADDING_TEXT + this.OooOOO);
            this.OooOOO = this.OooOOO + 1;
            o000O000.OooO00o oooO00o = this.OooO0O0.OooO0OO.OooO0o0.get(this.OooOO0O.get(this.OooO.getAndAdd(1)));
            if (oooO00o != null && oooO00o.OooO0Oo > this.OooO0O0.OooO0OO.OooO0Oo) {
                oO00o00O.OooO0O0(this.OooO0o0, oO00o00O.OooO0OO("f3") + oooO00o.OooO00o.size() + "");
                OooO0O0 oooO0O0 = new OooO0O0(atomicBoolean, atomicBoolean2, atomicInteger, oooO00o);
                oooO00o.OooO0O0 = oooO0O0;
                oooO0O0.startCountDown4Unite(oooO00o.OooO0OO);
                Iterator<o0000O> it = oooO00o.OooO00o.iterator();
                while (it.hasNext()) {
                    OooO00o(oooO00o, it.next());
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private void OooO00o(o000O000.OooO00o oooO00o, o0000O o0000o) {
        o0O0ooO o0o0oooOooO00o;
        try {
            String strOooO00o = o00O0OO0.OooO00o(o0000o.OooO00o.OooO0OO);
            oO00o00O.OooO0O0("------extracted", "---initClass " + strOooO00o);
            Class.forName(strOooO00o);
            int iOooO00o = OooO00o(o0000o.OooO00o.OooOOO0);
            if (this.OooO0O0.OooO0Oo.OooO0O0.equals("1") && iOooO00o == 2) {
                o0o0oooOooO00o = o00.OooO00o(OooO00o("7", o0000o.OooO00o.OooO0OO));
            } else {
                o0o0oooOooO00o = o00.OooO00o(OooO00o(this.OooO0O0.OooO0Oo.OooO0O0, o0000o.OooO00o.OooO0OO));
            }
        } catch (Exception unused) {
            o0o0oooOooO00o = null;
        }
        OooO00o(o0o0oooOooO00o, o0000o, oooO00o.OooO0O0);
    }

    private void OooO00o(o0O0ooO o0o0ooo, o0000O o0000o, o000O00 o000o00) {
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO0OO oooO0OO = new OooO0OO(o0000o, o000o00, o0o0ooo);
        if (this.OooO0o.get() == null) {
            return;
        }
        ErrorInfo errorInfoOooO00o = OooO00o(o0000o.OooO00o, this.OooO0O0);
        if (errorInfoOooO00o != null) {
            oooO0OO.onNoAdError(errorInfoOooO00o);
            return;
        }
        if (!OooO00o(this.OooO0O0, o0000o.OooO00o)) {
            oooO0OO.onNoAdError(new ErrorInfo(o0O0o.OoooO, o0O0o.OoooOO0));
            return;
        }
        if (o0o0ooo == null) {
            ErrorInfo errorInfo = new ErrorInfo(o0O0o.o000oOoO, o0O0o.OoooOOO);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo);
            oooO0OO.onNoAdError(errorInfo);
        } else {
            if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo)) {
                BaseUtils.runInMainThread(new OooO0o(o0000o, o0o0ooo, oooO0OO));
                return;
            }
            ErrorInfo errorInfo2 = new ErrorInfo(o0O0o.OoooOoO, o0O0o.OoooOoo);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo2);
            oooO0OO.onNoAdError(errorInfo2);
        }
    }
}
