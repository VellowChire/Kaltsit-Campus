package com.anythink.core.p102a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4664f;
import com.anythink.core.common.p121h.C4669k;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4440b {

    /* JADX INFO: renamed from: n */
    public static int f10309n = -1;

    /* JADX INFO: renamed from: o */
    private static volatile C4440b f10310o;

    /* JADX INFO: renamed from: p */
    private static SimpleDateFormat f10311p;

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, C4664f> f10313b;

    /* JADX INFO: renamed from: c */
    ConcurrentHashMap<String, C4664f> f10314c;

    /* JADX INFO: renamed from: d */
    ConcurrentHashMap<String, C4664f> f10315d;

    /* JADX INFO: renamed from: e */
    ConcurrentHashMap<String, C4664f> f10316e;

    /* JADX INFO: renamed from: f */
    ConcurrentHashMap<String, C4664f> f10317f;

    /* JADX INFO: renamed from: g */
    ConcurrentHashMap<String, C4664f> f10318g;

    /* JADX INFO: renamed from: h */
    ConcurrentHashMap<String, Long> f10319h;

    /* JADX INFO: renamed from: i */
    ConcurrentHashMap<String, Long> f10320i;

    /* JADX INFO: renamed from: j */
    ConcurrentHashMap<String, Long> f10321j;

    /* JADX INFO: renamed from: k */
    ConcurrentHashMap<String, Long> f10322k;

    /* JADX INFO: renamed from: l */
    ConcurrentHashMap<String, Long> f10323l;

    /* JADX INFO: renamed from: m */
    ConcurrentHashMap<String, Long> f10324m;

    /* JADX INFO: renamed from: q */
    private final C4576a f10325q;

    /* JADX INFO: renamed from: s */
    private C4443e f10327s;

    /* JADX INFO: renamed from: t */
    private a f10328t;

    /* JADX INFO: renamed from: u */
    private a f10329u;

    /* JADX INFO: renamed from: v */
    private a f10330v;

    /* JADX INFO: renamed from: w */
    private a f10331w;

    /* JADX INFO: renamed from: a */
    final String f10312a = C4440b.class.getSimpleName();

    /* JADX INFO: renamed from: r */
    private final Object f10326r = new Object();

    /* JADX INFO: renamed from: a */
    public static C4440b m7315a(Context context) {
        if (f10310o == null) {
            synchronized (C4440b.class) {
                try {
                    if (f10310o == null) {
                        f10310o = new C4440b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10310o;
    }

    /* JADX INFO: renamed from: a */
    private C4576a m7316a() {
        return this.f10325q;
    }

    private C4440b(Context context) {
        this.f10325q = C4576a.m8471a(C4580e.m8507a(context));
        f10311p = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            C5185d.m14395a().m14405a((Runnable) new AnonymousClass1(m7318a(new Date()), m7322b(new Date())), 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f10313b = new ConcurrentHashMap<>(3);
        this.f10314c = new ConcurrentHashMap<>(3);
        this.f10315d = new ConcurrentHashMap<>(3);
        this.f10316e = new ConcurrentHashMap<>(3);
        this.f10317f = new ConcurrentHashMap<>();
        this.f10318g = new ConcurrentHashMap<>(3);
        this.f10319h = new ConcurrentHashMap<>(3);
        this.f10321j = new ConcurrentHashMap<>(3);
        this.f10320i = new ConcurrentHashMap<>(3);
        this.f10322k = new ConcurrentHashMap<>(3);
        this.f10324m = new ConcurrentHashMap<>(3);
        this.f10323l = new ConcurrentHashMap<>(3);
    }

    /* JADX INFO: renamed from: a */
    public static String m7318a(Date date) {
        if (f10311p == null) {
            f10311p = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return f10311p.format(date).substring(5, 7);
    }

    /* JADX INFO: renamed from: b */
    public static String m7322b(Date date) {
        if (f10311p == null) {
            f10311p = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return f10311p.format(date).substring(8, 10);
    }

    /* JADX INFO: renamed from: c */
    public static String m7325c(Date date) {
        if (f10311p == null) {
            f10311p = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return f10311p.format(date).substring(11, 13);
    }

    /* JADX INFO: renamed from: com.anythink.core.a.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f10332a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f10333b;

        public AnonymousClass1(String str, String str2) {
            this.f10332a = str;
            this.f10333b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C4440b.this.f10325q != null) {
                C4440b.this.f10325q.m8491e(this.f10332a, this.f10333b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7320a(String str, String str2) {
        try {
            C5185d.m14395a().m14405a((Runnable) new AnonymousClass1(str, str2), 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7340a(JSONObject jSONObject) {
        try {
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C4813k.f14619A);
                if (jSONObjectOptJSONObject != null) {
                    this.f10328t = m7321b(jSONObjectOptJSONObject);
                } else if (this.f10328t != null) {
                    this.f10328t = null;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C4813k.f14620B);
                if (jSONObjectOptJSONObject2 != null) {
                    this.f10329u = m7321b(jSONObjectOptJSONObject2);
                } else if (this.f10329u != null) {
                    this.f10329u = null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("caps_s");
                if (jSONObjectOptJSONObject3 != null) {
                    this.f10330v = m7321b(jSONObjectOptJSONObject3);
                } else if (this.f10330v != null) {
                    this.f10330v = null;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("req_pace");
                if (jSONObjectOptJSONObject4 != null) {
                    this.f10331w = m7321b(jSONObjectOptJSONObject4);
                    return;
                } else {
                    if (this.f10331w != null) {
                        this.f10331w = null;
                    }
                    return;
                }
            }
            if (this.f10328t != null) {
                this.f10328t = null;
            }
            if (this.f10329u != null) {
                this.f10329u = null;
            }
            if (this.f10330v != null) {
                this.f10330v = null;
            }
            if (this.f10331w != null) {
                this.f10331w = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, C4664f> m7323b() {
        return this.f10314c;
    }

    /* JADX INFO: renamed from: a */
    public final int m7332a(String str) {
        Pair<Integer, Integer> pair;
        try {
            a aVar = this.f10331w;
            if (aVar != null) {
                if (aVar.m7345a() > 0 && this.f10331w.m7348b() > 0) {
                    String strM8334p = C4569s.m8182b().m8334p();
                    if (!TextUtils.isEmpty(strM8334p)) {
                        C4664f c4664fM8490d = this.f10313b.get(strM8334p);
                        if (c4664fM8490d == null && (c4664fM8490d = this.f10325q.m8490d(strM8334p, "app")) != null) {
                            this.f10313b.put(strM8334p, c4664fM8490d);
                        }
                        if (c4664fM8490d != null && c4664fM8490d.f13234a >= this.f10331w.m7345a() && System.currentTimeMillis() - c4664fM8490d.m10008i() <= this.f10331w.m7348b()) {
                            return 9;
                        }
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7351c = this.f10331w.m7351c();
                if (mapM7351c != null && !mapM7351c.isEmpty() && (pair = mapM7351c.get(str)) != null && ((Integer) pair.first).intValue() > 0 && ((Integer) pair.second).intValue() > 0) {
                    C4664f c4664fM8490d2 = this.f10315d.get(str);
                    if (c4664fM8490d2 == null && (c4664fM8490d2 = this.f10325q.m8490d(str, "format")) != null) {
                        this.f10315d.put(str, c4664fM8490d2);
                    }
                    if (c4664fM8490d2 != null && c4664fM8490d2.f13234a >= ((Integer) pair.first).intValue()) {
                        if (System.currentTimeMillis() - c4664fM8490d2.m10008i() <= ((Integer) pair.second).intValue()) {
                            return 10;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final int m7331a(int i, long j, String str) {
        if (i > 0 && j > 0) {
            try {
                C4664f c4664fM8490d = this.f10314c.get(str);
                if (c4664fM8490d == null && (c4664fM8490d = this.f10325q.m8490d(str, "placement_id")) != null) {
                    this.f10314c.put(str, c4664fM8490d);
                }
                if (c4664fM8490d != null && c4664fM8490d.f13234a >= i) {
                    if (System.currentTimeMillis() - c4664fM8490d.m10008i() <= j) {
                        return 8;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final void m7337a(int i, long j, String str, int i2) {
        Pair<Integer, Integer> pair;
        try {
            a aVar = this.f10331w;
            if (aVar != null) {
                if (aVar.m7345a() > 0 && this.f10331w.m7348b() > 0) {
                    String strM8334p = C4569s.m8182b().m8334p();
                    if (!TextUtils.isEmpty(strM8334p)) {
                        C4664f c4664f = this.f10313b.get(strM8334p);
                        if (c4664f == null) {
                            C4664f c4664f2 = new C4664f("1", strM8334p, "app", System.currentTimeMillis(), 1);
                            this.f10313b.put(strM8334p, c4664f2);
                            c4664f = c4664f2;
                        } else if (System.currentTimeMillis() - c4664f.m10008i() > this.f10331w.m7348b()) {
                            c4664f.m9997a(System.currentTimeMillis());
                            c4664f.f13234a = 1;
                        } else {
                            c4664f.f13234a++;
                        }
                        this.f10325q.m8487b(strM8334p, "app", c4664f.f13234a, c4664f.m10008i());
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7351c = this.f10331w.m7351c();
                if (mapM7351c != null && !mapM7351c.isEmpty() && (pair = mapM7351c.get(String.valueOf(i2))) != null && ((Integer) pair.first).intValue() > 0 && ((Integer) pair.second).intValue() > 0) {
                    C4664f c4664f3 = this.f10315d.get(String.valueOf(i2));
                    if (c4664f3 == null) {
                        c4664f3 = new C4664f("1", String.valueOf(i2), "format", System.currentTimeMillis(), 1);
                        this.f10315d.put(String.valueOf(i2), c4664f3);
                    } else if (System.currentTimeMillis() - c4664f3.m10008i() > ((Integer) pair.second).intValue()) {
                        c4664f3.m9997a(System.currentTimeMillis());
                        c4664f3.f13234a = 1;
                    } else {
                        c4664f3.f13234a++;
                    }
                    this.f10325q.m8487b(String.valueOf(i2), "format", c4664f3.f13234a, c4664f3.m10008i());
                }
            }
            if (i <= 0 || j <= 0) {
                return;
            }
            C4664f c4664f4 = this.f10314c.get(str);
            if (c4664f4 == null) {
                c4664f4 = new C4664f("1", str, "placement_id", System.currentTimeMillis(), 1);
                this.f10314c.put(str, c4664f4);
            } else if (System.currentTimeMillis() - c4664f4.m10008i() > j) {
                c4664f4.m9997a(System.currentTimeMillis());
                c4664f4.f13234a = 1;
            } else {
                c4664f4.f13234a++;
            }
            this.f10325q.m8487b(str, "placement_id", c4664f4.f13234a, c4664f4.m10008i());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, C4664f> m7326c() {
        return this.f10317f;
    }

    /* JADX INFO: renamed from: a */
    public final int m7330a(int i, long j, int i2, String str, String str2) {
        Pair<Integer, Integer> pair;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            a aVar = this.f10331w;
            if (aVar != null) {
                Map<String, Pair<Integer, Integer>> mapM7353d = aVar.m7353d();
                if (mapM7353d != null && !mapM7353d.isEmpty() && (pair = mapM7353d.get(String.valueOf(i2))) != null && ((Integer) pair.first).intValue() > 0 && ((Integer) pair.second).intValue() > 0) {
                    C4664f c4664fM8490d = this.f10316e.get(String.valueOf(i2));
                    if (c4664fM8490d == null && (c4664fM8490d = this.f10325q.m8490d(String.valueOf(i2), "network_id")) != null) {
                        this.f10316e.put(String.valueOf(i2), c4664fM8490d);
                    }
                    if (c4664fM8490d != null && c4664fM8490d.f13234a >= ((Integer) pair.first).intValue() && System.currentTimeMillis() - c4664fM8490d.m10008i() <= ((Integer) pair.second).intValue()) {
                        return 25;
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7354e = this.f10331w.m7354e();
                if (mapM7354e != null && !mapM7354e.isEmpty()) {
                    Pair<Integer, Integer> pair2 = mapM7354e.get(i2 + "_" + str2);
                    if (pair2 != null && ((Integer) pair2.first).intValue() > 0 && ((Integer) pair2.second).intValue() > 0) {
                        C4664f c4664fM8490d2 = this.f10318g.get(i2 + "_" + str2);
                        if (c4664fM8490d2 == null) {
                            c4664fM8490d2 = this.f10325q.m8490d(i2 + "_" + str2, C4576a.a.f11994f);
                            if (c4664fM8490d2 != null) {
                                this.f10318g.put(i2 + "_" + str2, c4664fM8490d2);
                            }
                        }
                        if (c4664fM8490d2 != null && c4664fM8490d2.f13234a >= ((Integer) pair2.first).intValue() && System.currentTimeMillis() - c4664fM8490d2.m10008i() <= ((Integer) pair2.second).intValue()) {
                            return 26;
                        }
                    }
                }
            }
            if (i > 0 && j > 0) {
                C4664f c4664fM8490d3 = this.f10317f.get(str);
                if (c4664fM8490d3 == null && (c4664fM8490d3 = this.f10325q.m8490d(str, C4576a.a.f11996h)) != null) {
                    this.f10317f.put(str, c4664fM8490d3);
                }
                if (c4664fM8490d3 != null && c4664fM8490d3.f13234a >= i && System.currentTimeMillis() - c4664fM8490d3.m10008i() <= j) {
                    return 18;
                }
            }
            return f10309n;
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: b */
    public final void m7342b(int i, long j, int i2, String str, String str2) {
        Pair<Integer, Integer> pair;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(String.valueOf(i2))) {
                a aVar = this.f10331w;
                if (aVar != null) {
                    Map<String, Pair<Integer, Integer>> mapM7353d = aVar.m7353d();
                    if (mapM7353d != null && !mapM7353d.isEmpty() && (pair = mapM7353d.get(String.valueOf(i2))) != null && ((Integer) pair.first).intValue() > 0 && ((Integer) pair.second).intValue() > 0) {
                        C4664f c4664f = this.f10316e.get(String.valueOf(i2));
                        if (c4664f == null) {
                            c4664f = new C4664f("1", String.valueOf(i2), "network_id", System.currentTimeMillis(), 1);
                            this.f10316e.put(String.valueOf(i2), c4664f);
                        } else if (System.currentTimeMillis() - c4664f.m10008i() > ((Integer) pair.second).intValue()) {
                            c4664f.m9997a(System.currentTimeMillis());
                            c4664f.f13234a = 1;
                        } else {
                            c4664f.f13234a++;
                        }
                        this.f10325q.m8487b(String.valueOf(i2), "network_id", c4664f.f13234a, c4664f.m10008i());
                    }
                    Map<String, Pair<Integer, Integer>> mapM7354e = this.f10331w.m7354e();
                    if (mapM7354e != null && !mapM7354e.isEmpty()) {
                        Pair<Integer, Integer> pair2 = mapM7354e.get(i2 + "_" + str2);
                        if (pair2 != null && ((Integer) pair2.first).intValue() > 0 && ((Integer) pair2.second).intValue() > 0) {
                            C4664f c4664f2 = this.f10318g.get(i2 + "_" + str2);
                            if (c4664f2 == null) {
                                c4664f2 = new C4664f("1", i2 + "_" + str2, C4576a.a.f11994f, System.currentTimeMillis(), 1);
                                this.f10318g.put(i2 + "_" + str2, c4664f2);
                            } else if (System.currentTimeMillis() - c4664f2.m10008i() > ((Integer) pair2.second).intValue()) {
                                c4664f2.m9997a(System.currentTimeMillis());
                                c4664f2.f13234a = 1;
                            } else {
                                c4664f2.f13234a++;
                            }
                            this.f10325q.m8487b(i2 + "_" + str2, C4576a.a.f11994f, c4664f2.f13234a, c4664f2.m10008i());
                        }
                    }
                }
                if (i <= 0 || j <= 0) {
                    return;
                }
                C4664f c4664f3 = this.f10317f.get(str);
                if (c4664f3 == null) {
                    c4664f3 = new C4664f("1", str, C4576a.a.f11996h, System.currentTimeMillis(), 1);
                    this.f10317f.put(str, c4664f3);
                } else if (System.currentTimeMillis() - c4664f3.m10008i() > j) {
                    c4664f3.m9997a(System.currentTimeMillis());
                    c4664f3.f13234a = 1;
                } else {
                    c4664f3.f13234a++;
                }
                this.f10325q.m8487b(str, C4576a.a.f11996h, c4664f3.f13234a, c4664f3.m10008i());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<String, Long> m7327d() {
        return this.f10321j;
    }

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap<String, Long> m7328e() {
        return this.f10324m;
    }

    /* JADX INFO: renamed from: a */
    public final int m7334a(String str, String str2, long j, long j2) {
        List<C4664f> listM8485b;
        Pair<Integer, Integer> pair;
        List<C4664f> listM8485b2;
        List<C4664f> listM8485b3;
        List<C4664f> listM8479a;
        Pair<Integer, Integer> pair2;
        List<C4664f> listM8479a2;
        List<C4664f> listM8479a3;
        try {
            Date date = new Date();
            int i = Integer.parseInt(m7322b(date));
            int i2 = Integer.parseInt(m7325c(date));
            a aVar = this.f10328t;
            if (aVar != null) {
                if (aVar.m7345a() > 0) {
                    String strM8334p = C4569s.m8182b().m8334p();
                    if (!TextUtils.isEmpty(strM8334p)) {
                        Long lValueOf = this.f10319h.get("day_".concat(String.valueOf(i)));
                        if (lValueOf == null && (listM8479a3 = this.f10325q.m8479a(strM8334p, "app")) != null && !listM8479a3.isEmpty()) {
                            lValueOf = Long.valueOf(listM8479a3.size());
                            this.f10319h.put("day_".concat(String.valueOf(i)), lValueOf);
                        }
                        if (lValueOf != null && lValueOf.longValue() >= this.f10328t.m7345a()) {
                            return 7;
                        }
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7351c = this.f10328t.m7351c();
                if (mapM7351c != null && !mapM7351c.isEmpty() && (pair2 = mapM7351c.get(str2)) != null && ((Integer) pair2.first).intValue() > 0) {
                    Long lValueOf2 = this.f10320i.get("day_" + i + "_" + str2);
                    if (lValueOf2 == null && (listM8479a2 = this.f10325q.m8479a(str2, "format")) != null && !listM8479a2.isEmpty()) {
                        lValueOf2 = Long.valueOf(listM8479a2.size());
                        this.f10320i.put("day_" + i + "_" + str2, lValueOf2);
                    }
                    if (lValueOf2 != null && lValueOf2.longValue() >= ((Integer) pair2.first).intValue()) {
                        return 8;
                    }
                }
            }
            if (j > 0) {
                Long lValueOf3 = this.f10321j.get("day_" + i + "_" + str);
                if (lValueOf3 == null && (listM8479a = this.f10325q.m8479a(str, "placement_id")) != null && !listM8479a.isEmpty()) {
                    lValueOf3 = Long.valueOf(listM8479a.size());
                    this.f10321j.put("day_" + i + "_" + str, lValueOf3);
                }
                if (lValueOf3 != null && lValueOf3.longValue() >= j) {
                    return 2;
                }
            }
            a aVar2 = this.f10329u;
            if (aVar2 != null) {
                if (aVar2.m7345a() > 0) {
                    String strM8334p2 = C4569s.m8182b().m8334p();
                    if (!TextUtils.isEmpty(strM8334p2)) {
                        Long lValueOf4 = this.f10319h.get("hour_".concat(String.valueOf(i2)));
                        if (lValueOf4 == null && (listM8485b3 = this.f10325q.m8485b(strM8334p2, "app")) != null && !listM8485b3.isEmpty()) {
                            lValueOf4 = Long.valueOf(listM8485b3.size());
                            this.f10319h.put("hour_".concat(String.valueOf(i2)), lValueOf4);
                        }
                        if (lValueOf4 != null && lValueOf4.longValue() >= this.f10329u.m7345a()) {
                            return 9;
                        }
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7351c2 = this.f10329u.m7351c();
                if (mapM7351c2 != null && !mapM7351c2.isEmpty() && (pair = mapM7351c2.get(str2)) != null && ((Integer) pair.first).intValue() > 0) {
                    Long lValueOf5 = this.f10320i.get("hour_" + i2 + "_" + str2);
                    if (lValueOf5 == null && (listM8485b2 = this.f10325q.m8485b(str2, "format")) != null && !listM8485b2.isEmpty()) {
                        lValueOf5 = Long.valueOf(listM8485b2.size());
                        this.f10320i.put("hour_" + i2 + "_" + str2, lValueOf5);
                    }
                    if (lValueOf5 != null && lValueOf5.longValue() >= ((Integer) pair.first).intValue()) {
                        return 10;
                    }
                }
            }
            if (j2 > 0) {
                Long lValueOf6 = this.f10321j.get("hour_" + i2 + "_" + str);
                if (lValueOf6 == null && (listM8485b = this.f10325q.m8485b(str, "placement_id")) != null && !listM8485b.isEmpty()) {
                    lValueOf6 = Long.valueOf(listM8485b.size());
                    this.f10321j.put("hour_" + i2 + "_" + str, lValueOf6);
                }
                if (lValueOf6 != null) {
                    if (lValueOf6.longValue() >= j2) {
                        return 2;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final int m7333a(String str, String str2, long j) {
        C4664f c4664fM8488c;
        Pair<Integer, Integer> pair;
        C4664f c4664fM8488c2;
        C4664f c4664fM8488c3;
        try {
            a aVar = this.f10330v;
            if (aVar != null) {
                if (aVar.m7348b() > 0) {
                    String strM8334p = C4569s.m8182b().m8334p();
                    if (!TextUtils.isEmpty(strM8334p)) {
                        Long lValueOf = this.f10319h.get(C4576a.a.f12001m);
                        if (lValueOf == null && (c4664fM8488c3 = this.f10325q.m8488c(strM8334p, "app")) != null) {
                            lValueOf = Long.valueOf(c4664fM8488c3.m10008i());
                            this.f10319h.put(C4576a.a.f12001m, lValueOf);
                        }
                        if (lValueOf != null && System.currentTimeMillis() - lValueOf.longValue() < this.f10330v.m7348b()) {
                            return 11;
                        }
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7351c = this.f10330v.m7351c();
                if (mapM7351c != null && !mapM7351c.isEmpty() && (pair = mapM7351c.get(str2)) != null && ((Integer) pair.second).intValue() > 0) {
                    Long lValueOf2 = this.f10320i.get("time_stamp_".concat(String.valueOf(str2)));
                    if (lValueOf2 == null && (c4664fM8488c2 = this.f10325q.m8488c(str2, "format")) != null) {
                        lValueOf2 = Long.valueOf(c4664fM8488c2.m10008i());
                        this.f10320i.put("time_stamp_".concat(String.valueOf(str2)), lValueOf2);
                    }
                    if (lValueOf2 != null && System.currentTimeMillis() - lValueOf2.longValue() < ((Integer) pair.second).intValue()) {
                        return 12;
                    }
                }
            }
            if (j > 0) {
                Long lValueOf3 = this.f10321j.get("time_stamp_".concat(String.valueOf(str)));
                if (lValueOf3 == null && (c4664fM8488c = this.f10325q.m8488c(str, "placement_id")) != null) {
                    lValueOf3 = Long.valueOf(c4664fM8488c.m10008i());
                    this.f10321j.put("time_stamp_".concat(String.valueOf(str)), lValueOf3);
                }
                if (lValueOf3 != null) {
                    if (System.currentTimeMillis() - lValueOf3.longValue() < j) {
                        return 3;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final int m7336a(String str, String str2, String str3, long j, long j2) {
        List<C4664f> listM8485b;
        Pair<Integer, Integer> pair;
        List<C4664f> listM8485b2;
        List<C4664f> listM8479a;
        Pair<Integer, Integer> pair2;
        List<C4664f> listM8479a2;
        try {
            Date date = new Date();
            int i = Integer.parseInt(m7322b(date));
            int i2 = Integer.parseInt(m7325c(date));
            a aVar = this.f10328t;
            if (aVar != null) {
                Map<String, Pair<Integer, Integer>> mapM7353d = aVar.m7353d();
                if (mapM7353d != null && !mapM7353d.isEmpty() && (pair2 = mapM7353d.get(str)) != null && ((Integer) pair2.first).intValue() > 0) {
                    Long lValueOf = this.f10322k.get("day_" + i + "_" + str);
                    if (lValueOf == null && (listM8479a2 = this.f10325q.m8479a(str, "network_id")) != null && !listM8479a2.isEmpty()) {
                        lValueOf = Long.valueOf(listM8479a2.size());
                        this.f10322k.put("day_" + i + "_" + str, lValueOf);
                    }
                    if (lValueOf != null && lValueOf.longValue() >= ((Integer) pair2.first).intValue()) {
                        return 8;
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7354e = this.f10328t.m7354e();
                if (mapM7354e != null && !mapM7354e.isEmpty()) {
                    Pair<Integer, Integer> pair3 = mapM7354e.get(str + "_" + str3);
                    if (pair3 != null && ((Integer) pair3.first).intValue() > 0) {
                        Long lValueOf2 = this.f10323l.get("day_" + i + "_" + str + "_" + str3);
                        if (lValueOf2 == null) {
                            List<C4664f> listM8479a3 = this.f10325q.m8479a(str + "_" + str3, C4576a.a.f11994f);
                            if (listM8479a3 != null && !listM8479a3.isEmpty()) {
                                lValueOf2 = Long.valueOf(listM8479a3.size());
                                this.f10323l.put("day_" + i + "_" + str + "_" + str3, lValueOf2);
                            }
                        }
                        if (lValueOf2 != null && lValueOf2.longValue() >= ((Integer) pair3.first).intValue()) {
                            return 9;
                        }
                    }
                }
            }
            if (j > 0) {
                Long lValueOf3 = this.f10324m.get("day_" + i + "_" + str2);
                if (lValueOf3 == null && (listM8479a = this.f10325q.m8479a(str2, C4576a.a.f11996h)) != null && !listM8479a.isEmpty()) {
                    lValueOf3 = Long.valueOf(listM8479a.size());
                    this.f10324m.put("day_" + i + "_" + str2, lValueOf3);
                }
                if (lValueOf3 != null && lValueOf3.longValue() >= j) {
                    return 2;
                }
            }
            a aVar2 = this.f10329u;
            if (aVar2 != null) {
                Map<String, Pair<Integer, Integer>> mapM7353d2 = aVar2.m7353d();
                if (mapM7353d2 != null && !mapM7353d2.isEmpty() && (pair = mapM7353d2.get(str)) != null && ((Integer) pair.first).intValue() > 0) {
                    Long lValueOf4 = this.f10322k.get("hour_" + i2 + "_" + str);
                    if (lValueOf4 == null && (listM8485b2 = this.f10325q.m8485b(str, "network_id")) != null && !listM8485b2.isEmpty()) {
                        lValueOf4 = Long.valueOf(listM8485b2.size());
                        this.f10322k.put("hour_" + i2 + "_" + str, lValueOf4);
                    }
                    if (lValueOf4 != null && lValueOf4.longValue() >= ((Integer) pair.first).intValue()) {
                        return 10;
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7354e2 = this.f10329u.m7354e();
                if (mapM7354e2 != null && !mapM7354e2.isEmpty()) {
                    Pair<Integer, Integer> pair4 = mapM7354e2.get(str + "_" + str3);
                    if (pair4 != null && ((Integer) pair4.first).intValue() > 0) {
                        Long lValueOf5 = this.f10323l.get("hour_" + i2 + "_" + str + "_" + str3);
                        if (lValueOf5 == null) {
                            List<C4664f> listM8485b3 = this.f10325q.m8485b(str + "_" + str3, C4576a.a.f11994f);
                            if (listM8485b3 != null && !listM8485b3.isEmpty()) {
                                lValueOf5 = Long.valueOf(listM8485b3.size());
                                this.f10323l.put("hour_" + i2 + "_" + str + "_" + str3, lValueOf5);
                            }
                        }
                        if (lValueOf5 != null && lValueOf5.longValue() >= ((Integer) pair4.first).intValue()) {
                            return 11;
                        }
                    }
                }
            }
            if (j2 > 0) {
                Long lValueOf6 = this.f10324m.get("hour_" + i2 + "_" + str2);
                if (lValueOf6 == null && (listM8485b = this.f10325q.m8485b(str2, C4576a.a.f11996h)) != null && !listM8485b.isEmpty()) {
                    lValueOf6 = Long.valueOf(listM8485b.size());
                    this.f10324m.put("hour_" + i2 + "_" + str2, lValueOf6);
                }
                if (lValueOf6 != null) {
                    if (lValueOf6.longValue() >= j2) {
                        return 2;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final int m7335a(String str, String str2, String str3, long j) {
        C4664f c4664fM8488c;
        Pair<Integer, Integer> pair;
        C4664f c4664fM8488c2;
        try {
            a aVar = this.f10330v;
            if (aVar != null) {
                Map<String, Pair<Integer, Integer>> mapM7353d = aVar.m7353d();
                if (mapM7353d != null && !mapM7353d.isEmpty() && (pair = mapM7353d.get(str)) != null && ((Integer) pair.second).intValue() > 0) {
                    Long lValueOf = this.f10322k.get("time_stamp_".concat(String.valueOf(str)));
                    if (lValueOf == null && (c4664fM8488c2 = this.f10325q.m8488c(str, "network_id")) != null) {
                        lValueOf = Long.valueOf(c4664fM8488c2.m10008i());
                        this.f10322k.put("time_stamp_".concat(String.valueOf(str)), lValueOf);
                    }
                    if (lValueOf != null && System.currentTimeMillis() - lValueOf.longValue() < ((Integer) pair.second).intValue()) {
                        return 12;
                    }
                }
                Map<String, Pair<Integer, Integer>> mapM7354e = this.f10330v.m7354e();
                if (mapM7354e != null && !mapM7354e.isEmpty()) {
                    Pair<Integer, Integer> pair2 = mapM7354e.get(str + "_" + str3);
                    if (pair2 != null && ((Integer) pair2.second).intValue() > 0) {
                        Long lValueOf2 = this.f10323l.get("time_stamp_" + str + "_" + str3);
                        if (lValueOf2 == null) {
                            C4664f c4664fM8488c3 = this.f10325q.m8488c(str + "_" + str3, C4576a.a.f11994f);
                            if (c4664fM8488c3 != null) {
                                lValueOf2 = Long.valueOf(c4664fM8488c3.m10008i());
                                this.f10323l.put("time_stamp_" + str + "_" + str3, lValueOf2);
                            }
                        }
                        if (lValueOf2 != null && System.currentTimeMillis() - lValueOf2.longValue() < ((Integer) pair2.second).intValue()) {
                            return 13;
                        }
                    }
                }
            }
            if (j > 0) {
                Long lValueOf3 = this.f10324m.get("time_stamp_".concat(String.valueOf(str2)));
                if (lValueOf3 == null && (c4664fM8488c = this.f10325q.m8488c(str2, C4576a.a.f11996h)) != null) {
                    lValueOf3 = Long.valueOf(c4664fM8488c.m10008i());
                    this.f10321j.put("time_stamp_".concat(String.valueOf(str2)), lValueOf3);
                }
                if (lValueOf3 != null) {
                    if (System.currentTimeMillis() - lValueOf3.longValue() < j) {
                        return 3;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final void m7338a(int i, String str, String str2, String str3) {
        try {
            String strM8334p = C4569s.m8182b().m8334p();
            Date date = new Date();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = Integer.parseInt(m7318a(date));
            int i3 = Integer.parseInt(m7322b(date));
            int i4 = Integer.parseInt(m7325c(date));
            this.f10325q.m8481a(new C4664f("2", strM8334p, String.valueOf(i), str, i + "_" + str, str2, str3, i2, i3, i4, jCurrentTimeMillis));
            m7319a(1, this.f10319h, "day_".concat(String.valueOf(i3)), jCurrentTimeMillis);
            m7319a(1, this.f10320i, "day_" + i3 + "_" + str, jCurrentTimeMillis);
            m7319a(1, this.f10322k, "day_" + i3 + "_" + i, jCurrentTimeMillis);
            m7319a(1, this.f10323l, "day_" + i3 + "_" + i + "_" + str, jCurrentTimeMillis);
            ConcurrentHashMap<String, Long> concurrentHashMap = this.f10321j;
            StringBuilder sb = new StringBuilder("day_");
            sb.append(i3);
            sb.append("_");
            sb.append(str2);
            m7324b(1, concurrentHashMap, sb.toString(), jCurrentTimeMillis);
            m7324b(1, this.f10324m, "day_" + i3 + "_" + str3, jCurrentTimeMillis);
            m7319a(1, this.f10319h, "hour_".concat(String.valueOf(i4)), jCurrentTimeMillis);
            m7319a(1, this.f10320i, "hour_" + i4 + "_" + str, jCurrentTimeMillis);
            m7319a(1, this.f10322k, "hour_" + i4 + "_" + i, jCurrentTimeMillis);
            m7319a(1, this.f10323l, "hour_" + i4 + "_" + i + "_" + str, jCurrentTimeMillis);
            ConcurrentHashMap<String, Long> concurrentHashMap2 = this.f10321j;
            StringBuilder sb2 = new StringBuilder("hour_");
            sb2.append(i4);
            sb2.append("_");
            sb2.append(str2);
            m7324b(1, concurrentHashMap2, sb2.toString(), jCurrentTimeMillis);
            m7324b(1, this.f10324m, "hour_" + i4 + "_" + str3, jCurrentTimeMillis);
            m7319a(2, this.f10319h, C4576a.a.f12001m, jCurrentTimeMillis);
            m7319a(2, this.f10320i, "time_stamp_".concat(String.valueOf(str)), jCurrentTimeMillis);
            m7319a(2, this.f10322k, "time_stamp_".concat(String.valueOf(i)), jCurrentTimeMillis);
            m7319a(2, this.f10323l, "time_stamp_" + i + "_" + str, jCurrentTimeMillis);
            m7324b(2, this.f10321j, "time_stamp_".concat(String.valueOf(str2)), jCurrentTimeMillis);
            m7324b(2, this.f10324m, "time_stamp_".concat(String.valueOf(str3)), jCurrentTimeMillis);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7319a(int i, ConcurrentHashMap<String, Long> concurrentHashMap, String str, long j) {
        long jValueOf;
        if (concurrentHashMap != null) {
            if (i == 2) {
                concurrentHashMap.put(str, Long.valueOf(j));
                return;
            }
            Long l = concurrentHashMap.get(str);
            if (l == null) {
                jValueOf = 1L;
            } else {
                jValueOf = Long.valueOf(l.longValue() + 1);
            }
            concurrentHashMap.put(str, jValueOf);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m7324b(int i, ConcurrentHashMap<String, Long> concurrentHashMap, String str, long j) {
        long jValueOf;
        if (concurrentHashMap != null) {
            if (i == 2) {
                concurrentHashMap.put(str, Long.valueOf(j));
                return;
            }
            Long l = concurrentHashMap.get(str);
            if (l == null) {
                jValueOf = 1L;
            } else {
                jValueOf = Long.valueOf(l.longValue() + 1);
            }
            concurrentHashMap.put(str, jValueOf);
        }
    }

    /* JADX INFO: renamed from: f */
    private C4443e m7329f() {
        if (this.f10327s == null) {
            synchronized (this.f10326r) {
                this.f10327s = new C4443e(this.f10325q);
            }
        }
        return this.f10327s;
    }

    /* JADX INFO: renamed from: a */
    public final void m7339a(C4652bx c4652bx) {
        if (c4652bx.m9709bH() == null || this.f10325q == null) {
            return;
        }
        m7329f().m7383d(c4652bx);
    }

    /* JADX INFO: renamed from: b */
    public final C4669k m7341b(C4652bx c4652bx) {
        if (c4652bx.m9709bH() == null || this.f10325q == null) {
            return null;
        }
        return m7329f().m7381b(c4652bx);
    }

    /* JADX INFO: renamed from: c */
    public final void m7343c(C4652bx c4652bx) {
        if (c4652bx.m9709bH() == null || this.f10325q == null) {
            return;
        }
        m7329f().m7382c(c4652bx);
    }

    /* JADX INFO: renamed from: d */
    public final void m7344d(C4652bx c4652bx) {
        if (c4652bx.m9709bH() == null || this.f10325q == null) {
            return;
        }
        m7329f().m7380a(c4652bx);
    }

    /* JADX INFO: renamed from: com.anythink.core.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f10335a;

        /* JADX INFO: renamed from: b */
        private int f10336b;

        /* JADX INFO: renamed from: c */
        private Map<String, Pair<Integer, Integer>> f10337c;

        /* JADX INFO: renamed from: d */
        private Map<String, Pair<Integer, Integer>> f10338d;

        /* JADX INFO: renamed from: e */
        private Map<String, Pair<Integer, Integer>> f10339e;

        /* JADX INFO: renamed from: a */
        public final void m7346a(int i) {
            this.f10335a = i;
        }

        /* JADX INFO: renamed from: b */
        public final void m7349b(int i) {
            this.f10336b = i;
        }

        /* JADX INFO: renamed from: a */
        public final void m7347a(Map<String, Pair<Integer, Integer>> map) {
            this.f10337c = map;
        }

        /* JADX INFO: renamed from: b */
        public final void m7350b(Map<String, Pair<Integer, Integer>> map) {
            this.f10338d = map;
        }

        /* JADX INFO: renamed from: c */
        public final void m7352c(Map<String, Pair<Integer, Integer>> map) {
            this.f10339e = map;
        }

        /* JADX INFO: renamed from: a */
        public final int m7345a() {
            return this.f10335a;
        }

        /* JADX INFO: renamed from: b */
        public final int m7348b() {
            return this.f10336b;
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, Pair<Integer, Integer>> m7351c() {
            return this.f10337c;
        }

        /* JADX INFO: renamed from: d */
        public final Map<String, Pair<Integer, Integer>> m7353d() {
            return this.f10338d;
        }

        /* JADX INFO: renamed from: e */
        public final Map<String, Pair<Integer, Integer>> m7354e() {
            return this.f10339e;
        }
    }

    /* JADX INFO: renamed from: b */
    private static a m7321b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = new a();
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("format");
            if (jSONObjectOptJSONObject5 != null) {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject5.optJSONObject(next)) != null) {
                        int iOptInt = jSONObjectOptJSONObject4.optInt("max_num");
                        int iOptInt2 = jSONObjectOptJSONObject4.optInt("per_second");
                        if (iOptInt != 0 || iOptInt2 != 0) {
                            map.put(next, new Pair<>(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2)));
                        }
                    }
                }
                if (!map.isEmpty()) {
                    aVar.m7347a(map);
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("nw");
            if (jSONObjectOptJSONObject6 != null) {
                HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject6.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!TextUtils.isEmpty(next2) && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject6.optJSONObject(next2)) != null) {
                        int iOptInt3 = jSONObjectOptJSONObject3.optInt("max_num");
                        int iOptInt4 = jSONObjectOptJSONObject3.optInt("per_second");
                        if (iOptInt3 != 0 || iOptInt4 != 0) {
                            map2.put(next2, new Pair<>(Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4)));
                        }
                    }
                }
                if (!map2.isEmpty()) {
                    aVar.m7350b(map2);
                }
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("nw_format");
            if (jSONObjectOptJSONObject7 != null) {
                HashMap map3 = new HashMap();
                Iterator<String> itKeys3 = jSONObjectOptJSONObject7.keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    if (!TextUtils.isEmpty(next3) && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject7.optJSONObject(next3)) != null) {
                        int iOptInt5 = jSONObjectOptJSONObject2.optInt("max_num");
                        int iOptInt6 = jSONObjectOptJSONObject2.optInt("per_second");
                        if (iOptInt5 != 0 || iOptInt6 != 0) {
                            map3.put(next3, new Pair<>(Integer.valueOf(iOptInt5), Integer.valueOf(iOptInt6)));
                        }
                    }
                }
                if (!map3.isEmpty()) {
                    aVar.m7352c(map3);
                }
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("global");
            if (jSONObjectOptJSONObject8 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject8.optJSONObject("global")) != null) {
                int iOptInt7 = jSONObjectOptJSONObject.optInt("max_num");
                if (iOptInt7 != 0) {
                    aVar.m7346a(iOptInt7);
                }
                int iOptInt8 = jSONObjectOptJSONObject.optInt("per_second");
                if (iOptInt8 != 0) {
                    aVar.m7349b(iOptInt8);
                }
            }
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
