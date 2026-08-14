package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.col.p094s.C4162bs;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.s */
/* JADX INFO: compiled from: ManifestConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4258s {

    /* JADX INFO: renamed from: a */
    public static C4173cc f8982a;

    /* JADX INFO: renamed from: b */
    public static C4258s f8983b;

    /* JADX INFO: renamed from: c */
    public static Context f8984c;

    /* JADX INFO: renamed from: d */
    public a f8985d;

    /* JADX INFO: renamed from: e */
    public HandlerThread f8986e = new HandlerThread("manifestThread") { // from class: com.amap.api.col.s.s.1
        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            Thread.currentThread().setName("ManifestConfigThread");
            C4173cc c4173ccM6603a = C4248i.m6603a(false);
            C4258s.m6743c(C4258s.f8984c);
            C4162bs.m5934a(C4258s.f8984c, c4173ccM6603a, "11K;001;184;185", new C4162bs.a() { // from class: com.amap.api.col.s.s.1.1
                @Override // com.amap.api.col.p094s.C4162bs.a
                /* JADX INFO: renamed from: a */
                public final void mo5976a(C4162bs.b bVar) {
                    a aVar;
                    JSONObject jSONObject;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObject2;
                    JSONObject jSONObjectOptJSONObject2;
                    Message message = new Message();
                    if (bVar != null) {
                        try {
                            C4162bs.b.a aVar2 = bVar.f8370g;
                            if (aVar2 != null) {
                                message.obj = new C4259t(aVar2.f8374b, aVar2.f8373a);
                            }
                        } catch (Throwable th) {
                            try {
                                C4249j.m6618a(th, "ManifestConfig", "run");
                                if (aVar == null) {
                                    return;
                                }
                            } finally {
                                message.what = 3;
                                if (C4258s.this.f8985d != null) {
                                    C4258s.this.f8985d.sendMessage(message);
                                }
                            }
                        }
                    }
                    if (bVar != null && (jSONObject2 = bVar.f8369f) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("184")) != null) {
                        C4258s.m6745d(jSONObjectOptJSONObject2);
                        C4134ar.m5790a(C4258s.f8984c, "amap_search", "cache_control", jSONObjectOptJSONObject2.toString());
                    }
                    if (bVar != null && (jSONObject = bVar.f8369f) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("185")) != null) {
                        C4258s.m6744c(jSONObjectOptJSONObject);
                        C4134ar.m5790a(C4258s.f8984c, "amap_search", "parm_control", jSONObjectOptJSONObject.toString());
                    }
                    message.what = 3;
                    if (C4258s.this.f8985d == null) {
                    }
                }
            });
            try {
                Thread.sleep(10000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: c */
    public static void m6743c(Context context) {
        try {
            String str = (String) C4134ar.m5791b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                m6745d(new JSONObject(str));
            }
            String str2 = (String) C4134ar.m5791b(context, "amap_search", "parm_control", "");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            m6744c(new JSONObject(str2));
        } catch (Throwable th) {
            C4249j.m6618a(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }

    public C4258s(Context context) {
        f8984c = context;
        f8982a = C4248i.m6603a(false);
        try {
            m6740b();
            this.f8985d = new a(Looper.getMainLooper());
            this.f8986e.start();
        } catch (Throwable th) {
            C4249j.m6618a(th, "ManifestConfig", "ManifestConfig");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6740b() {
        C4124ah.m5723a();
    }

    /* JADX INFO: renamed from: a */
    public static C4258s m6737a(Context context) {
        if (f8983b == null) {
            f8983b = new C4258s(context);
        }
        return f8983b;
    }

    /* JADX INFO: renamed from: c */
    public static void m6744c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zM5948a = C4162bs.m5948a(jSONObject.optString("passAreaAble"), true);
                boolean zM5948a2 = C4162bs.m5948a(jSONObject.optString("truckAble"), true);
                boolean zM5948a3 = C4162bs.m5948a(jSONObject.optString("poiPageAble"), true);
                boolean zM5948a4 = C4162bs.m5948a(jSONObject.optString("rideAble"), true);
                boolean zM5948a5 = C4162bs.m5948a(jSONObject.optString("walkAble"), true);
                boolean zM5948a6 = C4162bs.m5948a(jSONObject.optString("passPointAble"), true);
                boolean zM5948a7 = C4162bs.m5948a(jSONObject.optString("keyWordLenAble"), true);
                int iOptInt = jSONObject.optInt("poiPageMaxSize", 25);
                int iOptInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int iOptInt3 = jSONObject.optInt("walkMaxLength", 100);
                int iOptInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int iOptInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int iOptInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int iOptInt7 = jSONObject.optInt("rideMaxLength", AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
                int iOptInt8 = jSONObject.optInt("passAreaMaxArea", 100000000);
                int iOptInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int iOptInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                C4128al.m5753a().m5761a(zM5948a);
                C4128al.m5753a().m5766c(iOptInt2);
                C4128al.m5753a().m5778i(iOptInt8);
                C4128al.m5753a().m5779j(iOptInt9);
                C4128al.m5753a().m5765b(zM5948a2);
                C4128al.m5753a().m5775g(iOptInt6);
                C4128al.m5753a().m5768c(zM5948a3);
                C4128al.m5753a().m5773f(iOptInt5);
                C4128al.m5753a().m5755a(iOptInt);
                C4128al.m5753a().m5762b(iOptInt10);
                C4128al.m5753a().m5776g(zM5948a7);
                C4128al.m5753a().m5770d(zM5948a4);
                C4128al.m5753a().m5777h(iOptInt7);
                C4128al.m5753a().m5772e(zM5948a5);
                C4128al.m5753a().m5769d(iOptInt3);
                C4128al.m5753a().m5774f(zM5948a6);
                C4128al.m5753a().m5771e(iOptInt4);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6745d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    C4125ai.a aVarM6735a = m6735a(jSONObject, true, (C4125ai.a) null);
                    C4125ai.m5724a().m5727a(aVarM6735a);
                    if (aVarM6735a.m5736a()) {
                        m6738a("regeo", jSONObject, aVarM6735a);
                        m6738a("geo", jSONObject, aVarM6735a);
                        m6738a("placeText", jSONObject, aVarM6735a);
                        m6738a("placeAround", jSONObject, aVarM6735a);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6738a(String str, JSONObject jSONObject, C4125ai.a aVar) {
        if (jSONObject != null && jSONObject.has(str)) {
            C4125ai.m5724a().m5729a(str, m6735a(jSONObject.optJSONObject(str), false, aVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4125ai.a m6735a(JSONObject jSONObject, boolean z, C4125ai.a aVar) {
        C4125ai.a aVar2;
        boolean z2;
        boolean zOptBoolean;
        C4125ai.a aVar3 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            aVar2 = new C4125ai.a();
            z2 = true;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (z) {
                String strOptString = jSONObject.optString("able");
                if (aVar != null && !aVar.m5736a()) {
                    z2 = false;
                }
                zOptBoolean = C4162bs.m5948a(strOptString, z2);
            } else {
                if (aVar != null && !aVar.m5736a()) {
                    z2 = false;
                }
                zOptBoolean = jSONObject.optBoolean("able", z2);
            }
            int iOptInt = jSONObject.optInt("timeoffset", aVar != null ? (int) aVar.m5737b() : 86400);
            int iOptInt2 = jSONObject.optInt("num", aVar != null ? aVar.m5738c() : 10);
            double dOptDouble = jSONObject.optDouble("limitDistance", aVar != null ? aVar.m5739d() : 0.0d);
            aVar2.m5735a(zOptBoolean);
            aVar2.m5734a(iOptInt);
            aVar2.m5733a(iOptInt2);
            aVar2.m5732a(dOptDouble);
            return aVar2;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = aVar2;
            th.printStackTrace();
            return aVar3;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.s$a */
    /* JADX INFO: compiled from: ManifestConfig.java */
    public class a extends Handler {

        /* JADX INFO: renamed from: a */
        public String f8989a;

        public a(Looper looper) {
            super(looper);
            this.f8989a = "handleMessage";
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    C4259t c4259t = (C4259t) message.obj;
                    if (c4259t == null) {
                        c4259t = new C4259t(false, false);
                    }
                    C4198da.m6314a(C4258s.f8984c, C4248i.m6603a(c4259t.m6746a()));
                    C4258s.f8982a = C4248i.m6603a(c4259t.m6746a());
                } catch (Throwable th) {
                    C4249j.m6618a(th, "ManifestConfig", this.f8989a);
                }
            }
        }
    }
}
