package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23780j;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.HTTP;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23781k {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ boolean f74480d = true;

    /* JADX INFO: renamed from: a */
    static final Class<?> f74477a = m81952a("com.uc.pars.api.Pars");

    /* JADX INFO: renamed from: b */
    static final Class<?> f74478b = m81952a("com.uc.pars.api.IParsObserver");

    /* JADX INFO: renamed from: c */
    static final int f74479c = 6;

    /* JADX INFO: renamed from: e */
    private static final int[] f74481e = {20, 60, 300, 600, 900};

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$b */
    /* JADX INFO: compiled from: U4Source */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo81878a(C23774d.h hVar);

        /* JADX INFO: renamed from: a */
        boolean mo81879a();

        /* JADX INFO: renamed from: a */
        boolean mo81880a(int i);

        /* JADX INFO: renamed from: a */
        boolean mo81881a(int i, boolean z);

        /* JADX INFO: renamed from: b */
        void mo81882b();
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$c */
    /* JADX INFO: compiled from: U4Source */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo81942a();

        /* JADX INFO: renamed from: a */
        void mo81943a(int i);

        /* JADX INFO: renamed from: a */
        void mo81945a(f fVar);

        /* JADX INFO: renamed from: b */
        void mo81946b(int i);

        /* JADX INFO: renamed from: b */
        boolean mo81947b();

        /* JADX INFO: renamed from: c */
        void mo81948c(int i);
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m81952a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            C23778h.m81924a("U4Pars", "class %s not found", str);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d {

        /* JADX INFO: renamed from: a */
        static Method f74496a;

        /* JADX INFO: renamed from: b */
        static Method f74497b;

        static {
            Class<?> cls = C23781k.f74477a;
            f74496a = C23693f.m81564a(cls, "deleteBundleByVersions", (Class<?>[]) new Class[]{String.class, String[].class, String[].class});
            f74497b = C23693f.m81564a(cls, "deleteBundleInfoList", (Class<?>[]) new Class[]{String.class});
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81955a(String str, C23786p c23786p) {
        try {
            if (TextUtils.isEmpty(c23786p.f74532f)) {
                return;
            }
            C23778h.m81924a(str, "removeFile %s(%s)", c23786p.f74527a, c23786p.f74532f);
            d.f74496a.invoke(null, c23786p.f74532f, null, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81959b(String str, C23786p c23786p) {
        try {
            if (TextUtils.isEmpty(c23786p.f74532f)) {
                return;
            }
            C23778h.m81924a(str, "removeFileAndInfo %s(%s)", c23786p.f74527a, c23786p.f74532f);
            d.f74496a.invoke(null, c23786p.f74532f, null, null);
            d.f74497b.invoke(null, c23786p.f74532f);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$f */
    /* JADX INFO: compiled from: U4Source */
    public static class f {

        /* JADX INFO: renamed from: a */
        final String f74502a;

        /* JADX INFO: renamed from: b */
        final String f74503b;

        /* JADX INFO: renamed from: c */
        final String f74504c;

        public f(Object obj) throws Exception {
            this.f74502a = m81979a(obj, "getPath");
            String[] strArrM81980a = m81980a(m81979a(obj, "getRawHeader"));
            this.f74503b = strArrM81980a[0];
            this.f74504c = strArrM81980a[1];
        }

        public final String toString() {
            String str;
            if (C23774d.f74412a) {
                StringBuilder sb = new StringBuilder("{fname: ");
                sb.append(this.f74503b);
                if (TextUtils.isEmpty(this.f74504c)) {
                    str = "";
                } else {
                    str = ", rseq: " + this.f74504c;
                }
                sb.append(str);
                sb.append(", fpath: ");
                sb.append(this.f74502a);
                sb.append(C3781i.f5608d);
                return sb.toString();
            }
            return this.f74503b;
        }

        /* JADX INFO: renamed from: a */
        private static String m81979a(Object obj, String str) throws Exception {
            Object objM81567b = C23693f.m81567b(obj, str);
            return objM81567b instanceof String ? (String) objM81567b : "";
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static String[] m81980a(Object obj) {
            String str;
            String strTrim = "";
            if (obj instanceof String) {
                String[] strArrSplit = ((String) obj).split(HTTP.CRLF);
                if (strArrSplit.length != 0) {
                    str = "";
                    for (String str2 : strArrSplit) {
                        if (str2.startsWith("x-pars-fname:")) {
                            strTrim = str2.substring(13).trim();
                        } else if (str2.startsWith("x-version:")) {
                            str = C23795y.m82065b(str2.substring(10).trim())[1];
                        }
                    }
                } else {
                    str = "";
                }
            }
            return new String[]{strTrim, str};
        }
    }

    /* JADX INFO: renamed from: b */
    public static f m81958b(String str) {
        try {
            Object objM81556a = C23693f.m81556a(f74477a, "getResource", new Class[]{String.class}, new Object[]{str});
            if (objM81556a != null) {
                return new f(objM81556a);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$e */
    /* JADX INFO: compiled from: U4Source */
    public static class e {

        /* JADX INFO: renamed from: a */
        final Object f74498a;

        /* JADX INFO: renamed from: b */
        final String f74499b;

        /* JADX INFO: renamed from: c */
        final String f74500c;

        /* JADX INFO: renamed from: d */
        final String f74501d;

        public e(Object obj) {
            this.f74498a = obj;
            if (obj == null) {
                this.f74501d = "";
                this.f74500c = "";
                this.f74499b = "";
            } else {
                this.f74499b = (String) C23693f.m81559a(obj, "getName");
                this.f74500c = (String) C23693f.m81559a(obj, "getPath");
                this.f74501d = (String) C23693f.m81559a(obj, "getBundleUrl");
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            if (C23774d.f74412a) {
                sb.append(this.f74499b);
                sb.append(": {path: ");
                sb.append(this.f74500c);
                sb.append(", url: ");
                sb.append(this.f74501d);
                sb.append(DinamicTokenizer.TokenRBR);
            } else {
                sb.append(this.f74499b);
                if (!TextUtils.isEmpty(this.f74500c)) {
                    sb.append((char) 8595);
                }
                if (!TextUtils.isEmpty(this.f74501d)) {
                    sb.append(DinamicTokenizer.TokenDLR);
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, e> m81953a() {
        try {
            Object objM81556a = C23693f.m81556a(f74477a, "getAllLoadedBundleInfos", new Class[0], new Object[0]);
            if (objM81556a instanceof Map) {
                Map map = (Map) objM81556a;
                HashMap map2 = new HashMap();
                for (String str : map.keySet()) {
                    map2.put(str, new e(map.get(str)));
                }
                return map2;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$g */
    /* JADX INFO: compiled from: U4Source */
    public static class g {

        /* JADX INFO: renamed from: a */
        private final List<e> f74505a;

        /* JADX INFO: renamed from: a */
        private static List<e> m81981a(Object obj) {
            if (obj == null) {
                return new ArrayList();
            }
            try {
                List list = (List) C23693f.m81567b(obj, "getPackageInfo");
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 != null) {
                            arrayList.add(new e(obj2));
                        }
                    }
                    return arrayList;
                }
            } catch (Exception e) {
                C23778h.m81923a("U4Pars", "getPackageInfo exception", e);
            }
            return new ArrayList();
        }

        public g(Object obj) {
            this.f74505a = m81981a(obj);
        }

        public final String toString() {
            return C23795y.m82059a(this.f74505a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C23774d.h m81957b(Map<String, String> map, final ValueCallback<g> valueCallback, boolean z, int i) {
        ValueCallback<Object> valueCallback2;
        C23774d.h dVar;
        if (f74477a == null) {
            return new C23774d.d("ParsCls not found", -1);
        }
        if (valueCallback == null) {
            valueCallback2 = null;
        } else {
            try {
                valueCallback2 = new ValueCallback<Object>() { // from class: com.uc.webview.internal.setup.component.k.1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        valueCallback.onReceiveValue(new g(obj));
                    }
                };
            } catch (Throwable th) {
                dVar = new C23774d.d(th.toString(), -2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (C23786p c23786p : C23787q.f74537a) {
            if (c23786p != null && c23786p.f74530d == 1 && c23786p.f74531e == 1) {
                arrayList.add(c23786p.f74532f);
            }
        }
        List<String> listM81988a = C23784n.m81988a(arrayList);
        C23693f.m81556a(f74477a, "checkUpgrade", new Class[]{Map.class, List.class, ValueCallback.class}, new Object[]{map, listM81988a, valueCallback2});
        dVar = new C23774d.c(listM81988a, map, z, i);
        return dVar;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81960b() {
        return f74477a == null || f74478b == null || C23780j.a.m81950a();
    }

    /* JADX INFO: renamed from: a */
    public static void m81954a(C23786p c23786p, C23776f c23776f, c cVar) {
        if (!f74480d && m81960b()) {
            throw new AssertionError();
        }
        C23780j.m81937a(c23786p, c23776f, cVar);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ boolean f74483a = true;

        /* JADX INFO: renamed from: b */
        private static final Map<String, a> f74484b = new HashMap();

        /* JADX INFO: renamed from: c */
        private final String f74485c;

        /* JADX INFO: renamed from: d */
        private C26325a f74486d;

        /* JADX INFO: renamed from: e */
        private int f74487e = 0;

        /* JADX INFO: renamed from: f */
        private b f74488f;

        /* JADX INFO: renamed from: g */
        private int f74489g;

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m81968b(a aVar) {
            aVar.f74487e = 0;
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public static a m81964a(String str) {
            a aVar;
            Map<String, a> map = f74484b;
            synchronized (map) {
                try {
                    aVar = map.get(str);
                    if (aVar == null) {
                        aVar = new a(str);
                        map.put(str, aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        private a(String str) {
            this.f74485c = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m81973a(String str, b bVar) {
            synchronized (a.class) {
                try {
                    byte b2 = 0;
                    if (this.f74486d == null) {
                        this.f74486d = new C26325a(this, b2);
                    }
                    this.f74486d.m81978a(bVar);
                    if (this.f74486d.f74490a.size() == 1) {
                        m81966a(str, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: U4Source */
        public class C26325a implements ValueCallback<g> {

            /* JADX INFO: renamed from: a */
            final HashSet<b> f74490a;

            private C26325a() {
                this.f74490a = new HashSet<>();
            }

            public /* synthetic */ C26325a(a aVar, byte b) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final void m81978a(b bVar) {
                synchronized (this.f74490a) {
                    this.f74490a.add(bVar);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public void m81975a(final boolean z) {
                boolean z2;
                Set set;
                synchronized (this) {
                    try {
                        if (a.this.f74487e != 1) {
                            return;
                        }
                        a.m81968b(a.this);
                        C23783m.m81983a("U4Pars", a.this.f74488f);
                        synchronized (this.f74490a) {
                            try {
                                if (this.f74490a.isEmpty()) {
                                    return;
                                }
                                Set<b> set2 = (Set) this.f74490a.clone();
                                synchronized (this) {
                                    try {
                                        z2 = false;
                                        for (b bVar : set2) {
                                            bVar.mo81881a(a.this.f74489g, z);
                                            if (!z2 && bVar.mo81879a()) {
                                                z2 = true;
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                if (z2) {
                                    long jM81971e = a.m81971e(a.this);
                                    C23778h.m81924a("U4Pars", "%d 秒后再次 checkUpgrade（%s, count: %d, firedByTimeout: %b）", Long.valueOf(jM81971e), C23795y.m82057a(jM81971e), Integer.valueOf(a.this.f74489g), Boolean.valueOf(z));
                                    AbstractCallableC23708c.m81667a("U4Pars", new Runnable() { // from class: com.uc.webview.internal.setup.component.k.a.a.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            a.this.m81966a("U4Pars", z);
                                        }
                                    }, null, jM81971e * 1000);
                                    return;
                                }
                                C23778h.m81922a("U4Pars", "查询列表完成");
                                synchronized (this.f74490a) {
                                    set = (Set) this.f74490a.clone();
                                    this.f74490a.clear();
                                }
                                synchronized (this) {
                                    try {
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            ((b) it.next()).mo81882b();
                                        }
                                    } finally {
                                    }
                                }
                            } finally {
                            }
                        }
                    } finally {
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public final void m81977a(C23774d.h hVar) {
                synchronized (this) {
                    try {
                        Iterator<b> it = this.f74490a.iterator();
                        while (it.hasNext()) {
                            it.next().mo81878a(hVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(g gVar) {
                m81975a(false);
            }
        }

        /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.k$a$b */
        /* JADX INFO: compiled from: U4Source */
        public class b implements Runnable {

            /* JADX INFO: renamed from: b */
            private final String f74495b;

            public b(String str) {
                this.f74495b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C26325a c26325a = a.this.f74486d;
                synchronized (c26325a.f74490a) {
                    try {
                        if (!c26325a.f74490a.isEmpty()) {
                            Set<b> set = (Set) c26325a.f74490a.clone();
                            synchronized (c26325a) {
                                try {
                                    boolean zMo81879a = false;
                                    for (b bVar : set) {
                                        if (bVar.mo81880a(a.this.f74489g) && !zMo81879a) {
                                            zMo81879a = bVar.mo81879a();
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
                a.this.f74486d.m81975a(true);
            }

            public final String toString() {
                return this.f74495b;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m81966a(String str, boolean z) {
            synchronized (this) {
                try {
                    if (this.f74487e != 0) {
                        return;
                    }
                    this.f74487e = 1;
                    if (this.f74488f == null) {
                        this.f74488f = new b(str + ".CheckUpgrade");
                    }
                    this.f74489g++;
                    C23783m.m81984a(str, this.f74488f, C23781k.f74481e[0] * 1000);
                    m81967a(z);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m81967a(boolean z) {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.f74485c)) {
                map.put("target_product", this.f74485c);
            }
            map.put("browser_arch", EnvInfo.is64Bit() ? "armv8" : "armv7-a");
            map.put("ver", C23773c.f74398b);
            map.put("child_ver", C23773c.f74399c);
            this.f74486d.m81977a(C23781k.m81957b(map, this.f74486d, z, this.f74489g));
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ long m81971e(a aVar) {
            int i = aVar.f74489g;
            int i2 = C23781k.f74479c;
            int length = i / i2;
            if (length >= C23781k.f74481e.length) {
                length = C23781k.f74481e.length - 1;
                if (aVar.f74489g % i2 == 0) {
                    C23778h.m81924a("U4Pars", ".\n. checkUpgrade 阶段 %d 完成一轮（delay time: %dS）\n.", Integer.valueOf(length), Integer.valueOf(C23781k.f74481e[length]));
                }
            } else if (C23781k.m81961b(aVar.f74489g)) {
                C23778h.m81924a("U4Pars", ".\n. 进入 checkUpgrade 阶段 %d（delay time: %dS）\n.", Integer.valueOf(length), Integer.valueOf(C23781k.f74481e[length]));
            }
            return C23781k.f74481e[length];
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81956a(int i) {
        int i2 = f74479c;
        return i % i2 == 0 && i / i2 == 1;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m81961b(int i) {
        int i2 = f74479c;
        return i % i2 == 0 && i / i2 < f74481e.length - 1;
    }
}
