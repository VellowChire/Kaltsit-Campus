package com.anythink.core.common.p117d;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.widget.Toast;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdFilter;
import com.anythink.core.api.ATCommonConfig;
import com.anythink.core.api.ATCustomAdapterConfig;
import com.anythink.core.api.ATDebuggerConfig;
import com.anythink.core.api.ATInitConfig;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATNetworkConfig;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSharedPlacementConfig;
import com.anythink.core.api.ATUserDeviceInfo;
import com.anythink.core.api.DeviceInfoCallback;
import com.anythink.core.api.IATAdFilter;
import com.anythink.core.api.IATDeviceRiskListener;
import com.anythink.core.api.IDlHandler;
import com.anythink.core.api.IExHandler;
import com.anythink.core.api.IOdHandler;
import com.anythink.core.api.IOsExHandler;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.bridge.C4492b;
import com.anythink.core.bridge.C4493c;
import com.anythink.core.bridge.entity.C4494a;
import com.anythink.core.bridge.entity.C4497d;
import com.anythink.core.bridge.p108a.C4491b;
import com.anythink.core.common.C4543c;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C4820l;
import com.anythink.core.common.C5060o;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.C5099s;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.C5213w;
import com.anythink.core.common.p114a.C4526f;
import com.anythink.core.common.p114a.C4529i;
import com.anythink.core.common.p114a.C4535o;
import com.anythink.core.common.p115b.C4538b;
import com.anythink.core.common.p115b.C4542f;
import com.anythink.core.common.p116c.C4545b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p118e.C4573a;
import com.anythink.core.common.p118e.C4574b;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4656ca;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p144k.InterfaceC4818e;
import com.anythink.core.common.p157m.p161c.C4884g;
import com.anythink.core.common.p157m.p161c.InterfaceC4886i;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p182q.C5076e;
import com.anythink.core.common.p186s.C5117b;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p186s.p189b.C5122e;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5175af;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5191e;
import com.anythink.core.common.p202v.C5195i;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5094d;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p102a.C4440b;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.network.adx.AdxATInitManager;
import com.taobao.android.dinamic.DinamicConstant;
import com.varbto.utils.api.MediationUtilsManager;
import com.varbto.utils.performance.DevicePerformanceGrader;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.s */
/* JADX INFO: loaded from: classes2.dex */
public class C4569s {

    /* JADX INFO: renamed from: a */
    public static final int f11679a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f11682b = 1;

    /* JADX INFO: renamed from: n */
    public static final String f11688n = "mmed_m_a_c";

    /* JADX INFO: renamed from: r */
    private static volatile C4569s f11689r;

    /* JADX INFO: renamed from: A */
    private ConcurrentHashMap<String, ATCustomAdapterConfig> f11690A;

    /* JADX INFO: renamed from: C */
    private volatile String f11692C;

    /* JADX INFO: renamed from: F */
    private BroadcastReceiver f11695F;

    /* JADX INFO: renamed from: G */
    private String f11696G;

    /* JADX INFO: renamed from: H */
    private String f11697H;

    /* JADX INFO: renamed from: I */
    private String f11698I;

    /* JADX INFO: renamed from: J */
    private C4568r f11699J;

    /* JADX INFO: renamed from: P */
    private String f11705P;

    /* JADX INFO: renamed from: Q */
    private String f11706Q;

    /* JADX INFO: renamed from: S */
    private boolean f11708S;

    /* JADX INFO: renamed from: Y */
    private InterfaceC4818e f11714Y;

    /* JADX INFO: renamed from: Z */
    private Location f11715Z;

    /* JADX INFO: renamed from: aA */
    private Pair<Integer, List<String>> f11716aA;

    /* JADX INFO: renamed from: aB */
    private Pair<Boolean, C4672n> f11717aB;

    /* JADX INFO: renamed from: aI */
    private boolean f11724aI;

    /* JADX INFO: renamed from: aJ */
    private volatile String f11725aJ;

    /* JADX INFO: renamed from: aL */
    private volatile JSONObject f11727aL;

    /* JADX INFO: renamed from: ab */
    private JSONArray f11729ab;

    /* JADX INFO: renamed from: ac */
    private List<String> f11730ac;

    /* JADX INFO: renamed from: ae */
    private String f11732ae;

    /* JADX INFO: renamed from: af */
    private ATDebuggerConfig f11733af;

    /* JADX INFO: renamed from: ag */
    private boolean f11734ag;

    /* JADX INFO: renamed from: ak */
    private ConcurrentHashMap<String, IATAdFilter> f11738ak;

    /* JADX INFO: renamed from: am */
    private ATUserDeviceInfo f11740am;

    /* JADX INFO: renamed from: an */
    private C4656ca f11741an;

    /* JADX INFO: renamed from: aq */
    private String f11744aq;

    /* JADX INFO: renamed from: as */
    private boolean f11746as;

    /* JADX INFO: renamed from: at */
    private long f11747at;

    /* JADX INFO: renamed from: av */
    private volatile InterfaceC4886i f11748av;

    /* JADX INFO: renamed from: aw */
    private C4574b f11749aw;

    /* JADX INFO: renamed from: ax */
    private String f11750ax;

    /* JADX INFO: renamed from: g */
    IATDeviceRiskListener f11757g;

    /* JADX INFO: renamed from: h */
    WeakReference<Activity> f11758h;

    /* JADX INFO: renamed from: o */
    private int f11759o;

    /* JADX INFO: renamed from: s */
    private Context f11762s;

    /* JADX INFO: renamed from: t */
    private String f11763t;

    /* JADX INFO: renamed from: u */
    private String f11764u;

    /* JADX INFO: renamed from: w */
    private ATNetworkConfig f11766w;

    /* JADX INFO: renamed from: x */
    private String f11767x;

    /* JADX INFO: renamed from: au */
    private static final Object f11681au = new Object();

    /* JADX INFO: renamed from: i */
    public static final String f11683i = "anr_count";

    /* JADX INFO: renamed from: j */
    public static final String f11684j = "dynamic_score";

    /* JADX INFO: renamed from: k */
    public static final String f11685k = "total_score";

    /* JADX INFO: renamed from: l */
    public static final String f11686l = "is_high_consumption";

    /* JADX INFO: renamed from: m */
    public static final String f11687m = "anr_timestamps";

    /* JADX INFO: renamed from: aM */
    private static final String[] f11680aM = {f11683i, f11684j, f11685k, f11686l, f11687m};

    /* JADX INFO: renamed from: p */
    private final String f11760p = "SDK.init";

    /* JADX INFO: renamed from: q */
    private boolean f11761q = false;

    /* JADX INFO: renamed from: E */
    private final Object f11694E = new Object();

    /* JADX INFO: renamed from: L */
    private boolean f11701L = false;

    /* JADX INFO: renamed from: M */
    private boolean f11702M = false;

    /* JADX INFO: renamed from: N */
    private long f11703N = 0;

    /* JADX INFO: renamed from: O */
    private long f11704O = 0;

    /* JADX INFO: renamed from: T */
    private boolean f11709T = false;

    /* JADX INFO: renamed from: U */
    private boolean f11710U = false;

    /* JADX INFO: renamed from: V */
    private final Object f11711V = new Object();

    /* JADX INFO: renamed from: W */
    private boolean f11712W = false;

    /* JADX INFO: renamed from: X */
    private final Object f11713X = new Object();

    /* JADX INFO: renamed from: aa */
    private String f11728aa = "";

    /* JADX INFO: renamed from: ah */
    private int f11735ah = 1;

    /* JADX INFO: renamed from: ai */
    private boolean f11736ai = false;

    /* JADX INFO: renamed from: aj */
    private boolean f11737aj = false;

    /* JADX INFO: renamed from: al */
    private String f11739al = "";

    /* JADX INFO: renamed from: ap */
    private final Object f11743ap = new Object();

    /* JADX INFO: renamed from: c */
    public volatile boolean f11753c = false;

    /* JADX INFO: renamed from: d */
    boolean f11754d = false;

    /* JADX INFO: renamed from: ay */
    private long f11751ay = -1;

    /* JADX INFO: renamed from: e */
    volatile long f11755e = 0;

    /* JADX INFO: renamed from: f */
    volatile long f11756f = 0;

    /* JADX INFO: renamed from: az */
    private int f11752az = -1;

    /* JADX INFO: renamed from: aC */
    private final List<InterfaceC4562l> f11718aC = new ArrayList();

    /* JADX INFO: renamed from: aD */
    private final Map<String, ATAdFilter> f11719aD = new HashMap();

    /* JADX INFO: renamed from: aE */
    private final Map<String, ATAdFilter> f11720aE = new HashMap();

    /* JADX INFO: renamed from: aF */
    private int f11721aF = -1;

    /* JADX INFO: renamed from: aG */
    private int f11722aG = -1;

    /* JADX INFO: renamed from: aH */
    private int f11723aH = -1;

    /* JADX INFO: renamed from: aK */
    private volatile boolean f11726aK = false;

    /* JADX INFO: renamed from: v */
    private Handler f11765v = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: z */
    private ConcurrentHashMap<String, Map<String, Object>> f11769z = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y */
    private ConcurrentHashMap<String, Object> f11768y = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: K */
    private final String f11700K = File.separator + "anythink.test";

    /* JADX INFO: renamed from: R */
    private boolean f11707R = true;

    /* JADX INFO: renamed from: ad */
    private ConcurrentHashMap<String, List<String>> f11731ad = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: D */
    private ConcurrentHashMap<String, String> f11693D = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ao */
    private long f11742ao = System.currentTimeMillis();

    /* JADX INFO: renamed from: B */
    private final Map<String, Boolean> f11691B = new ConcurrentHashMap(2);

    /* JADX INFO: renamed from: ar */
    private long f11745ar = System.currentTimeMillis();

    /* JADX INFO: renamed from: as */
    private static boolean m8176as() {
        return true;
    }

    /* JADX INFO: renamed from: at */
    private static boolean m8177at() {
        return false;
    }

    /* JADX INFO: renamed from: au */
    private static int m8178au() {
        return 100;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8277a() {
        return this.f11708S;
    }

    /* JADX INFO: renamed from: b */
    public static C4569s m8182b() {
        if (f11689r == null) {
            synchronized (C4569s.class) {
                try {
                    if (f11689r == null) {
                        f11689r = new C4569s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11689r;
    }

    /* JADX INFO: renamed from: c */
    public final C4568r m8298c() {
        IExHandler iExHandler;
        IDlHandler iDlHandler;
        IOdHandler iOdHandler;
        if (this.f11761q) {
            return this.f11699J;
        }
        synchronized (this.f11743ap) {
            if (this.f11761q) {
                return this.f11699J;
            }
            IOsExHandler iOsExHandler = null;
            try {
                iExHandler = (IExHandler) m8154a((Class<?>) IExHandler.class, C4559i.g.f11409b);
            } catch (Throwable unused) {
                iExHandler = null;
            }
            try {
                iDlHandler = (IDlHandler) m8154a((Class<?>) IDlHandler.class, C4559i.g.f11410c);
            } catch (Throwable unused2) {
                iDlHandler = null;
            }
            try {
                iOdHandler = (IOdHandler) m8154a((Class<?>) IOdHandler.class, C4559i.g.f11411d);
            } catch (Throwable unused3) {
                iOdHandler = null;
            }
            try {
                iOsExHandler = (IOsExHandler) m8154a((Class<?>) IOsExHandler.class, "");
            } catch (Throwable unused4) {
            }
            if (iExHandler != null || iDlHandler != null || iOdHandler != null || iOsExHandler != null) {
                this.f11699J = new C4568r(iExHandler, iDlHandler, iOdHandler, iOsExHandler);
            }
            this.f11761q = true;
            return this.f11699J;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m8154a(Class<?> cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Constructor declaredConstructor = Class.forName(str).asSubclass(cls).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    private C4569s() {
    }

    /* JADX INFO: renamed from: a */
    public final void m8265a(String str) {
        this.f11767x = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m8304d() {
        return this.f11767x;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8267a(String str, ATCustomAdapterConfig aTCustomAdapterConfig) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.f11690A == null) {
                this.f11690A = new ConcurrentHashMap<>();
            }
            if (aTCustomAdapterConfig == null) {
                this.f11690A.remove(str);
            } else {
                this.f11690A.put(str, aTCustomAdapterConfig);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ATCustomAdapterConfig m8288b(String str) {
        if (this.f11690A == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11690A.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m8251a(int i) {
        if (i == 2) {
            this.f11735ah = 2;
        } else {
            this.f11735ah = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m8311e() {
        return this.f11735ah;
    }

    /* JADX INFO: renamed from: a */
    public final void m8275a(String... strArr) {
        synchronized (this.f11691B) {
            try {
                if (strArr != null) {
                    for (String str : strArr) {
                        this.f11691B.put(str, Boolean.TRUE);
                    }
                } else {
                    this.f11691B.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8303c(String str) {
        boolean zContainsKey;
        synchronized (this.f11691B) {
            zContainsKey = this.f11691B.containsKey(str);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: f */
    public final String[] m8316f() {
        synchronized (this.f11691B) {
            Set<String> setKeySet = this.f11691B.keySet();
            int size = setKeySet.size();
            if (size <= 0) {
                return null;
            }
            String[] strArr = new String[size];
            setKeySet.toArray(strArr);
            return strArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8254a(Context context) {
        if (context == null) {
            Log.w("SDK.init", "ATSDK.setContext() is null!");
        } else {
            this.f11762s = context;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Context m8317g() {
        return this.f11762s;
    }

    /* JADX INFO: renamed from: h */
    public final long m8319h() {
        return this.f11703N;
    }

    /* JADX INFO: renamed from: i */
    public final long m8321i() {
        return this.f11704O;
    }

    /* JADX INFO: renamed from: j */
    public final int m8322j() {
        return this.f11759o;
    }

    /* JADX INFO: renamed from: a */
    public final void m8273a(Map<String, Object> map) {
        String string;
        String string2 = "";
        if (map != null && map.containsKey("channel")) {
            Object obj = map.get("channel");
            if (obj == null) {
                string = "";
            } else {
                string = obj.toString();
            }
            this.f11705P = string;
            if (!C5201o.m14617a(string)) {
                this.f11705P = null;
                map.remove("channel");
            }
        }
        if (map != null && map.containsKey("sub_channel")) {
            Object obj2 = map.get("sub_channel");
            if (obj2 != null) {
                string2 = obj2.toString();
            }
            this.f11706Q = string2;
            if (!C5201o.m14626b(string2)) {
                this.f11706Q = null;
                map.remove("sub_channel");
            }
        }
        this.f11768y.clear();
        if (map != null) {
            C5195i.m14466a(this.f11768y, map);
        }
        if (!TextUtils.isEmpty(this.f11705P)) {
            this.f11768y.put("channel", this.f11705P);
        }
        if (TextUtils.isEmpty(this.f11706Q)) {
            return;
        }
        this.f11768y.put("sub_channel", this.f11706Q);
    }

    /* JADX INFO: renamed from: a */
    public final void m8270a(String str, Map<String, Object> map) {
        if (map != null) {
            this.f11769z.put(str, map);
        }
    }

    /* JADX INFO: renamed from: v */
    private Map<String, Object> m8218v(String str) {
        if (this.f11769z == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11769z.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m8272a(List<String> list) {
        try {
            this.f11730ac = list;
            if (list != null && !list.isEmpty()) {
                this.f11729ab = new JSONArray((Collection<?>) list);
            } else {
                this.f11729ab = null;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m8324k() {
        return this.f11730ac;
    }

    /* JADX INFO: renamed from: l */
    public final JSONArray m8326l() {
        return this.f11729ab;
    }

    /* JADX INFO: renamed from: m */
    public final Map<String, Object> m8329m() {
        return this.f11768y;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, Object> m8305d(String str) {
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.f11769z.get(str);
        ConcurrentHashMap<String, Object> concurrentHashMap = this.f11768y;
        if (concurrentHashMap != null) {
            C5195i.m14466a(map, concurrentHashMap);
        }
        if (map2 != null) {
            C5195i.m14466a(map, map2);
        }
        map.remove("channel");
        map.remove("sub_channel");
        if (map2 != null) {
            obj = map2.get("channel");
            obj2 = map2.get("sub_channel");
        } else {
            obj = null;
            obj2 = null;
        }
        if (obj == null) {
            obj = this.f11768y.get("channel");
        }
        if (obj2 == null) {
            obj2 = this.f11768y.get("sub_channel");
        }
        if (obj != null) {
            map.put("channel", obj);
        }
        if (obj2 != null) {
            map.put("sub_channel", obj2);
        }
        return map;
    }

    /* JADX INFO: renamed from: n */
    public final String m8330n() {
        Object obj = this.f11768y.get("channel");
        return obj != null ? obj.toString() : "";
    }

    /* JADX INFO: renamed from: e */
    public final void m8313e(String str) {
        this.f11705P = str;
        this.f11768y.put("channel", str);
    }

    /* JADX INFO: renamed from: o */
    public final String m8332o() {
        Object obj = this.f11768y.get("sub_channel");
        return obj != null ? obj.toString() : "";
    }

    /* JADX INFO: renamed from: f */
    public final void m8315f(String str) {
        this.f11706Q = str;
        this.f11768y.put("sub_channel", str);
    }

    /* JADX INFO: renamed from: p */
    public final String m8334p() {
        return this.f11763t;
    }

    /* JADX INFO: renamed from: b */
    private void m8188b(String str, String str2) {
        this.f11763t = str;
        this.f11764u = str2;
    }

    /* JADX INFO: renamed from: q */
    public final String m8337q() {
        return this.f11764u;
    }

    /* JADX INFO: renamed from: r */
    public final String m8338r() {
        try {
            if (TextUtils.isEmpty(this.f11692C)) {
                m8249a(this.f11762s, this.f11763t, 0);
            }
        } catch (Exception unused) {
        }
        return this.f11692C;
    }

    /* JADX INFO: renamed from: g */
    public final String m8318g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = this.f11693D.get(str);
        return !TextUtils.isEmpty(str2) ? str2 : m8220x(str);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8258a(Location location) {
        this.f11715Z = location;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8274a(boolean z) {
        try {
            this.f11728aa = z ? "1" : "2";
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m8341s() {
        return "1".equals(this.f11728aa);
    }

    /* JADX INFO: renamed from: t */
    public final Location m8342t() {
        return this.f11715Z;
    }

    /* JADX INFO: renamed from: u */
    public final String m8345u() {
        return this.f11728aa;
    }

    /* JADX INFO: renamed from: v */
    public final void m8346v() {
        try {
            C5198l.m14517a(this.f11762s);
            C5198l.m14557o(this.f11762s);
        } catch (Exception unused) {
        }
        if (m8231H()) {
            String strM14527d = C5198l.m14527d(this.f11762s);
            Log.i("anythink", "********************************** " + C5201o.m14605a() + " *************************************");
            Log.i("anythink", "GAID(ADID): " + C5198l.m14559p(this.f11762s) + " , AndroidID: " + strM14527d + ", OAID: " + C5198l.m14496H());
            StringBuilder sb = new StringBuilder("********************************** ");
            sb.append(C5201o.m14605a());
            sb.append(" *************************************");
            Log.i("anythink", sb.toString());
            if (TextUtils.isEmpty(strM14527d)) {
                return;
            }
            Log.i("anythink", "You can use \"ATSDK.setDebuggerConfig(context, \"" + strM14527d + "\",new ATDebuggerConfig.Builder(the NetworkFirmId you want to test).build());\" to open the debugger mode.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8257a(final Context context, String str, String str2, ATNetworkConfig aTNetworkConfig) {
        try {
            if (this.f11754d) {
                return;
            }
            this.f11754d = true;
            this.f11762s = context.getApplicationContext();
            if (context instanceof Activity) {
                m8253a((Activity) context);
            }
            this.f11766w = aTNetworkConfig;
            try {
                this.f11747at = System.currentTimeMillis();
                this.f11755e = 0L;
                C4439a.m7307a(context.getApplicationContext()).m7313a();
                m8254a(this.f11762s);
                this.f11763t = str;
                this.f11764u = str2;
                C5133a.m13904a().m13915d();
                C4552b.m8085c().m8102a((Application) this.f11762s);
            } catch (Throwable unused) {
            }
            m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                    if (c4568rM8298c != null) {
                        c4568rM8298c.startPlugin(C4569s.this.f11762s);
                    }
                }
            });
            m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.10
                @Override // java.lang.Runnable
                public final void run() {
                    C4569s.m8159a(C4569s.this, context);
                    C4569s.m8185b(C4569s.this);
                    C4529i.m7874a(context).m7878a();
                    C5117b c5117bM13825a = C5117b.m13825a();
                    Context context2 = context;
                    String[] strArr = {C4570t.b.f11855a, C4570t.b.f11857c, C4570t.b.f11858d, C4570t.b.f11860f, C4570t.b.f11862h, C4570t.b.f11863i, C4570t.b.f11864j, C4570t.b.f11865k, C4570t.b.f11866l, C4570t.b.f11867m, C4570t.b.f11868n, C4570t.b.f11869o, C4570t.b.f11870p, "anythink_app_pl_cl_retry", C4570t.b.f11859e};
                    for (int i = 0; i < 15; i++) {
                        InterfaceC5100a interfaceC5100aM13832b = c5117bM13825a.m13832b(context2, strArr[i]);
                        if (interfaceC5100aM13832b instanceof C5122e) {
                            ((C5122e) interfaceC5100aM13832b).m13849c();
                        }
                    }
                    C4569s.m8192c(C4569s.this);
                    C4569s.m8198d(C4569s.this);
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m8207g(Context context) {
        int iM14641a = C5202p.m14641a(context, "common_custom_pg", "string");
        if (iM14641a > 0) {
            this.f11750ax = context.getResources().getString(iM14641a);
        }
    }

    /* JADX INFO: renamed from: w */
    public final String m8347w() {
        return this.f11750ax;
    }

    /* JADX INFO: renamed from: ak */
    private void m8168ak() {
        if (this.f11751ay == -1) {
            long jM14312b = C5173ad.m14312b(this.f11762s, C4570t.b.f11855a, C4570t.a.f11826N, 0L);
            this.f11751ay = jM14312b;
            if (jM14312b == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f11751ay = jCurrentTimeMillis;
                C5173ad.m14308a(this.f11762s, C4570t.b.f11855a, C4570t.a.f11826N, jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m8348x() {
        Context context = this.f11762s;
        if (context != null) {
            if (this.f11751ay == -1) {
                this.f11751ay = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11826N, 0L);
            }
            if (this.f11751ay != 0 && System.currentTimeMillis() - this.f11751ay > 86400000) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m8209h(final Context context) {
        Context context2;
        if (context == null) {
            return;
        }
        this.f11762s = context.getApplicationContext();
        C5133a.m13904a().m13915d();
        if (!TextUtils.isEmpty(this.f11763t) && !TextUtils.isEmpty(this.f11764u)) {
            if (this.f11708S) {
                return;
            }
            this.f11708S = true;
            try {
                final Context applicationContext = context.getApplicationContext();
                try {
                    if (!this.f11726aK && (context2 = this.f11762s) != null) {
                        MediationUtilsManager mediationUtilsManager = MediationUtilsManager.getInstance(context2);
                        mediationUtilsManager.setDebugMode(m8231H());
                        if (this.f11723aH < 0) {
                            this.f11723aH = mediationUtilsManager.getTotalScore();
                        }
                        if (this.f11722aG < 0) {
                            this.f11722aG = mediationUtilsManager.getDynamicScore();
                        }
                        if (!this.f11724aI) {
                            this.f11724aI = m8284ag();
                        }
                        mediationUtilsManager.startMonitoring(new AnonymousClass9(), 5000L);
                    }
                } catch (Throwable unused) {
                }
                this.f11736ai = C5202p.m14651a();
                try {
                    BroadcastReceiver broadcastReceiver = this.f11695F;
                    if (broadcastReceiver != null) {
                        this.f11762s.unregisterReceiver(broadcastReceiver);
                        C4563m.m8141a(this.f11762s).m8142a(this.f11695F);
                    }
                    this.f11695F = null;
                } catch (Throwable unused2) {
                }
                try {
                    this.f11695F = new AnonymousClass3();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    intentFilter.addAction(C4559i.f11255A);
                    this.f11762s.registerReceiver(this.f11695F, intentFilter);
                    C4563m.m8141a(this.f11762s).m8143a(this.f11695F, intentFilter);
                } catch (Throwable unused3) {
                }
                m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.11
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C4569s.this.m8244V();
                            C4569s.this.m8338r();
                            C4569s.m8186b(C4569s.this, context);
                            C4560j.m8119a(applicationContext).m8127a();
                            C4535o.m7915a().m7928b();
                            C5094d.m13569a(C4569s.this.m8317g()).m13581a();
                            C5094d.m13569a(C4569s.this.m8317g());
                            C5094d.m13573b();
                            C4526f.m7844a();
                        } catch (Exception unused4) {
                        }
                    }
                });
                m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.12
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4569s.this.m8346v();
                        C4569s.m8204f(applicationContext);
                        C4569s c4569s = C4569s.this;
                        C4569s.m8193c(c4569s, c4569s.f11762s);
                    }
                });
                m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.13
                    @Override // java.lang.Runnable
                    public final void run() {
                        C5060o.m13270a().m13278a(C4569s.this.f11762s);
                    }
                });
                C4552b.m8085c().m8101a(new C4557g(m8223z()));
                m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.14
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4569s.this.m8298c();
                        if (C4569s.this.f11699J != null) {
                            C4569s.this.f11699J.initDeviceInfo(context);
                            C4569s.this.f11699J.cleanExpiredInfo();
                        }
                        C5275n.m15745a(applicationContext).m15751a();
                        C5213w.m14772a(context);
                        C4550d.m8063a().m8065a(context);
                        if (TextUtils.isEmpty(C4569s.this.f11732ae)) {
                            return;
                        }
                        String strM14559p = C5198l.m14559p(C4569s.this.f11762s);
                        if (TextUtils.isEmpty(strM14559p)) {
                            return;
                        }
                        C4569s.this.m8320h(strM14559p);
                    }
                });
                m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.15
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4569s c4569s = C4569s.this;
                        C4569s.m8160a(c4569s, c4569s.f11762s, C4569s.this.f11766w);
                    }
                });
                m8162a(new AnonymousClass4(context, this.f11763t));
            } catch (Exception e) {
                Log.e("SDK.init", "init failed: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m8210i(Context context) {
        if (m8182b().m8303c("ua")) {
            return;
        }
        try {
            if (C4571u.m8354a(context).m8362b()) {
                String strM14545j = C5198l.m14545j();
                String strM14317c = C5173ad.m14317c(context, C4570t.b.f11855a, C4570t.a.f11847s, "");
                if (TextUtils.isEmpty(strM14545j) || !Build.VERSION.RELEASE.equals(strM14317c)) {
                    C5198l.m14555n(context);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8162a(Runnable runnable) {
        C5185d.m14395a().m14405a(runnable, 7);
    }

    /* JADX INFO: renamed from: al */
    private void m8169al() {
        C4573a.m8374a();
        C4574b c4574bM8375a = C4573a.m8375a(this.f11762s);
        if (c4574bM8375a != null) {
            m8164a(c4574bM8375a.m8379b(), false, c4574bM8375a.m8378a(), c4574bM8375a.m8380c());
        }
    }

    /* JADX INFO: renamed from: j */
    private void m8213j(Context context) {
        JSONObject cnDInfo;
        try {
            C4574b c4574b = this.f11749aw;
            if (c4574b != null) {
                C5160f.m14068a(c4574b);
                return;
            }
            int i = AdxATInitManager.$r8$clinit;
            Object objInvoke = null;
            try {
                objInvoke = AdxATInitManager.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused) {
            }
            if (objInvoke instanceof ATInitMediation) {
                ATInitMediation aTInitMediation = (ATInitMediation) objInvoke;
                HashMap map = new HashMap();
                map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PRECHECK_MODE, 1);
                C4494a c4494a = new C4494a();
                c4494a.m7550a();
                c4494a.m7551a(C5201o.m14605a());
                c4494a.m7552b(this.f11763t);
                c4494a.m7553c(this.f11764u);
                map.put(C4489a.a.f10527b, C4493c.m7545a(c4494a));
                C4497d c4497d = new C4497d();
                c4497d.m7554a(m8227D());
                C4568r c4568rM8298c = m8298c();
                if (c4568rM8298c != null && (cnDInfo = c4568rM8298c.getCnDInfo()) != null) {
                    String strM14327b = C5175af.m14327b(C4492b.f10575a);
                    String strM14327b2 = C5175af.m14327b(C4492b.f10578d);
                    String strM14327b3 = C5175af.m14327b(C4492b.f10577c);
                    String strM14327b4 = C5175af.m14327b(C4492b.f10576b);
                    c4497d.m7556c(cnDInfo.optString(strM14327b));
                    c4497d.m7561h(cnDInfo.optString(strM14327b2));
                    c4497d.m7563j(cnDInfo.optString(strM14327b3));
                    c4497d.m7562i(cnDInfo.optString(strM14327b4));
                }
                c4497d.m7564k(C5198l.m14527d(context));
                c4497d.m7557d(C5198l.m14559p(context));
                c4497d.m7559f(C5198l.m14498I());
                c4497d.m7560g(C5198l.m14501J());
                map.put(C4489a.a.f10526a, C4493c.m7545a(c4497d));
                String[] strArrM8316f = m8316f();
                if (strArrM8316f != null && strArrM8316f.length > 0) {
                    map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO, strArrM8316f);
                }
                aTInitMediation.initSDK(context, map, new AnonymousClass16(context));
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.s$16, reason: invalid class name */
    public class AnonymousClass16 implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f11783a;

        public AnonymousClass16(Context context) {
            this.f11783a = context;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public final void onSuccess() {
            C4491b.m7534a().m7541a(this.f11783a);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public final void onFail(String str) {
            C4569s.this.m8164a("There is a problem with the integrated resources of AnyThink SDK, please check whether you have followed the steps of the integration document.", true, 3, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m8164a(final String str, boolean z, int i, String str2) {
        if (ATCommonConfig.isShowInitErrorTips) {
            Log.e("anythink", str);
            m8264a(new Runnable() { // from class: com.anythink.core.common.d.s.17
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4569s.this.f11762s != null) {
                        Toast.makeText(C4569s.this.f11762s, str, 1).show();
                    }
                }
            }, 500L);
        }
        if (z) {
            C5160f.m14068a(new C4574b(i, str, str2));
        } else {
            this.f11749aw = new C4574b(i, str, str2);
        }
    }

    /* JADX INFO: renamed from: am */
    private static boolean m8170am() {
        return m8223z();
    }

    /* JADX INFO: renamed from: z */
    public static boolean m8223z() {
        return !C4552b.m8085c().m8105b();
    }

    /* JADX INFO: renamed from: b */
    public final void m8289b(int i) {
        this.f11759o = i;
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    private void m8219w(String str) {
        this.f11732ae = str;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m8224A() {
        return this.f11734ag;
    }

    /* JADX INFO: renamed from: a */
    public final void m8256a(Context context, String str, ATDebuggerConfig aTDebuggerConfig) {
        C4568r c4568rM8298c;
        if (context == null) {
            if (m8231H()) {
                Log.e("SDK.init", "setDebuggerConfig fail, because context is null.");
                return;
            }
            return;
        }
        if (m8182b().f11762s == null) {
            m8182b().m8254a(context.getApplicationContext());
        }
        this.f11732ae = str;
        this.f11733af = aTDebuggerConfig;
        String strM14527d = C5198l.m14527d(context);
        boolean z = true;
        if (TextUtils.isEmpty(strM14527d) || !strM14527d.equals(this.f11732ae)) {
            String strM14534f = C5198l.m14534f();
            if ((TextUtils.isEmpty(strM14534f) || !strM14534f.equals(this.f11732ae)) && ((c4568rM8298c = m8182b().m8298c()) == null || !c4568rM8298c.checkDebuggerDevice(context, this.f11732ae))) {
                z = false;
            }
        }
        this.f11734ag = z;
        if (TextUtils.isEmpty(this.f11732ae)) {
            if (m8231H()) {
                Log.e("SDK.init", "Setting Debugger's device fail, because deviceId is empty.");
            }
            this.f11734ag = false;
        } else {
            if (this.f11734ag) {
                if (m8231H()) {
                    Log.i("SDK.init", "Setting Debugger's device success.");
                }
                if (this.f11733af == null || !m8231H()) {
                    return;
                }
                Log.i("SDK.init", "Debugger config is in effect now.");
                return;
            }
            if (m8231H()) {
                Log.e("SDK.init", "The incoming device id does not match the current device id, and the debugger mode cannot take effect.");
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m8214k(Context context) {
        String strM14527d = C5198l.m14527d(context);
        if (!TextUtils.isEmpty(strM14527d) && strM14527d.equals(this.f11732ae)) {
            return true;
        }
        String strM14534f = C5198l.m14534f();
        if (!TextUtils.isEmpty(strM14534f) && strM14534f.equals(this.f11732ae)) {
            return true;
        }
        C4568r c4568rM8298c = m8182b().m8298c();
        return c4568rM8298c != null && c4568rM8298c.checkDebuggerDevice(context, this.f11732ae);
    }

    /* JADX INFO: renamed from: h */
    public final void m8320h(String str) {
        if (TextUtils.isEmpty(this.f11732ae)) {
            return;
        }
        if (TextUtils.equals(str, this.f11732ae)) {
            this.f11734ag = true;
        }
        if (this.f11734ag && m8231H()) {
            Log.i("SDK.init", "Update Setting Debugger's device success.");
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m8225B() {
        return this.f11734ag && this.f11733af != null;
    }

    /* JADX INFO: renamed from: C */
    public final ATDebuggerConfig m8226C() {
        return this.f11733af;
    }

    /* JADX INFO: renamed from: l */
    private void m8215l(Context context) {
        long jCurrentTimeMillis = this.f11755e;
        try {
            String strM14317c = C5173ad.m14317c(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
            if (!TextUtils.isEmpty(strM14317c)) {
                JSONObject jSONObject = new JSONObject(strM14317c);
                long jOptLong = jSONObject.optLong(C4556f.f11233a);
                long jOptLong2 = jSONObject.optLong(C4556f.f11234b);
                String strOptString = jSONObject.optString(C4556f.f11235c);
                int iOptInt = jSONObject.optInt(C4556f.f11236d);
                if (jCurrentTimeMillis != 0) {
                    C5160f.m14064a(iOptInt == 1 ? 4 : 2, jOptLong, jOptLong2, strOptString);
                } else {
                    jCurrentTimeMillis = jOptLong;
                }
                C5173ad.m14315b(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
            }
        } catch (Exception unused) {
            C5173ad.m14315b(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11850v, 0L);
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C4552b.m8085c().m8101a(new C4556f(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: an */
    private void m8171an() {
        try {
            BroadcastReceiver broadcastReceiver = this.f11695F;
            if (broadcastReceiver != null) {
                this.f11762s.unregisterReceiver(broadcastReceiver);
                C4563m.m8141a(this.f11762s).m8142a(this.f11695F);
            }
            this.f11695F = null;
        } catch (Throwable unused) {
        }
        try {
            this.f11695F = new AnonymousClass3();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction(C4559i.f11255A);
            this.f11762s.registerReceiver(this.f11695F, intentFilter);
            C4563m.m8141a(this.f11762s).m8143a(this.f11695F, intentFilter);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.s$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(final Context context, final Intent intent) {
            C4569s.m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C5202p.m14652a(context)) {
                        C5099s.m13591a().m13601b();
                    }
                    C4569s.this.m8299c(context);
                    if (TextUtils.equals(intent.getAction(), C4559i.f11255A)) {
                        C5160f.m14132a(intent.getStringExtra(C4559i.f11256B));
                    }
                }
            });
            try {
                if (C4569s.this.f11699J != null) {
                    C4569s.this.f11699J.resetSSID();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ao */
    private long m8172ao() {
        if (this.f11756f == 0) {
            this.f11756f = C5173ad.m14312b(this.f11762s, C4570t.b.f11855a, C4570t.a.f11850v, 0L);
        }
        return this.f11756f;
    }

    /* JADX INFO: renamed from: a */
    public final long m8249a(Context context, String str, int i) {
        boolean z;
        C5263b c5263bM15374b = C5265d.m15352a(context).m15374b(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM15192S = i == 0 ? c5263bM15374b.m15192S() : c5263bM15374b.m15178E();
        synchronized (this.f11694E) {
            try {
                if (this.f11756f == 0) {
                    this.f11756f = C5173ad.m14312b(this.f11762s, C4570t.b.f11855a, C4570t.a.f11850v, 0L);
                }
                if (Math.max(0L, jCurrentTimeMillis - this.f11756f) > jM15192S) {
                    this.f11692C = C5200n.m14597a(str + jCurrentTimeMillis);
                    this.f11756f = jCurrentTimeMillis;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f11693D.clear();
            HashMap map = new HashMap();
            map.put(C4570t.a.f11848t, this.f11692C);
            map.put(C4570t.a.f11850v, Long.valueOf(jCurrentTimeMillis));
            if (context != null) {
                try {
                    C5117b.m13825a().m13832b(context, C4570t.b.f11855a).mo13605a(map);
                } catch (Throwable unused) {
                }
            }
            C5160f.m14157a((String) null, "1", (String) null, String.valueOf(jCurrentTimeMillis));
            if (i == 0) {
                this.f11755e = jCurrentTimeMillis;
            }
            return jCurrentTimeMillis;
        }
        if (TextUtils.isEmpty(this.f11692C)) {
            synchronized (this.f11694E) {
                try {
                    if (TextUtils.isEmpty(this.f11692C)) {
                        this.f11692C = C5173ad.m14317c(context, C4570t.b.f11855a, C4570t.a.f11848t, "");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: x */
    private String m8220x(String str) {
        String str2 = this.f11693D.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM14597a = C5200n.m14597a(str + m8338r());
        try {
            this.f11693D.put(str, strM14597a);
        } catch (Exception unused) {
        }
        C5160f.m14157a(str, "2", (String) null, String.valueOf(jCurrentTimeMillis));
        return strM14597a;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.s$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f11792a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f11793b;

        public AnonymousClass4(Context context, String str) {
            this.f11792a = context;
            this.f11793b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4569s.this.m8299c(this.f11792a.getApplicationContext());
            C5263b c5263bM15374b = C5265d.m15352a(this.f11792a.getApplicationContext()).m15374b(this.f11793b);
            if (c5263bM15374b != null) {
                if (!c5263bM15374b.m15183J()) {
                    C5071q.m13335a(C4569s.this.f11762s).m13338a(c5263bM15374b);
                    C4545b.m8025a().m8045a(c5263bM15374b.m15244ap());
                    C4543c.m8013a().m8021b(c5263bM15374b.m15270i());
                    C4440b.m7315a(this.f11792a.getApplicationContext()).m7340a(c5263bM15374b.m15248at());
                    C4569s.m8182b().m8232J();
                    C4569s.m8182b().m8262a(c5263bM15374b);
                    C5191e.m14450a().m14453a(c5263bM15374b.m15266f());
                    C4568r c4568rM8298c = C4569s.this.m8298c();
                    if (c4568rM8298c != null) {
                        c4568rM8298c.uploadAegisData(c5263bM15374b);
                    }
                    C4820l.m11425a(this.f11792a.getApplicationContext()).m11446a(c5263bM15374b.m15216aJ());
                }
                C4569s.this.m8292b(c5263bM15374b);
                C5162v.m14189a().m14235a(c5263bM15374b.m15267g());
                if (TextUtils.isEmpty(C5265d.m15352a(this.f11792a.getApplicationContext()).m15371a(this.f11793b))) {
                    C5265d.m15352a(this.f11792a.getApplicationContext());
                }
                C5065e.m13304a().m13309a(c5263bM15374b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8184b(Context context, String str) {
        m8162a(new AnonymousClass4(context, str));
    }

    /* JADX INFO: renamed from: b */
    public final void m8290b(final Context context) {
        if (m8231H()) {
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.d.s.5
                @Override // java.lang.Runnable
                public final void run() {
                    Object objInvoke;
                    boolean zM8196c;
                    AnonymousClass5 anonymousClass5 = this;
                    try {
                        if (!C5202p.m14651a()) {
                            Log.e("anythink", "isCleartextTrafficPermitted=false, please check whether the \"android:networkSecurityConfig\" configuration in the AndroidManifest.xml of the application module is correct");
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        Enumeration<String> enumerationEntries = new DexFile(context.getPackageCodePath()).entries();
                        while (enumerationEntries.hasMoreElements()) {
                            String strNextElement = enumerationEntries.nextElement();
                            if (strNextElement.contains("com.anythink.network") && strNextElement.contains("InitManager") && !strNextElement.contains("$")) {
                                arrayList.add(strNextElement);
                            }
                        }
                        Log.i("anythink", "********************************** Network Integration Status *************************************");
                        if (arrayList.size() != 0) {
                            Log.i("anythink", "----------------------------------------");
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                Class<?> cls = Class.forName((String) it.next());
                                objInvoke = null;
                                try {
                                    objInvoke = cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                                } catch (Throwable unused2) {
                                    Log.e("anythink", "Cannot instantiate " + cls.getName() + ", please check if a third-party SDK is imported");
                                    Log.i("anythink", "----------------------------------------");
                                }
                            } catch (Throwable unused3) {
                            }
                            if (objInvoke != null && (objInvoke instanceof ATInitMediation)) {
                                ATInitMediation aTInitMediation = (ATInitMediation) objInvoke;
                                String networkName = aTInitMediation.getNetworkName();
                                if (!TextUtils.isEmpty(networkName)) {
                                    String networkVersion = aTInitMediation.getNetworkVersion();
                                    if (!TextUtils.isEmpty(networkVersion)) {
                                        Log.i("anythink", "NetworkName: " + networkName + "  (v" + networkVersion + ")");
                                    } else {
                                        Log.i("anythink", "NetworkName: ".concat(String.valueOf(networkName)));
                                    }
                                    boolean zM8212i = C4569s.m8212i(aTInitMediation.getNetworkSDKClass());
                                    boolean zM8191b = C4569s.m8191b(aTInitMediation.getPluginClassStatus());
                                    boolean zM8166a = C4569s.m8166a(context, (List<String>) aTInitMediation.getActivityStatus());
                                    boolean zM8189b = C4569s.m8189b(context, (List<String>) aTInitMediation.getServiceStatus());
                                    boolean zM8197c = C4569s.m8197c(context, (List<String>) aTInitMediation.getProviderStatus());
                                    boolean zM8199d = C4569s.m8199d(context, (List<String>) aTInitMediation.getMetaValutStatus());
                                    boolean zM8202e = C4569s.m8202e(context, aTInitMediation.getPermissionStatus());
                                    String strM8250a = C4569s.this.m8250a(context, aTInitMediation.getResourceStatus(), aTInitMediation.getDevBundleName());
                                    boolean zIsEmpty = TextUtils.isEmpty(strM8250a);
                                    if (zIsEmpty) {
                                        Log.i("anythink", "Resource: VERIFIED");
                                    } else {
                                        Log.e("anythink", "Resource: The " + strM8250a + " resources are missing. If shrinkResources is enabled, the " + strM8250a + " resources must be added to the whitelist (keep.xml)");
                                    }
                                    try {
                                        zM8196c = C4569s.m8196c(aTInitMediation.getAdapterBridgeVersion());
                                    } catch (Throwable unused4) {
                                        zM8196c = true;
                                    }
                                    if (zM8212i && zM8191b && zM8166a && zM8189b && zM8197c && zM8199d && zM8202e && zIsEmpty && zM8196c) {
                                        Log.i("anythink", "Status: Success");
                                    } else {
                                        Log.e("anythink", "Status: Fail");
                                    }
                                    Log.i("anythink", "----------------------------------------");
                                }
                            }
                            anonymousClass5 = this;
                        }
                        Log.i("anythink", "********************************** Network Integration Status *************************************");
                    } catch (Exception unused5) {
                    }
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m8212i(String str) {
        try {
            Class.forName(str);
            Log.i("anythink", "SDK: VERIFIED");
            return true;
        } catch (Throwable unused) {
            Log.i("anythink", "SDK: NOT VERIFIED");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8191b(Map<String, Boolean> map) {
        boolean z = true;
        if (map == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            if (!map.get(str).booleanValue()) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i("anythink", "Dependence Plugin: VERIFIED");
        } else {
            Log.e("anythink", "Dependence Plugin: Missing ".concat(String.valueOf(sb)));
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8166a(Context context, List<String> list) {
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            try {
            } catch (Throwable th) {
                sb.append(", error: ");
                sb.append(th.getMessage());
            }
            if (context.getPackageManager().queryIntentActivities(new Intent(context, Class.forName(str)), 131072).size() <= 0) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i("anythink", "Activities : VERIFIED");
        } else {
            Log.e("anythink", "Activities : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8189b(Context context, List<String> list) {
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        PackageManager packageManager = context.getPackageManager();
        for (String str : list) {
            try {
            } catch (Throwable th) {
                sb.append(", error: ");
                sb.append(th.getMessage());
            }
            if (packageManager.queryIntentServices(new Intent(context, Class.forName(str)), 131072).size() <= 0) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i("anythink", "Services : VERIFIED");
        } else {
            Log.e("anythink", "Services : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8197c(Context context, List<String> list) {
        PackageInfo packageInfo;
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 8);
        } catch (Throwable th) {
            sb.append(", error: ");
            sb.append(th.getMessage());
            packageInfo = null;
            z = false;
        }
        if (packageInfo == null) {
            return false;
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        for (String str : list) {
            int length = providerInfoArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(providerInfoArr[i].name, str)) {
                        break;
                    }
                    i++;
                } else {
                    sb.append(", ");
                    sb.append(str);
                    z = false;
                    break;
                }
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i("anythink", "Providers : VERIFIED");
        } else {
            Log.e("anythink", "Providers : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8199d(Context context, List<String> list) {
        boolean z = true;
        if (list == null || list.size() == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = list.get(i);
                if (TextUtils.isEmpty(applicationInfo.metaData.getString(str))) {
                    sb.append(", \"");
                    sb.append(str);
                    sb.append("\"");
                    z = false;
                }
            }
            if (sb.length() > 2) {
                sb.delete(0, 2);
            }
            z2 = z;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z2) {
            Log.i("anythink", "meta-data: VERIFIED");
        } else {
            Log.e("anythink", "meta-data: Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8202e(Context context, List<String> list) {
        int size;
        boolean z = true;
        if (list == null || (size = list.size()) == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (int i = 0; i < size; i++) {
                    String str = list.get(i);
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (TextUtils.equals(str, strArr[i2])) {
                                break;
                            }
                            i2++;
                        } else {
                            if (sb.length() == 0) {
                                sb.append(str);
                            } else {
                                sb.append(", ");
                                sb.append(str);
                            }
                            z = false;
                        }
                    }
                }
                z2 = z;
            } else {
                for (int i3 = 0; i3 < size; i3++) {
                    String str2 = list.get(i3);
                    if (i3 == 0) {
                        sb.append(str2);
                    } else {
                        sb.append(", ");
                        sb.append(str2);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z2) {
            Log.i("anythink", "Permission: VERIFIED");
        } else {
            Log.e("anythink", "Permission: Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m8190b(Context context, List<String> list, String str) {
        String strM8250a = m8250a(context, list, str);
        boolean zIsEmpty = TextUtils.isEmpty(strM8250a);
        if (zIsEmpty) {
            Log.i("anythink", "Resource: VERIFIED");
        } else {
            Log.e("anythink", "Resource: The " + strM8250a + " resources are missing. If shrinkResources is enabled, the " + strM8250a + " resources must be added to the whitelist (keep.xml)");
        }
        return zIsEmpty;
    }

    /* JADX INFO: renamed from: a */
    public final String m8250a(Context context, List<String> list, String str) {
        String str2;
        if (list == null || list.size() == 0) {
            return "";
        }
        boolean z = false;
        try {
            int size = list.size();
            str2 = "";
            int i = 0;
            boolean z2 = true;
            while (true) {
                if (i >= size) {
                    z = z2;
                    break;
                }
                try {
                    String str3 = list.get(i);
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = str3.split("_")[0] + "_*";
                        }
                        int identifier = !TextUtils.isEmpty(str) ? context.getResources().getIdentifier(str3, DinamicConstant.DEFAULT_TEMPLATE_TYPE, str) : -1;
                        if (identifier <= 0 && !TextUtils.isEmpty(this.f11744aq)) {
                            identifier = context.getResources().getIdentifier(str3, DinamicConstant.DEFAULT_TEMPLATE_TYPE, this.f11744aq);
                        }
                        if (identifier <= 0) {
                            identifier = context.getResources().getIdentifier(str3, DinamicConstant.DEFAULT_TEMPLATE_TYPE, context.getPackageName());
                        }
                        if (identifier <= 0) {
                            break;
                        }
                        XmlResourceParser layout = null;
                        try {
                            layout = context.getResources().getLayout(identifier);
                        } finally {
                            try {
                                if (layout != null) {
                                    break;
                                }
                                i++;
                            } finally {
                            }
                        }
                        while (true) {
                            int next = layout.next();
                            if (next == 1) {
                                break;
                            }
                            if (next == 2) {
                                if ("x".equalsIgnoreCase(layout.getName())) {
                                    if (layout.getAttributeCount() == 0) {
                                        z2 = false;
                                        break;
                                    }
                                } else if (layout.getAttributeCount() >= 0) {
                                    break;
                                }
                                i++;
                            }
                        }
                        layout.close();
                        i++;
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = "";
        }
        return z ? "" : str2;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m8221y(String str) {
        String strM14605a = C5201o.m14605a();
        boolean z = !TextUtils.isEmpty(str) && str.startsWith(strM14605a);
        if (z) {
            Log.i("anythink", "Adapter Version: VERIFIED");
        } else {
            Log.e("anythink", String.format("Adapter Version: The current Adapter version(%s) does not apply to the SDK version(%s).", str, strM14605a));
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8196c(int i) {
        try {
            int requireAdapterBridgeVersion = ATSDK.getRequireAdapterBridgeVersion();
            if (i == requireAdapterBridgeVersion) {
                Log.i("anythink", "Adapter Bridge Version: VERIFIED");
                return true;
            }
            Log.e("anythink", String.format("Adapter Bridge Version: The current Adapter Bridge version(%s) does not apply to the SDK Require version(%s).", Integer.valueOf(i), Integer.valueOf(requireAdapterBridgeVersion)));
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8299c(Context context) {
        m8307d(context);
    }

    /* JADX INFO: renamed from: d */
    public final void m8307d(Context context) {
        C4568r c4568rM8298c;
        String strM15371a = C5265d.m15352a(context).m15371a(this.f11763t);
        if (!TextUtils.isEmpty(strM15371a)) {
            C5265d.m15352a(context).m15373a(this.f11763t, this.f11764u, strM15371a);
        }
        C5263b c5263bM15374b = C5265d.m15352a(context).m15374b(this.f11763t);
        if (c5263bM15374b == null || (c4568rM8298c = m8182b().m8298c()) == null) {
            return;
        }
        c4568rM8298c.startRefreshes(c5263bM15374b.m15200a());
    }

    /* JADX INFO: renamed from: b */
    public final void m8293b(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f11765v.post(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8195c(Runnable runnable) {
        C5185d.m14395a().m14405a(runnable, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m8264a(Runnable runnable, long j) {
        if (j <= 0 && Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f11765v.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8308d(Runnable runnable) {
        this.f11765v.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: b */
    public static void m8187b(Runnable runnable, long j) {
        C5185d.m14395a().m14406a(runnable, j);
    }

    /* JADX INFO: renamed from: D */
    public final String m8227D() {
        if (TextUtils.isEmpty(this.f11696G)) {
            String strM14317c = C5173ad.m14317c(this.f11762s, C4570t.b.f11855a, C4570t.a.f11851w, "");
            this.f11696G = strM14317c;
            TextUtils.isEmpty(strM14317c);
        }
        return this.f11696G;
    }

    /* JADX INFO: renamed from: E */
    public final String m8228E() {
        if (TextUtils.isEmpty(this.f11697H)) {
            this.f11697H = C5173ad.m14317c(this.f11762s, C4570t.b.f11861g, C4570t.a.f11814B, "");
        }
        return this.f11697H;
    }

    /* JADX INFO: renamed from: F */
    public final String m8229F() {
        if (TextUtils.isEmpty(this.f11698I)) {
            this.f11698I = C5173ad.m14317c(this.f11762s, C4570t.b.f11861g, C4570t.a.f11815C, "");
        }
        return this.f11698I;
    }

    /* JADX INFO: renamed from: j */
    public final void m8323j(String str) {
        this.f11697H = str;
        C5173ad.m14315b(this.f11762s, C4570t.b.f11861g, C4570t.a.f11814B, str);
    }

    /* JADX INFO: renamed from: k */
    public final void m8325k(String str) {
        this.f11698I = str;
        C5173ad.m14315b(this.f11762s, C4570t.b.f11861g, C4570t.a.f11815C, str);
    }

    /* JADX INFO: renamed from: l */
    public final void m8327l(String str) {
        C5173ad.m14315b(this.f11762s, C4570t.b.f11855a, C4570t.a.f11851w, str);
        this.f11696G = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m8297b(boolean z) {
        this.f11702M = z;
    }

    /* JADX INFO: renamed from: d */
    public final void m8306d(int i) {
        this.f11752az = i;
    }

    /* JADX INFO: renamed from: G */
    public final int m8230G() {
        return this.f11752az;
    }

    /* JADX INFO: renamed from: ap */
    private void m8173ap() {
        boolean zExists = false;
        if (this.f11762s != null) {
            try {
                zExists = new File(this.f11762s.getExternalFilesDir(null), this.f11700K).exists();
                if (!zExists) {
                    zExists = new File(this.f11762s.getFilesDir(), this.f11700K).exists();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.f11701L = zExists;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m8231H() {
        return this.f11701L || this.f11702M;
    }

    /* JADX INFO: renamed from: a */
    private static long m8152a(long j) {
        Date date = new Date(j);
        return new Date(date.getYear(), date.getMonth(), date.getDate()).getTime();
    }

    /* JADX INFO: renamed from: I */
    public static InterfaceC4818e m8151I() {
        return new C5076e();
    }

    /* JADX INFO: renamed from: c */
    public final void m8302c(boolean z) {
        this.f11707R = z;
    }

    /* JADX INFO: renamed from: aq */
    private boolean m8174aq() {
        return this.f11707R;
    }

    /* JADX INFO: renamed from: a */
    public final void m8269a(String str, List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setFilterAdSourceIdList, placementId=%s, adSourceIdList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (list == null) {
            this.f11731ad.remove(str);
        } else {
            this.f11731ad.put(str, list);
        }
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m8328m(String str) {
        return this.f11731ad.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m8295b(String str, List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setFilterNetworkFirmIdList, placementId=%s, networkFilmIdList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (list == null) {
            this.f11731ad.remove(str + "_network_firm");
            return;
        }
        this.f11731ad.put(str + "_network_firm", list);
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m8331n(String str) {
        return this.f11731ad.get(str + "_network_firm");
    }

    /* JADX INFO: renamed from: c */
    public final void m8300c(String str, List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setAllowedShowNetworkFimIdList, placementId=%s, allowShowList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f11731ad.remove(str + "_network_firm_f_s");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.f11731ad.remove(str + "_network_firm_a_s");
            return;
        }
        this.f11731ad.put(str + "_network_firm_a_s", arrayList);
    }

    /* JADX INFO: renamed from: o */
    public final List<String> m8333o(String str) {
        return this.f11731ad.get(str + "_network_firm_a_s");
    }

    /* JADX INFO: renamed from: d */
    public final void m8309d(String str, List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setForbidShowNetworkFirmIdList, placementId=%s, ForbidShowList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f11731ad.remove(str + "_network_firm_a_s");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.f11731ad.remove(str + "_network_firm_f_s");
            return;
        }
        this.f11731ad.put(str + "_network_firm_f_s", arrayList);
    }

    /* JADX INFO: renamed from: p */
    public final List<String> m8335p(String str) {
        return this.f11731ad.get(str + "_network_firm_f_s");
    }

    /* JADX INFO: renamed from: a */
    public final void m8252a(int i, List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setForbidShowNetworkFirmIdList, risk=%s, ForbidList=%s", Integer.valueOf(i), list));
        }
        this.f11716aA = new Pair<>(Integer.valueOf(i), list);
        m8232J();
    }

    /* JADX INFO: renamed from: a */
    public final void m8260a(IATDeviceRiskListener iATDeviceRiskListener) {
        this.f11757g = iATDeviceRiskListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m8262a(C5263b c5263b) {
        if (c5263b != null) {
            try {
                if (m8231H()) {
                    Log.e("anythink", "notifyDeviceRisk:" + this.f11757g);
                }
                if (this.f11757g != null) {
                    JSONObject jSONObject = new JSONObject();
                    String strM8227D = m8227D();
                    if (!TextUtils.isEmpty(strM8227D)) {
                        jSONObject.put("device_upid", strM8227D);
                    }
                    String strM15263e = c5263b.m15263e();
                    if (!TextUtils.isEmpty(strM15263e)) {
                        jSONObject.put("device_risk_labels", strM15263e);
                    }
                    this.f11757g.onDeviceRiskInfo(jSONObject);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m8232J() {
        C4672n c4672n;
        try {
            if (this.f11716aA != null) {
                if (this.f11762s != null && !TextUtils.isEmpty(this.f11763t)) {
                    C5263b c5263bM15374b = C5265d.m15352a(this.f11762s).m15374b(this.f11763t);
                    if (c5263bM15374b != null) {
                        if (c5263bM15374b.m15260d() == 1) {
                            Pair<Boolean, C4672n> pair = this.f11717aB;
                            if (pair != null && !((Boolean) pair.first).booleanValue()) {
                                c4672n = (C4672n) this.f11717aB.second;
                                this.f11717aB = null;
                            } else {
                                c4672n = new C4672n();
                                c4672n.m10153N(((Integer) this.f11716aA.first).intValue());
                                Object obj = this.f11716aA.second;
                                if (obj != null) {
                                    c4672n.m10356y(((List) obj).toString());
                                }
                            }
                            C5159e.m14054a(m8182b().f11762s);
                            C5159e.m14055a(27, c4672n);
                            return;
                        }
                        return;
                    }
                    C4672n c4672n2 = new C4672n();
                    c4672n2.m10153N(((Integer) this.f11716aA.first).intValue());
                    Object obj2 = this.f11716aA.second;
                    if (obj2 != null) {
                        c4672n2.m10356y(((List) obj2).toString());
                    }
                    this.f11717aB = new Pair<>(Boolean.FALSE, c4672n2);
                    return;
                }
                C4672n c4672n3 = new C4672n();
                c4672n3.m10153N(((Integer) this.f11716aA.first).intValue());
                Object obj3 = this.f11716aA.second;
                if (obj3 != null) {
                    c4672n3.m10356y(((List) obj3).toString());
                }
                this.f11717aB = new Pair<>(Boolean.FALSE, c4672n3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: K */
    public final Pair<Integer, List<String>> m8233K() {
        return this.f11716aA;
    }

    /* JADX INFO: renamed from: b */
    public final void m8296b(List<String> list) {
        if (m8231H()) {
            Log.i("anythink", String.format("setForbidNetworkFirmIdList, ForbidList=%s", list));
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.f11731ad.remove("forbid_network_firm_list");
        } else {
            this.f11731ad.put("forbid_network_firm_list", arrayList);
        }
    }

    /* JADX INFO: renamed from: L */
    public final List<String> m8234L() {
        return this.f11731ad.get("forbid_network_firm_list");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8167a(List<String> list, String str) {
        return list != null && list.contains(str);
    }

    /* JADX INFO: renamed from: f */
    private void m8205f(boolean z) {
        this.f11736ai = z;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m8235M() {
        return this.f11736ai;
    }

    /* JADX INFO: renamed from: d */
    public final void m8310d(boolean z) {
        this.f11737aj = z;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m8236N() {
        return this.f11737aj;
    }

    /* JADX INFO: renamed from: a */
    public final void m8255a(final Context context, final DeviceInfoCallback deviceInfoCallback) {
        if (!m8231H()) {
            String strConcat = "Before call \"ATSDK.testModeDeviceInfo()\", you must to call \"ATSDK.setNetworkLogDebug(true);\" first. ".concat("Note: The call to the \"ATSDK.testModeDeviceInfo()\" method must be removed after the test is completed!!!");
            Log.e("anythink", strConcat);
            if (deviceInfoCallback != null) {
                deviceInfoCallback.deviceInfo(strConcat);
                return;
            }
            return;
        }
        Log.e("anythink", "Note: The call to the \"ATSDK.testModeDeviceInfo()\" method must be removed after the test is completed!!!");
        if (!this.f11754d) {
            Log.e("anythink", "You should init SDK first.");
            if (deviceInfoCallback != null) {
                deviceInfoCallback.deviceInfo("You should init SDK first.");
                return;
            }
            return;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.d.s.6
            @Override // java.lang.Runnable
            public final void run() {
                C5263b c5263bM15374b = C5265d.m15352a(context).m15374b(C4569s.m8182b().m8334p());
                String strM15182I = c5263bM15374b != null ? c5263bM15374b.m15182I() : "";
                boolean z = true;
                if (!TextUtils.isEmpty(strM15182I)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strM15182I);
                        if (!jSONObject.isNull("a")) {
                            if (jSONObject.optInt("a") != 1) {
                                z = false;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                    if (c4568rM8298c != null) {
                        c4568rM8298c.fillTestDeviceData(jSONObject2, c5263bM15374b);
                    }
                    jSONObject2.put("GAID", C5198l.m14559p(context));
                    jSONObject2.put("AndroidID", z ? C5198l.m14527d(context) : "");
                    jSONObject2.put("How to config TestMode", "Please visit the document center and learn more through: Integration(Basic) -> How To Test");
                    C5170aa.m14277a("testModeDeviceInfo", jSONObject2.toString());
                    DeviceInfoCallback deviceInfoCallback2 = deviceInfoCallback;
                    if (deviceInfoCallback2 != null) {
                        deviceInfoCallback2.deviceInfo(jSONObject2.toString());
                    }
                } catch (Throwable unused2) {
                }
            }
        }, 2);
    }

    /* JADX INFO: renamed from: z */
    private static void m8222z(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("anythink", "AdSourceId is empty");
            return;
        }
        try {
            if (Long.parseLong(str) == 0) {
                Log.e("anythink", "AdSourceId can't set 0");
            }
        } catch (Exception unused) {
            Log.e("anythink", "AdSourceId '" + str + "' is not compliant");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8268a(final String str, final String str2, final String str3, final Map<String, Object> map) {
        if (!this.f11754d) {
            Log.e("SDK.init", "SDK should be inited first!");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("SDK.init", "Please put placementId!");
            return;
        }
        final C4575f c4575fM13867a = C5125t.m13864a().m13867a(str, str3);
        if (c4575fM13867a == null) {
            Log.e("SDK.init", "The \"" + str + "\" object has not been created yet!");
            return;
        }
        final boolean zM8457g = c4575fM13867a.m8457g();
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        c4606ae.m8890a(c4575fM13867a.m8459i());
        final C4655c c4655cM8447b = c4575fM13867a.m8447b(this.f11762s, false, false, c4606ae);
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.d.s.7
            @Override // java.lang.Runnable
            public final void run() {
                C5273l c5273lM15749a = C5275n.m15745a(C4569s.this.f11762s).m15749a(str);
                String strM8458h = c4575fM13867a.m8458h();
                String strM14635d = C5201o.m14635d(str2);
                C4655c c4655c = c4655cM8447b;
                if (c4655c != null) {
                    C4672n c4672nM10210ag = c4655c.m9863i().m10210ag();
                    c4672nM10210ag.m10294k(1);
                    c4672nM10210ag.f13306H = strM14635d;
                    if (C5162v.m14189a().m14239a(c5273lM15749a)) {
                        C5177ah.m14342a(str, c5273lM15749a, c4672nM10210ag);
                    }
                    C5159e.m14054a(C4569s.this.f11762s);
                    C5159e.m14055a(16, c4672nM10210ag);
                    return;
                }
                if (TextUtils.isEmpty(strM8458h)) {
                    strM8458h = "";
                }
                C4672n c4672nM14331a = C5177ah.m14331a(strM8458h, str, c5273lM15749a, 0, 0, map, null, 0, c4575fM13867a.m8459i());
                c4672nM14331a.m10294k(zM8457g ? 3 : 2);
                if (c5273lM15749a == null) {
                    c4672nM14331a.m9516L(str3);
                }
                c4672nM14331a.f13306H = strM14635d;
                if (C5162v.m14189a().m14239a(c5273lM15749a)) {
                    C5177ah.m14342a(str, c5273lM15749a, c4672nM14331a);
                }
                C5159e.m14054a(C4569s.this.f11762s);
                C5159e.m14055a(16, c4672nM14331a);
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m8253a(Activity activity) {
        WeakReference<Activity> weakReference = this.f11758h;
        if (weakReference == null || weakReference.get() == null) {
            this.f11758h = new WeakReference<>(activity);
        }
    }

    /* JADX INFO: renamed from: O */
    public final Context m8237O() {
        WeakReference<Activity> weakReference = this.f11758h;
        if (weakReference != null && weakReference.get() != null) {
            return this.f11758h.get();
        }
        return this.f11762s;
    }

    /* JADX INFO: renamed from: P */
    public final Activity m8238P() {
        WeakReference<Activity> weakReference = this.f11758h;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f11758h.get();
    }

    /* JADX INFO: renamed from: a */
    private void m8155a(Context context, ATNetworkConfig aTNetworkConfig) {
        if (aTNetworkConfig == null) {
            aTNetworkConfig = new ATNetworkConfig();
        }
        List<ATInitConfig> aTInitConfigList = aTNetworkConfig.getATInitConfigList();
        if (aTInitConfigList == null) {
            aTInitConfigList = new ArrayList<>(2);
        }
        try {
            if (m8225B()) {
                aTInitConfigList.clear();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            aTInitConfigList = new ArrayList<>(2);
        }
        ATInitConfig aTInitConfig = null;
        boolean z = false;
        if (Build.VERSION.SDK_INT != 29 && !m8167a(m8182b().m8234L(), "1")) {
            try {
                Constructor declaredConstructor = Class.forName("com.anythink.network.facebook.FacebookATInitConfig").asSubclass(ATInitConfig.class).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                ATInitConfig aTInitConfig2 = (ATInitConfig) declaredConstructor.newInstance(new Object[0]);
                try {
                    aTInitConfigList.add(0, aTInitConfig2);
                } catch (Throwable unused) {
                }
                aTInitConfig = aTInitConfig2;
            } catch (Throwable unused2) {
            }
        }
        this.f11709T = aTInitConfigList.size() > 0;
        for (ATInitConfig aTInitConfig3 : aTInitConfigList) {
            if (aTInitConfig3 != null) {
                if (aTInitConfig != null && TextUtils.equals(aTInitConfig.getClass().getSimpleName(), aTInitConfig3.getClass().getSimpleName())) {
                    if (!z) {
                        z = true;
                    }
                }
                m8162a(new AnonymousClass8(aTInitConfig3, context));
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.s$8, reason: invalid class name */
    public class AnonymousClass8 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATInitConfig f11808a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f11809b;

        public AnonymousClass8(ATInitConfig aTInitConfig, Context context) {
            this.f11808a = aTInitConfig;
            this.f11809b = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Map<String, Object> requestParamMap;
            boolean zM8365c;
            boolean zM8367d;
            try {
                ATInitMediation initMediation = this.f11808a.getInitMediation();
                if (initMediation != null) {
                    String networkName = initMediation.getNetworkName();
                    String strM14317c = C5173ad.m14317c(C4569s.this.f11762s, C4570t.b.f11862h, networkName, "");
                    if (!TextUtils.isEmpty(strM14317c)) {
                        requestParamMap = C5202p.m14669c(strM14317c);
                    } else {
                        requestParamMap = this.f11808a.getRequestParamMap();
                        requestParamMap.put(ATInitMediation.KEY_LOCAL, Boolean.TRUE);
                    }
                    boolean z = false;
                    try {
                        zM8365c = C4571u.m8354a(this.f11809b).m8365c();
                        try {
                            zM8367d = C4571u.m8354a(this.f11809b).m8367d();
                            try {
                                initMediation.setUserDataConsent(this.f11809b, zM8365c, zM8367d);
                            } catch (Throwable th) {
                                th = th;
                                th.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            zM8367d = false;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        zM8365c = false;
                        zM8367d = false;
                    }
                    C5263b c5263bM15374b = C5265d.m15352a(this.f11809b).m15374b(C4569s.this.f11763t);
                    requestParamMap.put("app_ccpa_switch", Boolean.valueOf(c5263bM15374b.m15280s() == 3));
                    boolean zM14623b = C5201o.m14623b();
                    if (c5263bM15374b.m15281t() == 2 && zM14623b) {
                        z = true;
                    }
                    requestParamMap.put("app_coppa_switch", Boolean.valueOf(z));
                    if (C4569s.m8182b().m8231H()) {
                        Log.i("anythink", "pre init network: [" + networkName + "], params: " + new JSONObject((Map<?, ?>) requestParamMap).toString() + ", gdpr: " + zM8365c + ", in eu: " + zM8367d);
                    }
                    initMediation.initSDK(C4569s.this.f11762s, requestParamMap, null);
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8271a(String str, Map<String, Object> map, String... strArr) {
        C4672n c4672n;
        if (map == null || map.containsKey(ATInitMediation.KEY_LOCAL)) {
            return;
        }
        try {
            c4672n = (C4672n) map.get("anythink_tracking_info");
        } catch (Throwable unused) {
            c4672n = null;
        }
        map.remove("anythink_tracking_info");
        String string = new JSONObject((Map<?, ?>) map).toString();
        Log.e("anythink", "Mismatched initialization parameters! server params: [" + str + "], " + string);
        C5173ad.m14315b(this.f11762s, C4570t.b.f11862h, str, string);
        if (c4672n == null || strArr == null) {
            return;
        }
        try {
            C5160f.m14089a(c4672n, strArr[0], strArr.length > 1 ? strArr[1] : null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8276a(String[] strArr, IATAdFilter iATAdFilter) {
        ConcurrentHashMap<String, IATAdFilter> concurrentHashMap = this.f11738ak;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        if (this.f11738ak == null) {
            this.f11738ak = new ConcurrentHashMap<>();
        }
        for (String str : strArr) {
            this.f11738ak.put(str, iATAdFilter);
        }
    }

    /* JADX INFO: renamed from: q */
    public final IATAdFilter m8336q(String str) {
        ConcurrentHashMap<String, IATAdFilter> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f11738ak) == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    /* JADX INFO: renamed from: Q */
    public final String m8239Q() {
        return this.f11739al;
    }

    /* JADX INFO: renamed from: r */
    public final void m8339r(String str) {
        this.f11739al = str;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8240R() {
        return this.f11709T;
    }

    /* JADX INFO: renamed from: a */
    public final void m8259a(ATUserDeviceInfo aTUserDeviceInfo) {
        this.f11740am = aTUserDeviceInfo;
    }

    /* JADX INFO: renamed from: S */
    public final ATUserDeviceInfo m8241S() {
        return this.f11740am;
    }

    /* JADX INFO: renamed from: T */
    public final C4656ca m8242T() {
        if (this.f11741an == null) {
            this.f11741an = new C4656ca();
        }
        try {
            this.f11741an.m9873a(C5198l.m14561q(m8182b().f11762s));
            this.f11741an.m9875b(C5198l.m14552m());
            this.f11741an.m9877c(C5198l.m14556o());
            this.f11741an.m9879d(C5198l.m14518b(C5198l.m14554n()));
        } catch (Throwable unused) {
        }
        return this.f11741an;
    }

    /* JADX INFO: renamed from: e */
    public final long m8312e(int i) {
        if (i != 1 && i != 4 && i != 5) {
            return 26214400L;
        }
        C5265d.m15352a(this.f11762s);
        return C5265d.m15359b() * 1024;
    }

    /* JADX INFO: renamed from: U */
    public final void m8243U() {
        this.f11742ao = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: ar */
    private long m8175ar() {
        return this.f11742ao;
    }

    /* JADX INFO: renamed from: V */
    public final void m8244V() {
        Context context = this.f11762s;
        if (context == null || this.f11710U) {
            return;
        }
        synchronized (this.f11711V) {
            try {
                if (!this.f11710U) {
                    long jM14312b = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11854z, 0L);
                    this.f11703N = jM14312b;
                    if (jM14312b == 0) {
                        long j = this.f11747at;
                        this.f11703N = j;
                        C5173ad.m14308a(context, C4570t.b.f11855a, C4570t.a.f11854z, j);
                    }
                    this.f11704O = ((m8152a(this.f11747at) - m8152a(this.f11703N)) / 86400000) + 1;
                    C4598c.m8739a().m8782a(context);
                    this.f11710U = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m8216m(Context context) {
        C4598c.m8739a().m8782a(context);
    }

    /* JADX INFO: renamed from: n */
    private void m8217n(Context context) {
        long jM14312b = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11854z, 0L);
        this.f11703N = jM14312b;
        if (jM14312b == 0) {
            long j = this.f11747at;
            this.f11703N = j;
            C5173ad.m14308a(context, C4570t.b.f11855a, C4570t.a.f11854z, j);
        }
        this.f11704O = ((m8152a(this.f11747at) - m8152a(this.f11703N)) / 86400000) + 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m8156a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Log.e("SDK.init", "setPrePlacementStrategy failed: path is null or empty.");
        } else {
            C5275n.m15745a(context.getApplicationContext()).m15764i(str);
            C5265d.m15352a(context.getApplicationContext()).m15376d(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8157a(ATSharedPlacementConfig aTSharedPlacementConfig) {
        C5162v.m14189a().m14234a(aTSharedPlacementConfig);
    }

    /* JADX INFO: renamed from: s */
    public final void m8340s(String str) {
        if (m8231H()) {
            Log.i("anythink", "setBundleName: ".concat(String.valueOf(str)));
        }
        this.f11744aq = str;
    }

    /* JADX INFO: renamed from: W */
    public final String m8245W() {
        return this.f11744aq;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m8246X() {
        return this.f11754d;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m8247Y() {
        return this.f11746as;
    }

    /* JADX INFO: renamed from: e */
    public final void m8314e(boolean z) {
        this.f11746as = z;
        try {
            synchronized (this.f11718aC) {
                try {
                    if (!this.f11718aC.isEmpty()) {
                        for (InterfaceC4562l interfaceC4562l : this.f11718aC) {
                            if (interfaceC4562l != null) {
                                interfaceC4562l.mo7177a(z);
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8261a(InterfaceC4562l interfaceC4562l) {
        if (interfaceC4562l != null) {
            try {
                synchronized (this.f11718aC) {
                    try {
                        if (!this.f11718aC.contains(interfaceC4562l)) {
                            this.f11718aC.add(interfaceC4562l);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8291b(InterfaceC4562l interfaceC4562l) {
        if (interfaceC4562l != null) {
            try {
                synchronized (this.f11718aC) {
                    this.f11718aC.remove(interfaceC4562l);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC4886i m8248Z() {
        if (this.f11748av == null) {
            synchronized (f11681au) {
                try {
                    if (this.f11748av == null) {
                        this.f11748av = new C4884g(this.f11762s);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f11748av;
    }

    /* JADX INFO: renamed from: aa */
    public final long m8278aa() {
        return this.f11747at;
    }

    /* JADX INFO: renamed from: ab */
    public final Map<String, ATAdFilter> m8279ab() {
        return this.f11719aD;
    }

    /* JADX INFO: renamed from: a */
    public final void m8266a(String str, ATAdFilter aTAdFilter) {
        if (TextUtils.isEmpty(str) || aTAdFilter == null) {
            return;
        }
        this.f11719aD.put(str, aTAdFilter);
    }

    /* JADX INFO: renamed from: ac */
    public final void m8280ac() {
        this.f11719aD.clear();
    }

    /* JADX INFO: renamed from: t */
    public final void m8343t(String str) {
        if (TextUtils.isEmpty(str) || this.f11719aD.isEmpty()) {
            return;
        }
        this.f11719aD.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m8294b(String str, ATAdFilter aTAdFilter) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f11720aE.put(str, aTAdFilter);
    }

    /* JADX INFO: renamed from: u */
    public final ATAdFilter m8344u(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11720aE.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m8163a(String str, String str2) {
        C5160f.m14152a("1", str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m8263a(Boolean bool) {
        if (bool != null) {
            synchronized (this.f11691B) {
                try {
                    if (!bool.booleanValue()) {
                        this.f11691B.put("sensor_deny", Boolean.TRUE);
                    } else {
                        this.f11691B.remove("sensor_deny");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8201e(Context context) {
        m8182b().m8209h(context);
        m8182b().m8292b(C5265d.m15349a());
    }

    /* JADX INFO: renamed from: c */
    public final void m8301c(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey("mmed_m_a_c")) {
            Object obj = map.get("mmed_m_a_c");
            if (obj instanceof JSONObject) {
                this.f11727aL = (JSONObject) obj;
            }
        }
        for (String str : f11680aM) {
            if (!map.containsKey(str)) {
                return;
            }
        }
        if (map.containsKey(f11683i)) {
            Object obj2 = map.get(f11683i);
            if (obj2 instanceof Integer) {
                this.f11721aF = ((Integer) obj2).intValue();
            }
        }
        if (map.containsKey(f11684j)) {
            Object obj3 = map.get(f11684j);
            if (obj3 instanceof Integer) {
                this.f11722aG = ((Integer) obj3).intValue();
            }
        }
        if (map.containsKey(f11685k)) {
            Object obj4 = map.get(f11685k);
            if (obj4 instanceof Integer) {
                this.f11723aH = ((Integer) obj4).intValue();
            }
        }
        if (map.containsKey(f11686l)) {
            Object obj5 = map.get(f11686l);
            if (obj5 instanceof Boolean) {
                this.f11724aI = ((Boolean) obj5).booleanValue();
            }
        }
        if (map.containsKey(f11687m)) {
            Object obj6 = map.get(f11687m);
            if (obj6 instanceof String) {
                this.f11725aJ = (String) obj6;
            }
        }
        this.f11726aK = true;
    }

    /* JADX INFO: renamed from: av */
    private void m8179av() {
        Context context;
        if (this.f11726aK || (context = this.f11762s) == null) {
            return;
        }
        try {
            MediationUtilsManager mediationUtilsManager = MediationUtilsManager.getInstance(context);
            mediationUtilsManager.setDebugMode(m8231H());
            if (this.f11723aH < 0) {
                this.f11723aH = mediationUtilsManager.getTotalScore();
            }
            if (this.f11722aG < 0) {
                this.f11722aG = mediationUtilsManager.getDynamicScore();
            }
            if (!this.f11724aI) {
                this.f11724aI = m8284ag();
            }
            mediationUtilsManager.startMonitoring(new AnonymousClass9(), 5000L);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.s$9, reason: invalid class name */
    public class AnonymousClass9 implements DevicePerformanceGrader.PerformanceMonitorCallback {
        /* JADX INFO: renamed from: b */
        private static void m8351b() {
        }

        /* JADX INFO: renamed from: c */
        private static void m8352c() {
        }

        /* JADX INFO: renamed from: d */
        private static void m8353d() {
        }

        public AnonymousClass9() {
        }

        /* JADX INFO: renamed from: a */
        private void m8350a() {
            C4569s.m8211i(C4569s.this);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8158a(C4538b c4538b) {
        if (this.f11726aK || c4538b == null) {
            return;
        }
        int iM7948a = c4538b.m7948a();
        try {
            MediationUtilsManager mediationUtilsManager = MediationUtilsManager.getInstance(this.f11762s);
            this.f11721aF = mediationUtilsManager.getAnrCountWithinDays(iM7948a);
            this.f11725aJ = mediationUtilsManager.getAnrTimestampsWithinDays(iM7948a).toString();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8292b(C5263b c5263b) {
        if (this.f11712W) {
            return;
        }
        synchronized (this.f11713X) {
            try {
                if (!this.f11712W) {
                    m8194c(c5263b);
                    this.f11712W = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8194c(C5263b c5263b) {
        if (c5263b == null) {
            return;
        }
        m8182b().m8158a(c5263b.m15227aV());
        C4542f.m7982a().m8011f();
        C5182a.m14379a().m14382b();
    }

    /* JADX INFO: renamed from: ad */
    public final int m8281ad() {
        int i = this.f11721aF;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ae */
    public final int m8282ae() {
        int i = this.f11722aG;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: af */
    public final int m8283af() {
        int i = this.f11723aH;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ag */
    public final boolean m8284ag() {
        if (!this.f11726aK) {
            try {
                return MediationUtilsManager.getInstance(this.f11762s).isHighConsumption();
            } catch (Throwable unused) {
            }
        }
        return this.f11724aI;
    }

    /* JADX INFO: renamed from: ah */
    public final String m8285ah() {
        return this.f11725aJ;
    }

    /* JADX INFO: renamed from: ax */
    private boolean m8181ax() {
        return this.f11726aK;
    }

    /* JADX INFO: renamed from: ai */
    public final long m8286ai() {
        return this.f11745ar;
    }

    /* JADX INFO: renamed from: b */
    private void m8183b(long j) {
        this.f11745ar = j;
    }

    /* JADX INFO: renamed from: aj */
    public final JSONObject m8287aj() {
        return this.f11727aL;
    }

    /* JADX INFO: renamed from: y */
    public final void m8349y() {
        if (!this.f11754d) {
            Log.e("anythink", "Please exec ATSDK.init before ATSDK.start");
        } else {
            m8162a(new Runnable() { // from class: com.anythink.core.common.d.s.2
                @Override // java.lang.Runnable
                public final void run() {
                    C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                    if (c4568rM8298c != null) {
                        c4568rM8298c.startUpDateUPID(C4569s.this.f11762s);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m8165a(long j, long j2) {
        if (this.f11756f == 0) {
            this.f11756f = C5173ad.m14312b(this.f11762s, C4570t.b.f11855a, C4570t.a.f11850v, 0L);
        }
        return Math.max(0L, j - this.f11756f) > j2;
    }

    /* JADX INFO: renamed from: aw */
    private void m8180aw() {
        try {
            this.f11722aG = MediationUtilsManager.getInstance(this.f11762s).getDynamicScore();
            this.f11724aI = MediationUtilsManager.getInstance(this.f11762s).isHighConsumption();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8159a(C4569s c4569s, Context context) {
        int iM14641a = C5202p.m14641a(context, "common_custom_pg", "string");
        if (iM14641a > 0) {
            c4569s.f11750ax = context.getResources().getString(iM14641a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8185b(C4569s c4569s) {
        boolean zExists = false;
        if (c4569s.f11762s != null) {
            try {
                zExists = new File(c4569s.f11762s.getExternalFilesDir(null), c4569s.f11700K).exists();
                if (!zExists) {
                    zExists = new File(c4569s.f11762s.getFilesDir(), c4569s.f11700K).exists();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        c4569s.f11701L = zExists;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8192c(C4569s c4569s) {
        if (c4569s.f11751ay == -1) {
            long jM14312b = C5173ad.m14312b(c4569s.f11762s, C4570t.b.f11855a, C4570t.a.f11826N, 0L);
            c4569s.f11751ay = jM14312b;
            if (jM14312b == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c4569s.f11751ay = jCurrentTimeMillis;
                C5173ad.m14308a(c4569s.f11762s, C4570t.b.f11855a, C4570t.a.f11826N, jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8198d(C4569s c4569s) {
        C4573a.m8374a();
        C4574b c4574bM8375a = C4573a.m8375a(c4569s.f11762s);
        if (c4574bM8375a != null) {
            c4569s.m8164a(c4574bM8375a.m8379b(), false, c4574bM8375a.m8378a(), c4574bM8375a.m8380c());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8186b(C4569s c4569s, Context context) {
        long jCurrentTimeMillis = c4569s.f11755e;
        try {
            String strM14317c = C5173ad.m14317c(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
            if (!TextUtils.isEmpty(strM14317c)) {
                JSONObject jSONObject = new JSONObject(strM14317c);
                long jOptLong = jSONObject.optLong(C4556f.f11233a);
                long jOptLong2 = jSONObject.optLong(C4556f.f11234b);
                String strOptString = jSONObject.optString(C4556f.f11235c);
                int iOptInt = jSONObject.optInt(C4556f.f11236d);
                if (jCurrentTimeMillis != 0) {
                    C5160f.m14064a(iOptInt == 1 ? 4 : 2, jOptLong, jOptLong2, strOptString);
                } else {
                    jCurrentTimeMillis = jOptLong;
                }
                C5173ad.m14315b(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
            }
        } catch (Exception unused) {
            C5173ad.m14315b(m8182b().f11762s, C4570t.b.f11855a, m8182b().f11763t + "playRecord", "");
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = C5173ad.m14312b(context, C4570t.b.f11855a, C4570t.a.f11850v, 0L);
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C4552b.m8085c().m8101a(new C4556f(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m8204f(Context context) {
        if (m8182b().m8303c("ua")) {
            return;
        }
        try {
            if (C4571u.m8354a(context).m8362b()) {
                String strM14545j = C5198l.m14545j();
                String strM14317c = C5173ad.m14317c(context, C4570t.b.f11855a, C4570t.a.f11847s, "");
                if (TextUtils.isEmpty(strM14545j) || !Build.VERSION.RELEASE.equals(strM14317c)) {
                    C5198l.m14555n(context);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8193c(C4569s c4569s, Context context) {
        JSONObject cnDInfo;
        try {
            C4574b c4574b = c4569s.f11749aw;
            if (c4574b != null) {
                C5160f.m14068a(c4574b);
                return;
            }
            int i = AdxATInitManager.$r8$clinit;
            Object objInvoke = null;
            try {
                objInvoke = AdxATInitManager.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused) {
            }
            if (objInvoke instanceof ATInitMediation) {
                ATInitMediation aTInitMediation = (ATInitMediation) objInvoke;
                HashMap map = new HashMap();
                map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PRECHECK_MODE, 1);
                C4494a c4494a = new C4494a();
                c4494a.m7550a();
                c4494a.m7551a(C5201o.m14605a());
                c4494a.m7552b(c4569s.f11763t);
                c4494a.m7553c(c4569s.f11764u);
                map.put(C4489a.a.f10527b, C4493c.m7545a(c4494a));
                C4497d c4497d = new C4497d();
                c4497d.m7554a(c4569s.m8227D());
                C4568r c4568rM8298c = c4569s.m8298c();
                if (c4568rM8298c != null && (cnDInfo = c4568rM8298c.getCnDInfo()) != null) {
                    String strM14327b = C5175af.m14327b(C4492b.f10575a);
                    String strM14327b2 = C5175af.m14327b(C4492b.f10578d);
                    String strM14327b3 = C5175af.m14327b(C4492b.f10577c);
                    String strM14327b4 = C5175af.m14327b(C4492b.f10576b);
                    c4497d.m7556c(cnDInfo.optString(strM14327b));
                    c4497d.m7561h(cnDInfo.optString(strM14327b2));
                    c4497d.m7563j(cnDInfo.optString(strM14327b3));
                    c4497d.m7562i(cnDInfo.optString(strM14327b4));
                }
                c4497d.m7564k(C5198l.m14527d(context));
                c4497d.m7557d(C5198l.m14559p(context));
                c4497d.m7559f(C5198l.m14498I());
                c4497d.m7560g(C5198l.m14501J());
                map.put(C4489a.a.f10526a, C4493c.m7545a(c4497d));
                String[] strArrM8316f = c4569s.m8316f();
                if (strArrM8316f != null && strArrM8316f.length > 0) {
                    map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO, strArrM8316f);
                }
                aTInitMediation.initSDK(context, map, c4569s.new AnonymousClass16(context));
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8160a(C4569s c4569s, Context context, ATNetworkConfig aTNetworkConfig) {
        if (aTNetworkConfig == null) {
            aTNetworkConfig = new ATNetworkConfig();
        }
        List<ATInitConfig> aTInitConfigList = aTNetworkConfig.getATInitConfigList();
        if (aTInitConfigList == null) {
            aTInitConfigList = new ArrayList<>(2);
        }
        try {
            if (c4569s.m8225B()) {
                aTInitConfigList.clear();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            aTInitConfigList = new ArrayList<>(2);
        }
        ATInitConfig aTInitConfig = null;
        boolean z = false;
        if (Build.VERSION.SDK_INT != 29 && !m8167a(m8182b().m8234L(), "1")) {
            try {
                Constructor declaredConstructor = Class.forName("com.anythink.network.facebook.FacebookATInitConfig").asSubclass(ATInitConfig.class).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                ATInitConfig aTInitConfig2 = (ATInitConfig) declaredConstructor.newInstance(new Object[0]);
                try {
                    aTInitConfigList.add(0, aTInitConfig2);
                } catch (Throwable unused) {
                }
                aTInitConfig = aTInitConfig2;
            } catch (Throwable unused2) {
            }
        }
        c4569s.f11709T = aTInitConfigList.size() > 0;
        for (ATInitConfig aTInitConfig3 : aTInitConfigList) {
            if (aTInitConfig3 != null) {
                if (aTInitConfig != null && TextUtils.equals(aTInitConfig.getClass().getSimpleName(), aTInitConfig3.getClass().getSimpleName())) {
                    if (!z) {
                        z = true;
                    }
                }
                m8162a(c4569s.new AnonymousClass8(aTInitConfig3, context));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m8211i(C4569s c4569s) {
        try {
            c4569s.f11722aG = MediationUtilsManager.getInstance(c4569s.f11762s).getDynamicScore();
            c4569s.f11724aI = MediationUtilsManager.getInstance(c4569s.f11762s).isHighConsumption();
        } catch (Throwable unused) {
        }
    }
}
