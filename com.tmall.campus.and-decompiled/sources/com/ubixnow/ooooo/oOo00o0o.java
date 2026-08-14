package com.ubixnow.ooooo;

import android.content.Context;
import com.anythink.china.p097a.C4422c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbsUbixDataAPI.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class oOo00o0o implements oOo000Oo {
    public static final String OooO00o = "---埋点";
    public static final String OooO0O0 = null;
    public static String OooO0o;
    public static oOo000o0 OooO0o0;
    public oOo00ooO OooO;
    public Context OooO0oo;
    public boolean OooOO0;
    public oOO00 OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public boolean OooOOOO;
    public oO0O000o OooOOOo;
    public SimpleDateFormat OooOOo;
    public oO0O00 OooOOo0;
    public oO0O0 OooOOoo;
    public List<oOo00o00> OooOo0;
    public List<oO0oO000> OooOo00;
    public static final Map<Context, oO0O00O> OooO0OO = new HashMap();
    public static boolean OooO0Oo = false;
    public static boolean OooO0oO = false;

    /* JADX INFO: compiled from: AbsUbixDataAPI.java */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oOO0000.OooO0OO(oOo00o0o.this.OooO0oo);
        }
    }

    /* JADX INFO: compiled from: AbsUbixDataAPI.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oOO0000.OooO0Oo(oOo00o0o.this.OooO0oo);
        }
    }

    /* JADX INFO: compiled from: AbsUbixDataAPI.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ Runnable OooO00o;

        public OooO0OO(Runnable runnable) {
            this.OooO00o = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            oOo00o0o.this.OooOOOo.OooO0O0(this.OooO00o);
        }
    }

    public oOo00o0o(Context context, oOo000o0 ooo000o0) {
        this.OooOO0o = true;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOOO = false;
        this.OooO0oo = context;
        try {
            String str = context.getPackageName() + ".mediation.now";
            OooO0o0 = ooo000o0.clone();
            this.OooOOOo = oO0O000o.OooO00o();
            this.OooOOo0 = new oO0O00();
            new Thread(this.OooOOo0, oO0O000.OooO00o).start();
            oO0O00oO.OooO0O0();
            OooO00o(OooO0o0.OooO00o, str);
            this.OooOO0O = new oOO00(this.OooO0oo, this.OooOOOO);
            this.OooO = oOo00ooO.OooO00o(this.OooO0oo, (oO0O00O) this);
            OooOOoo();
            oOo0000O.OooO00o();
        } catch (Throwable th) {
            oOo0000O.OooO00o(OooO00o, th.getMessage());
        }
    }

    public static oOo000o0 OooOOO0() {
        return OooO0o0;
    }

    public static boolean OooOOo() {
        return OooOOo0();
    }

    private static boolean OooOOo0() {
        oOo000o0 ooo000o0 = OooO0o0;
        if (ooo000o0 != null) {
            return ooo000o0.OooOO0O;
        }
        oOo0000O.OooO0O0(OooO00o, "SAConfigOptions is null");
        return true;
    }

    private void OooOo00() {
    }

    public void OooO00o(oOo00o00 ooo00o00) {
        try {
            if (this.OooOo0 == null) {
                this.OooOo0 = new ArrayList();
            }
            if (ooo00o00 == null || this.OooOo0.contains(ooo00o00)) {
                return;
            }
            this.OooOo0.add(ooo00o00);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooO0O0(oOo00o00 ooo00o00) {
        try {
            List<oOo00o00> list = this.OooOo0;
            if (list == null || ooo00o00 == null) {
                return;
            }
            list.remove(ooo00o00);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooOO0o() {
        if (OooO0o0.OooO0O0) {
            oO0O00oO.OooO00o();
        }
        oOo000o0 ooo000o0 = OooO0o0;
        if (ooo000o0.OooOO0o) {
            OooO00o(ooo000o0.OooO);
        }
    }

    public Context OooOOO() {
        return this.OooO0oo;
    }

    public oOO00 OooOOOO() {
        return this.OooOO0O;
    }

    public boolean OooOOOo() {
        return this.OooOOO;
    }

    public void OooOOoo() {
        this.OooOOOo.OooO00o(new OooO00o());
    }

    public void OooOo0() {
        this.OooOOOo.OooO00o(new OooO0O0());
    }

    private void OooO0O0(oO0OO00o oo0oo00o, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(str, jSONObject);
        this.OooO.OooO00o(oo0oo00o.OooO00o(), jSONObject2);
    }

    public void OooO00o(String str, JSONObject jSONObject) {
        OooO00o(oO0OO00o.TRACK, str, jSONObject);
    }

    public void OooO00o(oO0OO00o oo0oo00o, String str, JSONObject jSONObject) {
        try {
            OooO0O0(oo0oo00o, str, jSONObject);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooO00o(Runnable runnable) {
        if (!OooO0o0.OooO0oo) {
            this.OooOOOo.OooO00o(new OooO0OO(runnable));
        } else {
            this.OooOOOo.OooO00o(runnable);
        }
    }

    public void OooO00o(String str, String str2) {
        if (OooO0o0 == null) {
            this.OooOO0 = false;
            OooO0o0 = new oOo000o0(str);
        } else {
            this.OooOO0 = true;
        }
        oOo0o0oO.OooO00o(this.OooO0oo, str2);
        this.OooOOOo.OooO00o(OooO0o0.OooO0oo);
        oOo000o0 ooo000o0 = OooO0o0;
        if (ooo000o0.OooOO0o) {
            OooO00o(ooo000o0.OooO);
        }
        oOo0000O.OooO0O0(OooO0o0.OooOO0O);
        OooO00o(str);
        if (OooO0o0.OooO0O0) {
            oO0O00oO.OooO00o();
        }
        oOo000o0 ooo000o02 = OooO0o0;
        if (ooo000o02.OooO0oO == 0) {
            ooo000o02.OooO00o(C4422c.f10210z);
        }
        if (OooO0o0.OooOO0O) {
            this.OooOO0o = false;
            OooO0oO = true;
        }
    }

    public oOo00o0o() {
        this.OooOO0o = true;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOOO = false;
        this.OooO0oo = null;
        this.OooO = null;
    }
}
