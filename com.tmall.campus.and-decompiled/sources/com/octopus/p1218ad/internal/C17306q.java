package com.octopus.p1218ad.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.webkit.WebSettings;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.mobile.auth.gatewayauth.Constant;
import com.octopus.p1217a.C17072a;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.TransparentActivity;
import com.octopus.p1218ad.internal.C17300k;
import com.octopus.p1218ad.internal.activity.BrowserAdActivity;
import com.octopus.p1218ad.internal.p1260c.C17233a;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.internal.p1261d.C17272h;
import com.octopus.p1218ad.internal.utilities.IS2SManager;
import com.octopus.p1218ad.p1219a.C17085a;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1232d.C17183e;
import com.octopus.p1218ad.p1232d.C17185g;
import com.octopus.p1218ad.p1232d.InterfaceC17184f;
import com.octopus.p1218ad.p1232d.p1233a.C17149b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17178g;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.OctUtil;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.octopus.ad.internal.q */
/* JADX INFO: compiled from: OctopusImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17306q implements IS2SManager {

    /* JADX INFO: renamed from: E */
    private static C17306q f64208E = null;

    /* JADX INFO: renamed from: H */
    private static boolean f64209H = false;

    /* JADX INFO: renamed from: aa */
    private static boolean f64210aa = false;

    /* JADX INFO: renamed from: q */
    public static String f64211q = null;

    /* JADX INFO: renamed from: r */
    public static String f64212r = "";

    /* JADX INFO: renamed from: s */
    public static String f64213s = "";

    /* JADX INFO: renamed from: w */
    public static int f64214w = 1000;

    /* JADX INFO: renamed from: x */
    public static int f64215x = 1000;

    /* JADX INFO: renamed from: y */
    public static long f64216y = 7200000;

    /* JADX INFO: renamed from: A */
    public JSONArray f64217A;

    /* JADX INFO: renamed from: D */
    public ArrayList<String> f64220D;

    /* JADX INFO: renamed from: F */
    private String f64221F;

    /* JADX INFO: renamed from: G */
    private String f64222G;

    /* JADX INFO: renamed from: J */
    private Boolean f64224J;

    /* JADX INFO: renamed from: Q */
    private float f64231Q;

    /* JADX INFO: renamed from: S */
    private DisplayMetrics f64233S;

    /* JADX INFO: renamed from: Y */
    private C17272h f64239Y;

    /* JADX INFO: renamed from: Z */
    private long f64240Z;

    /* JADX INFO: renamed from: ad */
    private String f64244ad;

    /* JADX INFO: renamed from: ae */
    private String f64245ae;

    /* JADX INFO: renamed from: af */
    private long f64246af;

    /* JADX INFO: renamed from: e */
    public int f64250e;

    /* JADX INFO: renamed from: j */
    public String f64255j;

    /* JADX INFO: renamed from: k */
    public ArrayList<String> f64256k;

    /* JADX INFO: renamed from: l */
    public String f64257l;

    /* JADX INFO: renamed from: o */
    public String f64260o;

    /* JADX INFO: renamed from: t */
    public Context f64262t;

    /* JADX INFO: renamed from: u */
    public float f64263u;

    /* JADX INFO: renamed from: v */
    public float f64264v;

    /* JADX INFO: renamed from: I */
    private int f64223I = 0;

    /* JADX INFO: renamed from: a */
    public int f64241a = 0;

    /* JADX INFO: renamed from: b */
    public int f64247b = 500;

    /* JADX INFO: renamed from: c */
    public int f64248c = 1000;

    /* JADX INFO: renamed from: d */
    public int f64249d = 0;

    /* JADX INFO: renamed from: f */
    public boolean f64251f = true;

    /* JADX INFO: renamed from: g */
    public boolean f64252g = false;

    /* JADX INFO: renamed from: h */
    public boolean f64253h = false;

    /* JADX INFO: renamed from: i */
    public boolean f64254i = false;

    /* JADX INFO: renamed from: m */
    public ConcurrentHashMap<String, C17085a> f64258m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: n */
    public boolean f64259n = false;

    /* JADX INFO: renamed from: p */
    public HashMap<String, String> f64261p = new HashMap<>();

    /* JADX INFO: renamed from: K */
    private HashSet<String> f64225K = new HashSet<>();

    /* JADX INFO: renamed from: L */
    private HashSet<String> f64226L = new HashSet<>();

    /* JADX INFO: renamed from: M */
    private HashSet<String> f64227M = new HashSet<>();

    /* JADX INFO: renamed from: N */
    private HashSet<String> f64228N = new HashSet<>();

    /* JADX INFO: renamed from: O */
    private HashSet<String> f64229O = new HashSet<>();

    /* JADX INFO: renamed from: P */
    private HashSet<String> f64230P = new HashSet<>();

    /* JADX INFO: renamed from: R */
    private boolean f64232R = true;

    /* JADX INFO: renamed from: T */
    private boolean f64234T = false;

    /* JADX INFO: renamed from: U */
    private boolean f64235U = false;

    /* JADX INFO: renamed from: V */
    private boolean f64236V = false;

    /* JADX INFO: renamed from: W */
    private boolean f64237W = false;

    /* JADX INFO: renamed from: X */
    private boolean f64238X = false;

    /* JADX INFO: renamed from: z */
    public boolean f64265z = false;

    /* JADX INFO: renamed from: B */
    public int f64218B = 0;

    /* JADX INFO: renamed from: C */
    public int f64219C = 0;

    /* JADX INFO: renamed from: ab */
    private volatile int f64242ab = 0;

    /* JADX INFO: renamed from: ac */
    private volatile long f64243ac = 0;

    /* JADX INFO: renamed from: a */
    public void m75582a(String str, boolean z) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m75557a(C17306q c17306q) {
        int i = c17306q.f64223I;
        c17306q.f64223I = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m75569c(C17306q c17306q) {
        int i = c17306q.f64223I;
        c17306q.f64223I = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static C17306q m75560a() {
        C17306q c17306q;
        synchronized (C17306q.class) {
            try {
                if (f64208E == null) {
                    f64208E = new C17306q();
                }
                c17306q = f64208E;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17306q;
    }

    /* JADX INFO: renamed from: b */
    public C17272h m75584b() {
        if (this.f64262t == null) {
            return null;
        }
        C17272h c17272h = this.f64239Y;
        if (c17272h != null) {
            return c17272h;
        }
        C17272h c17272hM75573v = m75573v();
        this.f64239Y = c17272hM75573v;
        return c17272hM75573v;
    }

    /* JADX INFO: renamed from: v */
    private C17272h m75573v() {
        Context context = this.f64262t;
        if (context == null) {
            return null;
        }
        try {
            return new C17272h.a(context).m75263a(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE).m75264a();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75579a(Context context, String str) {
        synchronized (C17306q.class) {
            try {
                if (context == null) {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
                try {
                    Log.i("OctopusAd", "SDK_VERSION:2.6.5.7");
                    this.f64262t = context.getApplicationContext();
                    ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.q.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C17306q.this.m75599m();
                        }
                    });
                    C17238f.m75091a(this.f64262t);
                    f64211q = str;
                    DisplayMetrics displayMetrics = this.f64262t.getResources().getDisplayMetrics();
                    this.f64233S = displayMetrics;
                    int i = displayMetrics.widthPixels;
                    int i2 = displayMetrics.heightPixels;
                    if (i < i2) {
                        this.f64263u = i / 720.0f;
                        this.f64264v = i2 / 1280.0f;
                    } else {
                        this.f64263u = i2 / 720.0f;
                        this.f64264v = i / 1280.0f;
                    }
                    this.f64238X = C17180i.m74471b("com.octopus.ad.utils.OctUtil$C");
                    this.f64251f = C17247o.m75145c(this.f64262t, "getBootId");
                    this.f64254i = C17247o.m75145c(this.f64262t, "getOperator");
                    this.f64253h = C17247o.m75145c(this.f64262t, "ipv6");
                    this.f64252g = C17247o.m75140a(this.f64262t, "ssl", Octopus.getCustomController() != null && Octopus.getCustomController().isUseHttps());
                    this.f64255j = C17247o.m75143b(this.f64262t, "sdk");
                    this.f64256k = C17247o.m75136a(this.f64262t, "sdkList");
                    this.f64257l = C17247o.m75143b(this.f64262t, "sdklog");
                    this.f64242ab = C17247o.m75141b(this.f64262t, "startIndex", 0);
                    this.f64224J = (Boolean) C17247o.m75144c(this.f64262t, "encrypt", Boolean.TRUE);
                    C17072a.m73404a().m73412a(this.f64262t);
                    C17072a.m73404a().m73413b();
                    m75560a().f64219C = C17247o.m75141b(this.f64262t, "minimumMemory", 0);
                    if (!m75560a().m75589c()) {
                        new C17302m(m75561a(this.f64262t, str, this.f64255j)).m75079b();
                    }
                    ((Application) this.f64262t).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.octopus.ad.internal.q.2
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStarted(Activity activity) {
                            C17306q.m75557a(C17306q.this);
                            if ((activity instanceof BrowserAdActivity) || (activity instanceof TransparentActivity)) {
                                return;
                            }
                            C17300k.m75534a().m75536a("AppSelfForeground");
                            C17306q.this.m75574w();
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStopped(Activity activity) {
                            C17306q.m75569c(C17306q.this);
                            if (C17306q.this.f64223I < 0) {
                                C17306q.this.f64223I = 0;
                            }
                            if (C17306q.this.f64223I == 0) {
                                C17300k.m75534a().m75536a(XStateConstants.KEY_APP_BACKGROUND);
                            }
                        }
                    });
                    if (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUseOaid()) {
                        C17149b.m74386a((Application) this.f64262t);
                    }
                    if (!this.f64234T) {
                        C17185g.m74520a(this.f64262t).m74521a(new InterfaceC17184f() { // from class: com.octopus.ad.internal.q.3
                            @Override // com.octopus.p1218ad.p1232d.InterfaceC17184f
                            /* JADX INFO: renamed from: a */
                            public void mo74519a(long j, long j2) {
                                C17177f.m74449a("OctopusAd", "在线时长:" + (j2 - j));
                                C17247o.m75138a(C17306q.this.f64262t, "startTime", Long.valueOf(j));
                                C17247o.m75138a(C17306q.this.f64262t, "endTime", Long.valueOf(j2));
                            }

                            @Override // com.octopus.p1218ad.p1232d.InterfaceC17184f
                            /* JADX INFO: renamed from: a */
                            public void mo74518a() {
                                C17177f.m74449a("OctopusAd", "上报活跃量");
                            }
                        });
                    }
                    this.f64234T = true;
                    if (Build.VERSION.SDK_INT >= 28) {
                        m75575x();
                    }
                } catch (Exception e) {
                    C17304o.m75556a(new C17301l("INIT", str, 0));
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m75561a(Context context, String str, String str2) {
        String str3 = m75588c(str2) + "/sdk/config?appId=" + str + "&bundle=" + context.getPackageName() + "&brand=" + Build.BRAND + "&model=" + Build.MODEL + "&sdkVersion=2.6.5.7&deviceId=" + C17178g.m74456a(context) + "&os=android";
        if (this.f64252g) {
            str3 = str3 + "&ssl=1";
        }
        if (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUseAppList()) {
            return str3;
        }
        return str3 + "&alist=0";
    }

    /* JADX INFO: renamed from: c */
    public boolean m75589c() {
        int i = this.f64219C;
        return i > 0 && i < 100 && C17180i.m74461a() < ((long) this.f64219C) * C11367C.MICROS_PER_SECOND;
    }

    /* JADX INFO: renamed from: d */
    public void m75590d() {
        if (this.f64235U) {
            return;
        }
        this.f64235U = true;
        try {
            OctUtil.m75641a().m75643a(this.f64262t);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75578a(final int i) {
        if (this.f64236V || !this.f64238X) {
            return;
        }
        this.f64236V = true;
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.q.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    OctUtil.m75641a().m75645a(new OctUtil.InterfaceC17340C() { // from class: com.octopus.ad.internal.q.4.1
                        @Override // com.octopus.p1218ad.utils.OctUtil.InterfaceC17340C
                        /* JADX INFO: renamed from: e */
                        public String mo75030e(String str) {
                            Map.Entry<String, C17085a> next;
                            C17085a value;
                            try {
                                C17177f.m74449a("OctopusAd", "scheme:" + str);
                                ArrayList<String> arrayList = C17306q.m75560a().f64220D;
                                if (arrayList != null && arrayList.contains(str)) {
                                    C17304o.m75556a(new C17301l("DPORULKREPORT", str));
                                }
                                ConcurrentHashMap<String, C17085a> concurrentHashMap = C17306q.m75560a().f64258m;
                                if (concurrentHashMap.isEmpty() || TextUtils.isEmpty(str)) {
                                    return null;
                                }
                                Iterator<Map.Entry<String, C17085a>> it = concurrentHashMap.entrySet().iterator();
                                while (it.hasNext() && (value = (next = it.next()).getValue()) != null) {
                                    if (!TextUtils.isEmpty(value.m73470k())) {
                                        for (String str2 : value.m73470k().split(SymbolExpUtil.SYMBOL_COMMA)) {
                                            if (str.equals(str2)) {
                                                C17306q.this.m75565b(value);
                                                return "";
                                            }
                                        }
                                    } else if (str.equals(next.getKey()) || "octdpopen".equals(next.getKey())) {
                                        String strM73456c = value.m73456c();
                                        if (!TextUtils.isEmpty(strM73456c)) {
                                            C17306q.this.m75562a(value);
                                            concurrentHashMap.remove(next.getKey());
                                            if (!value.m73462e() || TextUtils.isEmpty(value.m73459d())) {
                                                return strM73456c;
                                            }
                                            return strM73456c + ";;;" + value.m73459d();
                                        }
                                    }
                                }
                                return null;
                            } catch (Exception e) {
                                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                                return null;
                            }
                        }
                    }, i);
                } catch (Throwable th) {
                    C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m75581a(String str, String str2, long j) {
        this.f64244ad = str;
        this.f64245ae = str2;
        this.f64246af = j;
        if (this.f64237W) {
            return;
        }
        this.f64237W = true;
        try {
            if (C17180i.m74471b("com.octopus.ad.utils.OctUtil$E")) {
                OctUtil.m75641a().m75646a(new OctUtil.InterfaceC17341E() { // from class: com.octopus.ad.internal.q.5
                    @Override // com.octopus.p1218ad.utils.OctUtil.InterfaceC17341E
                    /* JADX INFO: renamed from: e */
                    public void mo75608e(Throwable th) {
                        C17306q.this.m75571d(th.getMessage());
                    }
                });
            }
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m75571d(String str) {
        if (TextUtils.isEmpty(this.f64244ad) || TextUtils.isEmpty(this.f64245ae)) {
            return;
        }
        C17304o.m75556a(new C17301l("OTHERDPJUMP", this.f64244ad, this.f64245ae, this.f64246af, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m75574w() {
        Map.Entry<String, C17085a> next;
        C17085a value;
        try {
            ConcurrentHashMap<String, C17085a> concurrentHashMap = m75560a().f64258m;
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, C17085a>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext() && (value = (next = it.next()).getValue()) != null) {
                if ("octdpopen".equals(next.getKey())) {
                    String strM73456c = value.m73456c();
                    if (!TextUtils.isEmpty(strM73456c)) {
                        concurrentHashMap.remove(next.getKey());
                        m75562a(value);
                        OctUtil.m75641a().m75649b(this.f64262t, strM73456c, value.m73459d(), false, null);
                    }
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75562a(C17085a c17085a) {
        final List<C17087c.i> listM73468i;
        if (c17085a == null || (listM73468i = c17085a.m73468i()) == null) {
            return;
        }
        for (int i = 0; i < listM73468i.size(); i++) {
            C17087c.i iVar = listM73468i.get(i);
            if (iVar != null && !TextUtils.isEmpty(iVar.m73663a())) {
                String strM73663a = iVar.m73663a();
                if (strM73663a.contains("track=oct")) {
                    strM73663a = strM73663a + "&opt=13";
                }
                new C17298i(strM73663a).m75079b();
            }
        }
        C17183e.m74517a(new Runnable() { // from class: com.octopus.ad.internal.q.6
            @Override // java.lang.Runnable
            public void run() {
                for (int i2 = 0; i2 < listM73468i.size(); i2++) {
                    try {
                        C17087c.i iVar2 = (C17087c.i) listM73468i.get(i2);
                        if (iVar2 != null && !TextUtils.isEmpty(iVar2.m73665b())) {
                            String strM73665b = iVar2.m73665b();
                            if (strM73665b.contains("track=oct")) {
                                strM73665b = strM73665b + "&opt=13";
                            }
                            new C17298i(strM73665b).m75079b();
                        }
                        if (iVar2 != null && !TextUtils.isEmpty(iVar2.m73667c())) {
                            final String strM73667c = iVar2.m73667c();
                            C17306q.this.f64240Z = C17180i.m74476d();
                            C17300k.m75534a().m75535a(new C17300k.a() { // from class: com.octopus.ad.internal.q.6.1
                                @Override // com.octopus.p1218ad.internal.C17300k.a
                                /* JADX INFO: renamed from: a */
                                public void mo74909a(String str) {
                                    if (XStateConstants.KEY_APP_BACKGROUND.equals(str)) {
                                        C17306q.this.m75572e(strM73667c);
                                        C17300k.m75534a().m75537b(this);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                        return;
                    }
                }
            }
        }, c17085a.m73465g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m75572e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("track=oct")) {
                str = str + "&opt=13&result=0";
            }
            new C17298i(str).m75079b();
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m75565b(C17085a c17085a) {
        if (c17085a != null) {
            C17304o.m75556a(new C17301l("DPFORBID", c17085a.m73471l(), c17085a.m73446a(), System.currentTimeMillis() - c17085a.m73467h(), c17085a.m73470k()));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m75591e() {
        JSONArray jSONArray;
        try {
            if (this.f64218B <= 0 || (jSONArray = this.f64217A) == null || jSONArray.length() <= 0 || System.currentTimeMillis() - this.f64243ac <= 5000) {
                return;
            }
            this.f64243ac = System.currentTimeMillis();
            if (this.f64242ab >= this.f64217A.length()) {
                this.f64242ab = 0;
            }
            ArrayList arrayList = new ArrayList();
            String strM74470b = C17180i.m74470b(m75598l());
            if (!TextUtils.isEmpty(strM74470b)) {
                arrayList = new ArrayList(Arrays.asList(strM74470b.split(", ")));
            }
            int iMin = Math.min(this.f64242ab + this.f64218B, this.f64217A.length());
            for (int i = this.f64242ab; i < iMin; i++) {
                JSONObject jSONObject = this.f64217A.getJSONObject(i);
                String strOptString = jSONObject.optString("sid");
                String strOptString2 = jSONObject.optString("pkg");
                boolean zM74466a = C17180i.m74466a(strOptString2);
                if (!zM74466a) {
                    zM74466a = C17180i.m74474c(this.f64262t, strOptString2);
                }
                if (zM74466a) {
                    if (!arrayList.contains(strOptString)) {
                        arrayList.add(strOptString);
                    }
                } else {
                    arrayList.remove(strOptString);
                }
            }
            C17177f.m74453d("OctopusAd", arrayList.toString());
            this.f64242ab = iMin;
            C17247o.m75138a(this.f64262t, "startIndex", Integer.valueOf(this.f64242ab));
            C17177f.m74453d("OctopusAd", this.f64242ab + "");
            if (arrayList.isEmpty()) {
                return;
            }
            String strReplace = arrayList.toString().replace("[", "").replace("]", "");
            C17247o.m75138a(this.f64262t, "codeList", strReplace);
            C17233a.m75046a().f63679F = strReplace;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* JADX INFO: renamed from: x */
    private void m75575x() {
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(objInvoke, true);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m75592f() {
        return this.f64238X;
    }

    /* JADX INFO: renamed from: a */
    public void m75577a(float f) {
        C17323x.m75626a(0.0f <= f && f <= 1.0f, "The app volume must be a value between 0 and 1 inclusive.");
        C17323x.m75625a(f64211q, (Object) "Octopus.initialize() must be called prior to setting the app volume.");
        this.f64231Q = f;
    }

    /* JADX INFO: renamed from: a */
    public void m75583a(boolean z) {
        C17323x.m75625a(f64211q, (Object) "Octopus.initialize() must be called prior to setting the app volume.");
        this.f64232R = z;
    }

    /* JADX INFO: renamed from: g */
    public float m75593g() {
        return this.f64231Q;
    }

    /* JADX INFO: renamed from: h */
    public boolean m75594h() {
        return this.f64232R;
    }

    /* JADX INFO: renamed from: i */
    public String m75595i() {
        return this.f64221F;
    }

    /* JADX INFO: renamed from: a */
    public void m75580a(String str) {
        this.f64221F = str;
    }

    /* JADX INFO: renamed from: j */
    public String m75596j() {
        return this.f64222G;
    }

    /* JADX INFO: renamed from: b */
    public void m75586b(String str) {
        this.f64222G = str;
    }

    /* JADX INFO: renamed from: k */
    public String m75597k() {
        return f64211q;
    }

    /* JADX INFO: renamed from: l */
    public Context m75598l() {
        return this.f64262t;
    }

    /* JADX INFO: renamed from: m */
    public synchronized String m75599m() {
        if (TextUtils.isEmpty(this.f64260o)) {
            try {
                this.f64260o = WebSettings.getDefaultUserAgent(this.f64262t);
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
            if (TextUtils.isEmpty(this.f64260o)) {
                this.f64260o = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/UP1A.231005.007; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/116.0.0.0 Mobile Safari/537.36";
            }
        }
        return this.f64260o;
    }

    /* JADX INFO: renamed from: n */
    public String m75600n() {
        return m75588c(this.f64255j);
    }

    /* JADX INFO: renamed from: c */
    public String m75588c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = this.f64252g ? "http://sdk.zhangyuyidong.cn".replace("http:", "https:") : "http://sdk.zhangyuyidong.cn";
        return this.f64253h ? strReplace.replace(Constant.ACTION_SDK, "sdk6.") : strReplace;
    }

    /* JADX INFO: renamed from: o */
    public String m75601o() {
        if (!TextUtils.isEmpty(this.f64257l)) {
            return this.f64257l;
        }
        String strReplace = this.f64252g ? "http://sdklog.zhangyuyidong.cn".replace("http:", "https:") : "http://sdklog.zhangyuyidong.cn";
        return this.f64253h ? strReplace.replace("sdklog.", "sdklog6.") : strReplace;
    }

    /* JADX INFO: renamed from: a */
    public String m75576a(String str, boolean z, boolean z2) {
        String str2;
        Boolean bool = this.f64224J;
        if (bool == null || bool.booleanValue()) {
            if (z2) {
                str2 = "/api/s2sreport?isEncrypt=2";
            } else if (z) {
                str2 = "/api/zysdksd?isEncrypt=2";
            } else {
                str2 = "/api/zysdk?isEncrypt=2";
            }
        } else if (z2) {
            str2 = "/api/s2sreport?isEncrypt=0";
        } else if (z) {
            str2 = "/api/zysdksd?isEncrypt=0";
        } else {
            str2 = "/api/zysdk?isEncrypt=0";
        }
        return m75588c(str) + str2;
    }

    /* JADX INFO: renamed from: p */
    public float m75602p() {
        return this.f64263u;
    }

    /* JADX INFO: renamed from: q */
    public float m75603q() {
        return this.f64264v;
    }

    /* JADX INFO: renamed from: r */
    public float m75604r() {
        return Math.max(this.f64263u, this.f64264v);
    }

    /* JADX INFO: renamed from: s */
    public DisplayMetrics m75605s() {
        return this.f64233S;
    }

    /* JADX INFO: renamed from: t */
    public HashSet<String> m75606t() {
        return this.f64230P;
    }

    /* JADX INFO: renamed from: u */
    public boolean m75607u() {
        return f64210aa;
    }

    /* JADX INFO: renamed from: b */
    public void m75587b(boolean z) {
        f64210aa = z;
    }

    /* JADX INFO: renamed from: b */
    public void m75585b(int i) {
        f64214w = i;
        f64215x = i;
    }

    @Override // com.octopus.p1218ad.internal.utilities.IS2SManager
    public String getBuyerId() {
        if (!this.f64234T) {
            return "";
        }
        return f64211q;
    }

    @Override // com.octopus.p1218ad.internal.utilities.IS2SManager
    public String getSDKInfo(String str) {
        if (!this.f64234T) {
            return "";
        }
        C17322w c17322w = new C17322w(str);
        c17322w.mo74777a();
        return c17322w.m75623d();
    }
}
