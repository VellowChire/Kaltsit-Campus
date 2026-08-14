package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseAdManager.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000O0Oo {
    public BaseDevConfig OooO00o;
    public Context OooO0O0;
    public oo0o0O0 OooO0OO;
    public o000O0 OooO0Oo;
    private final o0O0o0 OooO0o = new OooO0OO();
    public C23653o0 OooO0o0;

    /* JADX INFO: compiled from: BaseAdManager.java */
    public class OooO00o implements o0O0o0 {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(o000O0 o000o0) {
            o000O0Oo o000o0oo = o000O0Oo.this;
            o000o0oo.OooO0OO.OooO0O0(o000o0oo.OooO0Oo);
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(oO0OOO00 oo0ooo00) {
            o000O0Oo.this.OooO0Oo.OooOOo0.onCallbackNoAdError(new ErrorInfo(oo0ooo00.code, oo0ooo00.msg));
        }
    }

    /* JADX INFO: compiled from: BaseAdManager.java */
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

    /* JADX INFO: compiled from: BaseAdManager.java */
    public class OooO0OO implements o0O0o0 {

        /* JADX INFO: compiled from: BaseAdManager.java */
        public class OooO00o implements Runnable {
            public final /* synthetic */ o000O0 OooO00o;

            public OooO00o(o000O0 o000o0) {
                this.OooO00o = o000o0;
            }

            @Override // java.lang.Runnable
            public void run() {
                o000O0Oo.this.OooO0OO.OooO0O0(this.OooO00o);
            }
        }

        public OooO0OO() {
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(o000O0 o000o0) {
            BaseUtils.runInMainThread(new OooO00o(o000o0));
        }

        @Override // com.ubixnow.ooooo.o0O0o0
        public void OooO00o(oO0OOO00 oo0ooo00) {
            o000O0 o000o0 = o000O0Oo.this.OooO0Oo;
            if (o000o0 == null || o000o0.OooOOo0 == null) {
                return;
            }
            oO00o00O.OooO0O0("---请求失败：msg" + oo0ooo00.msg);
            o000O0Oo.this.OooO0Oo.OooOOo0.onCallbackNoAdError(new ErrorInfo(oo0ooo00.code, oo0ooo00.msg, oo0ooo00.platFormCode, oo0ooo00.platFormMsg));
        }
    }

    public o000O0Oo(Context context, BaseDevConfig baseDevConfig) {
        this.OooO00o = baseDevConfig;
        this.OooO0O0 = context.getApplicationContext();
        this.OooO0OO = OooO00o(context);
    }

    private void OooO0Oo() {
        if (System.currentTimeMillis() - o0O00o00.OooO0OO > o0OO000.o000oOoO.OooO0oO * 1000) {
            new o0O00o00(UMNAdManager.getInstance().mConfig).OooO0O0();
        }
    }

    public o000O0 OooO00o(String str) {
        o000O0 o000o0 = new o000O0();
        this.OooO0Oo = o000o0;
        if (this.OooO0O0 != null) {
            o000o0.OooOO0o = this.OooO0O0.hashCode() + "";
        }
        o000O0 o000o02 = this.OooO0Oo;
        o000 o000Var = o000o02.OooO0Oo;
        o000Var.OooO00o = this.OooO00o;
        o000Var.OooO0O0 = str;
        o000Var.OooO0OO = 2;
        return o000o02;
    }

    public abstract oo0o0O0 OooO00o(Context context);

    public void OooO0O0() {
        this.OooO0o0.OooOo.OooO00o = SystemClock.elapsedRealtime();
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 != null && o000o0.OooOOOO == 2 && !TextUtils.isEmpty(o000o0.OooOOO)) {
            try {
                o0OO0o00 o0oo0o00OooO0o = o0OO000o.OooO0o(new JSONObject(this.OooO0Oo.OooOOO).optString("message"));
                if (o0oo0o00OooO0o != null && o0oo0o00OooO0o.OooO0OO.equals(this.OooO0Oo.OooO00o)) {
                    oO00o00O.OooO0O0("---", "load cached server bidding ad!");
                    this.OooO0OO.OooO0O0(this.OooO0Oo);
                    return;
                }
            } catch (Exception unused) {
            }
        }
        oO00o00O.OooO0O0("---", "load ad!");
        o0oOo0O0 o0ooo0o0 = new o0oOo0O0();
        if (TextUtils.isEmpty(oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooO + this.OooO0Oo.OooO0Oo.OooO00o.slotId))) {
            if (!"1".equals(oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooo + this.OooO0Oo.OooO0Oo.OooO00o.slotId))) {
                o0OO o0ooOooO00o = o0OO000o.OooO00o(this.OooO0Oo.OooO0Oo.OooO00o.slotId, UMNAdManager.localStrategyPath, o0000O0O.OooO00o + ".ubix");
                if (o0ooOooO00o != null) {
                    o000O0 o000o02 = this.OooO0Oo;
                    o000o02.OooOOo.OooOOo = 3;
                    o0ooo0o0.OooO00o(o000o02, o0ooOooO00o, true, (o0O0o0) new OooO00o());
                    o0ooo0o0.OooO0OO(this.OooO0Oo, new OooO0O0());
                    return;
                }
            }
        }
        OooO0Oo();
        o0ooo0o0.OooO0O0(this.OooO0Oo, this.OooO0o);
    }

    public void OooO0OO() {
        this.OooO0O0 = null;
        this.OooO0Oo.OooOo00.clear();
    }

    public void OooO0o0() {
        this.OooO0Oo.OooO0o0 = true;
    }

    public o000O0 OooO00o() {
        return this.OooO0Oo;
    }

    public void OooO00o(boolean z) {
        try {
            o000O0 o000o0 = this.OooO0Oo;
            if (o000o0 != null) {
                for (o00O00OO o00o00oo : o000o0.OooOo00) {
                    if (z) {
                        o00o00oo.OooO0O0(this.OooO0Oo.OooO00o);
                    } else {
                        o00o00oo.OooO00o(this.OooO0Oo.OooO00o);
                    }
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO0O0(String str) {
        String str2;
        try {
            C23662w.OooOOo0();
            C23653o0 c23653o0 = new C23653o0();
            this.OooO0o0 = c23653o0;
            o000O0 o000o0 = this.OooO0Oo;
            c23653o0.OooO0oO = o000o0.OooO00o;
            c23653o0.OooO0O0 = str;
            c23653o0.OooO0OO = o000o0.OooO0Oo.OooO0OO;
            c23653o0.OooOo.OooO00o = SystemClock.elapsedRealtime();
            BaseDevConfig baseDevConfig = this.OooO0Oo.OooO0Oo.OooO00o;
            if (baseDevConfig != null && (str2 = baseDevConfig.slotId) != null) {
                this.OooO0o0.OooO00o = str2;
            }
            if (baseDevConfig != null) {
                this.OooO0o0.OooO = oO00OOOo.OooO00o(this.OooO0Oo.OooO0Oo.OooO00o.slotId + o0OO000.o000000O.OooOO0o, 3000);
            }
            this.OooO0Oo.OooOOo = this.OooO0o0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
