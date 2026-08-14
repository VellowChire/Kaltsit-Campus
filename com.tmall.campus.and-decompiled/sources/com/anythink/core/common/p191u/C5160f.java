package com.anythink.core.common.p191u;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdMixBidInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4552b;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p118e.C4574b;
import com.anythink.core.common.p121h.AbstractC4639bk;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4621at;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4627az;
import com.anythink.core.common.p121h.C4632bd;
import com.anythink.core.common.p121h.C4638bj;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p121h.C4662d;
import com.anythink.core.common.p121h.C4666h;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4676r;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p144k.InterfaceC4818e;
import com.anythink.core.common.p157m.p160b.C4869a;
import com.anythink.core.common.p180o.C5064d;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p182q.C5076e;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p200c.C5156a;
import com.anythink.core.common.p202v.C5176ag;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.p205w.p206a.p207a.C5219d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import com.anythink.core.common.p205w.p206a.p210d.C5227a;
import com.anythink.core.p109c.p112c.C4510b;
import com.anythink.core.p109c.p113d.C4513a;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5267f;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.core.p217mg.api.MgAdInfo;
import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.common.u.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5160f {

    /* JADX INFO: renamed from: a */
    public static final int f17381a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f17382b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f17383c = 7;

    /* JADX INFO: renamed from: d */
    public static final int f17384d = 8;

    /* JADX INFO: renamed from: e */
    public static final int f17385e = 9;

    /* JADX INFO: renamed from: f */
    public static final int f17386f = 10;

    /* JADX INFO: renamed from: g */
    public static final int f17387g = 3;

    /* JADX INFO: renamed from: h */
    public static final int f17388h = 11;

    /* JADX INFO: renamed from: i */
    public static final int f17389i = 12;

    /* JADX INFO: renamed from: j */
    public static final int f17390j = 4;

    /* JADX INFO: renamed from: k */
    public static final int f17391k = 5;

    /* JADX INFO: renamed from: l */
    public static final int f17392l = 5;

    /* JADX INFO: renamed from: m */
    public static final int f17393m = 0;

    /* JADX INFO: renamed from: n */
    public static final int f17394n = 1;

    /* JADX INFO: renamed from: o */
    public static final int f17395o = 1;

    /* JADX INFO: renamed from: p */
    public static final int f17396p = 2;

    /* JADX INFO: renamed from: q */
    public static final int f17397q = 3;

    /* JADX INFO: renamed from: r */
    public static final int f17398r = 1;

    /* JADX INFO: renamed from: s */
    public static final int f17399s = 2;

    /* JADX INFO: renamed from: t */
    public static final int f17400t = 3;

    /* JADX INFO: renamed from: u */
    public static final int f17401u = 4;

    /* JADX INFO: renamed from: v */
    public static final int f17402v = 5;

    /* JADX INFO: renamed from: w */
    public static final int f17403w = 0;

    /* JADX INFO: renamed from: x */
    private static final String f17404x = "f";

    /* JADX INFO: renamed from: b */
    private static void m14168b() {
    }

    /* JADX INFO: renamed from: a */
    public static void m14081a(C4672n c4672n, AdError adError) {
        m14082a(c4672n, adError, (C4652bx) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m14082a(C4672n c4672n, AdError adError, C4652bx c4652bx) {
        try {
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), null);
            c4679u.f13533c = "1004630";
            c4679u.m10386a(c4672n);
            C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
            c4679u.f13541k = c5273lM15749a != null ? c5273lM15749a.m15665al() : "";
            if (adError != null) {
                c4679u.f13546p = adError.printStackTrace();
                c4679u.f13547q = adError.getCode();
            }
            if (c4652bx != null) {
                c4679u.f13548r = c4652bx.m9576G();
                c4679u.f13549s = String.valueOf(C5201o.m14603a(c4652bx));
            }
            c4679u.f13520U = c4672n.m9525aH();
            c4679u.f13521V = c4672n.m9526aI();
            c4679u.f13527ab = c4672n.m9521aD();
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14088a(C4672n c4672n, String str, int i, String str2, String str3, int i2, int i3, AdError adError, int i4, double d, long j, int i5, int i6, String str4, String str5, JSONObject jSONObject, int i7, String str6) {
        String platformMSG;
        C4679u c4679u = new C4679u(str3, String.valueOf(i));
        c4679u.f13533c = "1004631";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = str2;
        c4679u.f13548r = String.valueOf(i2);
        if (!TextUtils.isEmpty(str6)) {
            c4679u.f13549s = AgooConstants.ACK_PACK_ERROR;
        } else {
            c4679u.f13549s = String.valueOf(i3);
        }
        String strM15665al = "";
        c4679u.f13550t = adError != null ? adError.getPlatformCode() : "";
        if (adError == null) {
            platformMSG = "";
        } else {
            platformMSG = adError.getPlatformMSG();
        }
        c4679u.f13551u = platformMSG;
        c4679u.f13552v = String.valueOf(i4);
        c4679u.f13553w = String.valueOf(d);
        if (i3 == 0) {
            c4679u.f13554x = String.valueOf(j);
        }
        c4679u.f13555y = String.valueOf(i5);
        c4679u.f13556z = String.valueOf(i6);
        if (i7 >= -1) {
            c4679u.f13500A = String.valueOf(i7);
        }
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(str);
        if (c5273lM15749a != null) {
            strM15665al = c5273lM15749a.m15665al();
        }
        c4679u.f13541k = strM15665al;
        c4679u.f13520U = str4;
        c4679u.f13521V = str5;
        if (jSONObject != null) {
            c4679u.f13527ab = jSONObject;
        }
        if (c4672n.m10196aB() > 0.0d) {
            c4679u.f13502C = String.valueOf(c4672n.m10196aB());
        }
        if (!TextUtils.isEmpty(c4672n.m10197aC())) {
            c4679u.f13503D = c4672n.m10197aC();
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14078a(final C4672n c4672n, final int i, final AdError adError) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.u.f.1

            /* JADX INFO: renamed from: d */
            final /* synthetic */ int f17408d = -1;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ long f17409e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String strM14058a = C5160f.m14058a(adError, c4672n.m10173Y(), c4672n.m9532aO(), i);
                    C4672n c4672n2 = c4672n;
                    String strM9532aO = c4672n2.m9532aO();
                    int iM10173Y = c4672n.m10173Y();
                    String strM10150M = c4672n.m10150M();
                    String strM9534aQ = c4672n.m9534aQ();
                    int i2 = this.f17408d;
                    int i3 = i;
                    AdError adError2 = adError;
                    int iM10144J = c4672n.m10144J();
                    double dM10148L = c4672n.m10148L();
                    long j = this.f17409e;
                    int iM10202ac = c4672n.m10202ac();
                    C4672n c4672n3 = c4672n;
                    C5160f.m14088a(c4672n2, strM9532aO, iM10173Y, strM10150M, strM9534aQ, i2, i3, adError2, iM10144J, dM10148L, j, iM10202ac, c4672n3.f13469t, c4672n3.m9525aH(), c4672n.m9526aI(), c4672n.m9521aD(), c4672n.m10228ap(), strM14058a);
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    public static void m14079a(final C4672n c4672n, final int i, final AdError adError, final long j) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.u.f.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String strM14058a = C5160f.m14058a(adError, c4672n.m10173Y(), c4672n.m9532aO(), i);
                    C4672n c4672n2 = c4672n;
                    String strM9532aO = c4672n2.m9532aO();
                    int iM10173Y = c4672n.m10173Y();
                    String strM10150M = c4672n.m10150M();
                    String strM9534aQ = c4672n.m9534aQ();
                    int iM10154O = c4672n.m10154O();
                    int i2 = i;
                    AdError adError2 = adError;
                    int iM10144J = c4672n.m10144J();
                    double dM10148L = c4672n.m10148L();
                    long j2 = j;
                    int iM10202ac = c4672n.m10202ac();
                    C4672n c4672n3 = c4672n;
                    C5160f.m14088a(c4672n2, strM9532aO, iM10173Y, strM10150M, strM9534aQ, iM10154O, i2, adError2, iM10144J, dM10148L, j2, iM10202ac, c4672n3.f13469t, c4672n3.m9525aH(), c4672n.m9526aI(), c4672n.m9521aD(), c4672n.m10228ap(), strM14058a);
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    public static void m14148a(String str, String str2, C5273l c5273l, int i, String str3, Map<String, Object> map, C4606ae c4606ae) {
        Object objValueOf;
        String strM15665al;
        try {
            String strM15599A = "";
            C4679u c4679u = new C4679u(c5273l != null ? String.valueOf(c5273l.m15668ao()) : "", "");
            c4679u.f13533c = "1004633";
            c4679u.m10388a(c5273l);
            c4679u.m10384a(c4606ae);
            c4679u.f13534d = str;
            c4679u.f13535e = str2;
            c4679u.f13538h = String.valueOf(c5273l != null ? c5273l.m15676aw() : 0);
            c4679u.f13542l = "0";
            if (c5273l == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(c5273l.m15660ag());
            }
            c4679u.f13545o = String.valueOf(objValueOf);
            c4679u.f13546p = String.valueOf(i);
            c4679u.f13547q = str3;
            c4679u.f13550t = str;
            c4679u.f13551u = "0";
            if (c5273l == null) {
                strM15665al = "";
            } else {
                strM15665al = c5273l.m15665al();
            }
            c4679u.f13541k = strM15665al;
            if (c5273l != null) {
                strM15599A = c5273l.m15599A();
            }
            c4679u.f13520U = strM15599A;
            if (map != null) {
                Object obj = map.get(ATAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    c4679u.f13521V = obj.toString();
                }
                JSONObject jSONObjectM14329a = C5176ag.m14329a(map);
                if (jSONObjectM14329a != null) {
                    c4679u.f13527ab = jSONObjectM14329a;
                }
            }
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14095a(C4672n c4672n, boolean z) {
        if (C4569s.m8182b().m8317g() == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004634";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m10155P());
        c4679u.f13549s = z ? "1" : "0";
        c4679u.f13550t = String.valueOf(c4672n.f13303E);
        if (c4672n.m10173Y() == 66) {
            int iM10216aj = c4672n.m10216aj();
            if (iM10216aj != 0) {
                c4679u.f13551u = String.valueOf(iM10216aj);
            }
            int iM10220al = c4672n.m10220al();
            if (iM10220al != 0) {
                c4679u.f13553w = String.valueOf(iM10220al);
            }
            int iM10222am = c4672n.m10222am();
            if (iM10222am != 0) {
                c4679u.f13554x = String.valueOf(iM10222am);
            }
        }
        c4679u.f13552v = c4672n.m9534aQ();
        c4679u.f13555y = String.valueOf(c4672n.m10236aw());
        c4679u.f13556z = String.valueOf(c4672n.m10235av());
        c4679u.f13500A = String.valueOf(c4672n.m10237ax());
        c4679u.f13501B = c4672n.m10212ah() == 2 ? "2" : "1";
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
        c4679u.f13541k = c5273lM15749a != null ? c5273lM15749a.m15665al() : "";
        c4679u.f13518S = c4672n.m9534aQ();
        c4679u.f13520U = c4672n.m9525aH();
        c4679u.f13521V = c4672n.m9526aI();
        c4679u.f13527ab = c4672n.m9521aD();
        m14097a(c4679u);
        C5158d.m14036a().m14052a(c4679u, c4672n);
    }

    /* JADX INFO: renamed from: a */
    public static void m14166a(String str, String str2, boolean z, int i, C5273l c5273l, C4655c c4655c, String str3, String str4, Map<String, Object> map, C4662d c4662d, C4606ae c4606ae) {
        m14165a(str, str2, z, i, c5273l, c4655c, str3, str4, map, c4662d, 0L, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    public static void m14165a(final String str, final String str2, final boolean z, final int i, final C5273l c5273l, final C4655c c4655c, final String str3, final String str4, final Map<String, Object> map, final C4662d c4662d, final long j, final C4606ae c4606ae) {
        try {
            m14131a(new Runnable() { // from class: com.anythink.core.common.u.f.3
                @Override // java.lang.Runnable
                public final void run() {
                    String strValueOf;
                    Object obj;
                    JSONObject jSONObjectM14329a;
                    try {
                        C4655c c4655c2 = c4655c;
                        C4672n c4672nM9863i = c4655c2 != null ? c4655c2.m9863i() : null;
                        C5273l c5273l2 = c5273l;
                        C4679u c4679u = new C4679u(c5273l2 != null ? String.valueOf(c5273l2.m15668ao()) : "", c4672nM9863i != null ? String.valueOf(c4672nM9863i.m10173Y()) : "");
                        c4679u.f13533c = "1004632";
                        c4679u.f13534d = str;
                        c4679u.f13535e = str2;
                        c4679u.m10386a(c4672nM9863i);
                        if (c4672nM9863i == null) {
                            c4679u.m10384a(c4606ae);
                            C5273l c5273l3 = c5273l;
                            if (c5273l3 != null) {
                                c4679u.f13541k = c5273l3.m15665al();
                                c4679u.f13538h = String.valueOf(c5273l.m15676aw());
                                c4679u.f13545o = String.valueOf(c5273l.m15660ag());
                            }
                        }
                        if (TextUtils.isEmpty(c4679u.f13538h)) {
                            C5273l c5273l4 = c5273l;
                            if (c5273l4 != null) {
                                c4679u.f13538h = String.valueOf(c5273l4.m15676aw());
                            } else {
                                c4679u.f13538h = "0";
                            }
                        }
                        c4679u.f13546p = z ? "1" : "0";
                        c4679u.f13547q = String.valueOf(i);
                        if (c4672nM9863i != null) {
                            strValueOf = String.valueOf(c4672nM9863i.m10155P());
                        } else {
                            strValueOf = BiddingConst.ADN_ID.OTHER;
                        }
                        c4679u.f13548r = strValueOf;
                        c4679u.f13549s = c4672nM9863i != null ? c4672nM9863i.m10150M() : "";
                        c4679u.f13550t = c4672nM9863i != null ? String.valueOf(c4672nM9863i.m10173Y()) : "";
                        c4679u.f13551u = c4672nM9863i != null ? c4672nM9863i.f13474y : "";
                        c4679u.f13552v = str3;
                        c4679u.f13553w = c4672nM9863i != null ? c4672nM9863i.m9533aP() : str;
                        if (c4672nM9863i != null && !TextUtils.equals(str, c4672nM9863i.m9533aP())) {
                            c4679u.f13554x = "1";
                        } else {
                            c4679u.f13554x = "0";
                        }
                        if (c4672nM9863i != null) {
                            c4679u.f13555y = c4672nM9863i.f13469t == 3 ? "1" : "0";
                        } else {
                            c4679u.f13555y = "0";
                        }
                        c4679u.f13556z = str4;
                        C4655c c4655c3 = c4655c;
                        if (c4655c3 != null && c4655c3.m9866l() == "3") {
                            c4679u.f13501B = "1";
                        }
                        long j2 = j;
                        if (j2 > 0) {
                            c4679u.f13500A = String.valueOf(j2);
                        }
                        C5273l c5273l5 = c5273l;
                        c4679u.f13541k = c5273l5 != null ? c5273l5.m15665al() : "";
                        C5273l c5273l6 = c5273l;
                        c4679u.f13518S = c5273l6 != null ? String.valueOf(c5273l6.m15668ao()) : "";
                        if (c4672nM9863i != null) {
                            c4679u.f13520U = c4672nM9863i.m9525aH();
                        } else {
                            C5273l c5273l7 = c5273l;
                            if (c5273l7 != null) {
                                c4679u.f13520U = c5273l7.m15599A();
                            }
                        }
                        if (c4672nM9863i != null) {
                            c4679u.f13521V = c4672nM9863i.m9526aI();
                        } else {
                            Map map2 = map;
                            if (map2 != null && (obj = map2.get(ATAdConst.KEY.CP_PLACEMENT_ID)) != null) {
                                c4679u.f13521V = obj.toString();
                            }
                        }
                        C4662d c4662d2 = c4662d;
                        if (c4662d2 != null) {
                            c4679u.f13523X = c4662d2.m9972a();
                            c4679u.f13524Y = c4662d.m9978b();
                            c4679u.f13525Z = c4662d.m9981c();
                        }
                        if (c4672nM9863i != null) {
                            c4679u.f13527ab = c4672nM9863i.m9521aD();
                        } else {
                            Map map3 = map;
                            if (map3 != null && (jSONObjectM14329a = C5176ag.m14329a(map3)) != null) {
                                c4679u.f13527ab = jSONObjectM14329a;
                            }
                        }
                        C5160f.m14097a(c4679u);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14083a(C4672n c4672n, AdError adError, Map<String, Object> map) {
        if (C4569s.m8182b().m8317g() == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004636";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m10155P());
        if (adError != null) {
            c4679u.f13549s = adError.getCode();
            c4679u.f13550t = adError.getPlatformCode();
            c4679u.f13551u = adError.getPlatformMSG();
        }
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
        c4679u.f13541k = c5273lM15749a != null ? c5273lM15749a.m15665al() : "";
        c4679u.f13518S = c4672n.m9534aQ();
        if (map != null) {
            try {
                if (map.containsKey("offer_id")) {
                    c4679u.f13552v = map.get("offer_id").toString();
                }
                if (map.containsKey("rv_anim_type") && c4672n.m9534aQ().equals("1")) {
                    c4679u.f13553w = map.get("rv_anim_type").toString();
                }
            } catch (Throwable unused) {
            }
        }
        c4679u.f13520U = c4672n.m9525aH();
        c4679u.f13521V = c4672n.m9526aI();
        c4679u.f13527ab = c4672n.m9521aD();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14162a(String str, String str2, String str3, String str4, String str5, String str6, String str7, ATAdRequest aTAdRequest) {
        m14163a(str, str2, str3, str4, str5, str6, str7, aTAdRequest, "", 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m14163a(String str, String str2, String str3, String str4, String str5, String str6, String str7, ATAdRequest aTAdRequest, String str8, int i) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004616";
        c4679u.m10383a(aTAdRequest);
        c4679u.f13535e = str5;
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = str4;
        c4679u.f13550t = str6;
        c4679u.f13551u = str7;
        c4679u.f13552v = String.valueOf(C5202p.m14652a(C4569s.m8182b().m8317g()) ? 1 : 0);
        c4679u.f13553w = String.valueOf(C5265d.m15349a().m15207aA());
        c4679u.f13554x = str8;
        if (i > 0) {
            c4679u.f13555y = String.valueOf(i);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14142a(String str, String str2, long j, long j2, long j3, ATAdRequest aTAdRequest) {
        m14143a(str, str2, j, j2, j3, aTAdRequest, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m14143a(String str, String str2, long j, long j2, long j3, ATAdRequest aTAdRequest, String str3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004635";
        c4679u.m10383a(aTAdRequest);
        if (!TextUtils.isEmpty(str2)) {
            c4679u.f13535e = str2;
        }
        c4679u.f13546p = str;
        c4679u.f13547q = String.valueOf(j);
        c4679u.f13548r = String.valueOf(j2);
        c4679u.f13549s = String.valueOf(j3);
        c4679u.f13550t = String.valueOf(C5265d.m15349a().m15207aA());
        c4679u.f13551u = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14157a(String str, String str2, String str3, String str4) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004637";
        c4679u.f13535e = str;
        c4679u.f13546p = str2;
        c4679u.f13547q = str3;
        c4679u.f13548r = str4;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14152a(String str, String str2, String str3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004772";
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14104a(AbstractC4681w abstractC4681w, C4682x c4682x, String str) {
        m14107a(abstractC4681w, c4682x, false, str, 0.0d, 0.0d, 0L);
    }

    /* JADX INFO: renamed from: a */
    private static void m14098a(AbstractC4681w abstractC4681w, C4682x c4682x, double d, double d2, long j) {
        m14107a(abstractC4681w, c4682x, true, "", d, d2, j);
    }

    /* JADX INFO: renamed from: a */
    private static void m14107a(AbstractC4681w abstractC4681w, C4682x c4682x, boolean z, String str, double d, double d2, long j) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004764";
        c4679u.m10387a(c4682x);
        if (abstractC4681w != null) {
            c4679u.f13546p = String.valueOf(abstractC4681w.mo9201a());
            if (abstractC4681w instanceof C4676r) {
                c4679u.f13548r = ((C4676r) abstractC4681w).m9272Q();
                c4679u.f13549s = abstractC4681w.m10495i();
            }
            c4679u.f13550t = abstractC4681w.m10519q();
        }
        if (c4682x != null) {
            c4679u.f13547q = String.valueOf(c4682x.f13643b);
            AbstractC4683y abstractC4683y = c4682x.f13661t;
            if (abstractC4683y != null) {
                c4679u.f13555y = String.valueOf(abstractC4683y.m10820y());
            }
        }
        c4679u.f13551u = z ? "1" : "2";
        if (!TextUtils.isEmpty(str)) {
            c4679u.f13552v = str;
        }
        if (d > 0.0d) {
            c4679u.f13553w = String.valueOf(Math.round(d / 1024.0d));
        }
        if (d2 > 0.0d) {
            c4679u.f13554x = String.valueOf(Math.round(d2 / 1024.0d));
        }
        if (j > 0) {
            c4679u.f13556z = String.valueOf(j);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14075a(C4672n c4672n) {
        try {
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
            c4679u.f13533c = "1004640";
            c4679u.m10386a(c4672n);
            c4679u.f13546p = String.valueOf(c4672n.m10173Y());
            c4679u.f13547q = c4672n.m10150M();
            c4679u.f13548r = String.valueOf(c4672n.m10154O());
            c4679u.f13549s = String.valueOf(c4672n.m10198aa());
            c4679u.f13550t = String.valueOf(c4672n.m10200ab());
            c4679u.f13520U = c4672n.m9525aH();
            c4679u.f13521V = c4672n.m9526aI();
            c4679u.f13527ab = c4672n.m9521aD();
            c4679u.f13518S = c4672n.m9534aQ();
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14182c(C4672n c4672n, String str) {
        try {
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
            c4679u.f13533c = "1004639";
            c4679u.m10386a(c4672n);
            c4679u.f13546p = String.valueOf(c4672n.m10173Y());
            c4679u.f13547q = c4672n.m10150M();
            c4679u.f13548r = String.valueOf(c4672n.m10154O());
            c4679u.f13549s = str;
            c4679u.f13518S = c4672n.m9534aQ();
            c4679u.f13520U = c4672n.m9525aH();
            c4679u.f13521V = c4672n.m9526aI();
            c4679u.f13527ab = c4672n.m9521aD();
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14061a(int i, int i2, int i3, int i4) {
        C4679u c4679u = new C4679u(null, String.valueOf(i4));
        c4679u.f13533c = "1004641";
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = String.valueOf(i2);
        c4679u.f13548r = String.valueOf(i3);
        c4679u.f13549s = String.valueOf(i4);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14155a(String str, String str2, String str3, int i, String str4, String str5, String str6) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004642";
        c4679u.f13534d = str;
        c4679u.f13528ac = str5;
        c4679u.f13529ad = str6;
        c4679u.f13546p = str2;
        c4679u.f13547q = str3;
        c4679u.f13548r = String.valueOf(i);
        if (i == 3 || i == 10) {
            c4679u.f13549s = str4;
        } else if (i == 2) {
            c4679u.f13550t = "0";
            c4679u.f13551u = "0.0";
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14144a(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, int i2, long j2, long j3, String str11, String str12) {
        C4679u c4679u = new C4679u(null, str3);
        c4679u.f13533c = "1004711";
        c4679u.f13534d = str;
        c4679u.f13528ac = str11;
        c4679u.f13529ad = str12;
        c4679u.f13535e = str2;
        c4679u.f13540j = String.valueOf(j);
        c4679u.f13546p = str3;
        c4679u.f13547q = str4;
        c4679u.f13548r = str5;
        c4679u.f13549s = str6;
        if (!TextUtils.isEmpty(str7)) {
            c4679u.f13550t = String.valueOf(str7.contains("data/data") ? 1 : 2);
        }
        c4679u.f13551u = str8;
        c4679u.f13552v = String.valueOf(i);
        c4679u.f13553w = str9;
        if (!"1".equals(str9)) {
            c4679u.f13554x = str10;
        }
        c4679u.f13555y = String.valueOf(i2);
        c4679u.f13556z = String.valueOf(j2 / 1024.0f);
        c4679u.f13500A = String.valueOf(j3);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14161a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9) {
        C4679u c4679u = new C4679u(null, str3);
        c4679u.f13533c = "1004712";
        c4679u.f13534d = str;
        c4679u.f13528ac = str8;
        c4679u.f13529ad = str9;
        c4679u.f13535e = str2;
        c4679u.f13540j = String.valueOf(System.currentTimeMillis());
        c4679u.f13546p = str3;
        c4679u.f13547q = str4;
        c4679u.f13548r = str5;
        c4679u.f13549s = str6;
        c4679u.f13550t = str7;
        c4679u.f13551u = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14064a(int i, long j, long j2, String str) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004644";
        c4679u.f13536f = str;
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = String.valueOf(j);
        c4679u.f13548r = String.valueOf(j2);
        c4679u.f13549s = String.valueOf(j2 - j);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14065a(int i, long j, long j2, String str, String str2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004651";
        c4679u.f13536f = str;
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = String.valueOf(j2 - j);
        c4679u.f13548r = str2;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14096a(C4672n c4672n, boolean z, long j, long j2, long j3) {
        try {
            if (C4569s.m8182b().m8317g() == null) {
                return;
            }
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
            c4679u.f13533c = "1004643";
            c4679u.m10386a(c4672n);
            c4679u.f13546p = c4672n.m9534aQ();
            c4679u.f13547q = String.valueOf(j);
            c4679u.f13548r = String.valueOf(j2);
            c4679u.f13549s = String.valueOf(j3);
            c4679u.f13550t = String.valueOf(c4672n.m10173Y());
            c4679u.f13551u = c4672n.m10150M();
            c4679u.f13552v = String.valueOf(c4672n.m10155P());
            c4679u.f13553w = String.valueOf(c4672n.f13303E);
            c4679u.f13554x = z ? "1" : "0";
            C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
            c4679u.f13541k = c5273lM15749a != null ? c5273lM15749a.m15665al() : "";
            c4679u.f13518S = c4672n.m9534aQ();
            c4679u.f13520U = c4672n.m9525aH();
            c4679u.f13521V = c4672n.m9526aI();
            c4679u.f13527ab = c4672n.m9521aD();
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14156a(String str, String str2, String str3, C4672n c4672n, C5273l c5273l, String str4, String str5) {
        try {
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
            c4679u.f13533c = str;
            c4679u.m10386a(c4672n);
            c4679u.f13534d = c4672n.m9533aP();
            c4679u.f13535e = str2;
            c4679u.f13541k = c5273l != null ? c5273l.m15665al() : "";
            c4679u.f13546p = String.valueOf(c4672n.m10173Y());
            c4679u.f13547q = c4672n.m10150M();
            c4679u.f13548r = c4672n.m10357z();
            c4679u.f13549s = c4672n.m10312o();
            c4679u.f13550t = c4672n.f13306H;
            c4679u.f13551u = str4;
            c4679u.f13552v = str5;
            c4679u.f13553w = str3;
            c4679u.f13520U = c4672n.m9525aH();
            c4679u.f13521V = c4672n.m9526aI();
            c4679u.f13527ab = c4672n.m9521aD();
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14113a(C4682x c4682x, AbstractC4681w abstractC4681w, int i) {
        try {
            C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
            c4679u.f13533c = "1004679";
            c4679u.m10387a(c4682x);
            if (abstractC4681w instanceof C4676r) {
                c4679u.f13546p = ((C4676r) abstractC4681w).m9272Q();
            }
            c4679u.f13547q = c4682x.f13646e;
            c4679u.f13548r = abstractC4681w.m10495i();
            c4679u.f13549s = String.valueOf(abstractC4681w.mo9201a());
            c4679u.f13550t = abstractC4681w.m10478c();
            c4679u.f13551u = abstractC4681w.m10481d();
            c4679u.f13552v = String.valueOf(i);
            m14097a(c4679u);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14150a(String str, String str2, C5273l c5273l, String str3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004646";
        c4679u.f13534d = str;
        c4679u.f13535e = str2;
        c4679u.f13538h = String.valueOf(c5273l.m15676aw());
        c4679u.f13545o = String.valueOf(c5273l.m15660ag());
        c4679u.f13541k = c5273l.m15665al();
        c4679u.f13553w = String.valueOf(str3);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14180b(String str, String str2, String str3) {
        m14181b(str, str2, str3, "");
    }

    /* JADX INFO: renamed from: b */
    public static void m14181b(String str, String str2, String str3, String str4) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004647";
        c4679u.f13536f = str3;
        c4679u.f13546p = str2;
        c4679u.f13547q = str;
        c4679u.f13548r = str4;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14124a(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, String str3, String str4) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004648";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = String.valueOf(abstractC4681w.mo9201a());
        c4679u.f13548r = str;
        c4679u.f13549s = str2;
        c4679u.f13550t = str3;
        c4679u.f13551u = str4;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14123a(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, int i, int i2, String str3) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004650";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = String.valueOf(abstractC4681w.mo9201a());
        c4679u.f13548r = str;
        c4679u.f13549s = str2;
        c4679u.f13550t = String.valueOf(i);
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13552v = String.valueOf(((C4676r) abstractC4681w).m9272Q());
        }
        c4679u.f13553w = String.valueOf(c4682x.f13643b);
        if (i2 > 0) {
            c4679u.f13554x = String.valueOf(i2);
        }
        c4679u.f13555y = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14121a(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, int i) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        boolean z = i == 0;
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004728";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = String.valueOf(c4682x.f13661t.m10660O());
        c4679u.f13548r = String.valueOf(z ? 1 : 2);
        c4679u.f13549s = str;
        c4679u.f13550t = str2;
        if (!z) {
            c4679u.f13551u = String.valueOf(i);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14105a(AbstractC4681w abstractC4681w, C4682x c4682x, String str, String str2) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004652";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(c4682x.f13651j);
        c4679u.f13547q = c4682x.f13646e;
        if (abstractC4681w instanceof C4627az) {
            c4679u.f13548r = "1";
        } else if (abstractC4681w instanceof C4676r) {
            c4679u.f13548r = "2";
        } else if (abstractC4681w instanceof C4638bj) {
            c4679u.f13548r = "3";
        }
        c4679u.f13549s = str;
        c4679u.f13550t = str2;
        c4679u.f13551u = abstractC4681w.m10495i();
        c4679u.f13552v = abstractC4681w.m10498j();
        c4679u.f13553w = abstractC4681w.m10525t();
        c4679u.f13554x = abstractC4681w.m10501k();
        c4679u.f13555y = abstractC4681w.m10504l();
        c4679u.f13556z = abstractC4681w.m10507m();
        c4679u.f13500A = abstractC4681w.m10510n();
        c4679u.f13501B = abstractC4681w.m10519q();
        try {
            if (abstractC4681w instanceof AbstractC4639bk) {
                StringBuilder sb = new StringBuilder();
                String strM9280V = ((AbstractC4639bk) abstractC4681w).m9280V();
                if (!TextUtils.isEmpty(strM9280V)) {
                    JSONArray jSONArray = new JSONArray(strM9280V);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        sb.append(jSONArray.optString(i));
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    if (sb.length() > 1) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    c4679u.f13502C = sb.toString();
                }
            }
        } catch (Throwable unused) {
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14059a() {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004657";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14070a(C4625ax c4625ax, double d, String str, double d2, double d3, double d4, double d5, String str2, String str3, boolean z) {
        m14071a(c4625ax, d, str, d2, d3, d4, d5, str2, str3, z, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public static void m14071a(C4625ax c4625ax, double d, String str, double d2, double d3, double d4, double d5, String str2, String str3, boolean z, double d6) {
        C4679u c4679u = new C4679u(String.valueOf(c4625ax.m9155o()), String.valueOf(c4625ax.m9152l()));
        C4672n c4672nM9117A = c4625ax.m9117A();
        c4679u.f13533c = "1004659";
        c4679u.m10386a(c4672nM9117A);
        c4679u.f13541k = c4625ax.m9154n();
        c4679u.f13546p = String.valueOf(c4625ax.m9152l());
        c4679u.f13547q = c4625ax.m9153m();
        c4679u.f13548r = String.valueOf(d);
        c4679u.f13549s = str;
        c4679u.f13520U = c4625ax.m9156p();
        c4679u.f13521V = c4625ax.m9157q();
        c4679u.f13550t = String.valueOf(d2);
        c4679u.f13551u = String.valueOf(d3);
        c4679u.f13552v = c4625ax.m9160t();
        c4679u.f13553w = String.valueOf(c4625ax.m9161u());
        c4679u.f13554x = String.valueOf(c4625ax.m9149i());
        c4679u.f13555y = String.valueOf(d4);
        if (c4625ax.m9143d() != null) {
            c4679u.f13556z = c4625ax.m9143d();
        }
        Double dM9163w = c4625ax.m9163w();
        if (dM9163w != null) {
            c4679u.f13500A = String.valueOf(dM9163w);
        }
        if (c4625ax.m9152l() == 66 && d5 > 0.0d) {
            c4679u.f13501B = String.valueOf(d3 / d5);
        }
        c4679u.f13502C = c4625ax.m9119C();
        c4679u.f13503D = z ? "1" : null;
        c4679u.f13504E = str2;
        if (!TextUtils.isEmpty(str3)) {
            c4679u.f13505F = str3;
        }
        ATAdMixBidInfo.BidEntity bidEntityM9128a = c4625ax.m9128a();
        if (bidEntityM9128a != null) {
            if (!TextUtils.isEmpty(bidEntityM9128a.getAdUserName())) {
                c4679u.f13506G = bidEntityM9128a.getAdUserName();
            }
            if (!TextUtils.isEmpty(bidEntityM9128a.getAdTittle())) {
                c4679u.f13507H = bidEntityM9128a.getAdTittle();
            }
            if (!TextUtils.isEmpty(bidEntityM9128a.getAdPackageName())) {
                c4679u.f13511L = bidEntityM9128a.getAdPackageName();
            }
        }
        c4679u.f13508I = String.valueOf(c4625ax.m9122F());
        MgComparedResult mgComparedResultM9123G = c4625ax.m9123G();
        if (mgComparedResultM9123G != null && C4515c.b.m7704a(c4625ax.m9164x())) {
            c4679u.f13509J = mgComparedResultM9123G.isMgWin() ? "1" : "2";
            c4679u.f13510K = String.valueOf(mgComparedResultM9123G.getCpCostTime());
        }
        c4679u.f13512M = String.valueOf(c4625ax.m9124H());
        c4679u.f13513N = String.valueOf(c4625ax.m9125I());
        if (c4625ax.m9152l() == 8 && d6 > 0.0d) {
            c4679u.f13514O = String.valueOf(C4513a.m7663a(8, String.valueOf(d6)));
        }
        if (c4625ax.m9126J() > 0.0d) {
            c4679u.f13515P = String.valueOf(c4625ax.m9126J());
        }
        if (!TextUtils.isEmpty(c4625ax.m9127K())) {
            c4679u.f13516Q = c4625ax.m9127K();
        }
        if (c4672nM9117A != null) {
            String strM10208af = c4672nM9117A.m10208af();
            if (!TextUtils.isEmpty(strM10208af)) {
                c4679u.f13517R = strM10208af;
            }
        }
        c4679u.f13527ab = c4625ax.m9158r();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14072a(C4652bx c4652bx, C4601a c4601a, long j, boolean z, boolean z2, boolean z3) {
        Object objValueOf;
        String strM15665al;
        C4679u c4679u = new C4679u(String.valueOf(c4601a.f12359f), String.valueOf(c4652bx.m9795n()));
        c4679u.f13533c = "1004660";
        c4679u.m10385a(c4652bx);
        C4659cd c4659cd = c4601a.f12367n;
        C5273l c5273lM9907a = c4659cd != null ? c4659cd.m9907a() : null;
        c4679u.f13534d = c4601a.f12357d;
        c4679u.f13535e = c4601a.f12358e;
        String strM15599A = "";
        c4679u.f13538h = String.valueOf(c5273lM9907a != null ? Integer.valueOf(c5273lM9907a.m15676aw()) : "");
        if (c5273lM9907a == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(c5273lM9907a.m15660ag());
        }
        c4679u.f13545o = String.valueOf(objValueOf);
        if (c5273lM9907a == null) {
            strM15665al = "";
        } else {
            strM15665al = c5273lM9907a.m15665al();
        }
        c4679u.f13541k = strM15665al;
        c4679u.f13546p = String.valueOf(c4652bx.m9795n());
        c4679u.f13547q = c4652bx.m9576G();
        c4679u.f13548r = z ? "1" : "2";
        c4679u.f13549s = String.valueOf(j);
        c4679u.f13550t = z2 ? "1" : "2";
        c4679u.f13551u = z3 ? "1" : "2";
        if (c5273lM9907a != null) {
            try {
                strM15599A = c5273lM9907a.m15599A();
            } catch (Throwable unused) {
            }
        }
        c4679u.f13520U = strM15599A;
        Map<String, Object> map = c4601a.f12356c.f12588g;
        if (map != null) {
            try {
                Object obj = map.get(ATAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    c4679u.f13521V = obj.toString();
                }
            } catch (Throwable unused2) {
            }
            try {
                JSONObject jSONObjectM14329a = C5176ag.m14329a(c4601a.f12356c.f12588g);
                if (jSONObjectM14329a != null) {
                    c4679u.f13527ab = jSONObjectM14329a;
                }
            } catch (Throwable unused3) {
            }
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14135a(String str, C4652bx c4652bx, boolean z, long j, C4601a c4601a) {
        C5273l c5273lM9907a = c4601a != null ? c4601a.f12367n.m9907a() : null;
        C4679u c4679u = new C4679u(String.valueOf(c4601a.f12359f), String.valueOf(c4652bx.m9795n()));
        c4679u.f13533c = "1004665";
        c4679u.m10385a(c4652bx);
        c4679u.f13535e = str;
        String strM15599A = "";
        c4679u.f13541k = c5273lM9907a != null ? c5273lM9907a.m15665al() : "";
        c4679u.f13546p = String.valueOf(c4652bx.m9795n());
        c4679u.f13547q = c4652bx.m9576G();
        c4679u.f13548r = String.valueOf(z ? 1 : 2);
        c4679u.f13549s = String.valueOf(j);
        if (c5273lM9907a != null) {
            try {
                strM15599A = c5273lM9907a.m15599A();
            } catch (Throwable unused) {
            }
        }
        c4679u.f13520U = strM15599A;
        Map<String, Object> map = c4601a.f12356c.f12588g;
        if (map != null) {
            try {
                Object obj = map.get(ATAdConst.KEY.CP_PLACEMENT_ID);
                if (obj != null) {
                    c4679u.f13521V = obj.toString();
                }
            } catch (Throwable unused2) {
            }
            try {
                JSONObject jSONObjectM14329a = C5176ag.m14329a(c4601a.f12356c.f12588g);
                if (jSONObjectM14329a != null) {
                    c4679u.f13527ab = jSONObjectM14329a;
                }
            } catch (Throwable unused3) {
            }
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14073a(C4661cf c4661cf) {
        if (c4661cf == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4661cf.m9958m(), String.valueOf(c4661cf.m9956k()));
        c4679u.f13533c = "1004667";
        C4672n c4672nM9970y = c4661cf.m9970y();
        c4679u.m10386a(c4672nM9970y);
        c4679u.f13546p = String.valueOf(c4661cf.m9956k());
        c4679u.f13547q = c4661cf.m9957l();
        c4679u.f13548r = c4661cf.m9952g();
        c4679u.f13549s = c4661cf.m9953h();
        c4679u.f13550t = c4661cf.m9951f();
        c4679u.f13551u = c4661cf.m9950e();
        c4679u.f13552v = c4661cf.m9955j();
        c4679u.f13553w = c4661cf.m9954i();
        c4679u.f13554x = String.valueOf(c4661cf.m9960o());
        c4679u.f13555y = String.valueOf(c4661cf.m9961p());
        c4679u.f13556z = String.valueOf(c4661cf.m9963r());
        c4679u.f13500A = String.valueOf(c4661cf.m9965t());
        c4679u.f13501B = String.valueOf(c4661cf.m9966u());
        if (c4661cf.m9942b() != null) {
            c4679u.f13502C = c4661cf.m9942b();
        }
        Double dM9946c = c4661cf.m9946c();
        if (dM9946c != null) {
            c4679u.f13503D = String.valueOf(dM9946c);
        }
        c4679u.f13527ab = c4661cf.m9959n();
        if (c4661cf.m9956k() == 66 && c4661cf.m9968w().doubleValue() > 0.0d) {
            c4679u.f13504E = String.valueOf(c4661cf.m9965t() / c4661cf.m9968w().doubleValue());
        }
        c4679u.f13505F = c4661cf.m9930B();
        if (c4672nM9970y != null) {
            String strM10238ay = c4672nM9970y.m10238ay();
            if (!TextUtils.isEmpty(strM10238ay)) {
                c4679u.f13506G = strM10238ay;
            }
        }
        MgComparedResult mgComparedResultM9931C = c4661cf.m9931C();
        if (mgComparedResultM9931C != null && C4515c.b.m7704a(c4661cf.m9969x())) {
            MgAdInfo mgAdInfo = mgComparedResultM9931C.getMgAdInfo();
            c4679u.f13507H = mgAdInfo != null ? String.valueOf(mgAdInfo.getUSDEcpm()) : "0";
            c4679u.f13508I = String.valueOf(mgComparedResultM9931C.getCpCostTime());
        }
        c4679u.f13509J = String.valueOf(c4661cf.m9962q());
        if (c4672nM9970y != null) {
            String strM10208af = c4672nM9970y.m10208af();
            if (!TextUtils.isEmpty(strM10208af)) {
                c4679u.f13510K = strM10208af;
            }
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14080a(C4672n c4672n, int i, String str, double d, double d2, String str2, String str3, String str4, String str5) {
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(i));
        c4679u.f13533c = "1004668";
        c4679u.m10386a(c4672n);
        c4679u.f13535e = c4672n.m9532aO();
        c4679u.f13528ac = str4;
        c4679u.f13529ad = str5;
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = str;
        c4679u.f13548r = String.valueOf(d);
        c4679u.f13549s = str2;
        c4679u.f13550t = str3;
        c4679u.f13551u = String.valueOf(d2);
        c4679u.f13541k = c4672n.m9531aN();
        c4679u.f13538h = String.valueOf(c4672n.m10175Z());
        c4679u.f13545o = String.valueOf(c4672n.m9530aM());
        c4679u.f13520U = c4672n.m9525aH();
        c4679u.f13521V = c4672n.m9526aI();
        c4679u.f13527ab = c4672n.m9521aD();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14089a(C4672n c4672n, String str, String str2) {
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004669";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = str;
        c4679u.f13548r = str2;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14110a(C4682x c4682x, int i, String str, Map<String, JSONArray> map, int i2, int i3, int i4, String str2, int i5, int i6, long j, String str3, int i7, boolean z) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004675";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13549s = String.valueOf(i2);
        c4679u.f13550t = String.valueOf(i3);
        c4679u.f13551u = String.valueOf(i4);
        c4679u.f13552v = str2;
        c4679u.f13553w = String.valueOf(i5);
        if (i6 >= 0) {
            c4679u.f13554x = String.valueOf(i6);
        }
        if (j > 0) {
            c4679u.f13555y = String.valueOf(j);
        }
        if (!TextUtils.isEmpty(str3)) {
            c4679u.f13556z = str3;
        }
        if (i7 > 0) {
            c4679u.f13500A = String.valueOf(i7);
        }
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, JSONArray> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                c4679u.f13501B = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        if (z) {
            c4679u.f13502C = "1";
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14159a(final String str, final String str2, final String str3, final String str4, final String str5, final int i, final boolean z, final String str6, final String str7) {
        m14131a(new Runnable() { // from class: com.anythink.core.common.u.f.4
            @Override // java.lang.Runnable
            public final void run() {
                C4679u c4679u = new C4679u(str4, str5);
                c4679u.f13533c = "1004680";
                c4679u.f13534d = str;
                c4679u.f13535e = str2;
                c4679u.f13546p = str3;
                c4679u.f13547q = String.valueOf(i);
                c4679u.f13548r = z ? "1" : "0";
                String str8 = ((PowerManager) C4569s.m8182b().m8317g().getSystemService("power")).isScreenOn() ? "1" : "0";
                c4679u.f13549s = str8;
                c4679u.f13550t = C5202p.m14652a(C4569s.m8182b().m8317g()) ? "1" : "0";
                c4679u.f13551u = str7;
                c4679u.f13552v = str6;
                C5160f.m14097a(c4679u);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m14164a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, String str13) {
        C4679u c4679u = new C4679u("", "");
        if (TextUtils.isEmpty(c4679u.f13533c)) {
            c4679u.f13533c = "1004685";
        }
        if (!TextUtils.isEmpty(str)) {
            c4679u.f13546p = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            c4679u.f13547q = str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            c4679u.f13548r = str3;
        }
        if (!TextUtils.isEmpty(str4)) {
            c4679u.f13549s = str4;
        }
        if (!TextUtils.isEmpty(str5)) {
            c4679u.f13550t = str5;
        }
        if (!TextUtils.isEmpty(str6)) {
            c4679u.f13551u = str6;
        }
        if (!TextUtils.isEmpty(str7)) {
            c4679u.f13552v = str7;
        }
        if (!TextUtils.isEmpty(str8)) {
            c4679u.f13553w = str8;
        }
        if (!TextUtils.isEmpty(str9)) {
            c4679u.f13554x = str9;
        }
        if (!TextUtils.isEmpty(str10)) {
            c4679u.f13555y = str10;
        }
        if (!TextUtils.isEmpty(str11)) {
            c4679u.f13556z = str11;
        }
        if (i > 0) {
            c4679u.f13501B = String.valueOf(i);
        }
        c4679u.f13500A = "0";
        if (!TextUtils.isEmpty(str12)) {
            c4679u.f13502C = str12;
        }
        if (!TextUtils.isEmpty(str13)) {
            c4679u.f13503D = str13;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14151a(String str, String str2, C5273l c5273l, String str3, C4655c c4655c, long j, ATAdRequest aTAdRequest) {
        String string;
        if (c4655c != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(c4655c.m9863i().m10173Y());
            string = sb.toString();
        } else {
            string = null;
        }
        C4679u c4679u = new C4679u("4", string);
        c4679u.f13533c = "1004690";
        c4679u.m10383a(aTAdRequest);
        c4679u.m10388a(c5273l);
        c4679u.f13534d = str2;
        c4679u.f13535e = str;
        if (c5273l != null) {
            c4679u.f13545o = String.valueOf(c5273l.m15660ag());
            c4679u.f13538h = String.valueOf(c5273l.m15676aw());
            c4679u.f13541k = c5273l.m15665al();
        }
        if (c4655c != null) {
            c4679u.m10386a(c4655c.m9863i());
        }
        c4679u.f13546p = str3;
        if (c4655c != null) {
            c4679u.f13547q = c4655c.m9866l();
            c4679u.f13548r = c4679u.f13519T;
            c4679u.f13549s = c4655c.m9863i() != null ? c4655c.m9863i().m10150M() : "";
        }
        c4679u.f13550t = "1";
        c4679u.f13551u = String.valueOf(j);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14158a(String str, String str2, String str3, String str4, String str5) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004688";
        if (!TextUtils.isEmpty(str)) {
            c4679u.f13535e = str;
        }
        c4679u.f13546p = str2;
        c4679u.f13547q = str3;
        c4679u.f13548r = str4;
        c4679u.f13549s = str5;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14137a(final String str, final C4672n c4672n, final String str2, final String str3, final String str4, final int i, final int i2, final long j) {
        if (C4569s.m8182b().m8317g() == null) {
            return;
        }
        m14131a(new Runnable() { // from class: com.anythink.core.common.u.f.5
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C4679u c4679u = new C4679u(String.valueOf(i2), "");
                    c4679u.f13533c = "1004691";
                    c4679u.m10386a(c4672n);
                    C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                    if (c5263bM15374b == null || c5263bM15374b.m15183J() || !c5263bM15374b.m15269h() || C5156a.m14025a(c5263bM15374b, c4679u)) {
                        return;
                    }
                    c4679u.f13534d = str2;
                    c4679u.f13535e = str3;
                    c4679u.m10386a(c4672n);
                    c4679u.f13546p = str;
                    c4679u.f13547q = str4;
                    long j2 = j;
                    if (j2 >= 0) {
                        c4679u.f13548r = String.valueOf(j2);
                    }
                    int i3 = i;
                    if (i3 > 0) {
                        c4679u.f13549s = String.valueOf(i3);
                    }
                    C5064d c5064dM13310b = C5065e.m13304a().m13310b();
                    if (c5064dM13310b != null) {
                        c4679u.f13550t = String.valueOf(c5064dM13310b.m13296a());
                        c4679u.f13551u = String.valueOf(c5064dM13310b.m13300e());
                        c4679u.f13552v = String.valueOf(c5064dM13310b.m13301f());
                        c4679u.f13553w = String.valueOf(c5064dM13310b.m13297b());
                        c4679u.f13554x = String.valueOf(c5064dM13310b.m13302g());
                        c4679u.f13555y = String.valueOf(c5064dM13310b.m13303h());
                        c4679u.f13556z = String.valueOf(c5064dM13310b.m13298c());
                        c4679u.f13500A = String.valueOf(c5064dM13310b.m13299d());
                    }
                    c4679u.f13501B = String.valueOf(C5065e.m13304a().m13313e());
                    C5160f.m14097a(c4679u);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m14112a(C4682x c4682x, AbstractC4681w abstractC4681w) {
        if (abstractC4681w == null || c4682x == null || !(abstractC4681w instanceof AbstractC4639bk)) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004697";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = abstractC4681w.m10498j();
        c4679u.f13548r = ((AbstractC4639bk) abstractC4681w).m9272Q();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14146a(String str, String str2, C4672n c4672n, String str3, String str4, C5273l c5273l, boolean z, String str5, String str6, String str7) {
        C4679u c4679u = new C4679u(str3, "");
        c4679u.f13533c = "1004693";
        c4679u.m10386a(c4672n);
        c4679u.f13534d = str4;
        c4679u.f13535e = str;
        if (c5273l != null) {
            c4679u.f13538h = String.valueOf(c5273l.m15676aw());
            c4679u.f13545o = String.valueOf(c5273l.m15660ag());
            c4679u.f13541k = c5273l.m15665al();
        }
        c4679u.f13546p = z ? "1" : "2";
        c4679u.f13547q = str5;
        c4679u.f13548r = str6;
        if (c5273l != null) {
            c4679u.f13549s = c5273l.m15741y() == 1 ? "1" : "2";
        }
        c4679u.f13550t = str2;
        c4679u.f13551u = str7;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14149a(String str, String str2, C5273l c5273l, C4672n c4672n, boolean z, boolean z2, boolean z3, String str3, String str4, String str5) {
        C4679u c4679u = new C4679u(null, "");
        c4679u.f13533c = "1004694";
        c4679u.m10386a(c4672n);
        c4679u.m10388a(c5273l);
        c4679u.f13534d = str3;
        c4679u.f13535e = str;
        if (c5273l != null) {
            c4679u.f13538h = String.valueOf(c5273l.m15676aw());
            c4679u.f13545o = String.valueOf(c5273l.m15660ag());
            c4679u.f13541k = c5273l.m15665al();
        }
        c4679u.f13542l = str5;
        c4679u.f13546p = z ? "1" : "0";
        c4679u.f13547q = z3 ? "1" : "0";
        c4679u.f13548r = z2 ? "1" : "0";
        c4679u.f13549s = str2;
        c4679u.f13550t = str4;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14086a(C4672n c4672n, C5273l c5273l, String str, String str2, String str3, String str4, String str5) {
        C4679u c4679u = new C4679u(null, str);
        c4679u.f13533c = "1004695";
        c4679u.m10386a(c4672n);
        if (c5273l != null) {
            c4679u.f13541k = c5273l.m15665al();
        }
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = str4;
        c4679u.f13550t = str5;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14085a(C4672n c4672n, C5273l c5273l, String str, String str2, String str3, int i) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004696";
        c4679u.m10386a(c4672n);
        if (c5273l != null) {
            c4679u.f13541k = c5273l.m15665al();
        }
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14117a(C4682x c4682x, AbstractC4681w abstractC4681w, int i, boolean z) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004698";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = abstractC4681w.m10498j();
        c4679u.f13548r = abstractC4681w instanceof C4676r ? ((C4676r) abstractC4681w).m9272Q() : "";
        c4679u.f13549s = String.valueOf(c4682x.f13643b);
        c4679u.f13550t = String.valueOf(c4682x.f13650i);
        c4679u.f13551u = String.valueOf(i);
        c4679u.f13552v = String.valueOf(c4682x.f13653l);
        if (i != 5) {
            c4679u.f13553w = z ? "1" : "2";
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14125a(C4682x c4682x, AbstractC4681w abstractC4681w, boolean z, int i, int i2, long j, long j2) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004699";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = z ? "2" : "1";
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13548r = String.valueOf(j);
        c4679u.f13549s = String.valueOf(j2);
        c4679u.f13550t = String.valueOf(c4682x.f13643b);
        c4679u.f13551u = String.valueOf(i2);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13552v = String.valueOf(c4676r.m9272Q());
            c4679u.f13553w = String.valueOf(c4676r.m10495i());
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14111a(C4682x c4682x, int i, String str, JSONArray jSONArray, String str2, int i2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004700";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13548r = jSONArray != null ? jSONArray.toString() : "";
        c4679u.f13549s = str2;
        c4679u.f13550t = String.valueOf(i2);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14136a(String str, C4672n c4672n, String str2, Object obj, String str3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004701";
        c4679u.m10386a(c4672n);
        c4679u.f13535e = str;
        c4679u.f13538h = String.valueOf(c4672n.m10175Z());
        c4679u.f13545o = String.valueOf(c4672n.m9530aM());
        c4679u.f13546p = c4672n.m9534aQ();
        c4679u.f13547q = String.valueOf(c4672n.m10173Y());
        c4679u.f13548r = c4672n.m10150M();
        c4679u.f13549s = String.valueOf(c4672n.m10202ac());
        c4679u.f13550t = str2;
        c4679u.f13551u = obj != null ? obj.toString() : "";
        if (!TextUtils.isEmpty(str3)) {
            c4679u.f13552v = str3;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14084a(C4672n c4672n, C5267f c5267f, String str, double d, String str2, double d2, String str3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004702";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = c4672n.m9534aQ();
        c4679u.f13547q = c5267f.m15393a() == 1 ? "1" : "2";
        c4679u.f13548r = String.valueOf(c5267f.m15394b());
        c4679u.f13549s = String.valueOf(c5267f.m15395c());
        c4679u.f13550t = String.valueOf(c5267f.m15396d());
        c4679u.f13551u = String.valueOf(c5267f.m15398f());
        c4679u.f13552v = String.valueOf(c5267f.m15397e());
        c4679u.f13553w = str;
        c4679u.f13554x = String.valueOf(d);
        c4679u.f13555y = str2;
        c4679u.f13556z = String.valueOf(d2);
        if (!TextUtils.isEmpty(str3)) {
            c4679u.f13500A = str3;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14092a(C4672n c4672n, String str, String str2, String str3, String str4, String str5) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004705";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = str4;
        c4679u.f13549s = str5;
        c4679u.f13550t = str;
        c4679u.f13551u = str2;
        c4679u.f13552v = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14116a(C4682x c4682x, AbstractC4681w abstractC4681w, int i, String str) {
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004706";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(c4682x.f13651j);
        c4679u.f13547q = c4682x.f13646e;
        c4679u.f13548r = String.valueOf(c4682x.f13643b);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13549s = c4676r.m9272Q();
            c4679u.f13550t = c4676r.m10495i();
        }
        c4679u.f13551u = String.valueOf(i);
        c4679u.f13552v = str;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14115a(C4682x c4682x, AbstractC4681w abstractC4681w, int i, long j, long j2, long j3, long j4) {
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004707";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(c4682x.f13651j);
        c4679u.f13547q = c4682x.f13646e;
        c4679u.f13548r = String.valueOf(c4682x.f13643b);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13549s = c4676r.m9272Q();
            c4679u.f13550t = c4676r.m10495i();
        }
        c4679u.f13551u = String.valueOf(i);
        c4679u.f13552v = String.valueOf(j);
        c4679u.f13553w = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        c4679u.f13554x = String.valueOf(j3);
        c4679u.f13555y = String.format("%.2f", Double.valueOf((j4 / 1024.0d) / 1024.0d));
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    private static void m14177b(C4682x c4682x, AbstractC4681w abstractC4681w, int i, long j, long j2, long j3, long j4) {
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004708";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(c4682x.f13651j);
        c4679u.f13547q = c4682x.f13646e;
        c4679u.f13548r = String.valueOf(c4682x.f13643b);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13549s = c4676r.m9272Q();
            c4679u.f13550t = c4676r.m10495i();
        }
        c4679u.f13551u = String.valueOf(i);
        c4679u.f13552v = String.valueOf(j);
        c4679u.f13553w = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        c4679u.f13554x = String.valueOf(j3);
        c4679u.f13555y = String.format("%.2f", Double.valueOf((j4 / 1024.0d) / 1024.0d));
        AbstractC4683y abstractC4683y = c4682x.f13661t;
        if (abstractC4683y != null && abstractC4683y.m10658N() > 0) {
            c4679u.f13556z = String.valueOf(c4682x.f13661t.m10658N());
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14090a(C4672n c4672n, String str, String str2, int i) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004709";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = c4672n.m9534aQ();
        c4679u.f13549s = str;
        c4679u.f13550t = str2;
        c4679u.f13551u = String.valueOf(i);
        c4679u.f13552v = "1";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14093a(C4672n c4672n, String str, String str2, boolean z) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004710";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = str;
        c4679u.f13549s = str2;
        c4679u.f13550t = z ? "1" : "2";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14139a(String str, C4682x c4682x, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, int i2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004713";
        c4679u.f13534d = str;
        c4679u.f13535e = str2;
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str3;
        c4679u.f13547q = str4;
        c4679u.f13548r = str5;
        c4679u.f13549s = str6;
        c4679u.f13550t = str7;
        c4679u.f13551u = String.valueOf(j);
        c4679u.f13552v = String.valueOf(i);
        c4679u.f13553w = String.valueOf(i2);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14145a(String str, String str2, C4652bx c4652bx, Double d, Double d2, C4510b c4510b) {
        String strValueOf;
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004716";
        c4679u.m10385a(c4652bx);
        c4679u.f13534d = str;
        c4679u.f13535e = str2;
        c4679u.f13546p = String.valueOf(c4652bx.m9795n());
        c4679u.f13547q = c4652bx.m9576G();
        String strM7640a = "";
        c4679u.f13548r = d != null ? String.valueOf(d) : "";
        if (d2 == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(d2);
        }
        c4679u.f13549s = strValueOf;
        if (c4510b != null) {
            strM7640a = c4510b.m7640a();
        }
        c4679u.f13550t = strM7640a;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14128a(C4682x c4682x, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, String str8, String str9, String str10) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004715";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = str4;
        c4679u.f13550t = String.valueOf(j);
        c4679u.f13551u = str5;
        c4679u.f13552v = str6;
        c4679u.f13553w = str7;
        c4679u.f13554x = str8;
        c4679u.f13555y = str9;
        c4679u.f13556z = str10;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14133a(String str, int i, int i2, int i3) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004717";
        c4679u.f13546p = str;
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13548r = String.valueOf(i2);
        c4679u.f13549s = String.valueOf(i3);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    private static void m14174b(AbstractC4681w abstractC4681w, C4682x c4682x, int i) {
        int iM10652K = abstractC4681w.m10490g() != null ? abstractC4681w.m10490g().m10652K() : 1;
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004719";
        c4679u.m10387a(c4682x);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13546p = c4676r.m9272Q();
            c4679u.f13547q = c4676r.m10495i();
        }
        c4679u.f13548r = "1";
        c4679u.f13549s = "1";
        c4679u.f13552v = String.valueOf(c4682x.f13643b);
        if (abstractC4681w.m10490g() != null) {
            c4679u.f13553w = abstractC4681w.m10490g().m10809u();
        }
        c4679u.f13554x = String.valueOf(i);
        c4679u.f13555y = String.valueOf(iM10652K);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14091a(C4672n c4672n, String str, String str2, String str3) {
        C4679u c4679u = new C4679u(null, str);
        c4679u.f13533c = "1004718";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14100a(AbstractC4681w abstractC4681w, C4682x c4682x, int i, int i2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004719";
        c4679u.m10387a(c4682x);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13546p = c4676r.m9272Q();
            c4679u.f13547q = c4676r.m10495i();
        }
        c4679u.f13548r = "1";
        c4679u.f13549s = "1";
        c4679u.f13552v = String.valueOf(c4682x.f13643b);
        if (abstractC4681w != null && abstractC4681w.m10490g() != null) {
            c4679u.f13553w = abstractC4681w.m10490g().m10809u();
        }
        c4679u.f13554x = String.valueOf(i);
        c4679u.f13555y = String.valueOf(i2);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14109a(C4682x c4682x, int i, AbstractC4681w abstractC4681w, long j, long j2) {
        C4679u c4679u = new C4679u(String.valueOf(i), null);
        c4679u.f13533c = "1004721";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(j);
        c4679u.f13547q = String.valueOf(j2);
        if (abstractC4681w != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10444B())) {
                c4679u.f13548r = abstractC4681w.m10444B();
            }
            c4679u.f13549s = abstractC4681w.m10521r();
            c4679u.f13550t = abstractC4681w.m10495i();
            if (abstractC4681w instanceof C4676r) {
                c4679u.f13551u = ((C4676r) abstractC4681w).m9272Q();
            }
        }
        c4679u.f13552v = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14140a(String str, C5273l c5273l, int i, int i2, int i3, ATAdRequest aTAdRequest) {
        C4679u c4679u = new C4679u("4", null);
        c4679u.f13533c = "1004722";
        c4679u.f13535e = str;
        c4679u.m10383a(aTAdRequest);
        c4679u.m10388a(c5273l);
        if (c5273l != null) {
            c4679u.f13541k = c5273l.m15665al();
            c4679u.f13538h = String.valueOf(c5273l.m15676aw());
            c4679u.f13545o = String.valueOf(c5273l.m15660ag());
        }
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = String.valueOf(i3);
        c4679u.f13548r = String.valueOf(i2);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14153a(String str, String str2, String str3, double d, String str4, String str5, String str6) {
        C4679u c4679u = new C4679u(str3, null);
        c4679u.f13533c = "1004724";
        c4679u.f13535e = str;
        c4679u.f13534d = str2;
        c4679u.f13546p = String.valueOf(System.currentTimeMillis());
        c4679u.f13547q = str3;
        c4679u.f13548r = String.valueOf(d);
        c4679u.f13549s = str4;
        c4679u.f13550t = str5;
        c4679u.f13551u = str6;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14154a(String str, String str2, String str3, int i, long j, long j2, long j3, long j4, long j5) {
        C4679u c4679u = new C4679u(null, "2");
        c4679u.f13533c = "1004725";
        c4679u.f13546p = str;
        c4679u.f13547q = str3;
        c4679u.f13548r = str2;
        c4679u.f13549s = String.valueOf(i);
        c4679u.f13550t = String.valueOf(j3);
        c4679u.f13551u = String.valueOf(j4);
        c4679u.f13552v = String.valueOf(j);
        c4679u.f13553w = String.valueOf(j2);
        c4679u.f13554x = String.valueOf(j5);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14127a(C4682x c4682x, String str, String str2, String str3, String str4, int i) {
        C4679u c4679u = new C4679u(null, "66");
        c4679u.f13533c = "1004735";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = str4;
        c4679u.f13550t = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14141a(String str, String str2) {
        boolean z = !str.isEmpty();
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004729";
        c4679u.f13546p = Build.MANUFACTURER;
        c4679u.f13547q = z ? "1" : "2";
        if (z) {
            c4679u.f13548r = str;
        } else {
            c4679u.f13549s = str2;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14129a(final InterfaceC4818e interfaceC4818e, final boolean z, final C4672n c4672n, final long j, final boolean z2, final String str, final ATBaseAdAdapter aTBaseAdAdapter) {
        C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.u.f.6

            /* JADX INFO: renamed from: b */
            final /* synthetic */ int f17444b = 1;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Map<String, Object> networkInfoMap;
                C4679u c4679u = new C4679u(c4672n.m9534aQ(), "2");
                c4679u.f13533c = "1004730";
                c4679u.m10386a(c4672n);
                c4679u.f13546p = c4672n.m10150M();
                c4679u.f13547q = String.valueOf(c4672n.m10204ad());
                c4679u.f13548r = String.valueOf(c4672n.m10173Y());
                c4679u.f13549s = String.valueOf(this.f17444b);
                c4679u.f13550t = String.valueOf(j);
                c4679u.f13551u = z2 ? "1" : "2";
                c4679u.f13552v = str;
                ATBaseAdAdapter aTBaseAdAdapter2 = aTBaseAdAdapter;
                if (aTBaseAdAdapter2 != null && (networkInfoMap = aTBaseAdAdapter2.getNetworkInfoMap()) != null) {
                    try {
                        string = new JSONObject((Map<?, ?>) networkInfoMap).toString();
                    } catch (Throwable unused) {
                        string = "";
                    }
                } else {
                    string = "";
                }
                c4679u.f13553w = string;
                c4679u.f13554x = z ? "1" : "2";
                InterfaceC4818e interfaceC4818e2 = interfaceC4818e;
                if (interfaceC4818e2 instanceof C5076e) {
                    C5076e c5076e = (C5076e) interfaceC4818e2;
                    c4679u.f13555y = String.valueOf(c5076e.m13365a());
                    String strM13366b = c5076e.m13366b();
                    if (!TextUtils.isEmpty(strM13366b)) {
                        c4679u.f13556z = strM13366b;
                    }
                }
                C4632bd c4632bdM10233at = c4672n.m10233at();
                if (c4632bdM10233at != null) {
                    if (!TextUtils.isEmpty(c4632bdM10233at.m9222b())) {
                        c4679u.f13500A = c4632bdM10233at.m9222b();
                    }
                    if (!TextUtils.isEmpty(c4632bdM10233at.m9223c())) {
                        c4679u.f13501B = c4632bdM10233at.m9223c();
                    }
                }
                C5160f.m14097a(c4679u);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m14147a(String str, String str2, C4682x c4682x, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z, boolean z2, String str18, String str19, String str20) {
        C4679u c4679u = new C4679u(null, "66");
        c4679u.f13533c = "1004731";
        c4679u.f13534d = str;
        c4679u.f13535e = str2;
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str3;
        c4679u.f13547q = str4;
        c4679u.f13548r = str6;
        c4679u.f13549s = str7;
        c4679u.f13550t = str8;
        c4679u.f13551u = str9;
        c4679u.f13552v = str10;
        c4679u.f13553w = str11;
        c4679u.f13554x = str12;
        c4679u.f13555y = str5;
        c4679u.f13556z = String.valueOf(i);
        c4679u.f13500A = str13;
        c4679u.f13501B = str14;
        c4679u.f13502C = str15;
        c4679u.f13503D = str16;
        c4679u.f13504E = str17;
        c4679u.f13505F = z ? "2" : "1";
        c4679u.f13506G = z2 ? "1" : "2";
        c4679u.f13507H = str18;
        c4679u.f13508I = str19;
        c4679u.f13509J = str20;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14160a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004738";
        c4679u.f13546p = str;
        c4679u.f13547q = str2;
        c4679u.f13548r = str3;
        c4679u.f13549s = str4;
        c4679u.f13550t = str5;
        c4679u.f13551u = str6;
        c4679u.f13552v = String.valueOf(SystemClock.elapsedRealtime() - j);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14118a(C4682x c4682x, AbstractC4681w abstractC4681w, long j, boolean z, long j2, int i) {
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), "66");
        c4679u.f13533c = "1004733";
        c4679u.m10387a(c4682x);
        AbstractC4683y abstractC4683y = c4682x.f13661t;
        if (abstractC4683y != null) {
            c4679u.f13546p = abstractC4683y.m10662P() == 2 ? "1" : "2";
            c4679u.f13551u = String.valueOf(c4682x.f13661t.m10664Q());
            c4679u.f13552v = String.valueOf(c4682x.f13661t.m10666R());
            c4679u.f13554x = String.valueOf(c4682x.f13661t.m10668S());
            c4679u.f13555y = String.valueOf(c4682x.f13661t.m10757h());
        }
        c4679u.f13547q = String.valueOf(j);
        c4679u.f13548r = String.valueOf(System.currentTimeMillis() - j);
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13549s = ((C4676r) abstractC4681w).m9272Q();
            c4679u.f13550t = abstractC4681w.m10495i();
        }
        c4679u.f13553w = z ? "1" : "2";
        c4679u.f13556z = String.valueOf(j2);
        c4679u.f13500A = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14114a(C4682x c4682x, AbstractC4681w abstractC4681w, int i, int i2, int i3, boolean z, boolean z2) {
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), "66");
        c4679u.f13533c = "1004736";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = String.valueOf(c4682x.f13643b);
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
            c4679u.f13548r = abstractC4681w.m10495i();
        }
        c4679u.f13549s = 1 == ((AbstractC4639bk) abstractC4681w).m9278U() ? "2" : "1";
        AbstractC4683y abstractC4683y = c4682x.f13661t;
        if (abstractC4683y != null) {
            c4679u.f13550t = abstractC4683y.m10812v() == 1 ? "1" : "2";
        }
        c4679u.f13551u = i == 1 ? "2" : "1";
        c4679u.f13552v = i2 == 1 ? "2" : "1";
        c4679u.f13553w = String.valueOf(i3);
        c4679u.f13554x = z ? "1" : "2";
        c4679u.f13555y = z2 ? "1" : "2";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14119a(C4682x c4682x, AbstractC4681w abstractC4681w, String str) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), "66");
        c4679u.f13533c = "1004737";
        c4679u.m10387a(c4682x);
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13546p = String.valueOf(c4676r.m9272Q());
            c4679u.f13547q = String.valueOf(c4676r.m10495i());
        }
        c4679u.f13548r = abstractC4681w.m10458I();
        c4679u.f13549s = abstractC4681w.m10460J();
        c4679u.f13550t = abstractC4681w.m10462K();
        c4679u.f13551u = str;
        c4679u.f13552v = String.valueOf(c4682x.f13643b);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14067a(long j, long j2, long j3) {
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004742";
        c4679u.f13546p = String.valueOf(j);
        c4679u.f13547q = String.valueOf(j2);
        c4679u.f13548r = String.valueOf(j3);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14094a(C4672n c4672n, String str, boolean z) {
        if (c4672n == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004744";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m9534aQ());
        c4679u.f13549s = z ? "1" : "2";
        c4679u.f13550t = str;
        c4679u.f13551u = C4569s.m8182b().m8247Y() ? "1" : "2";
        c4679u.f13552v = C4552b.m8085c().m8099a();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14172b(C4672n c4672n, String str, String str2) {
        if (c4672n == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004745";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m9534aQ());
        c4679u.f13549s = str;
        if (!TextUtils.isEmpty(str2)) {
            c4679u.f13550t = str2;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: c */
    public static void m14183c(C4672n c4672n, String str, String str2) {
        if (c4672n == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
        c4679u.f13533c = "1004750";
        c4679u.m10386a(c4672n);
        c4679u.f13534d = c4672n.m9533aP();
        c4679u.f13535e = c4672n.m9532aO();
        c4679u.f13541k = c4672n.m9531aN();
        c4679u.f13538h = String.valueOf(c4672n.m10175Z());
        c4679u.f13545o = String.valueOf(c4672n.m9530aM());
        c4679u.f13546p = String.valueOf(c4672n.m10173Y());
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m9534aQ());
        c4679u.f13549s = str;
        if (!TextUtils.isEmpty(str2)) {
            c4679u.f13550t = str2;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14060a(int i) {
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004739";
        c4679u.f13546p = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14138a(String str, C4672n c4672n, boolean z, String str2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004740";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = str;
        c4679u.f13548r = z ? "1" : "2";
        if (c4672n != null) {
            c4679u.f13547q = String.valueOf(c4672n.m10173Y());
            c4679u.f13549s = String.valueOf(c4672n.m10204ad());
            c4679u.f13550t = c4672n.m10150M();
        }
        c4679u.f13551u = str2;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14087a(C4672n c4672n, String str) {
        if (c4672n != null) {
            C4679u c4679u = new C4679u(c4672n.m9534aQ(), String.valueOf(c4672n.m10173Y()));
            c4679u.f13533c = "1004741";
            c4679u.m10386a(c4672n);
            c4679u.f13546p = c4672n.m10150M();
            c4679u.f13547q = "2";
            c4679u.f13548r = String.valueOf(c4672n.m10173Y());
            c4679u.f13549s = c4672n.m9534aQ();
            c4679u.f13550t = String.valueOf(c4672n.m10204ad());
            c4679u.f13551u = str;
            m14097a(c4679u);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14175b(AbstractC4681w abstractC4681w, C4682x c4682x, int i, int i2) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004747";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = String.valueOf(i);
        if (i2 > 0) {
            c4679u.f13549s = String.valueOf(i2);
        }
        c4679u.f13550t = String.valueOf(abstractC4681w.m10529v());
        c4679u.f13551u = abstractC4681w.m10521r();
        c4679u.f13552v = abstractC4681w.m10523s();
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14102a(AbstractC4681w abstractC4681w, C4682x c4682x, int i, boolean z, int i2, String str) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004748";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        if (TextUtils.isEmpty(str)) {
            c4679u.f13548r = abstractC4681w.m10521r();
        } else {
            c4679u.f13548r = str;
        }
        c4679u.f13549s = abstractC4681w.m10523s();
        c4679u.f13550t = String.valueOf(i);
        if (i != 1 && z) {
            c4679u.f13551u = z ? "1" : "2";
        }
        if (i == 3 && i2 > 0) {
            c4679u.f13552v = String.valueOf(i2);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14099a(AbstractC4681w abstractC4681w, C4682x c4682x, int i) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004749";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = abstractC4681w.m10521r();
        c4679u.f13549s = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14074a(C4666h c4666h, C4672n c4672n) {
        if (c4666h == null || c4672n == null) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), null);
        c4679u.f13533c = "1004753";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(c4666h.m10032i());
        c4679u.f13547q = String.valueOf(c4666h.m10015a());
        c4679u.f13548r = String.valueOf(c4666h.m10018b());
        c4679u.f13549s = String.valueOf(c4666h.m10020c());
        c4679u.f13550t = String.valueOf(c4666h.m10022d());
        c4679u.f13551u = String.valueOf(c4666h.m10024e());
        c4679u.f13552v = String.valueOf(c4666h.m10026f());
        c4679u.f13553w = String.valueOf(c4666h.m10028g());
        c4679u.f13554x = String.valueOf(c4666h.m10030h());
        c4679u.f13555y = String.valueOf(c4672n.m10230aq());
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14169b(C4672n c4672n) {
        C4662d c4662dM10267f = c4672n.m10267f();
        int iM10165U = c4672n.m10165U();
        if (c4662dM10267f == null || !C5162v.m14189a().m14240a(c4672n.m9532aO())) {
            return;
        }
        C4679u c4679u = new C4679u(c4672n.m9534aQ(), null);
        c4679u.f13533c = "1004754";
        c4679u.m10386a(c4672n);
        c4679u.f13534d = c4672n.m9533aP();
        c4679u.f13535e = c4672n.m9532aO();
        c4679u.f13538h = String.valueOf(c4672n.m10175Z());
        c4679u.f13545o = String.valueOf(c4672n.m9530aM());
        c4679u.f13546p = String.valueOf(iM10165U);
        c4679u.f13547q = c4662dM10267f.m9972a();
        c4679u.f13548r = c4662dM10267f.m9982d();
        c4679u.f13549s = String.valueOf(c4662dM10267f.m9983e());
        c4679u.f13550t = String.valueOf(c4662dM10267f.m9987i());
        c4679u.f13551u = String.valueOf(c4662dM10267f.m9985g());
        c4679u.f13552v = String.valueOf(c4662dM10267f.m9984f());
        c4679u.f13553w = String.valueOf(c4662dM10267f.m9986h());
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14108a(AbstractC4681w abstractC4681w, C4682x c4682x, boolean z, boolean z2) {
        String string;
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004751";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        AbstractC4683y abstractC4683y = c4682x.f13661t;
        if (abstractC4683y != null) {
            c4679u.f13548r = String.valueOf(abstractC4683y.m10670T());
            c4679u.f13551u = String.valueOf(c4682x.f13661t.m10642F());
            if (c4682x.f13661t.m10642F() == 2) {
                string = String.valueOf(c4682x.f13661t.m10648I());
            } else if (c4682x.f13661t.m10646H() == null) {
                string = "";
            } else {
                string = c4682x.f13661t.m10646H().toString();
            }
            c4679u.f13552v = string;
            c4679u.f13553w = String.valueOf(c4682x.f13661t.m10672U());
        }
        c4679u.f13549s = z ? "1" : "2";
        c4679u.f13550t = z2 ? "1" : "2";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14106a(AbstractC4681w abstractC4681w, C4682x c4682x, String str, String str2, List<Boolean> list, int i, boolean z) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004756";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = str;
        c4679u.f13549s = str2;
        c4679u.f13550t = String.valueOf(c4682x.f13643b);
        c4679u.f13552v = String.valueOf(i);
        if (list != null && list.size() == 5) {
            Boolean bool = list.get(0);
            Boolean bool2 = list.get(1);
            Boolean bool3 = list.get(2);
            Boolean bool4 = list.get(3);
            Boolean bool5 = list.get(4);
            if (bool != null) {
                c4679u.f13553w = bool.booleanValue() ? "1" : "2";
            }
            if (bool2 != null) {
                c4679u.f13554x = bool2.booleanValue() ? "1" : "2";
            }
            if (bool3 != null) {
                c4679u.f13555y = bool3.booleanValue() ? "1" : "2";
            }
            if (bool4 != null) {
                c4679u.f13556z = bool4.booleanValue() ? "1" : "2";
            }
            if (bool5 != null) {
                c4679u.f13500A = bool5.booleanValue() ? "1" : "2";
            }
        }
        c4679u.f13501B = z ? "1" : "2";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14062a(int i, int i2, int i3, long j) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004758";
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = String.valueOf(i2);
        c4679u.f13548r = String.valueOf(i3);
        c4679u.f13549s = String.valueOf(j);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14179b(String str, String str2) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004755";
        c4679u.f13546p = str;
        if (!TextUtils.isEmpty(str2)) {
            c4679u.f13547q = str2;
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    private static void m14178b(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, String str3, String str4) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), "66");
        c4679u.f13533c = "1004743";
        c4679u.f13534d = c4682x.f13647f;
        c4679u.f13535e = c4682x.f13642a;
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13547q = String.valueOf(c4676r.m9272Q());
            c4679u.f13548r = String.valueOf(c4676r.m10495i());
        }
        c4679u.f13549s = String.valueOf(c4682x.f13643b);
        c4679u.f13550t = str2;
        c4679u.f13551u = "1";
        c4679u.f13552v = str3;
        c4679u.f13553w = str4;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14076a(C4672n c4672n, int i) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004759";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = c4672n.m10150M();
        c4679u.f13548r = String.valueOf(c4672n.m10173Y());
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14170b(C4672n c4672n, int i) {
        ATAdRequest aTAdRequestM10177a;
        if (c4672n == null || (aTAdRequestM10177a = c4672n.m10177a()) == null || aTAdRequestM10177a.getPreLoadInfo() == null || aTAdRequestM10177a.getPreLoadInfo().getPreLoadCallbackRegister() == null || aTAdRequestM10177a.getPreLoadInfo().getPreLoadCallbackRegister().getMgAdInfo() == null) {
            return;
        }
        MgPreLoadAdRequest preLoadInfo = aTAdRequestM10177a.getPreLoadInfo();
        MgAdInfo mgAdInfo = preLoadInfo.getPreLoadCallbackRegister().getMgAdInfo();
        int cpEcpmReceiveTime = preLoadInfo.getCpEcpmReceiveTime();
        if (!MgAdInfo.isMgAdInfoValid(mgAdInfo) || cpEcpmReceiveTime > 0) {
            return;
        }
        preLoadInfo.setCpEcpmReceiveTime(i);
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004760";
        c4679u.m10386a(c4672n);
        c4679u.f13546p = String.valueOf(i);
        MgComparedResult mgComparedResult = aTAdRequestM10177a.getPreLoadInfo().getMgComparedResult();
        c4679u.f13547q = String.valueOf(mgComparedResult != null ? mgComparedResult.getCpCostTime() : 0L);
        double cpPrice = mgComparedResult != null ? mgComparedResult.getCpPrice() : 0.0d;
        if (cpPrice > 0.0d) {
            c4679u.f13548r = String.valueOf(cpPrice);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14126a(C4682x c4682x, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4679u c4679uM10382a = C4679u.m10382a(str);
        c4679uM10382a.m10387a(c4682x);
        m14097a(c4679uM10382a);
    }

    /* JADX INFO: renamed from: b */
    private static void m14176b(AbstractC4681w abstractC4681w, C4682x c4682x, long j, long j2) {
        String string;
        String string2;
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004761";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = "1";
        c4679u.f13549s = String.valueOf(j);
        c4679u.f13550t = abstractC4681w.m10464L();
        String string3 = "";
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(abstractC4681w.m10490g().m10682Z());
            string = sb.toString();
        } else {
            string = "";
        }
        c4679u.f13551u = string;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(abstractC4681w.m10490g().m10678X());
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        c4679u.f13552v = string2;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(abstractC4681w.m10490g().m10680Y());
            string3 = sb3.toString();
        }
        c4679u.f13553w = string3;
        if (j2 > 0) {
            c4679u.f13556z = String.valueOf(j2);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14101a(AbstractC4681w abstractC4681w, C4682x c4682x, int i, long j, String str, long j2, long j3, long j4, long j5, long j6) {
        String string;
        String string2;
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004762";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = String.valueOf(i);
        c4679u.f13549s = String.valueOf(j);
        c4679u.f13550t = abstractC4681w.m10464L();
        String string3 = "";
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(abstractC4681w.m10490g().m10682Z());
            string = sb.toString();
        } else {
            string = "";
        }
        c4679u.f13551u = string;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(abstractC4681w.m10490g().m10678X());
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        c4679u.f13552v = string2;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(abstractC4681w.m10490g().m10680Y());
            string3 = sb3.toString();
        }
        c4679u.f13553w = string3;
        c4679u.f13554x = str;
        c4679u.f13555y = String.valueOf(j2);
        c4679u.f13556z = String.valueOf(j3);
        c4679u.f13500A = String.valueOf(j4);
        c4679u.f13501B = String.valueOf(j5);
        c4679u.f13502C = String.valueOf(j6);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14066a(int i, String str, String str2) {
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004765";
        c4679u.f13546p = String.valueOf(i);
        c4679u.f13547q = str;
        c4679u.f13548r = str2;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: b */
    public static void m14171b(C4672n c4672n, String str) {
        C4679u c4679u = new C4679u("", "");
        c4679u.m10386a(c4672n);
        c4679u.f13533c = "1004767";
        c4679u.f13546p = str;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14130a(C4869a c4869a) {
        if (c4869a == null) {
            return;
        }
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004766";
        c4679u.f13546p = c4869a.m11643a();
        c4679u.f13547q = String.valueOf(c4869a.m11647b());
        c4679u.f13548r = String.valueOf(c4869a.m11651c());
        c4679u.f13549s = String.valueOf(c4869a.m11658f());
        c4679u.f13550t = String.valueOf(c4869a.m11659g());
        c4679u.f13551u = String.valueOf(c4869a.m11654d());
        c4679u.f13552v = String.valueOf(c4869a.m11656e());
        c4679u.f13553w = c4869a.m11661i();
        c4679u.f13554x = String.valueOf(c4869a.m11662j());
        c4679u.f13555y = c4869a.m11664l();
        c4679u.f13556z = c4869a.m11665m();
        c4679u.f13500A = c4869a.m11666n();
        c4679u.f13502C = String.valueOf(c4869a.m11669q());
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g != null) {
            c4679u.f13501B = C5202p.m14652a(contextM8317g) ? "1" : "0";
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: c */
    private static void m14185c(AbstractC4681w abstractC4681w, C4682x c4682x, int i) {
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004768";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13547q = c4676r.m9272Q();
            c4679u.f13548r = String.valueOf(c4676r.m9271P());
        }
        c4679u.f13549s = String.valueOf(i);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14063a(int i, int i2, String str, long j) {
        C4679u c4679u = new C4679u(null, null);
        c4679u.f13533c = "1004769";
        try {
            c4679u.f13546p = Build.MANUFACTURER;
        } catch (Throwable unused) {
        }
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13548r = String.valueOf(i2);
        if (!TextUtils.isEmpty(str)) {
            c4679u.f13549s = str;
        }
        c4679u.f13550t = String.valueOf(j);
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14068a(C4574b c4574b) {
        if (c4574b != null) {
            C4679u c4679u = new C4679u("", "");
            c4679u.f13533c = "1004773";
            c4679u.f13546p = String.valueOf(c4574b.m8378a());
            c4679u.f13547q = c4574b.m8380c();
            m14097a(c4679u);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14134a(String str, int i, String str2, int i2, boolean z, boolean z2, boolean z3, String str3) {
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004774";
        c4679u.f13546p = str;
        c4679u.f13547q = String.valueOf(i);
        c4679u.f13548r = str2;
        c4679u.f13549s = String.valueOf(i2);
        c4679u.f13550t = z ? "1" : "2";
        c4679u.f13551u = z2 ? "1" : "2";
        c4679u.f13552v = z3 ? "1" : "2";
        c4679u.f13553w = str3;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14069a(C4621at c4621at) {
        if (c4621at == null) {
            return;
        }
        C4679u c4679u = new C4679u("", "");
        c4679u.f13533c = "1004775";
        c4679u.f13546p = String.valueOf(c4621at.m9095d());
        c4679u.f13547q = c4621at.m9094c();
        List<String> listM9096e = c4621at.m9096e();
        if (listM9096e != null) {
            c4679u.f13548r = new JSONArray((Collection<?>) listM9096e).toString();
        }
        Set<String> setM9097f = c4621at.m9097f();
        if (setM9097f != null) {
            c4679u.f13549s = new JSONArray((Collection<?>) setM9097f).toString();
        }
        c4679u.f13550t = String.valueOf(c4621at.m9098g());
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14077a(C4672n c4672n, int i, int i2, int i3, String str, String str2) {
        C4679u c4679u = new C4679u("", "");
        c4679u.m10386a(c4672n);
        c4679u.f13533c = "1004776";
        c4679u.f13546p = (i == 1 || i == 2 || i == 3) ? "2" : "1";
        c4679u.f13547q = C4569s.m8182b().m8285ah();
        c4679u.f13548r = String.valueOf(i2);
        c4679u.f13549s = String.valueOf(i3);
        c4679u.f13550t = String.valueOf(i);
        c4679u.f13551u = str;
        c4679u.f13552v = str2;
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14097a(C4679u c4679u) {
        if (c4679u == null || C4569s.m8182b().m8317g() == null) {
            return;
        }
        if (TextUtils.isEmpty(c4679u.f13536f)) {
            c4679u.f13536f = C4569s.m8182b().m8338r();
        }
        if (!TextUtils.isEmpty(c4679u.f13535e)) {
            c4679u.f13537g = C4569s.m8182b().m8318g(c4679u.f13535e);
            m14184c(c4679u);
            if (ATAdxSetting.getInstance().isAdxNetworkMode(c4679u.f13535e)) {
                c4679u.f13526aa = 1;
            }
        }
        c4679u.f13540j = String.valueOf(System.currentTimeMillis());
        C5133a.m13904a().m13911a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static void m14132a(final String str) {
        m14131a(new Runnable() { // from class: com.anythink.core.common.u.f.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C4679u c4679uM10382a = C4679u.m10382a(str);
                if (TextUtils.isEmpty(c4679uM10382a.f13533c)) {
                    return;
                }
                C5160f.m14097a(c4679uM10382a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private static void m14173b(C4679u c4679u) {
        if (c4679u != null) {
            m14097a(c4679u);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m14184c(C4679u c4679u) {
        C5273l c5273lM15756b = C5275n.m15745a(C4569s.m8182b().m8317g()).m15756b(c4679u.f13535e);
        if (c5273lM15756b != null) {
            c4679u.f13522W = c5273lM15756b.m15643aM();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14131a(Runnable runnable) {
        C5185d.m14395a().m14405a(runnable, 13);
    }

    /* JADX INFO: renamed from: b */
    private static String m14167b(AdError adError, int i, String str, int i2) {
        InterfaceC5223c interfaceC5223c;
        C4610ai c4610aiMo14780a;
        if (i2 != 0 || (interfaceC5223c = (InterfaceC5223c) C5219d.m14794a(str, InterfaceC5223c.class)) == null || adError == null || (c4610aiMo14780a = interfaceC5223c.mo14780a()) == null || c4610aiMo14780a.m8985e() == null) {
            return "";
        }
        return C5227a.m14810a(adError.getPlatformCode() + SymbolExpUtil.SYMBOL_COMMA + adError.getPlatformMSG(), c4610aiMo14780a.m8985e().get(Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: a */
    private static void m14122a(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, int i, int i2) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004650";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        c4679u.f13547q = String.valueOf(abstractC4681w.mo9201a());
        c4679u.f13548r = str;
        c4679u.f13549s = str2;
        c4679u.f13550t = String.valueOf(i);
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13552v = String.valueOf(((C4676r) abstractC4681w).m9272Q());
        }
        c4679u.f13553w = String.valueOf(c4682x.f13643b);
        if (i2 > 0) {
            c4679u.f13554x = String.valueOf(i2);
        }
        c4679u.f13555y = "";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14120a(C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2) {
        if (c4682x == null || abstractC4681w == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), "66");
        c4679u.f13533c = "1004743";
        c4679u.f13534d = c4682x.f13647f;
        c4679u.f13535e = c4682x.f13642a;
        c4679u.m10387a(c4682x);
        c4679u.f13546p = str;
        if (abstractC4681w instanceof C4676r) {
            C4676r c4676r = (C4676r) abstractC4681w;
            c4679u.f13547q = String.valueOf(c4676r.m9272Q());
            c4679u.f13548r = String.valueOf(c4676r.m10495i());
        }
        c4679u.f13549s = String.valueOf(c4682x.f13643b);
        c4679u.f13550t = str2;
        c4679u.f13551u = "1";
        c4679u.f13552v = "";
        c4679u.f13553w = "";
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    private static void m14103a(AbstractC4681w abstractC4681w, C4682x c4682x, long j, long j2) {
        String string;
        String string2;
        if (abstractC4681w == null || c4682x == null) {
            return;
        }
        C4679u c4679u = new C4679u(String.valueOf(c4682x.f13643b), String.valueOf(c4682x.f13651j));
        c4679u.f13533c = "1004761";
        c4679u.m10387a(c4682x);
        c4679u.f13546p = abstractC4681w.m10495i();
        if (abstractC4681w instanceof C4676r) {
            c4679u.f13547q = ((C4676r) abstractC4681w).m9272Q();
        }
        c4679u.f13548r = "1";
        c4679u.f13549s = String.valueOf(j);
        c4679u.f13550t = abstractC4681w.m10464L();
        String string3 = "";
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(abstractC4681w.m10490g().m10682Z());
            string = sb.toString();
        } else {
            string = "";
        }
        c4679u.f13551u = string;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(abstractC4681w.m10490g().m10678X());
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        c4679u.f13552v = string2;
        if (abstractC4681w.m10490g() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(abstractC4681w.m10490g().m10680Y());
            string3 = sb3.toString();
        }
        c4679u.f13553w = string3;
        if (j2 > 0) {
            c4679u.f13556z = String.valueOf(j2);
        }
        m14097a(c4679u);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m14058a(AdError adError, int i, String str, int i2) {
        InterfaceC5223c interfaceC5223c;
        C4610ai c4610aiMo14780a;
        if (i2 != 0 || (interfaceC5223c = (InterfaceC5223c) C5219d.m14794a(str, InterfaceC5223c.class)) == null || adError == null || (c4610aiMo14780a = interfaceC5223c.mo14780a()) == null || c4610aiMo14780a.m8985e() == null) {
            return "";
        }
        return C5227a.m14810a(adError.getPlatformCode() + SymbolExpUtil.SYMBOL_COMMA + adError.getPlatformMSG(), c4610aiMo14780a.m8985e().get(Integer.valueOf(i)));
    }
}
