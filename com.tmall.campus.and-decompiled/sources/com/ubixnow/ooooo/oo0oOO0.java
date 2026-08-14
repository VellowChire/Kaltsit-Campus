package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O000;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: FallbackSourceControl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo0oOO0 extends o00O0OO0 {
    public WeakReference<Context> OooO0o;
    private String OooO0o0 = "----ubix_in_fallbackControl:";

    /* JADX INFO: compiled from: FallbackSourceControl.java */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oo0oOO0.this.OooO00o();
        }
    }

    /* JADX INFO: compiled from: FallbackSourceControl.java */
    public class OooO0O0 extends o000O00 {
        public final /* synthetic */ o0000O OooO00o;
        public final /* synthetic */ o0O0ooO OooO0O0;

        public OooO0O0(o0000O o0000o, o0O0ooO o0o0ooo) {
            this.OooO00o = o0000o;
            this.OooO0O0 = o0o0ooo;
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdCacheSuccess(o000O00O o000o00o) {
            oO00o00O.OooO0O0(oo0oOO0.this.OooO0o0, oO00o00O.OooO0OO("g5") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0 + oO00o00O.OooO0OO("k8") + o000o00o.getBaseAdConfig().OooO00o.OooO0OO);
            oo0oOO0 oo0ooo0 = oo0oOO0.this;
            oo0ooo0.OooO00o(oo0ooo0.OooO0O0, this.OooO00o, o000o00o);
            int i = o000o00o.checkMaterialStatus;
            if (i == 3) {
                oo0oOO0 oo0ooo02 = oo0oOO0.this;
                oo0ooo02.OooO00o(oo0ooo02.OooO0O0, o000o00o, o0O0o.o000000o);
            } else if (i == 5) {
                oo0oOO0 oo0ooo03 = oo0oOO0.this;
                oo0ooo03.OooO00o(oo0ooo03.OooO0O0, o000o00o, o0O0o.o000000);
            } else if (i == 6) {
                oo0oOO0 oo0ooo04 = oo0oOO0.this;
                oo0ooo04.OooO00o(oo0ooo04.OooO0O0, o000o00o, o0O0o.o000000O);
            } else if (i == 7) {
                oo0oOO0 oo0ooo05 = oo0oOO0.this;
                oo0ooo05.OooO00o(oo0ooo05.OooO0O0, o000o00o, o0O0o.o00000);
            } else if (i > 0 && !o000o00o.isMaterialTypeVideo) {
                oo0oOO0 oo0ooo06 = oo0oOO0.this;
                oo0ooo06.OooO00o(oo0ooo06.OooO0O0, o000o00o, o0O0o.oo0o0Oo);
            } else if (o000o00o.nativeException == 3) {
                oo0oOO0 oo0ooo07 = oo0oOO0.this;
                oo0ooo07.OooO00o(oo0ooo07.OooO0O0, o000o00o, o0O0o.o000OOo);
            }
            int i2 = o000o00o.checkMaterialStatus;
            if (i2 == 1) {
                oo0oOO0 oo0ooo08 = oo0oOO0.this;
                oo0ooo08.OooO00o(oo0ooo08.OooO0o0, "【过滤原因】 素材审核中");
                return;
            }
            if (i2 == 2) {
                oo0oOO0 oo0ooo09 = oo0oOO0.this;
                oo0ooo09.OooO00o(oo0ooo09.OooO0o0, "【过滤原因】 开启审核，视频直接过滤");
                return;
            }
            if (i2 == 3) {
                oo0oOO0 oo0ooo010 = oo0oOO0.this;
                oo0ooo010.OooO00o(oo0ooo010.OooO0o0, "【过滤原因】 素材审核接口异常");
                return;
            }
            if (i2 == 4) {
                oo0oOO0 oo0ooo011 = oo0oOO0.this;
                oo0ooo011.OooO00o(oo0ooo011.OooO0o0, "【过滤原因】 审核拒绝 未通过");
                return;
            }
            if (i2 == 5) {
                oo0oOO0 oo0ooo012 = oo0oOO0.this;
                oo0ooo012.OooO00o(oo0ooo012.OooO0o0, "【过滤原因】 isReady false");
                return;
            }
            if (i2 == 6) {
                oo0oOO0 oo0ooo013 = oo0oOO0.this;
                oo0ooo013.OooO00o(oo0ooo013.OooO0o0, "【过滤原因】 try catch 到 Exception");
                return;
            }
            if (i2 == 7) {
                oo0oOO0 oo0ooo014 = oo0oOO0.this;
                oo0ooo014.OooO00o(oo0ooo014.OooO0o0, "【过滤原因】 素材物料有问题");
                return;
            }
            int i3 = o000o00o.nativeException;
            if (i3 == 1) {
                oo0oOO0 oo0ooo015 = oo0oOO0.this;
                oo0ooo015.OooO00o(oo0ooo015.OooO0o0, "【过滤原因】  信息流被全部底价过滤");
                return;
            }
            if (i3 == 2) {
                oo0oOO0 oo0ooo016 = oo0oOO0.this;
                oo0ooo016.OooO00o(oo0ooo016.OooO0o0, "【过滤原因】 发生未知异常导致广告被过滤了");
                return;
            }
            if (i3 == 3) {
                oo0oOO0 oo0ooo017 = oo0oOO0.this;
                oo0ooo017.OooO00o(oo0ooo017.OooO0o0, "【过滤原因】 渲染方式不匹配导致广告被过滤了");
                return;
            }
            if (o0oO0Ooo.OooO0O0 != 1 && i2 == 0) {
                oo0oOO0 oo0ooo018 = oo0oOO0.this;
                oo0ooo018.OooO0OO(oo0ooo018.OooO0O0, o000o00o);
            }
            oo0oOO0 oo0ooo019 = oo0oOO0.this;
            if (!oo0ooo019.OooO0O0.OooO0OO.OooOO0o) {
                this.OooO0O0.destory();
                return;
            }
            oO00o00O.OooO0O0(oo0ooo019.OooO0o0, oO00o00O.OooO0OO("g7") + o000o00o.checkMaterialStatus + "");
            ConcurrentHashMap<String, oo00o> concurrentHashMap = oo0oOO0.this.OooO0O0.OooO0OO.OooOO0;
            String str = oo0oOO0.this.OooO0O0.OooO0OO.OooOO0O + o000o00o.getBaseAdConfig().OooO00o.OooO0o0;
            oo0oOO0 oo0ooo020 = oo0oOO0.this;
            concurrentHashMap.put(str, oo0ooo020.OooO00o(oo0ooo020.OooO0O0, this.OooO0O0));
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdDataLoaded(o000O00O o000o00o) {
            oO00o00O.OooO0O0(oo0oOO0.this.OooO0o0, oo0oOO0.this.OooO0o0 + oO00o00O.OooO0OO("g4") + o000o00o.getBaseAdConfig().OooO00o.OooO0o0);
            oo0oOO0 oo0ooo0 = oo0oOO0.this;
            oo0ooo0.OooO0O0(oo0ooo0.OooO0O0, o000o00o);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onAdRenderFail(ErrorInfo errorInfo) {
            oo0oOO0 oo0ooo0 = oo0oOO0.this;
            oo0ooo0.OooO00o(oo0ooo0.OooO0o0, "【wfAdSource】 onAdRenderFail: " + errorInfo.msg);
            oo0oOO0 oo0ooo02 = oo0oOO0.this;
            oo0ooo02.OooO00o(oo0ooo02.OooO0O0, this.OooO00o, errorInfo);
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onNoAdError(ErrorInfo errorInfo) {
            if (!o0O0o.OoooO.equals(errorInfo.code) && !o0O0o.o000oOoO.equals(errorInfo.code) && !o0O0o.OoooOOo.equals(errorInfo.code) && !o0O0o.OoooOoO.equals(errorInfo.code) && !"500041".equals(errorInfo.code)) {
                oo0oOO0 oo0ooo0 = oo0oOO0.this;
                oo0ooo0.OooO0O0(oo0ooo0.OooO0O0, this.OooO00o, errorInfo);
            }
            oo0oOO0 oo0ooo02 = oo0oOO0.this;
            oo0ooo02.OooO00o(oo0ooo02.OooO0o0, "【requestAdSource】 onNoAdError:" + errorInfo.toString());
        }

        @Override // com.ubixnow.ooooo.o000O00
        public void onTimeout() {
        }
    }

    /* JADX INFO: compiled from: FallbackSourceControl.java */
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
            oO00o00O.OooO0O0(oo0oOO0.this.OooO0o0, oO00o00O.OooO0OO("g10") + o0OO000.o0OO00O.OooO00o(this.OooO00o.OooO00o.OooO0OO) + " slotId:" + this.OooO00o.OooO00o.OooO0o0);
            o0000O o0000o = this.OooO00o;
            oo0oOO0 oo0ooo0 = oo0oOO0.this;
            o0000o.OooOOO = oo0ooo0.OooO0O0.OooOOo;
            this.OooO0O0.innerLoad(oo0ooo0.OooO0o.get(), this.OooO00o, this.OooO0OO);
        }
    }

    public oo0oOO0(Context context, oo0o0O0 oo0o0o0) {
        this.OooO0o = new WeakReference<>(context);
    }

    public void OooO0O0(o000O0 o000o0) {
        try {
            this.OooO0O0 = o000o0;
            BaseUtils.postDelayed(new OooO00o(), o000o0.OooO0OO.OooOo0);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO00o() {
        if (!OooO00o(this.OooO0O0) && this.OooO0O0.OooO0OO.OooOO0o) {
            OooO00o(this.OooO0o0, "request fallback ad floor.");
            this.OooO0O0.OooOOo.OooOo.OooO0OO.put("fallBackFloor", Long.valueOf(SystemClock.elapsedRealtime()));
            o000O000.OooO00o oooO00o = this.OooO0O0.OooO0OO.OooO0oo;
            if (oooO00o == null) {
                return;
            }
            oO00o00O.OooO0O0(this.OooO0o0, oO00o00O.OooO0OO("g2") + oooO00o.OooO00o.size());
            Iterator<o0000O> it = oooO00o.OooO00o.iterator();
            while (it.hasNext()) {
                OooO00o(oooO00o, it.next());
            }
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
        OooO00o(o0o0oooOooO00o, o0000o);
    }

    private void OooO00o(o0O0ooO o0o0ooo, o0000O o0000o) {
        if (OooO00o(this.OooO0O0)) {
            return;
        }
        OooO0O0 oooO0O0 = new OooO0O0(o0000o, o0o0ooo);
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
