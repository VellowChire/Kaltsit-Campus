package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5277p {

    /* JADX INFO: renamed from: a */
    private static final String f18836a = "PlaceStrategySaver";

    /* JADX INFO: renamed from: b */
    private final Context f18837b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap<String, C5273l> f18838c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private final ConcurrentHashMap<String, C5273l> f18839d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private final ConcurrentHashMap<String, C5273l> f18840e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    private final ConcurrentHashMap<String, Integer> f18841f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    private final ConcurrentHashMap<String, Integer> f18842g = new ConcurrentHashMap<>();

    public C5277p(Context context) {
        this.f18837b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m15782a(String str, String str2, C5273l c5273l, final JSONObject jSONObject, int i) {
        final boolean z;
        if (this.f18837b == null || c5273l == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        final String str3 = str + str2;
        if (i == 1) {
            this.f18840e.put(str3, c5273l);
            return;
        }
        if (i == 2) {
            this.f18838c.put(str3, c5273l);
            z = true;
        } else {
            this.f18839d.put(str3, c5273l);
            z = false;
        }
        if (c5273l.m15602D() == 1 || c5273l.m15709bq()) {
            if (C4569s.m8182b().m8240R()) {
                Log.e("anythink", "PreInitNetwork may affect DebuggerMode.It is recommended to disable PreInitNetwork first and then setDebuggerMode.");
                return;
            }
            return;
        }
        C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.e.p.1
            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject2 = jSONObject;
                C5173ad.m14315b(C5277p.this.f18837b, C4570t.b.f11855a, C5277p.m15777b(str3, z), jSONObject2 == null ? "" : jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m15781a(String str, int i) {
        this.f18842g.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m15779a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        int i = this.f18841f.get(sb.toString()) == null ? 2 : 0;
        C5273l c5273lM15780a = m15780a(str, str2, i);
        if (c5273lM15780a == null && i == 2) {
            return m15780a(str, str2, 0);
        }
        return c5273lM15780a == null ? m15780a(str, str2, 2) : c5273lM15780a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15784b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return this.f18841f.get(sb.toString()) == null;
    }

    /* JADX INFO: renamed from: c */
    public final C5273l m15785c(String str, String str2) {
        C5273l c5273lM15780a;
        Integer num = this.f18842g.get(str2);
        int iIntValue = num == null ? 0 : num.intValue();
        return (iIntValue != 1 || (c5273lM15780a = m15780a(str, str2, 0)) == null) ? m15780a(str, str2, iIntValue) : c5273lM15780a;
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m15780a(String str, String str2, int i) {
        ConcurrentHashMap<String, C5273l> concurrentHashMap;
        while (true) {
            String str3 = str + str2;
            if (i == 1) {
                concurrentHashMap = this.f18840e;
            } else if (i == 2) {
                concurrentHashMap = this.f18838c;
            } else {
                concurrentHashMap = this.f18839d;
            }
            C5273l c5273l = concurrentHashMap.get(str3);
            if (c5273l == null) {
                if (i != 1) {
                    boolean z = i == 2;
                    String strM14317c = C5173ad.m14317c(this.f18837b, C4570t.b.f11855a, m15777b(str3, z), "");
                    if (!TextUtils.isEmpty(strM14317c)) {
                        try {
                            C5273l c5273lM15459a = C5273l.m15459a(str2, new JSONObject(strM14317c));
                            if (c5273lM15459a != null) {
                                if (c5273lM15459a.m15387bb() == 1 && !c5273lM15459a.m15704bl()) {
                                    c5273lM15459a.m15390e(1);
                                }
                                c5273lM15459a.m15628a(i);
                                concurrentHashMap.put(str3, c5273lM15459a);
                                return c5273lM15459a;
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        if (!z) {
                            break;
                        }
                        i = 0;
                    }
                } else {
                    return null;
                }
            } else {
                return c5273l;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m15786d(String str, String str2) {
        String str3 = str + str2;
        Integer num = this.f18841f.get(str3);
        if (num == null) {
            this.f18841f.put(str3, 1);
        } else {
            this.f18841f.put(str3, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m15778f(String str, String str2) {
        return m15780a(str, str2, 0) != null;
    }

    /* JADX INFO: renamed from: b */
    public final void m15783b(String str, String str2, int i) {
        String str3 = str + str2;
        if (i == 1) {
            this.f18840e.remove(str3);
            return;
        }
        if (i == 2) {
            this.f18838c.remove(str3);
        }
        if (i == 0) {
            this.f18839d.remove(str3);
        }
        C5173ad.m14306a(this.f18837b, C4570t.b.f11855a, m15777b(str3, i == 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m15777b(String str, boolean z) {
        return str + "_" + (z ? C4570t.a.f11842n : C4570t.a.f11841m);
    }

    /* JADX INFO: renamed from: e */
    public final int m15787e(String str, String str2) {
        String str3 = str + str2;
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.f18841f;
        Integer num = concurrentHashMap != null ? concurrentHashMap.get(str3) : null;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }
}
