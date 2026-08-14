package com.ubixnow.ooooo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: SplashAdLoadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00000 extends o000O0Oo {
    private o00000OO OooO;
    private o00000O OooO0oO;
    private UMNCustomSplashAdapter OooO0oo;
    private Handler OooOO0;
    private boolean OooOO0O;
    private Runnable OooOO0o;

    /* JADX INFO: compiled from: SplashAdLoadManager.java */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oO00o00O.OooO0O0("------adShowTask run");
            if (o00000.this.OooO == null || o00000.this.OooOO0O) {
                return;
            }
            ErrorInfo errorInfo = new ErrorInfo(oO00o00.ubix_splash_show_error, oO00o00.ubix_splash_show_error_msg);
            errorInfo.setInfo((Object) o00000.this.OooO0Oo.OooOO0O);
            o00000.this.OooO.onShowError(errorInfo);
        }
    }

    public o00000(Context context, BaseDevConfig baseDevConfig) {
        super(context, baseDevConfig);
        this.OooOO0O = false;
        this.OooOO0o = new OooO00o();
    }

    public void OooO0o() {
        this.OooO0O0 = null;
        UMNCustomSplashAdapter uMNCustomSplashAdapter = this.OooO0oo;
        if (uMNCustomSplashAdapter != null) {
            uMNCustomSplashAdapter.destory();
        }
        if (this.OooOO0 != null) {
            this.OooOO0 = null;
        }
        super.OooO0OO();
    }

    public boolean OooO0oO() {
        o000O00O o000o00o;
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 == null || (o000o00o = o000o0.OooOO0O) == null) {
            return false;
        }
        return ((UMNCustomSplashAdapter) o000o00o.getAbsBaseAdapter()).isValid();
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public oo0o0O0 OooO00o(Context context) {
        if (this.OooO0oO == null) {
            this.OooO0oO = new o00000O(context);
        }
        return this.OooO0oO;
    }

    public void OooO0O0(boolean z) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("------removeAdShowTask  ");
            sb.append(this.OooOO0 != null);
            oO00o00O.OooO0O0(sb.toString());
            this.OooOO0O = z;
            Handler handler = this.OooOO0;
            if (handler != null) {
                handler.removeCallbacks(this.OooOO0o);
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0("------removeAdShowTask e: " + e.getMessage());
        }
    }

    public o000O0 OooO00o(UMNEcpmInfo uMNEcpmInfo) {
        o000O0 o000o0OooO00o = OooO00o("1");
        o000o0OooO00o.OooOOoo = uMNEcpmInfo;
        OooO0O0("1");
        return o000o0OooO00o;
    }

    public o000O00O OooO00o(ErrorInfo errorInfo) {
        o00000O o00000o = this.OooO0oO;
        if (o00000o != null) {
            return o00000o.OooO00o(this.OooO0Oo, errorInfo, true);
        }
        return null;
    }

    public void OooO00o(o000O00 o000o00) {
        o000O0 o000o0 = this.OooO0Oo;
        o000o0.OooO0Oo.OooO0OO = 2;
        o000o0.OooOOo0 = o000o00;
        int iOooO00o = oO00OOOo.OooO00o(this.OooO0Oo.OooO0Oo.OooO00o.slotId + o0OO000.o000000O.OooOO0o, 0);
        BaseDevConfig baseDevConfig = this.OooO0Oo.OooO0Oo.OooO00o;
        o000o00.startCountDown(iOooO00o, baseDevConfig != null ? baseDevConfig.timeout : 0);
        super.OooO0O0();
    }

    public void OooO00o(ViewGroup viewGroup, o00000OO o00000oo) {
        String str;
        o000O00O o000o00o = this.OooO0Oo.OooOO0O;
        if (o000o00o != null) {
            this.OooO = o00000oo;
            o000O0o o000o0o = o000o00o.getBaseAdConfig().OooOOOO;
            if (o000o0o == null) {
                str = "";
            } else {
                long j = o000o0o.Oooo0oo;
                if (j < 1000) {
                    j = 5000;
                }
                OooO00o(j);
                str = o000o0o.Oooo0oO;
            }
            o00O0O0 o00o0o0OooO00o = this.OooO0oO.OooO00o(viewGroup, str);
            this.OooO0oo = (UMNCustomSplashAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter();
            if (o00o0o0OooO00o == null) {
                ((UMNCustomSplashAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter()).internalShow(viewGroup, o00000oo);
                return;
            } else {
                ((UMNCustomSplashAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter()).internalShow(o00o0o0OooO00o, o00000oo);
                return;
            }
        }
        if (o00000oo != null) {
            ErrorInfo errorInfo = new ErrorInfo(oO00o00.ubix_cantShowSplash, oO00o00.ubix_cantShowSplash_msg);
            errorInfo.setInfo((Object) this.OooO0Oo.OooOO0O);
            o00000oo.onShowError(errorInfo);
        }
        oO00o00O.OooO0O0("开屏广告未找到可以展示的广告");
    }

    public void OooO00o(long j) {
        try {
            if (this.OooOO0 == null) {
                oO00o00O.OooO0O0("------startHandlerForAdShow  " + j);
                this.OooOO0 = new Handler(Looper.getMainLooper());
            }
            this.OooOO0.postDelayed(this.OooOO0o, j);
        } catch (Exception unused) {
        }
    }
}
