package com.alipay.sdk.p048m.p069k;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p081q.C3762d;
import com.alipay.sdk.p048m.p081q.C3763e;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3782j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.alipay.sdk.m.k.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3718a {

    /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final String f5082a = "RecordPref";

        /* JADX INFO: renamed from: b */
        public static final String f5083b = "alipay_cashier_statistic_record";

        /* JADX INFO: renamed from: a */
        public static synchronized String m2609a(Context context, String str, String str2) {
            try {
                C3777e.m2957b(f5082a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C25881a c25881aM2608a = m2608a(context);
                    if (c25881aM2608a.f5084a.size() > 20) {
                        c25881aM2608a.f5084a.clear();
                    }
                    c25881aM2608a.f5084a.put(str2, str);
                    m2610a(context, c25881aM2608a);
                    return str2;
                }
                return null;
            } finally {
            }
        }

        /* JADX INFO: renamed from: b */
        public static synchronized String m2611b(Context context) {
            C3777e.m2957b(f5082a, "stat peek");
            if (context == null) {
                return null;
            }
            C25881a c25881aM2608a = m2608a(context);
            if (c25881aM2608a.f5084a.isEmpty()) {
                return null;
            }
            try {
                return c25881aM2608a.f5084a.entrySet().iterator().next().getValue();
            } catch (Throwable th) {
                C3777e.m2955a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$a$a, reason: collision with other inner class name */
        public static final class C25881a {

            /* JADX INFO: renamed from: a */
            public final LinkedHashMap<String, String> f5084a = new LinkedHashMap<>();

            public C25881a() {
            }

            /* JADX INFO: renamed from: a */
            public String m2612a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f5084a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                    return new JSONArray().toString();
                }
            }

            public C25881a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f5084a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static synchronized int m2607a(Context context, String str) {
            C3777e.m2957b(f5082a, "stat remove " + str);
            if (context != null && !TextUtils.isEmpty(str)) {
                C25881a c25881aM2608a = m2608a(context);
                if (c25881aM2608a.f5084a.isEmpty()) {
                    return 0;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : c25881aM2608a.f5084a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        c25881aM2608a.f5084a.remove((String) it.next());
                    }
                    m2610a(context, c25881aM2608a);
                    return arrayList.size();
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                    int size = c25881aM2608a.f5084a.size();
                    m2610a(context, new C25881a());
                    return size;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public static synchronized C25881a m2608a(Context context) {
            try {
                String strM2982a = C3782j.m2982a(null, context, f5083b, null);
                if (TextUtils.isEmpty(strM2982a)) {
                    return new C25881a();
                }
                return new C25881a(strM2982a);
            } catch (Throwable th) {
                C3777e.m2955a(th);
                return new C25881a();
            }
        }

        /* JADX INFO: renamed from: a */
        public static synchronized void m2610a(Context context, C25881a c25881a) {
            if (c25881a == null) {
                try {
                    c25881a = new C25881a();
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                }
            }
            C3782j.m2985b(null, context, f5083b, c25881a.m2612a());
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$b */
    public static final class b {

        /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$b$a */
        public static class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f5085a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f5086b;

            public a(String str, Context context) {
                this.f5085a = str;
                this.f5086b = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.f5085a) || b.m2617b(this.f5086b, this.f5085a)) {
                    for (int i = 0; i < 4; i++) {
                        String strM2611b = a.m2611b(this.f5086b);
                        if (TextUtils.isEmpty(strM2611b) || !b.m2617b(this.f5086b, strM2611b)) {
                            return;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static synchronized boolean m2617b(Context context, String str) {
            try {
                C3777e.m2957b(C3721a.f5176A, "stat sub " + str);
                try {
                    if ((C3731a.m2683z().m2691e() ? new C3762d() : new C3763e()).mo2814a((C3770a) null, context, str) == null) {
                        return false;
                    }
                    a.m2607a(context, str);
                    return true;
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: a */
        public static synchronized void m2614a(Context context, C3719b c3719b, String str, String str2) {
            if (context == null || c3719b == null || str == null) {
                return;
            }
            m2615a(context, c3719b.m2636a(str), str2);
        }

        /* JADX INFO: renamed from: a */
        public static synchronized void m2613a(Context context) {
            m2615a(context, null, null);
        }

        /* JADX INFO: renamed from: a */
        public static synchronized void m2615a(Context context, String str, String str2) {
            if (context == null) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    a.m2609a(context, str, str2);
                }
                new Thread(new a(str, context)).start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final String f5087a = "alipay_cashier_ap_seq_v";

        /* JADX INFO: renamed from: a */
        public static synchronized long m2618a(Context context) {
            return d.m2619a(context, f5087a);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$d */
    public static final class d {
        /* JADX INFO: renamed from: a */
        public static synchronized long m2619a(Context context, String str) {
            long j;
            String strM2982a;
            try {
                strM2982a = C3782j.m2982a(null, context, str, null);
            } catch (Throwable unused) {
            }
            j = (!TextUtils.isEmpty(strM2982a) ? Long.parseLong(strM2982a) : 0L) + 1;
            try {
                C3782j.m2985b(null, context, str, Long.toString(j));
            } catch (Throwable unused2) {
            }
            return j;
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.k.a$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final String f5088a = "alipay_cashier_statistic_v";

        /* JADX INFO: renamed from: a */
        public static synchronized long m2620a(Context context) {
            return d.m2619a(context, f5088a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2599a(Context context, C3770a c3770a, String str, String str2) {
        if (context == null || c3770a == null) {
            return;
        }
        try {
            a.m2609a(context, c3770a.f5536l.m2636a(str), str2);
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m2605b(Context context, C3770a c3770a, String str, String str2) {
        if (context == null || c3770a == null) {
            return;
        }
        b.m2614a(context, c3770a.f5536l, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m2606b(C3770a c3770a, String str, String str2, String str3) {
        if (c3770a == null) {
            return;
        }
        c3770a.f5536l.m2641b(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2598a(Context context) {
        b.m2613a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m2604a(C3770a c3770a, String str, Throwable th) {
        if (c3770a == null || th == null) {
            return;
        }
        c3770a.f5536l.m2639a(str, th.getClass().getSimpleName(), th);
    }

    /* JADX INFO: renamed from: a */
    public static void m2603a(C3770a c3770a, String str, String str2, Throwable th, String str3) {
        if (c3770a == null) {
            return;
        }
        c3770a.f5536l.m2640a(str, str2, th, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m2602a(C3770a c3770a, String str, String str2, Throwable th) {
        if (c3770a == null) {
            return;
        }
        c3770a.f5536l.m2639a(str, str2, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m2601a(C3770a c3770a, String str, String str2, String str3) {
        if (c3770a == null) {
            return;
        }
        c3770a.f5536l.m2638a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m2600a(C3770a c3770a, String str, String str2) {
        if (c3770a == null) {
            return;
        }
        c3770a.f5536l.m2637a(str, str2);
    }
}
