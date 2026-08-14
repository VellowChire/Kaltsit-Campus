package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.api.getTokenStatusListener;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import com.ubixnow.utils.monitor.data.UbixDataContentProvider;
import java.util.HashMap;

/* JADX INFO: compiled from: AbsCommonAd.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000Oo0 {

    /* JADX INFO: renamed from: ad */
    public o000O0 f73785ad;
    public o000O0Oo baseAdManager;
    public BaseDevConfig devConfig;
    private UMNEcpmInfo ecpmInfo = new UMNEcpmInfo();
    private boolean isLoad = false;
    public boolean isShow = false;

    /* JADX INFO: compiled from: AbsCommonAd.java */
    public class OooO00o implements o0O0o0 {
        public final /* synthetic */ getTokenStatusListener OooO00o;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.o000Oo0$OooO00o$OooO00o, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbsCommonAd.java */
        public class C26319OooO00o implements OooO0OO {
            public final /* synthetic */ o000O0 OooO00o;

            public C26319OooO00o(o000O0 o000o0) {
                this.OooO00o = o000o0;
            }

            @Override // com.ubixnow.ooooo.o000Oo0.OooO0OO
            public void OooO00o(ErrorInfo errorInfo) {
                o0oOOo.OooO00o(o0O0o.o00OOO0O, o0oOOo.OooO00o(this.OooO00o.OooOOo, o0O0o.o00O0O00, o0O0o.o00O0O0));
                OooO00o.this.OooO00o.onError(new UMNError(o0O0o.o00O0O00, o0O0o.o00O0O0, errorInfo.code, errorInfo.msg));
            }

            @Override // com.ubixnow.ooooo.o000Oo0.OooO0OO
            public void onSucc(String str) {
                o0oOOo.OooO00o(o0O0o.o0o0Oo, o0oOOo.OooO0O0(this.OooO00o.OooOOo, o0O0o.o00O0, ""));
                OooO00o.this.OooO00o.onSucc(str);
            }
        }

        public OooO00o(getTokenStatusListener gettokenstatuslistener) {
            this.OooO00o = gettokenstatuslistener;
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(o000O0 o000o0) {
            o000Oo0.this.baseAdManager.OooO00o(BaseUtils.getContext()).OooO00o(o000o0, new C26319OooO00o(o000o0));
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(oO0OOO00 oo0ooo00) {
            if (oo0ooo00.code.equals(o0O0o.Oooo)) {
                o0oOOo.OooO00o(o0O0o.o00OOO0O, o0oOOo.OooO00o(o000Oo0.this.f73785ad.OooOOo, o0O0o.oo0oOO0, "sdk接入类型不一致"));
                this.OooO00o.onError(new UMNError(o0O0o.oo0oOO0, "sdk接入类型不一致"));
            } else {
                o0oOOo.OooO00o(o0O0o.o00OOO0O, o0oOOo.OooO00o(o000Oo0.this.f73785ad.OooOOo, o0O0o.o00O0OoO, o0O0o.o00O0Ooo));
                this.OooO00o.onError(new UMNError(o0O0o.o00O0OoO, o0O0o.o00O0Ooo));
            }
        }
    }

    /* JADX INFO: compiled from: AbsCommonAd.java */
    public class OooO0O0 implements o0O0o0 {
        public OooO0O0() {
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(o000O0 o000o0) {
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(oO0OOO00 oo0ooo00) {
        }
    }

    /* JADX INFO: compiled from: AbsCommonAd.java */
    public interface OooO0OO {
        void OooO00o(ErrorInfo errorInfo);

        void onSucc(String str);
    }

    public UMNError checkParams() {
        if (o0OO000.o000oOoO.OooO00o != 0) {
            return new UMNError(o0O0o.o00O0O0O, "SDK开关关闭");
        }
        if (TextUtils.isEmpty(this.devConfig.slotId)) {
            return new UMNError(o0O0o.o00O0OO0, "广告位不应为空");
        }
        if (UMNAdManager.isInit) {
            return null;
        }
        return new UMNError(o0O0o.o00O0OO, "聚合SDK未初始化");
    }

    public void getBiddingToken(getTokenStatusListener gettokenstatuslistener) {
        if (SystemClock.elapsedRealtime() - UbixDataContentProvider.OooO0O0 > 6000) {
            this.f73785ad.OooOOo.OooOo00 = 1;
        } else {
            this.f73785ad.OooOOo.OooOo00 = 2;
        }
        this.f73785ad.OooOOo.OooOo.OooO0oo = SystemClock.elapsedRealtime();
        o000O0 o000o0 = this.f73785ad;
        C23653o0 c23653o0 = o000o0.OooOOo;
        c23653o0.OooOOo0 = 2;
        o000o0.OooOOOO = 2;
        o0oOOo.OooO00o(o0O0o.o00OOO0, o0oOOo.OooO00o(c23653o0));
        UMNError uMNErrorCheckParams = checkParams();
        if (uMNErrorCheckParams != null) {
            o0oOOo.OooO00o(o0O0o.o00OOO0O, o0oOOo.OooO00o(this.f73785ad.OooOOo, uMNErrorCheckParams.code, uMNErrorCheckParams.msg));
            gettokenstatuslistener.onError(uMNErrorCheckParams);
            return;
        }
        o0oOo0O0 o0ooo0o0 = new o0oOo0O0();
        o0OO o0ooOooO00o = o0ooo0o0.OooO00o(this.devConfig.slotId);
        if (o0ooOooO00o == null) {
            if (!"1".equals(oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooo + this.devConfig.slotId))) {
                o0ooOooO00o = o0OO000o.OooO00o(this.devConfig.slotId, UMNAdManager.localStrategyPath, o0000O0O.OooO00o + ".ubix");
                if (o0ooOooO00o != null) {
                    oO00o00O.OooO0O0("---server-bidding", "use pre strategy！");
                    this.f73785ad.OooOOo.OooOOo = 3;
                }
            }
            C23653o0 c23653o02 = this.f73785ad.OooOOo;
            c23653o02.OooOOo = 0;
            o0oOOo.OooO00o(o0O0o.OooOoo0, o0oOOo.OooO0OO(c23653o02, o0O0o.Oooo0oO, o0O0o.Oooo0oo));
            o0oOOo.OooO00o(o0O0o.o00OOO0O, o0oOOo.OooO00o(this.f73785ad.OooOOo, o0O0o.o00O0OOo, o0O0o.o00O0Oo0));
            gettokenstatuslistener.onError(new UMNError(o0O0o.o00O0OOo, o0O0o.o00O0Oo0));
            updateStrategy(o0ooo0o0);
            return;
        }
        oO00o00O.OooO0O0("---server-bidding", "use online strategy！");
        this.f73785ad.OooOOo.OooOOo = 1;
        o0ooo0o0.OooO00o(this.f73785ad, o0ooOooO00o, true, (o0O0o0) new OooO00o(gettokenstatuslistener));
        updateStrategy(o0ooo0o0);
    }

    public UMNEcpmInfo getEcpmInfo() {
        return this.ecpmInfo;
    }

    public String getRequestId() {
        o000O0 o000o0 = this.f73785ad;
        return o000o0 != null ? o000o0.OooO00o : "";
    }

    public String[] isCanLoadAd(C23653o0 c23653o0) {
        requestStart(c23653o0);
        String[] strArr = new String[2];
        if (this.isLoad) {
            oO00o00O.OooO0O0("一个广告对象只能请求一次");
            strArr[0] = o0O0o.OooOOo0;
            strArr[1] = o0O0o.OooOOo;
        } else if (TextUtils.isEmpty(c23653o0.OooO00o)) {
            oO00o00O.OooO0O0("广告位为空");
            strArr[0] = o0O0o.OooOo0;
            strArr[1] = "广告位不应为空";
        } else if (!UMNAdManager.isInit) {
            oO00o00O.OooO0O0("加载广告前请,请先初始化SDK");
            strArr[0] = o0O0o.OooOo0o;
            strArr[1] = "聚合SDK未初始化";
        } else if (o0OO000.o000oOoO.OooO00o != 0) {
            strArr[0] = o0O0o.OooOOoo;
            strArr[1] = o0O0o.o0000OOO;
        }
        if (TextUtils.isEmpty(strArr[0])) {
            this.isLoad = true;
            return null;
        }
        HashMap map = new HashMap();
        map.put(o0O0o.o000o000, strArr[0]);
        map.put(o0O0o.o000OOo0, c23653o0.OooO0oO);
        map.put(o0O0o.o0OoO0o, c23653o0.OooO00o);
        map.put("ad_type", c23653o0.OooO0O0);
        map.put(o0O0o.o000o0O0, strArr[1]);
        if (c23653o0.OooOo00 > 0) {
            map.put(o0O0o.o00OoOoO, c23653o0.OooOo00 + "");
        }
        if (!o0O0o.OooOo0o.equals(strArr[0])) {
            o0oOOo.OooO00o(o0O0o.OooOOO, map);
        }
        return strArr;
    }

    public void requestStart(C23653o0 c23653o0) {
        if (c23653o0.OooOOo0 != 2) {
            o0oOOo.OooO00o(o0O0o.OooOO0o, o0oOOo.OooO0Oo(c23653o0, o0O0o.OooOOO0));
        }
    }

    public void setBiddingToken(String str) {
        o000O0 o000o0 = this.f73785ad;
        if (o000o0 != null) {
            o000o0.OooOOo.OooOOo0 = 2;
            o000o0.OooOOOO = 2;
            o000o0.OooOOO = str;
        }
    }

    public void updateStrategy(o0oOo0O0 o0ooo0o0) {
        o0ooo0o0.OooO0OO(this.f73785ad, new OooO0O0());
    }
}
