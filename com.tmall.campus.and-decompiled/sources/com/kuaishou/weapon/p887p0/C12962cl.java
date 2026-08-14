package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;
import com.kuaishou.weapon.p887p0.jni.C12999A;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.kwad.sdk.p1147e.C15333b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cl */
/* JADX INFO: loaded from: classes5.dex */
public class C12962cl {

    /* JADX INFO: renamed from: a */
    private Context f54404a;

    /* JADX INFO: renamed from: b */
    private int f54405b;

    public C12962cl(Context context, int i) {
        this.f54404a = context;
        this.f54405b = i;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58427a() {
        long j;
        C12996h c12996h;
        boolean z;
        boolean z2;
        String str;
        String str2;
        C12962cl c12962cl;
        Object objM58383a;
        Object objM58383a2;
        Object objM58383a3;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C12996h c12996hM58591a = C12996h.m58591a(this.f54404a, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if (c12996hM58591a.m58601b(C12981dd.f54527aO, 1) == 1 && (zM58613e || zM58613e2)) {
                String strM58210a = C12929bf.m58210a(this.f54404a);
                if (!TextUtils.isEmpty(strM58210a) && !strM58210a.startsWith("RISK")) {
                    jSONObject.put("01001", strM58210a);
                }
                String strM58222c = C12929bf.m58222c(this.f54404a);
                if (!TextUtils.isEmpty(strM58222c) && !strM58222c.startsWith("RISK")) {
                    jSONObject.put("01003", strM58222c);
                }
                String strM58219b = C12929bf.m58219b(this.f54404a, 0);
                if (!TextUtils.isEmpty(strM58219b) && !strM58219b.startsWith("RISK")) {
                    jSONObject.put("01019", strM58219b);
                }
                String strM58219b2 = C12929bf.m58219b(this.f54404a, 1);
                if (!TextUtils.isEmpty(strM58219b2) && !strM58219b2.startsWith("RISK")) {
                    jSONObject.put("01004", strM58219b2);
                }
                String strM58225d = C12929bf.m58225d(this.f54404a);
                if (!TextUtils.isEmpty(strM58225d) && !strM58225d.startsWith("RISK")) {
                    jSONObject.put("01007", strM58225d);
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54528aP, 0) == 1 && (zM58613e || zM58613e2)) {
                C12928be c12928be = new C12928be();
                if (c12996hM58591a.m58601b(C12981dd.f54568bc, 1) == 1) {
                    jSONObject.put(ErrorCode.unknownMediationIdError, c12928be.m58207f(this.f54404a));
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54529aQ, 1) == 1 && (zM58613e || zM58613e2)) {
                jSONObject.put("01011", C12929bf.m58227e(this.f54404a));
            }
            if (c12996hM58591a.m58601b(C12981dd.f54530aR, 1) == 1 && (zM58613e || zM58613e2)) {
                String strM58246p = C12929bf.m58246p(this.f54404a);
                if (!TextUtils.isEmpty(strM58246p) && !strM58246p.startsWith("RISK")) {
                    jSONObject.put("01016", strM58246p);
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54518aF, 1) == 1) {
                if (zM58613e || zM58613e2) {
                    String strM58228f = C12929bf.m58228f(this.f54404a);
                    if (!TextUtils.isEmpty(strM58228f) && !strM58228f.startsWith("RISK")) {
                        jSONObject.put("01013", strM58228f);
                    }
                    jSONObject.put("02042", C12929bf.m58251u(this.f54404a));
                }
                j = jCurrentTimeMillis;
                str = "RISK";
                z2 = zM58613e2;
                z = zM58613e;
                try {
                    if (Engine.loadSuccess) {
                        try {
                            jSONObject.put("02019", C12933bj.m58282b(this.f54404a));
                            jSONObject.put("02021", C12933bj.m58286d(this.f54404a));
                            jSONObject.put("02022", C12933bj.m58284c(this.f54404a));
                            jSONObject.put("02030", C12933bj.m58290f(this.f54404a));
                            C12953cc c12953cc = new C12953cc(this.f54404a);
                            if (c12953cc.m58383a("01014") == null) {
                                objM58383a = "";
                            } else {
                                objM58383a = c12953cc.m58383a("01014");
                            }
                            jSONObject.put("01014", objM58383a);
                            jSONObject.put("02001", c12953cc.m58383a("02001") != null ? c12953cc.m58383a("02001") : C12933bj.m58279a());
                            jSONObject.put("02002", c12953cc.m58383a("02002") != null ? c12953cc.m58383a("02002") : C12933bj.m58281b());
                            jSONObject.put("02003", c12953cc.m58383a("02003") != null ? c12953cc.m58383a("02003") : C12933bj.m58283c());
                            jSONObject.put("02004", c12953cc.m58383a("02004") != null ? c12953cc.m58383a("02004") : C12933bj.m58285d());
                            jSONObject.put("02005", c12953cc.m58383a("02005") != null ? c12953cc.m58383a("02005") : C12933bj.m58287e());
                            jSONObject.put("02006", c12953cc.m58383a("02006") != null ? c12953cc.m58383a("02006") : C12933bj.m58289f());
                            jSONObject.put("02007", c12953cc.m58383a("02007") != null ? c12953cc.m58383a("02007") : C12933bj.m58292g());
                            jSONObject.put("02008", c12953cc.m58383a("02008") != null ? c12953cc.m58383a("02008") : C12933bj.m58294h());
                            jSONObject.put("02009", c12953cc.m58383a("02009") != null ? c12953cc.m58383a("02009") : C12933bj.m58296i());
                            jSONObject.put("02010", c12953cc.m58383a("02010") != null ? c12953cc.m58383a("02010") : C12933bj.m58298j());
                            jSONObject.put("02011", c12953cc.m58383a("02011") != null ? c12953cc.m58383a("02011") : C12933bj.m58299k());
                            jSONObject.put("02012", c12953cc.m58383a("02012") != null ? c12953cc.m58383a("02012") : C12933bj.m58300l());
                            jSONObject.put("02013", c12953cc.m58383a("02013") != null ? c12953cc.m58383a("02013") : C12933bj.m58301m());
                            jSONObject.put("02014", c12953cc.m58383a("02014") != null ? c12953cc.m58383a("02014") : C12933bj.m58302n());
                            jSONObject.put("02015", c12953cc.m58383a("02015") != null ? c12953cc.m58383a("02015") : C12933bj.m58304p());
                            jSONObject.put("02016", c12953cc.m58383a("02016") != null ? c12953cc.m58383a("02016") : C12933bj.m58305q());
                            jSONObject.put("02017", c12953cc.m58383a("02017") != null ? c12953cc.m58383a("02017") : Integer.valueOf(C12933bj.m58306r()));
                            jSONObject.put("02018", c12953cc.m58383a("02018") != null ? c12953cc.m58383a("02018") : C12933bj.m58307s());
                            jSONObject.put("02020", c12953cc.m58383a("02020") != null ? c12953cc.m58383a("02020") : C12933bj.m58309u());
                            if (c12953cc.m58383a("02023") == null) {
                                objM58383a2 = "";
                            } else {
                                objM58383a2 = c12953cc.m58383a("02023");
                            }
                            jSONObject.put("02023", objM58383a2);
                            jSONObject.put("02031", c12953cc.m58383a("02031") != null ? c12953cc.m58383a("02031") : C12933bj.m58313y());
                            jSONObject.put("02032", c12953cc.m58383a("02032") != null ? c12953cc.m58383a("02032") : C12933bj.m58303o());
                            jSONObject.put("02033", c12953cc.m58383a("02033") != null ? c12953cc.m58383a("02033") : C12933bj.m58312x());
                            jSONObject.put("02034", c12953cc.m58383a("02034") != null ? c12953cc.m58383a("02034") : C12933bj.m58314z());
                            jSONObject.put("02035", c12953cc.m58383a("02035") != null ? c12953cc.m58383a("02035") : C12933bj.m58265A());
                            if (c12953cc.m58383a("02036") == null) {
                                objM58383a3 = "";
                            } else {
                                objM58383a3 = c12953cc.m58383a("02036");
                            }
                            jSONObject.put("02036", objM58383a3);
                            jSONObject.put("02037", c12953cc.m58383a("02037") != null ? c12953cc.m58383a("02037") : C12933bj.m58311w());
                            jSONObject.put("02038", c12953cc.m58383a("02038") != null ? c12953cc.m58383a("02038") : C12933bj.m58310v());
                            jSONObject.put("02045", c12953cc.m58383a("02045") != null ? c12953cc.m58383a("02045") : C12933bj.m58266B());
                        } catch (Exception unused) {
                        }
                        c12962cl = this;
                    } else {
                        jSONObject.put("02001", C12933bj.m58279a());
                        jSONObject.put("02002", C12933bj.m58281b());
                        jSONObject.put("02003", C12933bj.m58283c());
                        jSONObject.put("02004", C12933bj.m58285d());
                        jSONObject.put("02005", C12933bj.m58287e());
                        jSONObject.put("02006", C12933bj.m58289f());
                        jSONObject.put("02007", C12933bj.m58292g());
                        jSONObject.put("02008", C12933bj.m58294h());
                        jSONObject.put("02009", C12933bj.m58296i());
                        jSONObject.put("02010", C12933bj.m58298j());
                        jSONObject.put("02011", C12933bj.m58299k());
                        jSONObject.put("02012", C12933bj.m58300l());
                        jSONObject.put("02013", C12933bj.m58301m());
                        jSONObject.put("02014", C12933bj.m58302n());
                        jSONObject.put("02015", C12933bj.m58304p());
                        jSONObject.put("02016", C12933bj.m58305q());
                        jSONObject.put("02017", C12933bj.m58306r());
                        jSONObject.put("02018", C12933bj.m58307s());
                        c12962cl = this;
                        try {
                            jSONObject.put("02019", C12933bj.m58282b(c12962cl.f54404a));
                            jSONObject.put("02020", C12933bj.m58309u());
                            jSONObject.put("02021", C12933bj.m58286d(c12962cl.f54404a));
                            jSONObject.put("02022", C12933bj.m58284c(c12962cl.f54404a));
                            jSONObject.put("02030", C12933bj.m58290f(c12962cl.f54404a));
                            jSONObject.put("02031", C12933bj.m58313y());
                            jSONObject.put("02032", C12933bj.m58303o());
                            jSONObject.put("02033", C12933bj.m58312x());
                            jSONObject.put("02034", C12933bj.m58314z());
                            jSONObject.put("02035", C12933bj.m58265A());
                            jSONObject.put("02037", C12933bj.m58311w());
                            jSONObject.put("02038", C12933bj.m58310v());
                            jSONObject.put("02045", C12933bj.m58266B());
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                    str2 = "";
                    jSONObject.put("02067", c12962cl.f54404a.getApplicationContext().getPackageResourcePath().replace("/data/app/", str2).replace("/base.apk", str2));
                    jSONObject.put("02039", C12929bf.m58234i());
                    jSONObject.put("02040", C12929bf.m58236j());
                    jSONObject.put("02041", C12929bf.m58250t(c12962cl.f54404a));
                    jSONObject.put("02044", C12933bj.m58308t());
                    jSONObject.put("02046", C12933bj.m58267C());
                    String strM58212a = C12929bf.m58212a("persist.service.adb.enable");
                    if (!TextUtils.isEmpty(strM58212a)) {
                        jSONObject.put("03058", strM58212a);
                    }
                    String strM58212a2 = C12929bf.m58212a("sys.resettype");
                    if (!TextUtils.isEmpty(strM58212a2)) {
                        jSONObject.put("03057", strM58212a2);
                    }
                    String strM58212a3 = C12929bf.m58212a("ro.boot.bootreason");
                    if (!TextUtils.isEmpty(strM58212a3)) {
                        jSONObject.put("03056", strM58212a3);
                    }
                    String strM58212a4 = C12929bf.m58212a("ro.runtime.firstboot");
                    if (!TextUtils.isEmpty(strM58212a4)) {
                        jSONObject.put("03055", strM58212a4);
                    }
                    String strM58212a5 = C12929bf.m58212a("init.svc.atcmdserver");
                    if (!TextUtils.isEmpty(strM58212a5)) {
                        jSONObject.put("03054", strM58212a5);
                    }
                    String strM58212a6 = C12929bf.m58212a("ro.build.date.utc");
                    if (!TextUtils.isEmpty(strM58212a6)) {
                        jSONObject.put("03061", strM58212a6);
                    }
                    String strM58212a7 = C12929bf.m58212a("ro.bootimage.build.date.utc");
                    if (!TextUtils.isEmpty(strM58212a7)) {
                        jSONObject.put("03062", strM58212a7);
                    }
                    String strM58212a8 = C12929bf.m58212a("ro.build.date.YmdHM");
                    if (!TextUtils.isEmpty(strM58212a8)) {
                        jSONObject.put("03063", strM58212a8);
                    }
                    String strM58212a9 = C12929bf.m58212a("dhcp.ipv6.wlan0.dns1");
                    if (!TextUtils.isEmpty(strM58212a9)) {
                        jSONObject.put("03067", strM58212a9);
                    }
                    String strM58212a10 = C12929bf.m58212a("dhcp.ipv6.wlan0.dns2");
                    if (!TextUtils.isEmpty(strM58212a10)) {
                        jSONObject.put("03068", strM58212a10);
                    }
                    String strM58212a11 = C12929bf.m58212a("dhcp.wlan0.dns1");
                    if (!TextUtils.isEmpty(strM58212a11)) {
                        jSONObject.put("03069", strM58212a11);
                    }
                    String strM58212a12 = C12929bf.m58212a("dhcp.wlan0.dns2");
                    if (!TextUtils.isEmpty(strM58212a12)) {
                        jSONObject.put("03070", strM58212a12);
                    }
                    String strM58212a13 = C12929bf.m58212a("net.change");
                    if (!TextUtils.isEmpty(strM58212a13)) {
                        jSONObject.put("03071", strM58212a13);
                    }
                    String strM58212a14 = C12929bf.m58212a("net.dns1");
                    if (!TextUtils.isEmpty(strM58212a14)) {
                        jSONObject.put("03072", strM58212a14);
                    }
                    String strM58212a15 = C12929bf.m58212a("net.dns2");
                    if (!TextUtils.isEmpty(strM58212a15)) {
                        jSONObject.put("03073", strM58212a15);
                    }
                    c12996h = c12996hM58591a;
                    long jM58592a = c12996h.m58592a(C12981dd.f54589d, -1L);
                    if (jM58592a != -1) {
                        jSONObject.put("03074", jM58592a + System.currentTimeMillis());
                    }
                    try {
                        jSONObject.put("03064", Settings.System.getInt(c12962cl.f54404a.getContentResolver(), "screen_brightness_mode"));
                        jSONObject.put("03065", Settings.System.getInt(c12962cl.f54404a.getContentResolver(), "accelerometer_rotation"));
                    } catch (Throwable unused3) {
                    }
                    jSONObject.put("03081", C12933bj.m58276L());
                    jSONObject.put("03052", C12933bj.m58295i(c12962cl.f54404a));
                    jSONObject.put("03050", C12933bj.m58293h(c12962cl.f54404a));
                    jSONObject.put("03049", C12933bj.m58291g(c12962cl.f54404a));
                    jSONObject.put("02027", C12933bj.m58272H());
                    jSONObject.put("02028", C12933bj.m58268D());
                    jSONObject.put("02029", C12933bj.m58269E());
                    jSONObject.put("02057", C12933bj.m58270F());
                    jSONObject.put("02058", C12933bj.m58271G());
                } catch (Throwable unused4) {
                    return null;
                }
            } else {
                j = jCurrentTimeMillis;
                c12996h = c12996hM58591a;
                z = zM58613e;
                z2 = zM58613e2;
                str = "RISK";
                str2 = "";
                c12962cl = this;
            }
            if (c12996h.m58601b(C12981dd.f54519aG, 1) == 1) {
                jSONObject.put("03001", C12936bm.m58328a());
                jSONObject.put("03002", C12936bm.m58330b());
                jSONObject.put("03001", C12936bm.m58328a());
                jSONObject.put("03043", SystemClock.elapsedRealtime());
                jSONObject.put("03044", SystemClock.uptimeMillis());
                jSONObject.put("03045", System.currentTimeMillis() - SystemClock.elapsedRealtime());
                C12946bw c12946bw = new C12946bw(c12962cl.f54404a);
                if (Engine.loadSuccess) {
                    jSONObject.put("03004", c12946bw.m58363a("03004") != null ? c12946bw.m58363a("03004") : str2);
                    jSONObject.put("03036", c12946bw.m58364b("03036") != null ? c12946bw.m58364b("03036") : str2);
                    jSONObject.put("03039", c12946bw.m58363a("03039") != null ? c12946bw.m58363a("03039") : str2);
                    jSONObject.put("03040", c12946bw.m58363a("03040") != null ? c12946bw.m58363a("03040") : str2);
                    jSONObject.put("03041", c12946bw.m58363a("03041") != null ? c12946bw.m58363a("03041") : str2);
                    jSONObject.put("03042", c12946bw.m58363a("03042") != null ? c12946bw.m58363a("03042") : str2);
                    jSONObject.put("03079", c12946bw.m58363a("03079") != null ? c12946bw.m58363a("03079") : null);
                    jSONObject.put("03080", c12946bw.m58363a("03080") != null ? c12946bw.m58363a("03080") : null);
                }
                jSONObject.put("03007", C12943bt.m58351a(c12962cl.f54404a));
                jSONObject.put("03008", C12943bt.m58353c(c12962cl.f54404a));
                jSONObject.put("03011", C12909am.m58118b(c12962cl.f54404a));
                jSONObject.put("03012", C12909am.m58117b());
                jSONObject.put("03014", C12929bf.m58231g(c12962cl.f54404a));
                jSONObject.put("03034", C12929bf.m58233h(c12962cl.f54404a));
                jSONObject.put("03020", C12943bt.m58352b(c12962cl.f54404a));
                jSONObject.put("03037", C12933bj.m58273I());
                jSONObject.put("03038", C12933bj.m58274J());
                jSONObject.put("03077", C12933bj.m58275K());
                try {
                    C12928be c12928be2 = new C12928be();
                    jSONObject.put("03006", c12928be2.m58203a(c12962cl.f54404a));
                    jSONObject.put("03010", c12928be2.m58204b(c12962cl.f54404a));
                    jSONObject.put("03033", c12928be2.m58205c(c12962cl.f54404a));
                    jSONObject.put("03021", c12928be2.m58206e(c12962cl.f54404a));
                    jSONObject.put("03030", C12928be.m58200d(c12962cl.f54404a));
                    jSONObject.put("10031", c12928be2.m58202a());
                } catch (Exception unused5) {
                }
            }
            if (c12996h.m58601b(C12981dd.f54533aU, 0) == 1) {
                jSONObject.put("03019", C12929bf.m58239k(c12962cl.f54404a));
                String strM58243m = C12929bf.m58243m(c12962cl.f54404a);
                if (!TextUtils.isEmpty(strM58243m)) {
                    jSONObject.put("03047", strM58243m);
                }
            }
            if (c12996h.m58601b(C12981dd.f54534aV, 1) == 1) {
                jSONObject.put("02059", C12934bk.m58316a(c12962cl.f54404a));
                jSONObject.put("02060", C12934bk.m58317a());
                jSONObject.put("02062", C12934bk.m58319c());
                if (Engine.loadSuccess) {
                    C12948by c12948by = new C12948by(c12962cl.f54404a);
                    jSONObject.put("08001", c12948by.m58366a("08001") != null ? c12948by.m58366a("08001") : str2);
                }
                JSONObject jSONObjectM58320d = C12934bk.m58320d();
                if (jSONObjectM58320d != null && jSONObjectM58320d.length() > 0) {
                    jSONObject.put("10050", jSONObjectM58320d);
                }
            }
            c12996h.m58601b(C12981dd.f54532aT, 1);
            if (c12996h.m58601b(C12981dd.f54520aH, 1) == 1) {
                if (Engine.loadSuccess) {
                    C12947bx c12947bx = new C12947bx(c12962cl.f54404a);
                    jSONObject.put("04001", c12947bx.m58365a("04001") != null ? c12947bx.m58365a("04001") : str2);
                    jSONObject.put("04002", c12947bx.m58365a("04002") != null ? c12947bx.m58365a("04002") : str2);
                    jSONObject.put("04003", c12947bx.m58365a("04003") != null ? c12947bx.m58365a("04003") : str2);
                    jSONObject.put("04004", c12947bx.m58365a("04004") != null ? c12947bx.m58365a("04004") : str2);
                } else {
                    try {
                        C12931bh c12931bhM58264b = C12932bi.m58264b();
                        jSONObject.put("04001", C12932bi.m58263a());
                        jSONObject.put("04002", c12931bhM58264b.m58260b());
                        jSONObject.put("04003", c12931bhM58264b.m58262c());
                        jSONObject.put("04004", c12931bhM58264b.m58257a());
                    } catch (Exception unused6) {
                    }
                }
            }
            if (c12996h.m58601b(C12981dd.f54523aK, 0) == 1 && (z || z2)) {
                Object objM58229f = C12929bf.m58229f();
                if (objM58229f != null) {
                    jSONObject.put("06014", objM58229f);
                }
                if (Engine.loadSuccess) {
                    C12954cd c12954cd = new C12954cd(c12962cl.f54404a);
                    jSONObject.put("06015", c12954cd.m58385b("06015") != null ? c12954cd.m58385b("06015") : str2);
                }
            }
            if (z || z2) {
                String strM58232h = C12929bf.m58232h();
                if ((TextUtils.isEmpty(strM58232h) || strM58232h.startsWith(str)) && strM58232h == null) {
                    jSONObject.put("07005", str2);
                } else {
                    jSONObject.put("07005", strM58232h);
                }
            }
            if (c12996h.m58601b(C12981dd.f54521aI, 0) == 1 && (z || z2)) {
                if (Engine.loadSuccess) {
                    jSONObject.put("07007", new C12951ca(c12962cl.f54404a).m58381a("07007"));
                }
                JSONArray jSONArrayM58335a = C12939bp.m58335a(c12962cl.f54404a);
                if (jSONArrayM58335a != null && jSONArrayM58335a.length() > 0) {
                    jSONObject.put("03035", jSONArrayM58335a);
                }
            }
            if (z || z2) {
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
                    jSONObject.put("09001", C12929bf.m58224d());
                } catch (Exception unused7) {
                }
            }
            c12996h.m58601b(C12981dd.f54525aM, 0);
            if (c12996h.m58601b(C12981dd.f54522aJ, 1) == 1 && Engine.loadSuccess) {
                String strM58382a = new C12952cb(c12962cl.f54404a).m58382a("05001");
                try {
                    if (!TextUtils.isEmpty(strM58382a) && strM58382a.length() > 10) {
                        jSONObject.put("05001", new JSONArray(strM58382a));
                    }
                } catch (Exception unused8) {
                }
            }
            if (Engine.loadSuccess) {
                C12949bz c12949bz = new C12949bz(c12962cl.f54404a);
                jSONObject.put("13001", c12949bz.m58367a("13001") != null ? c12949bz.m58367a("13001") : str2);
            }
            jSONObject.put("11000", Engine.loadSuccess ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11003", C12930bg.f54282v);
            jSONObject.put("11004", Engine.loadSoCount);
            jSONObject.put("11006", z ? 1 : 0);
            jSONObject.put("11029", z2 ? 1 : 0);
            jSONObject.put("11008", c12996h.m58603b(C12981dd.f54592g, C12938bo.f54297e));
            jSONObject.put("11009", C12940bq.m58336a(c12962cl.f54404a.getApplicationContext()));
            try {
                String strM58253w = C12929bf.m58253w(c12962cl.f54404a);
                if (!TextUtils.isEmpty(strM58253w)) {
                    jSONObject.put("01026", strM58253w);
                }
                if (c12996h.m58601b(C12981dd.f54524aL, 1) == 1) {
                    String strMo69893QO = C15333b.m69903QY().mo69893QO();
                    if (!TextUtils.isEmpty(strMo69893QO)) {
                        jSONObject.put("11102", strMo69893QO);
                    }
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
                }
            } catch (Throwable unused9) {
            }
            try {
                jSONObject.put("02078", C12999A.getE("W_S_V"));
                jSONObject.put("02079", C12999A.getE("W_S_S_V"));
                jSONObject.put("02069", Build.VERSION.SECURITY_PATCH);
                String string = Settings.Global.getString(c12962cl.f54404a.getContentResolver(), "Phenotype_boot_count");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("03085", string);
                }
                String string2 = Settings.Global.getString(c12962cl.f54404a.getContentResolver(), "boot_count");
                if (!TextUtils.isEmpty(string2)) {
                    jSONObject.put("03086", string2);
                }
                String string3 = Settings.System.getString(c12962cl.f54404a.getContentResolver(), "power_on_times");
                if (!TextUtils.isEmpty(string3)) {
                    jSONObject.put("03091", string3);
                }
                String string4 = Settings.System.getString(c12962cl.f54404a.getContentResolver(), "first_boot_flag");
                if (!TextUtils.isEmpty(string4)) {
                    jSONObject.put("03104", string4);
                }
            } catch (Throwable unused10) {
            }
            jSONObject.put("11007", System.currentTimeMillis() - j);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused11) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58426a(String str) {
        JSONObject jSONObjectM58427a;
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54404a);
            if (jSONObjectM58402a == null || (jSONObjectM58427a = m58427a()) == null) {
                return null;
            }
            jSONObjectM58402a.put("module_section", jSONObjectM58427a);
            return jSONObjectM58402a.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
