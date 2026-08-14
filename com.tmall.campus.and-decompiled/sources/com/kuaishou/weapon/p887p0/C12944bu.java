package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.kwad.sdk.p1147e.C15333b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bu */
/* JADX INFO: loaded from: classes5.dex */
public class C12944bu {

    /* JADX INFO: renamed from: d */
    private static final byte[] f54314d = new byte[0];

    /* JADX INFO: renamed from: a */
    private Context f54315a;

    /* JADX INFO: renamed from: b */
    private boolean f54316b;

    /* JADX INFO: renamed from: c */
    private int f54317c;

    public C12944bu(Context context, int i, boolean z) {
        this.f54315a = context;
        this.f54316b = z;
        this.f54317c = i;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58356a() {
        Object objM58365a;
        Object objM58365a2;
        Object objM58365a3;
        try {
            JSONObject jSONObject = new JSONObject();
            C12996h c12996hM58591a = C12996h.m58591a(this.f54315a, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            jSONObject.put("11006", zM58613e ? 1 : 0);
            jSONObject.put("11029", zM58613e2 ? 1 : 0);
            if (c12996hM58591a.m58601b(C12981dd.f54559au, 1) == 1 && (zM58613e || zM58613e2)) {
                String strM58210a = C12929bf.m58210a(this.f54315a);
                if (!TextUtils.isEmpty(strM58210a) && !strM58210a.startsWith("RISK")) {
                    jSONObject.put("01001", C12994f.m58583a(strM58210a));
                }
                String strM58222c = C12929bf.m58222c(this.f54315a);
                if (!TextUtils.isEmpty(strM58222c) && !strM58222c.startsWith("RISK")) {
                    jSONObject.put("01003", strM58222c);
                }
                String strM58219b = C12929bf.m58219b(this.f54315a, 0);
                if (!TextUtils.isEmpty(strM58219b) && !strM58219b.startsWith("RISK")) {
                    jSONObject.put("01019", strM58219b);
                }
                String strM58219b2 = C12929bf.m58219b(this.f54315a, 1);
                if (!TextUtils.isEmpty(strM58219b2) && !strM58219b2.startsWith("RISK")) {
                    jSONObject.put("01004", C12994f.m58583a(strM58219b2));
                }
            }
            int iM58601b = c12996hM58591a.m58601b(C12981dd.f54558at, 1);
            if (iM58601b == 1 && (zM58613e || zM58613e2)) {
                String strM58228f = C12929bf.m58228f(this.f54315a);
                if (!TextUtils.isEmpty(strM58228f) && !strM58228f.startsWith("RISK")) {
                    jSONObject.put("01013", strM58228f);
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54560av, 1) == 1 && (zM58613e || zM58613e2)) {
                String strM58225d = C12929bf.m58225d(this.f54315a);
                if (!TextUtils.isEmpty(strM58225d) && !strM58225d.startsWith("RISK")) {
                    jSONObject.put("01007", strM58225d);
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54561aw, 1) == 1 && (zM58613e || zM58613e2)) {
                jSONObject.put("01011", C12929bf.m58227e(this.f54315a));
            }
            Object objM58365a4 = "";
            if (zM58613e || zM58613e2) {
                String strM58232h = C12929bf.m58232h();
                if ((TextUtils.isEmpty(strM58232h) || strM58232h.startsWith("RISK")) && strM58232h == null) {
                    jSONObject.put("07005", "");
                } else {
                    jSONObject.put("07005", strM58232h);
                }
                jSONObject.put("07006", C12929bf.m58230g());
            }
            if (c12996hM58591a.m58601b(C12981dd.f54563ay, 1) == 1 && (zM58613e || zM58613e2)) {
                String strM58246p = C12929bf.m58246p(this.f54315a);
                if (!TextUtils.isEmpty(strM58246p) && !strM58246p.startsWith("RISK")) {
                    jSONObject.put("01016", strM58246p);
                }
            }
            if (zM58613e || zM58613e2) {
                try {
                    double dM58216b = C12929bf.m58216b();
                    if (dM58216b > 0.0d) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(dM58216b);
                        jSONObject.put("09002", sb.toString());
                    }
                    double dM58221c = C12929bf.m58221c();
                    if (dM58221c > 0.0d) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(dM58221c);
                        jSONObject.put("09003", sb2.toString());
                    }
                } catch (Exception unused) {
                }
            }
            jSONObject.put("11013", Integer.parseInt(C12945bv.m58357a(this.f54315a.getApplicationContext()), 2));
            jSONObject.put("11012", C12945bv.m58359b(this.f54315a));
            try {
                jSONObject.put("11202", C12929bf.m58217b(C15333b.m69903QY().mo69893QO()));
                jSONObject.put("11204", C12929bf.m58217b(C15333b.m69903QY().mo69899QU()));
                jSONObject.put("11205", C12929bf.m58217b(C15333b.m69903QY().getDeviceId()));
                jSONObject.put("11206", C12929bf.m58217b(C15333b.m69903QY().getIccId()));
                jSONObject.put("11207", C12929bf.m58217b(C15333b.m69903QY().getIMEI()));
                jSONObject.put("11208", C12929bf.m58217b(C15333b.m69903QY().mo69894QP()));
                jSONObject.put("11209", C12929bf.m58217b(C15333b.m69903QY().mo69895QQ()));
                jSONObject.put("11210", C12929bf.m58217b(C15333b.m69903QY().mo69896QR()));
                jSONObject.put("11211", C12929bf.m58217b(C15333b.m69903QY().getIp()));
                jSONObject.put("11212", C12929bf.m58217b(C15333b.m69903QY().getLocation()));
                jSONObject.put("11213", C12929bf.m58217b(C15333b.m69903QY().getOaid()));
                jSONObject.put("11214", C12929bf.m58217b(C15333b.m69903QY().getMac()));
                jSONObject.put("11215", C12929bf.m58217b(C15333b.m69903QY().mo69898QT()));
                jSONObject.put("11216", C12929bf.m58217b(C15333b.m69903QY().mo69897QS()));
                jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
                jSONObject.put("11104", C15333b.m69903QY().mo69899QU());
                jSONObject.put("11105", C15333b.m69903QY().getDeviceId());
                jSONObject.put("11106", C15333b.m69903QY().getIccId());
                jSONObject.put("11107", C15333b.m69903QY().getIMEI());
                jSONObject.put("11108", C15333b.m69903QY().mo69894QP());
                jSONObject.put("11109", C15333b.m69903QY().mo69895QQ());
                jSONObject.put("11110", C15333b.m69903QY().mo69896QR());
                jSONObject.put("11111", C15333b.m69903QY().getIp());
                jSONObject.put("11112", C15333b.m69903QY().getLocation());
                jSONObject.put("11113", C15333b.m69903QY().getOaid());
                jSONObject.put("11114", C15333b.m69903QY().getMac());
                jSONObject.put("11115", C15333b.m69903QY().mo69898QT());
                jSONObject.put("11116", C15333b.m69903QY().mo69897QS());
            } catch (Throwable unused2) {
            }
            String strM58253w = C12929bf.m58253w(this.f54315a);
            if (!TextUtils.isEmpty(strM58253w)) {
                jSONObject.put("01026", strM58253w);
            }
            if (iM58601b == 1) {
                try {
                    Object objM58075a = C12905ai.m58075a(this.f54315a);
                    if (objM58075a != null) {
                        jSONObject.put("11015", objM58075a);
                    }
                    if (Engine.loadSuccess) {
                        C12953cc c12953cc = new C12953cc(this.f54315a);
                        jSONObject.put("02001", c12953cc.m58383a("02001") != null ? c12953cc.m58383a("02001") : C12933bj.m58279a());
                        jSONObject.put("02002", c12953cc.m58383a("02002") != null ? c12953cc.m58383a("02002") : C12933bj.m58281b());
                        jSONObject.put("02003", c12953cc.m58383a("02003") != null ? c12953cc.m58383a("02003") : C12933bj.m58283c());
                        jSONObject.put("02007", c12953cc.m58383a("02007") != null ? c12953cc.m58383a("02007") : C12933bj.m58292g());
                        jSONObject.put("02006", c12953cc.m58383a("02006") != null ? c12953cc.m58383a("02006") : C12933bj.m58289f());
                        jSONObject.put("02004", c12953cc.m58383a("02004") != null ? c12953cc.m58383a("02004") : C12933bj.m58285d());
                        jSONObject.put("02005", c12953cc.m58383a("02005") != null ? c12953cc.m58383a("02005") : C12933bj.m58287e());
                        jSONObject.put("02018", c12953cc.m58383a("02018") != null ? c12953cc.m58383a("02018") : C12933bj.m58307s());
                        jSONObject.put("02013", c12953cc.m58383a("02013") != null ? c12953cc.m58383a("02013") : C12933bj.m58301m());
                        jSONObject.put("02016", c12953cc.m58383a("02016") != null ? c12953cc.m58383a("02016") : C12933bj.m58305q());
                    } else {
                        jSONObject.put("02001", C12933bj.m58279a());
                        jSONObject.put("02002", C12933bj.m58281b());
                        jSONObject.put("02003", C12933bj.m58283c());
                        jSONObject.put("02004", C12933bj.m58285d());
                        jSONObject.put("02005", C12933bj.m58287e());
                        jSONObject.put("02006", C12933bj.m58289f());
                        jSONObject.put("02007", C12933bj.m58292g());
                        jSONObject.put("02018", C12933bj.m58307s());
                        jSONObject.put("02013", C12933bj.m58301m());
                        jSONObject.put("02016", C12933bj.m58305q());
                    }
                    jSONObject.put("02021", C12933bj.m58286d(this.f54315a));
                    jSONObject.put("02022", C12933bj.m58284c(this.f54315a));
                    jSONObject.put("02044", C12933bj.m58308t());
                    jSONObject.put("11009", C12940bq.m58336a(this.f54315a.getApplicationContext()));
                    if (Engine.loadSuccess) {
                        C12947bx c12947bx = new C12947bx(this.f54315a);
                        if (c12947bx.m58365a("04001") == null) {
                            objM58365a = "";
                        } else {
                            objM58365a = c12947bx.m58365a("04001");
                        }
                        jSONObject.put("04001", objM58365a);
                        if (c12947bx.m58365a("04002") == null) {
                            objM58365a2 = "";
                        } else {
                            objM58365a2 = c12947bx.m58365a("04002");
                        }
                        jSONObject.put("04002", objM58365a2);
                        if (c12947bx.m58365a("04003") == null) {
                            objM58365a3 = "";
                        } else {
                            objM58365a3 = c12947bx.m58365a("04003");
                        }
                        jSONObject.put("04003", objM58365a3);
                        if (c12947bx.m58365a("04004") != null) {
                            objM58365a4 = c12947bx.m58365a("04004");
                        }
                        jSONObject.put("04004", objM58365a4);
                    } else {
                        try {
                            C12931bh c12931bhM58264b = C12932bi.m58264b();
                            jSONObject.put("04001", C12932bi.m58263a());
                            jSONObject.put("04002", c12931bhM58264b.m58260b());
                            jSONObject.put("04003", c12931bhM58264b.m58262c());
                            jSONObject.put("04004", c12931bhM58264b.m58257a());
                        } catch (Exception unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                    return null;
                }
            }
            if (this.f54316b) {
                jSONObject.put(C4691b.f13851f, 1);
            }
            jSONObject.put("11017", jSONObject.toString().length());
            jSONObject.put("20000", this.f54317c);
            jSONObject.put("11028", WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused5) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58355a(String str) {
        try {
            synchronized (f54314d) {
                try {
                    JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54315a);
                    if (jSONObjectM58402a == null) {
                        return null;
                    }
                    JSONObject jSONObjectM58356a = m58356a();
                    if (jSONObjectM58356a == null) {
                        return null;
                    }
                    jSONObjectM58402a.put("module_section", jSONObjectM58356a);
                    return jSONObjectM58402a.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
