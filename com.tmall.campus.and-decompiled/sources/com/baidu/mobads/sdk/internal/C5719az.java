package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.az */
/* JADX INFO: loaded from: classes2.dex */
public class C5719az {

    /* JADX INFO: renamed from: a */
    public static final String f21136a = "bqt_ad_tag";

    /* JADX INFO: renamed from: b */
    static volatile a[] f21137b;

    /* JADX INFO: renamed from: c */
    private static final a[] f21138c;

    /* JADX INFO: renamed from: d */
    private static final Map<String, a> f21139d = new HashMap();

    /* JADX INFO: renamed from: e */
    private static final a f21140e = new C5722ba();

    /* JADX INFO: renamed from: a */
    public static void m18083a(boolean z) {
        try {
            m18073a();
            if (C5762cn.f21446a) {
                m18078a((a) new C5717ax());
            } else if (z) {
                m18078a((a) new C5716aw());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18073a() {
        try {
            m18113i("local");
            m18113i("debug");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18080a(String str) {
        f21140e.mo18124a(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m18087b(String str) {
        f21140e.mo18130b(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m18084a(Object... objArr) {
        f21140e.mo18127a(objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m18082a(Throwable th, String str) {
        f21140e.mo18126a(th, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m18081a(Throwable th) {
        f21140e.mo18125a(th);
    }

    /* JADX INFO: renamed from: c */
    public static void m18092c(String str) {
        f21140e.mo18134c(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m18090b(Object... objArr) {
        f21140e.mo18133b(objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m18079a(Object obj) {
        f21140e.mo18123a(obj);
    }

    /* JADX INFO: renamed from: b */
    public static void m18089b(Throwable th, String str) {
        f21140e.mo18132b(th, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m18088b(Throwable th) {
        f21140e.mo18131b(th);
    }

    /* JADX INFO: renamed from: d */
    public static void m18097d(String str) {
        f21140e.mo18138d(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m18094c(Throwable th, String str) {
        f21140e.mo18136c(th, str);
    }

    /* JADX INFO: renamed from: c */
    public static void m18095c(Object... objArr) {
        f21140e.mo18137c(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static void m18093c(Throwable th) {
        f21140e.mo18135c(th);
    }

    /* JADX INFO: renamed from: e */
    public static void m18102e(String str) {
        f21140e.mo18142e(str);
    }

    /* JADX INFO: renamed from: d */
    public static void m18099d(Throwable th, String str) {
        f21140e.mo18140d(th, str);
    }

    /* JADX INFO: renamed from: d */
    public static void m18100d(Object... objArr) {
        f21140e.mo18141d(objArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m18098d(Throwable th) {
        f21140e.mo18139d(th);
    }

    /* JADX INFO: renamed from: f */
    public static void m18107f(String str) {
        f21140e.mo18146f(str);
    }

    /* JADX INFO: renamed from: e */
    public static void m18105e(Object... objArr) {
        f21140e.mo18145e(objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m18104e(Throwable th, String str) {
        f21140e.mo18144e(th, str);
    }

    /* JADX INFO: renamed from: e */
    public static void m18103e(Throwable th) {
        f21140e.mo18143e(th);
    }

    /* JADX INFO: renamed from: g */
    public static void m18111g(String str) {
        f21140e.mo18150g(str);
    }

    /* JADX INFO: renamed from: f */
    public static void m18110f(Object... objArr) {
        f21140e.mo18149f(objArr);
    }

    /* JADX INFO: renamed from: f */
    public static void m18109f(Throwable th, String str) {
        f21140e.mo18148f(th, str);
    }

    /* JADX INFO: renamed from: f */
    public static void m18108f(Throwable th) {
        f21140e.mo18147f(th);
    }

    /* JADX INFO: renamed from: a */
    public static void m18074a(int i, String str) {
        f21140e.mo18119a(i, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m18076a(int i, Throwable th, String str) {
        f21140e.mo18121a(i, th, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m18077a(int i, Object... objArr) {
        f21140e.mo18122a(i, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m18075a(int i, Throwable th) {
        f21140e.mo18120a(i, th);
    }

    /* JADX INFO: renamed from: b */
    public static a m18085b() {
        return f21140e;
    }

    /* JADX INFO: renamed from: h */
    public static a m18112h(String str) {
        for (a aVar : f21137b) {
            aVar.f21141a.set(str);
        }
        return f21140e;
    }

    /* JADX INFO: renamed from: c */
    public static a m18091c() {
        for (a aVar : f21137b) {
            aVar.f21141a.set(f21136a);
        }
        return f21140e;
    }

    /* JADX INFO: renamed from: a */
    public static void m18078a(a aVar) {
        if (aVar == null || aVar == f21140e) {
            return;
        }
        Map<String, a> map = f21139d;
        synchronized (map) {
            map.put(aVar.mo18066a(), aVar);
            f21137b = (a[]) map.values().toArray(new a[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18086b(a aVar) {
        m18113i(aVar.mo18066a());
    }

    /* JADX INFO: renamed from: i */
    public static void m18113i(String str) {
        Map<String, a> map = f21139d;
        synchronized (map) {
            try {
                if (map.remove(str) == null) {
                    return;
                }
                f21137b = (a[]) map.values().toArray(new a[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18096d() {
        Map<String, a> map = f21139d;
        synchronized (map) {
            map.clear();
            f21137b = f21138c;
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<a> m18101e() {
        List<a> listUnmodifiableList;
        Map<String, a> map = f21139d;
        synchronized (map) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(map.values()));
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: f */
    public static int m18106f() {
        int size;
        Map<String, a> map = f21139d;
        synchronized (map) {
            size = map.size();
        }
        return size;
    }

    static {
        a[] aVarArr = new a[0];
        f21138c = aVarArr;
        f21137b = aVarArr;
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.az$a */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private final ThreadLocal<String> f21141a = new ThreadLocal<>();

        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract String mo18066a();

        /* JADX INFO: renamed from: a */
        public abstract void mo18067a(int i, String str, String str2, Throwable th);

        /* JADX INFO: renamed from: a */
        public boolean m18128a(int i) {
            return true;
        }

        /* JADX INFO: renamed from: b */
        public String mo18071b() {
            String str = this.f21141a.get();
            if (str != null) {
                this.f21141a.remove();
            }
            return str;
        }

        /* JADX INFO: renamed from: a */
        public void mo18124a(String str) {
            if (TextUtils.isEmpty(str)) {
                mo18134c("Empty/Null json content");
                return;
            }
            try {
                String strTrim = str.trim();
                if (strTrim.startsWith("{")) {
                    m18115b(3, null, new JSONObject(strTrim).toString(2));
                } else if (strTrim.startsWith("[")) {
                    m18115b(3, null, new JSONArray(strTrim).toString(2));
                } else {
                    mo18146f("Invalid Json");
                }
            } catch (Exception unused) {
                mo18146f("Invalid Json");
            }
        }

        /* JADX INFO: renamed from: g */
        private String m18117g(Object[] objArr) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                sb.append(obj);
                sb.append(' ');
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: b */
        public String m18129b(Object obj) {
            if (obj == null) {
                return "null";
            }
            if (!obj.getClass().isArray()) {
                return obj.toString();
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            return "Couldn't find a correct type for the object";
        }

        /* JADX INFO: renamed from: b */
        public void mo18130b(String str) {
            m18115b(2, null, str);
        }

        /* JADX INFO: renamed from: a */
        public void mo18127a(Object... objArr) {
            m18115b(2, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: a */
        public void mo18126a(Throwable th, String str) {
            m18115b(2, th, str);
        }

        /* JADX INFO: renamed from: a */
        public void mo18125a(Throwable th) {
            m18115b(2, th, null);
        }

        /* JADX INFO: renamed from: c */
        public void mo18134c(String str) {
            m18115b(3, null, str);
        }

        /* JADX INFO: renamed from: b */
        public void mo18132b(Throwable th, String str) {
            m18115b(3, th, str);
        }

        /* JADX INFO: renamed from: a */
        public void mo18123a(Object obj) {
            m18115b(3, null, m18129b(obj));
        }

        /* JADX INFO: renamed from: b */
        public void mo18133b(Object... objArr) {
            m18115b(3, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: b */
        public void mo18131b(Throwable th) {
            m18115b(3, th, null);
        }

        /* JADX INFO: renamed from: d */
        public void mo18138d(String str) {
            m18115b(4, null, str);
        }

        /* JADX INFO: renamed from: c */
        public void mo18137c(Object... objArr) {
            m18115b(4, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: c */
        public void mo18136c(Throwable th, String str) {
            m18115b(4, th, str);
        }

        /* JADX INFO: renamed from: c */
        public void mo18135c(Throwable th) {
            m18115b(4, th, null);
        }

        /* JADX INFO: renamed from: e */
        public void mo18142e(String str) {
            m18115b(5, null, str);
        }

        /* JADX INFO: renamed from: d */
        public void mo18140d(Throwable th, String str) {
            m18115b(5, th, str);
        }

        /* JADX INFO: renamed from: d */
        public void mo18139d(Throwable th) {
            m18115b(5, th, null);
        }

        /* JADX INFO: renamed from: d */
        public void mo18141d(Object... objArr) {
            m18115b(5, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: f */
        public void mo18146f(String str) {
            m18115b(6, null, str);
        }

        /* JADX INFO: renamed from: e */
        public void mo18145e(Object... objArr) {
            m18115b(6, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: e */
        public void mo18144e(Throwable th, String str) {
            m18115b(6, th, str);
        }

        /* JADX INFO: renamed from: e */
        public void mo18143e(Throwable th) {
            m18115b(6, th, null);
        }

        /* JADX INFO: renamed from: g */
        public void mo18150g(String str) {
            m18115b(7, null, str);
        }

        /* JADX INFO: renamed from: f */
        public void mo18149f(Object... objArr) {
            m18115b(7, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: f */
        public void mo18148f(Throwable th, String str) {
            m18115b(7, th, str);
        }

        /* JADX INFO: renamed from: f */
        public void mo18147f(Throwable th) {
            m18115b(7, th, null);
        }

        /* JADX INFO: renamed from: a */
        public void mo18119a(int i, String str) {
            m18115b(i, null, str);
        }

        /* JADX INFO: renamed from: a */
        public void mo18122a(int i, Object... objArr) {
            m18115b(i, null, m18117g(objArr));
        }

        /* JADX INFO: renamed from: a */
        public void mo18121a(int i, Throwable th, String str) {
            m18115b(i, th, str);
        }

        /* JADX INFO: renamed from: a */
        public void mo18120a(int i, Throwable th) {
            m18115b(i, th, null);
        }

        /* JADX INFO: renamed from: a */
        public boolean mo18068a(String str, int i) {
            return m18128a(i);
        }

        /* JADX INFO: renamed from: b */
        private void m18115b(int i, Throwable th, String str) {
            String strMo18071b = mo18071b();
            if (mo18068a(strMo18071b, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str == null) {
                    if (th == null) {
                        return;
                    } else {
                        str = m18116g(th);
                    }
                } else if (th != null) {
                    str = str + "\n" + m18116g(th);
                }
                mo18067a(i, strMo18071b, str, th);
            }
        }

        /* JADX INFO: renamed from: a */
        public String m18118a(String str, Object[] objArr) {
            return String.format(str, objArr);
        }

        /* JADX INFO: renamed from: g */
        private String m18116g(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }
}
