package com.ubixnow.ooooo;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UbixDataAPI.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0O00O extends oOo00o0o {
    public static final String OooOo0O = "1.0.0.0";

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public class OooO implements Runnable {
        public OooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oO0O00O.this.OooO.OooO00o();
        }
    }

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ JSONObject OooO0O0;

        public OooO00o(String str, JSONObject jSONObject) {
            this.OooO00o = str;
            this.OooO0O0 = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            oO0O00O.this.OooO00o(oO0OO00o.TRACK, this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                oO0O00O.this.OooO.OooO0O0();
            } catch (Exception e) {
                oOo0000O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                oO0O00O.this.OooO.OooO0OO();
            } catch (Exception e) {
                oOo0000O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!oOo00o0o.OooO0o0.OooO0oo) {
                oO0O00O.this.OooO0oo.getContentResolver().notifyChange(ooOOO0Oo.OooOO0O().OooO0o(), null);
            }
            oOo00o0o.OooO0o0.OooO0oo = true;
            oO0O00O.this.OooOOOo.OooO00o(true);
            try {
                List<oOo00o00> list = oO0O00O.this.OooOo0;
                if (list != null) {
                    Iterator<oOo00o00> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().OooO00o("enableDataCollect", null);
                    }
                }
            } catch (Exception e) {
                oOo0000O.OooO00o(e);
            }
        }
    }

    /* JADX INFO: compiled from: UbixDataAPI.java */
    public final class OooOO0 {
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 4;
        public static final int OooO0o = 16;
        public static final int OooO0o0 = 8;
        public static final int OooO0oO = 255;

        public OooOO0() {
        }
    }

    public oO0O00O() {
    }

    private static oO0O00O OooOo() {
        Map<Context, oO0O00O> map = oOo00o0o.OooO0OO;
        synchronized (map) {
            try {
                if (map.size() > 0) {
                    Iterator<oO0O00O> it = map.values().iterator();
                    if (it.hasNext()) {
                        return it.next();
                    }
                }
                return new oO0O00o0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static oO0O00O OooOoO() {
        return oOo00o0o.OooOOo() ? new oO0O00o0() : OooOo();
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public int OooO() {
        return oOo00o0o.OooO0o0.OooO0Oo;
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ void OooO00o(oOo00o00 ooo00o00) {
        super.OooO00o(ooo00o00);
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ void OooO0O0(oOo00o00 ooo00o00) {
        super.OooO0O0(ooo00o00);
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public long OooO0OO() {
        return oOo00o0o.OooO0o0.OooO0oO;
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0Oo() {
        flush();
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0o() {
        oO0O00 oo0o00 = this.OooOOo0;
        if (oo0o00 == null || oo0o00.OooO0O0()) {
            return;
        }
        this.OooOOo0.OooO0OO();
        oOo0000O.OooO0O0(oOo00o0o.OooO00o, "Data collection thread has been stopped");
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0o0() {
        this.OooOOOo.OooO00o(new OooO());
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public String OooO0oO() {
        return oOo00o0o.OooO0o;
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public boolean OooO0oo() {
        return this.OooOO0o;
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooOO0() {
        try {
            this.OooO.OooO00o(-1L);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public int OooOO0O() {
        return oOo00o0o.OooO0o0.OooO0OO;
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ Context OooOOO() {
        return super.OooOOO();
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ oOO00 OooOOOO() {
        return super.OooOOOO();
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ boolean OooOOOo() {
        return super.OooOOOo();
    }

    public void OooOo0O() {
        this.OooOOOo.OooO00o(new OooO0OO());
    }

    public int OooOo0o() {
        return oOo00o0o.OooO0o0.OooOO0;
    }

    public String OooOoO0() {
        return "1.0.0.0";
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void flush() {
        this.OooOOOo.OooO00o(new OooO0O0());
    }

    public oO0O00O(Context context, oOo000o0 ooo000o0) {
        super(context, ooo000o0);
    }

    public static void OooO0O0(Context context, oOo000o0 ooo000o0) {
        if (context == null || ooo000o0 == null) {
            throw new NullPointerException("Context、UbixConfigOptions 不可以为 null");
        }
        oO0O00O oo0o00oOooO00o = OooO00o(context, ooo000o0);
        if (oo0o00oOooO00o.OooOO0) {
            return;
        }
        oo0o00oOooO00o.OooOO0o();
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ void OooO00o(String str, JSONObject jSONObject) {
        super.OooO00o(str, jSONObject);
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0OO(int i) {
        oOo00o0o.OooO0o0.OooO0OO(i);
    }

    @Override // com.ubixnow.ooooo.oOo00o0o
    public /* bridge */ /* synthetic */ void OooO00o(Runnable runnable) {
        super.OooO00o(runnable);
    }

    public static oO0O00O OooO00o(Context context) {
        if (oOo00o0o.OooOOo()) {
            return new oO0O00o0();
        }
        if (context == null) {
            return new oO0O00o0();
        }
        Map<Context, oO0O00O> map = oOo00o0o.OooO0OO;
        synchronized (map) {
            try {
                oO0O00O oo0o00o = map.get(context.getApplicationContext());
                if (oo0o00o != null) {
                    return oo0o00o;
                }
                oOo0000O.OooO0O0(oOo00o0o.OooO00o, "The static method sharedInstance(context, serverURL, debugMode) should be called before calling sharedInstance()");
                return new oO0O00o0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0O0(long j) {
        oOo00o0o.OooO0o0.OooO00o(j);
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0O0(int i) {
        oOo00o0o.OooO0o0.OooO0O0(i);
    }

    public void OooO0O0(String str, JSONObject jSONObject) {
        try {
            this.OooOOOo.OooO00o(new OooO00o(str, jSONObject));
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0O0(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("md_event", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        OooO0O0("SDKEvent", jSONObject);
    }

    private static oO0O00O OooO00o(Context context, oOo000o0 ooo000o0) {
        oO0O00O oo0o00o;
        if (context == null) {
            return new oO0O00o0();
        }
        Map<Context, oO0O00O> map = oOo00o0o.OooO0OO;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                oo0o00o = map.get(applicationContext);
                if (oo0o00o == null) {
                    oo0o00o = new oO0O00O(applicationContext, ooo000o0);
                    map.put(applicationContext, oo0o00o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oo0o00o;
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    @Deprecated
    public void OooO0O0() {
        try {
            this.OooOOOo.OooO00o(new OooO0o());
            flush();
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o(boolean z) {
        oOo0000O.OooO0OO(z);
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o(int i) {
        if (i < 0) {
            oOo0000O.OooO0O0(oOo00o0o.OooO00o, "The value of flushBulkSize is invalid");
        }
        oOo00o0o.OooO0o0.OooO00o(i);
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o(oO0O0 oo0o0) {
        this.OooOOoo = oo0o0;
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o(long j) {
        try {
            this.OooO.OooO00o(j);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o() {
        oO0O00 oo0o00 = this.OooOOo0;
        if (oo0o00 == null || oo0o00.OooO0O0()) {
            this.OooOOo0 = new oO0O00();
            new Thread(this.OooOOo0).start();
            oOo0000O.OooO0O0(oOo00o0o.OooO00o, "Data collection thread has been started");
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO00o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                oOo00o0o.OooO0o = str;
                oOo0000O.OooO0O0(oOo00o0o.OooO00o, "Server url is null or empty.");
            } else {
                oOo00o0o.OooO0o = str;
            }
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.oOo000Oo
    public void OooO0O0(boolean z) {
        this.OooOO0o = z;
    }
}
