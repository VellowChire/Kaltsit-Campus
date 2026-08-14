package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.core.api.UMNConfigUserInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.C23653o0;
import com.ubixnow.ooooo.o000O000;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0OOooO0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerBiddingControl.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OO000 extends o00O0OO0 {
    public WeakReference<Context> OooO0o;
    private o00O OooO0oO;
    private o000O00O OooO0oo;
    private String OooO0o0 = "----ubix_in_server-biddingControl:";
    public ConcurrentHashMap<String, o0O0ooO> OooO = new ConcurrentHashMap<>();
    private final o000O00 OooOO0 = new OooO();

    /* JADX INFO: compiled from: ServerBiddingControl.java */
    public class OooO extends o000O00 {

        /* JADX INFO: compiled from: ServerBiddingControl.java */
        public class OooO00o implements Runnable {
            public final /* synthetic */ ErrorInfo OooO00o;

            public OooO00o(ErrorInfo errorInfo) {
                this.OooO00o = errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                o00OO000.this.OooO0oO.onCallbackNoAdError(this.OooO00o);
            }
        }

        public OooO() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenFail(ErrorInfo errorInfo) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "server bidding 获取token 失败：" + errorInfo.code + TextNode.PADDING_TEXT + errorInfo.msg);
            o00OO000.this.OooO0oO.getTokenFail(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenSucc(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "server bidding 获取token 成功：");
            o00OO000.this.OooO0oO.getTokenSucc(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "bidding请求成功：" + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
            o00OO000.this.OooO0oO.onCallbackAdLoaded(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "bidding请求失败：" + errorInfo.toString());
            BaseUtils.postDelayed(new OooO00o(errorInfo), 5L);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: ServerBiddingControl.java */
    public class OooO00o extends o000O00 {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o000o00o.auctionPrice = (int) o00oo000.OooO0O0.OooOOo.OooOOO0;
            o00oo000.OooOO0.onCallbackAdLoaded(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            o00OO000.this.OooOO0.onCallbackNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
            o00OO000.this.OooOO0.onCallbackNoAdError(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
        }
    }

    /* JADX INFO: compiled from: ServerBiddingControl.java */
    public class OooO0O0 extends o000O00 {
        public final /* synthetic */ AtomicInteger OooO00o;
        public final /* synthetic */ List OooO0O0;

        public OooO0O0(AtomicInteger atomicInteger, List list) {
            this.OooO00o = atomicInteger;
            this.OooO0O0 = list;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenFail(ErrorInfo errorInfo) {
            this.OooO00o.getAndAdd(1);
            int i = this.OooO00o.get();
            o00OO000 o00oo000 = o00OO000.this;
            if (i == o00oo000.OooO0O0.OooO) {
                if (o00oo000.OooO0oo == null) {
                    o00OO000.this.OooOO0.getTokenFail(errorInfo);
                    return;
                }
                o000O00O o000o00o = o00OO000.this.OooO0oo;
                o00OO000 o00oo0002 = o00OO000.this;
                o000o00o.requestToken = o00oo0002.OooO00o((List<o0OOooO0.OooO00o>) this.OooO0O0, o00oo0002.OooO0oo);
                o00OO000.this.OooOO0.getTokenSucc(o00OO000.this.OooO0oo);
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenSucc(o000O00O o000o00o) {
            this.OooO00o.getAndAdd(1);
            oO00o00O.OooO0O0(o00OO000.this.OooO0o0, "platform:" + o000o00o.getBaseAdConfig().OooO00o.OooO0OO + " token:" + o000o00o.getBaseAdConfig().OooOOOo);
            this.OooO0O0.add(o00OO000.this.OooO0O0(o000o00o));
            o00OO000.this.OooO0oo = o000o00o;
            int i = this.OooO00o.get();
            o00OO000 o00oo000 = o00OO000.this;
            if (i == o00oo000.OooO0O0.OooO) {
                o000o00o.requestToken = o00oo000.OooO00o((List<o0OOooO0.OooO00o>) this.OooO0O0, o000o00o);
                o00OO000.this.OooOO0.getTokenSucc(o000o00o);
            }
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: ServerBiddingControl.java */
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
        public void getTokenFail(ErrorInfo errorInfo) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【server-bidding】 getTokenFail: " + errorInfo.code + "  " + errorInfo.msg);
            if (!o0O0o.OoooO.equals(errorInfo.code) && !o0O0o.o000oOoO.equals(errorInfo.code) && !o0O0o.OoooOOo.equals(errorInfo.code) && !o0O0o.OoooOoO.equals(errorInfo.code) && !o0O0o.Ooooo00.equals(errorInfo.code) && !"500041".equals(errorInfo.code)) {
                o00OO000 o00oo0002 = o00OO000.this;
                o00oo0002.OooO00o(o00oo0002.OooO0O0, this.OooO00o.OooO00o, o0O0o.o00OOOo0, errorInfo.code, errorInfo.msg);
            }
            this.OooO0O0.getTokenFail(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void getTokenSucc(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【server-bidding】 getTokenSucc: ");
            o00OO000 o00oo0002 = o00OO000.this;
            o00oo0002.OooO00o(o00oo0002.OooO0O0, this.OooO00o.OooO00o, o0O0o.oOooo0o, o0O0o.o00O0o00, "");
            this.OooO0O0.getTokenSucc(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【requestAdSource】 onAdLoaded: 广告位" + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + "  广告源： " + o000o00o.getBaseAdConfig().OooO00o.OooO0OO + " hashCode： " + o000o00o.hashCode());
            o00OO000.this.OooO0O0.OooOOo.OooOo.OooOO0o = SystemClock.elapsedRealtime();
            o00OO000 o00oo0002 = o00OO000.this;
            o00oo0002.OooO00o(o00oo0002.OooO0O0, o000o00o, o0O0o.o00OOoo, o0O0o.o00OO);
            if (o00OO000.this.OooO00o(o000o00o)) {
                return;
            }
            int i = o000o00o.checkMaterialStatus;
            if (i == 3) {
                o00OO000 o00oo0003 = o00OO000.this;
                o00oo0003.OooO00o(o00oo0003.OooO0O0, o000o00o, o0O0o.o000000o);
            } else if (i == 5) {
                o00OO000 o00oo0004 = o00OO000.this;
                o00oo0004.OooO00o(o00oo0004.OooO0O0, o000o00o, o0O0o.o000000);
            } else if (i == 6) {
                o00OO000 o00oo0005 = o00OO000.this;
                o00oo0005.OooO00o(o00oo0005.OooO0O0, o000o00o, o0O0o.o000000O);
            } else if (i == 7) {
                o00OO000 o00oo0006 = o00OO000.this;
                o00oo0006.OooO00o(o00oo0006.OooO0O0, o000o00o, o0O0o.o00000);
            } else if (i > 0 && !o000o00o.isMaterialTypeVideo) {
                o00OO000 o00oo0007 = o00OO000.this;
                o00oo0007.OooO00o(o00oo0007.OooO0O0, o000o00o, o0O0o.oo0o0Oo);
            } else if (o000o00o.nativeException == 3) {
                o00OO000 o00oo0008 = o00OO000.this;
                o00oo0008.OooO00o(o00oo0008.OooO0O0, o000o00o, o0O0o.o000OOo);
            }
            if (o000o00o.checkMaterialStatus <= 0 && o000o00o.getBaseAdConfig().OooO00o.OooOO0O == 1 && o00OO000.this.OooO0O0.OooO0OO.OooO0OO > o000o00o.getBaseAdConfig().OooO0o) {
                o00OO000 o00oo0009 = o00OO000.this;
                o00oo0009.OooO00o(o00oo0009.OooO0o0, "【requestAdSource】 bidding 底价过滤生效，该广告被过滤 biddingPrice: " + o000o00o.getBaseAdConfig().OooO0o + "floorPrice:  " + o00OO000.this.OooO0O0.OooO0OO.OooO0OO);
                if (o000o00o.checkMaterialStatus == 0) {
                    o00OO000 o00oo00010 = o00OO000.this;
                    o00oo00010.OooO0OO(o00oo00010.OooO0O0, o000o00o);
                }
                o00OO000 o00oo00011 = o00OO000.this;
                o00oo00011.OooO00o(o00oo00011.OooO0O0, o000o00o, o0O0o.o0O0O00);
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_bidding_filter_price, oO00o00.ubix_bidding_filter_price_msg));
                return;
            }
            int i2 = o000o00o.checkMaterialStatus;
            if (i2 == 1) {
                o00OO000 o00oo00012 = o00OO000.this;
                o00oo00012.OooO00o(o00oo00012.OooO0o0, "【过滤原因】 素材审核中");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_material, oO00o00.ubix_img_check_material_msg));
                return;
            }
            if (i2 == 2) {
                o00OO000 o00oo00013 = o00OO000.this;
                o00oo00013.OooO00o(o00oo00013.OooO0o0, "【过滤原因】 开启审核，视频直接过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_video, oO00o00.ubix_img_check_video_msg));
                return;
            }
            if (i2 == 3) {
                o00OO000 o00oo00014 = o00OO000.this;
                o00oo00014.OooO00o(o00oo00014.OooO0o0, "【过滤原因】 素材审核接口异常");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.ubix_img_check_neterror, oO00o00.ubix_img_check_neterror_msg));
                return;
            }
            if (i2 == 4) {
                o00OO000 o00oo00015 = o00OO000.this;
                o00oo00015.OooO00o(o00oo00015.OooO0o0, "【过滤原因】 审核拒绝 未通过");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_img_check_refuse_msg));
                return;
            }
            if (i2 == 5) {
                o00OO000 o00oo00016 = o00OO000.this;
                o00oo00016.OooO00o(o00oo00016.OooO0o0, "【过滤原因】 isReady false");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_isready_false, "isReady false"));
                return;
            }
            if (i2 == 6) {
                o00OO000 o00oo00017 = o00OO000.this;
                o00oo00017.OooO00o(o00oo00017.OooO0o0, "【过滤原因】 try catch 到 Exception");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_exception, oO00o00.material_exception_msg));
                return;
            }
            if (i2 == 7) {
                o00OO000 o00oo00018 = o00OO000.this;
                o00oo00018.OooO00o(o00oo00018.OooO0o0, "【过滤原因】 素材物料有问题");
                this.OooO0O0.onNoAdError(new ErrorInfo(oO00o00.material_problem, "素材物料异常"));
                return;
            }
            int i3 = o000o00o.nativeException;
            if (i3 == 1) {
                o00OO000 o00oo00019 = o00OO000.this;
                o00oo00019.OooO00o(o00oo00019.OooO0o0, "【过滤原因】  信息流被全部底价过滤");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1018", oO00o00.ubix_context_native_filter_error_msg));
                return;
            }
            if (i3 == 2) {
                o00OO000 o00oo00020 = o00OO000.this;
                o00oo00020.OooO00o(o00oo00020.OooO0o0, "【过滤原因】 发生未知异常导致广告被过滤了");
                this.OooO0O0.onNoAdError(new ErrorInfo("-1019", oO00o00.ubix_context_native_exception_error_msg));
                return;
            }
            if (i3 == 3) {
                o00OO000 o00oo00021 = o00OO000.this;
                o00oo00021.OooO00o(o00oo00021.OooO0o0, "【过滤原因】 渲染方式不匹配导致广告被过滤了");
                o000O00 o000o00 = this.OooO0O0;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_TYPE_ERROR;
                o000o00.onNoAdError(new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0()));
                return;
            }
            if (o0oO0Ooo.OooO0O0 != 1 && i2 == 0) {
                o00OO000 o00oo00022 = o00OO000.this;
                o00oo00022.OooO0OO(o00oo00022.OooO0O0, o000o00o);
            }
            o00OO000 o00oo00023 = o00OO000.this;
            if (o00oo00023.OooO0O0.OooO0OO.OooOO0o) {
                o00oo00023.OooO00o(o00oo00023.OooO0o0, "【requestAdSource】---存到实时列表 " + o000o00o.checkMaterialStatus);
                ConcurrentHashMap<String, oo00o> concurrentHashMap = o00OO000.this.OooO0O0.OooO0OO.OooO;
                String str = o00OO000.this.OooO0O0.OooO0OO.OooOO0O + o000o00o.getBaseAdConfig().OooO00o.OooO0o0;
                o00OO000 o00oo00024 = o00OO000.this;
                concurrentHashMap.put(str, o00oo00024.OooO00o(o00oo00024.OooO0O0, this.OooO0OO));
            }
            this.OooO0O0.onAdCacheSuccess(o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【server-bidding】 onAdDataLoaded: 广告位 " + o000o00o.getBaseAdConfig().OooO00o.OooO0o0);
            o00OO000 o00oo0002 = o00OO000.this;
            o00oo0002.OooO00o(o00oo0002.OooO0O0, o000o00o, o0O0o.o00OOOo, o0O0o.o00OO0oo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【server-bidding】 onAdRenderFail: " + errorInfo.msg);
            o00OO000 o00oo0002 = o00OO000.this;
            o00oo0002.OooO00o(o00oo0002.OooO0O0, this.OooO00o, errorInfo, o0O0o.o00OOooO, o0O0o.o00OOO00);
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            if (!o0O0o.OoooO.equals(errorInfo.code) && !o0O0o.o000oOoO.equals(errorInfo.code) && !o0O0o.OoooOOo.equals(errorInfo.code) && !o0O0o.OoooOoO.equals(errorInfo.code) && !o0O0o.Ooooo00.equals(errorInfo.code) && !"500041".equals(errorInfo.code)) {
                o00OO000 o00oo000 = o00OO000.this;
                o00oo000.OooO00o(o00oo000.OooO0O0, this.OooO00o, errorInfo, o0O0o.o00OOOoO, o0O0o.oo0O);
            }
            if (o00OO000.this.OooO00o(errorInfo)) {
                return;
            }
            o00OO000 o00oo0002 = o00OO000.this;
            o00oo0002.OooO00o(o00oo0002.OooO0o0, "【requestAdSource】 onNoAdError:" + errorInfo.toString());
            this.OooO0O0.onNoAdError(errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: ServerBiddingControl.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ o0O0ooO OooO0OO;
        public final /* synthetic */ o000O00 OooO0Oo;

        public OooO0o(o0000O o0000o, boolean z, o0O0ooO o0o0ooo, o000O00 o000o00) {
            this.OooO00o = o0000o;
            this.OooO0O0 = z;
            this.OooO0OO = o0o0ooo;
            this.OooO0Oo = o000o00;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OO000 o00oo000 = o00OO000.this;
            o00oo000.OooO00o(o00oo000.OooO0o0, "【requestAdSource】server bidding准备请求联盟：" + o0OO000.o0OO00O.OooO00o(this.OooO00o.OooO00o.OooO0OO) + " slotId:" + this.OooO00o.OooO00o.OooO0o0);
            o0000O o0000o = this.OooO00o;
            o00OO000 o00oo0002 = o00OO000.this;
            o0000o.OooOOO = o00oo0002.OooO0O0.OooOOo;
            if (!this.OooO0O0) {
                this.OooO0OO.innerLoad(o00oo0002.OooO0o.get(), this.OooO00o, this.OooO0Oo);
                return;
            }
            o00oo0002.OooO.put(o00OO000.this.OooO0O0.OooO00o + this.OooO00o.OooO00o.OooO0o0, this.OooO0OO);
            this.OooO0OO.getBidToken(o00OO000.this.OooO0o.get(), this.OooO00o, this.OooO0Oo);
        }
    }

    public o00OO000(Context context, oo0o0O0 oo0o0o0) {
        this.OooO0o = new WeakReference<>(context);
    }

    public void OooO0OO() {
        this.OooO0O0.OooOOo.OooOo.OooO = SystemClock.elapsedRealtime();
        ErrorInfo errorInfoOooO00o = OooO00o();
        if (errorInfoOooO00o != null) {
            o0oOOo.OooO00o(o0O0o.o00OOOO, o0oOOo.OooO0Oo(this.OooO0O0.OooOOo, errorInfoOooO00o.code, errorInfoOooO00o.msg));
            this.OooOO0.onCallbackNoAdError(errorInfoOooO00o);
        }
    }

    public void OooO0O0(o000O0 o000o0, o00O o00o) {
        try {
            this.OooO0O0 = o000o0;
            this.OooO0oO = o00o;
            this.OooO0oo = null;
            OooO0OO();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO00o(o000O0 o000o0, o00O o00o) {
        try {
            this.OooO0O0 = o000o0;
            this.OooO0oO = o00o;
            this.OooO0oo = null;
            OooO0O0();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO0O0() {
        AtomicInteger atomicInteger = new AtomicInteger();
        ArrayList arrayList = new ArrayList();
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO00o(this.OooO0o0, "请求server bidding 广告层");
        this.OooO0O0.OooOOo.OooOo.OooO0OO.put("biddingFloor", Long.valueOf(SystemClock.elapsedRealtime()));
        o000O000.OooO00o oooO00o = this.OooO0O0.OooO0OO.OooO0oO;
        if (oooO00o == null) {
            return;
        }
        OooO00o(this.OooO0o0, "【server-biddingAdSources】准备请求单元，其中包含个数：" + oooO00o.OooO00o.size());
        oooO00o.OooO0O0 = new OooO0O0(atomicInteger, arrayList);
        Iterator<o0000O> it = oooO00o.OooO00o.iterator();
        while (it.hasNext()) {
            OooO00o(oooO00o, it.next());
        }
    }

    public ErrorInfo OooO00o() {
        try {
            JSONObject jSONObject = new JSONObject(this.OooO0O0.OooOOO);
            String strOptString = jSONObject.optString("message");
            oO00o00O.OooO0Oo(this.OooO0o0, "biddingToken:" + this.OooO0O0.OooOOO);
            String strOptString2 = jSONObject.optString("auction_price");
            o0OO0o00 o0oo0o00OooO0o = o0OO000o.OooO0o(strOptString);
            if (o0oo0o00OooO0o != null) {
                if (!Objects.equals(o0oo0o00OooO0o.OooO, this.OooO0O0.OooO0OO.OooOOoo)) {
                    o0oOOo.OooO00o(o0O0o.o000O0oo, o0oOOo.OooO0o0(this.OooO0O0.OooOOo, o0oo0o00OooO0o.OooO0Oo[0].OooO0Oo + "", o0oo0o00OooO0o.OooO0Oo[0].OooO0OO));
                }
                long j = o0oo0o00OooO0o.OooO0o;
                if (j != 200 && j != 0) {
                    return new ErrorInfo(o0O0o.o00O0oo0, o0O0o.o00O0oo);
                }
                o0OO0O0[] o0oo0o0Arr = o0oo0o00OooO0o.OooO0Oo;
                if (o0oo0o0Arr.length == 0) {
                    return new ErrorInfo(o0O0o.o00O0ooo, o0O0o.o00O);
                }
                try {
                    C23653o0.OooO0O0 oooO0O0 = this.OooO0O0.OooOOo.OooOoO0;
                    o0OO0O0 o0oo0o0 = o0oo0o0Arr[0];
                    oooO0O0.OooO00o = (int) o0oo0o0.OooO0o0;
                    int i = o0oo0o0.OooO0Oo;
                    oooO0O0.OooO0O0 = i;
                    oooO0O0.OooO0OO = o0oo0o0.OooO0OO;
                    oooO0O0.OooO0Oo = o0OO000o.OooO0O0(i);
                    C23653o0 c23653o0 = this.OooO0O0.OooOOo;
                    c23653o0.OooOO0o = (int) o0oo0o00OooO0o.OooO0Oo[0].OooOO0O;
                    try {
                        c23653o0.OooOOO0 = Integer.parseInt(strOptString2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    C23653o0 c23653o02 = this.OooO0O0.OooOOo;
                    long j2 = c23653o02.OooOOO0;
                    if (j2 == 0 || j2 > c23653o02.OooOO0o) {
                        c23653o02.OooOOO0 = c23653o02.OooOO0o;
                        c23653o02.OooOOO = 2;
                    }
                } catch (Exception e2) {
                    oO00o00O.OooO00o(e2);
                }
                if (System.currentTimeMillis() > o0oo0o00OooO0o.OooO0Oo[0].OooO0oo * 1000) {
                    return new ErrorInfo(o0O0o.o00OO000, o0O0o.o00OO00O);
                }
                if (o0OO000.o000oOoO.OooO00o != 0) {
                    return new ErrorInfo(o0O0o.o00OO0OO, o0O0o.o00OO0o0);
                }
                OooO00o oooO00o = new OooO00o();
                o0O0ooO o0o0oooOooO00o = this.OooO.get(this.OooO0O0.OooO00o + o0oo0o00OooO0o.OooO0Oo[0].OooO0OO);
                if (o0o0oooOooO00o == null) {
                    for (o0000O o0000o : this.OooO0O0.OooO0OO.OooO0oO.OooO00o) {
                        if (o0000o.OooO00o.OooO0o0.equals(o0oo0o00OooO0o.OooO0Oo[0].OooO0OO) && (o0o0oooOooO00o = OooO00o(o0000o)) != null) {
                            o0o0oooOooO00o.mBaseAdConfig = o0000o;
                        }
                    }
                }
                if (o0o0oooOooO00o != null) {
                    this.OooO0O0.OooOOo.OooOo.OooO0o0.put(o0o0oooOooO00o.mBaseAdConfig.OooO00o.OooO0Oo + o0o0oooOooO00o.mBaseAdConfig.OooO00o.OooO0o0, Long.valueOf(SystemClock.elapsedRealtime()));
                    this.OooO0O0.OooOOo.OooOo.OooOO0 = SystemClock.elapsedRealtime();
                    oooO00o.startCountDown4Unite(this.OooO0O0.OooO0OO.OooO00o);
                    o0000O o0000o2 = o0o0oooOooO00o.mBaseAdConfig;
                    o0OO0O0 o0oo0o02 = o0oo0o00OooO0o.OooO0Oo[0];
                    o0000o2.OooOOo0 = o0oo0o02.OooO0o;
                    o0000o2.OooOOo = o0oo0o02.OooO0o0;
                    o0oOOo.OooO00o(o0O0o.o00OOOOo, o0oOOo.OooO0Oo(this.OooO0O0.OooOOo, o0O0o.o00OO0o, ""));
                    OooO00o(o0o0oooOooO00o, false, o0o0oooOooO00o.mBaseAdConfig, (o000O00) oooO00o);
                    return null;
                }
                return new ErrorInfo(o0O0o.o00OO00o, o0O0o.o00OO0);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        return new ErrorInfo(o0O0o.o00O0oOO, o0O0o.o00O0oOo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o0OOooO0.OooO00o OooO0O0(o000O00O o000o00o) {
        o0OOooO0.OooO00o oooO00o = new o0OOooO0.OooO00o();
        oooO00o.OooO0OO = o000o00o.getBaseAdConfig().OooO00o.OooO0o0;
        oooO00o.OooO0Oo = o000o00o.getBaseAdConfig().OooO00o.OooO0OO;
        oooO00o.OooO0o0 = o000o00o.getBaseAdConfig().OooO;
        oooO00o.OooO0o = o000o00o.getBaseAdConfig().OooOOOo;
        oooO00o.OooO0oO = o000o00o.getBaseAdConfig().OooO00o.OooO0Oo;
        oooO00o.OooOO0O = o000o00o.getBaseAdConfig().OooO00o.OooOOo;
        oooO00o.OooO0oo = 1;
        oooO00o.OooO = o0OO000o.OooO0O0(o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
        oooO00o.OooOO0 = o000o00o.getBaseAdConfig().OooO00o.OooOO0;
        return oooO00o;
    }

    private void OooO00o(o000O000.OooO00o oooO00o, o0000O o0000o) {
        this.OooO0O0.OooOOo.OooOo.OooOO0O.put(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0, Long.valueOf(SystemClock.elapsedRealtime()));
        OooO00o(OooO00o(o0000o), true, o0000o, oooO00o.OooO0O0);
    }

    private o0O0ooO OooO00o(o0000O o0000o) {
        int iOooO00o = OooO00o(o0000o.OooO00o.OooOOO0);
        if (this.OooO0O0.OooO0Oo.OooO0O0.equals("1") && iOooO00o == 2) {
            return o00.OooO00o(OooO00o("7", o0000o.OooO00o.OooO0OO));
        }
        return o00.OooO00o(OooO00o(this.OooO0O0.OooO0Oo.OooO0O0, o0000o.OooO00o.OooO0OO));
    }

    private void OooO00o(o0O0ooO o0o0ooo, boolean z, o0000O o0000o, o000O00 o000o00) {
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO0OO oooO0OO = new OooO0OO(o0000o, o000o00, o0o0ooo);
        if (this.OooO0o.get() == null) {
            return;
        }
        ErrorInfo errorInfoOooO00o = OooO00o(o0000o.OooO00o, this.OooO0O0);
        if (errorInfoOooO00o != null) {
            if (z) {
                oooO0OO.getTokenFail(errorInfoOooO00o);
                return;
            } else {
                oooO0OO.onNoAdError(errorInfoOooO00o);
                return;
            }
        }
        o0OOOO00 o0oooo00 = o0000o.OooO00o;
        if (o0oooo00.OooOOo0 != 2) {
            ErrorInfo errorInfo = new ErrorInfo(o0O0o.Ooooo00, o0O0o.Ooooo0o);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo);
            if (z) {
                oooO0OO.getTokenFail(errorInfo);
                return;
            } else {
                oooO0OO.onNoAdError(errorInfo);
                return;
            }
        }
        if (!OooO00o(this.OooO0O0, o0oooo00)) {
            ErrorInfo errorInfo2 = new ErrorInfo(o0O0o.OoooO, o0O0o.OoooOO0);
            if (z) {
                oooO0OO.getTokenFail(errorInfo2);
                return;
            } else {
                oooO0OO.onNoAdError(errorInfo2);
                return;
            }
        }
        if (o0o0ooo == null) {
            ErrorInfo errorInfo3 = new ErrorInfo(o0O0o.o000oOoO, o0O0o.OoooOOO);
            OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo3);
            if (z) {
                oooO0OO.getTokenFail(errorInfo3);
                return;
            } else {
                oooO0OO.onNoAdError(errorInfo3);
                return;
            }
        }
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo)) {
            BaseUtils.runInMainThread(new OooO0o(o0000o, z, o0o0ooo, oooO0OO));
            return;
        }
        ErrorInfo errorInfo4 = new ErrorInfo(o0O0o.OoooOoO, o0O0o.OoooOoo);
        OooO00o(this.OooO0O0, o0000o.OooO00o, errorInfo4);
        if (z) {
            oooO0OO.getTokenFail(errorInfo4);
        } else {
            oooO0OO.onNoAdError(errorInfo4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String OooO00o(List<o0OOooO0.OooO00o> list, o000O00O o000o00o) {
        try {
            if (list.size() == 0) {
                return "";
            }
            C23661v c23661vOooO00o = C23661v.OooO00o().OooO00o(true);
            o0OOooO0.OooO0O0 oooO0O0 = new o0OOooO0.OooO0O0();
            oooO0O0.OooO0OO = this.OooO0O0.OooO0O0.appId;
            oooO0O0.OooO0Oo = BaseUtils.getContext().getPackageName();
            oooO0O0.OooO0o0 = c23661vOooO00o.OooOo0O;
            oooO0O0.OooO0o = this.OooO0O0.OooO0O0.channel;
            oooO0O0.OooO0oO = c23661vOooO00o.OooOo;
            o0OOooO0.OooO oooO = new o0OOooO0.OooO();
            UMNConfigUserInfo uMNConfigUserInfo = o0000O0O.OooO0o0;
            if (uMNConfigUserInfo != null) {
                oooO.OooO0o = uMNConfigUserInfo.getAge();
                oooO.OooO0Oo = o0000O0O.OooO0o0.getChannel();
                oooO.OooO0OO = o0000O0O.OooO0o0.getUserId();
                oooO.OooO0oO = o0000O0O.OooO0o0.getGender();
                oooO.OooO0oo = o0000O0O.OooO0o0.getSubScriber();
                oooO.OooO0o0 = o0000O0O.OooO0o0.getSubChannel();
                oooO.OooO = o0000O0O.OooO0o0.getPubSegmentId();
                if (o0000O0O.OooO0o0.getCustomUserInfo() != null && o0000O0O.OooO0o0.getCustomUserInfo().size() > 0) {
                    oooO.OooOO0 = new JSONObject((Map<?, ?>) o0000O0O.OooO0o0.getCustomUserInfo()).toString();
                }
            }
            o0OOooO0.OooO0OO.OooO0O0 oooO0O02 = new o0OOooO0.OooO0OO.OooO0O0();
            oooO0O02.OooO0oO = c23661vOooO00o.OooO0OO;
            oooO0O02.OooO0o = c23661vOooO00o.OooO0O0;
            oooO0O02.OooO0OO = c23661vOooO00o.OooOo0;
            o0OOooO0.OooO0o oooO0o = new o0OOooO0.OooO0o();
            oooO0o.OooO0OO = c23661vOooO00o.OooO0o0;
            oooO0o.OooO0Oo = c23661vOooO00o.OooO0o;
            o0OOooO0.OooO0OO oooO0OO = new o0OOooO0.OooO0OO();
            oooO0OO.OooO0Oo = c23661vOooO00o.OooO0oO;
            oooO0OO.OooO0o0 = c23661vOooO00o.OooO0oo;
            oooO0OO.OooO0o = c23661vOooO00o.OooOO0;
            oooO0OO.OooOoo0 = c23661vOooO00o.OooO;
            oooO0OO.OooO0oO = c23661vOooO00o.OooOO0O;
            oooO0OO.OooO0oo = c23661vOooO00o.OooO0Oo;
            oooO0OO.OooOO0 = c23661vOooO00o.OooOOO;
            oooO0OO.OooO = c23661vOooO00o.OooOOO0;
            oooO0OO.OooOO0O = c23661vOooO00o.OooOOOo;
            oooO0OO.OooOO0o = c23661vOooO00o.OooOOo0;
            oooO0OO.OooOOO0 = oooO0o;
            oooO0OO.OooOOO = c23661vOooO00o.OooOOo;
            oooO0OO.OooOOOO = c23661vOooO00o.OooOOoo;
            oooO0OO.OooOOOo = c23661vOooO00o.OooOo00;
            oooO0OO.OooO0OO = oooO0O02;
            o0OOooO0 o0ooooo0 = new o0OOooO0();
            o0ooooo0.OooO0OO = o0000O0.OooO0O0;
            o0ooooo0.OooO0Oo = oooO0O0;
            o0ooooo0.OooO0o0 = oooO0OO;
            o0ooooo0.OooO0o = System.currentTimeMillis() + "";
            oO0OOo0o oo0ooo0o = o0oO0Ooo.OooO00o;
            if (oo0ooo0o != null && oo0ooo0o.OooO0oO) {
                o0ooooo0.OooO0oo = (String[]) o0000O0O.OooO0OO.toArray(o0ooooo0.OooO0oo);
                oO00o00O.OooO0O0("-----RequestAd ", " mubixInstalledApps: " + o0000O0O.OooO0OO);
            } else {
                oO00o00O.OooO0O0("-----RequestAd ", " 扫包已关闭: ");
            }
            o000O0 o000o0 = this.OooO0O0;
            o0ooooo0.OooO = o000o0.OooO00o;
            o0ooooo0.OooOO0 = oooO;
            o000O000 o000o000 = o000o0.OooO0OO;
            o0ooooo0.OooOO0O = o000o000.OooO0O0;
            o0ooooo0.OooOO0o = o000o000.OooOOo;
            o0ooooo0.OooOOO0 = o000o0.OooO0Oo.OooO00o.slotId;
            o0ooooo0.OooO0oO = (o0OOooO0.OooO00o[]) list.toArray(new o0OOooO0.OooO00o[0]);
            o000O0 o000o02 = this.OooO0O0;
            o0ooooo0.OooOOO = o000o02.OooO0Oo.OooO0O0;
            C23653o0 c23653o0 = o000o02.OooOOo;
            o0ooooo0.OooOOOo = c23653o0.OooOOoo;
            o000O000 o000o0002 = o000o02.OooO0OO;
            o0ooooo0.OooOOOO = o000o0002.OooOOoo;
            o0ooooo0.OooOOo0 = o000o0002.OooOo00;
            o0ooooo0.OooOOo = c23653o0.OooOOo;
            if (o000o00o.getBaseAdConfig().OooOOO.OooOo00 > 0) {
                o0ooooo0.OooOo0 = o000o00o.getBaseAdConfig().OooOOO.OooOo00;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.OooOOo.OooOo0O)) {
                o0ooooo0.OooOOoo = this.OooO0O0.OooOOo.OooOo0O;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.OooOOo.OooOo0o)) {
                o0ooooo0.OooOo00 = this.OooO0O0.OooOOo.OooOo0o;
            }
            return o0OO000o.OooO00o(o0OO000o.OooO0O0(oO0o0o.OooO00o(o0ooooo0)));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return "";
        }
    }
}
