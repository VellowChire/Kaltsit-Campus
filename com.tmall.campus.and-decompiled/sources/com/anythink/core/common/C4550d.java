package com.anythink.core.common;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4550d {

    /* JADX INFO: renamed from: a */
    private static final String f11192a = "d";

    /* JADX INFO: renamed from: e */
    private static volatile C4550d f11193e;

    /* JADX INFO: renamed from: b */
    private Context f11194b;

    /* JADX INFO: renamed from: c */
    private final Map<String, C4604ac> f11195c = new ConcurrentHashMap(8);

    /* JADX INFO: renamed from: d */
    private Map<String, String> f11196d;

    /* JADX INFO: renamed from: a */
    public static C4550d m8063a() {
        if (f11193e == null) {
            synchronized (C4550d.class) {
                try {
                    if (f11193e == null) {
                        f11193e = new C4550d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11193e;
    }

    private C4550d() {
    }

    /* JADX INFO: renamed from: a */
    public final void m8066a(String str, C4604ac c4604ac) {
        this.f11195c.put(str, c4604ac);
    }

    /* JADX INFO: renamed from: a */
    public final void m8068a(String str, String str2, String str3) {
        C4652bx c4652bxM8829a;
        C4604ac c4604ac = this.f11195c.get(str);
        if (c4604ac == null || (c4652bxM8829a = c4604ac.m8829a()) == null || !TextUtils.equals(c4652bxM8829a.m9576G(), str3) || !TextUtils.equals(c4604ac.m8833c(), str2)) {
            return;
        }
        c4604ac.m8834d();
        m8069b(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m8070b(String str, String str2, String str3) {
        C4652bx c4652bxM8829a;
        C4604ac c4604ac = this.f11195c.get(str);
        if (c4604ac == null || (c4652bxM8829a = c4604ac.m8829a()) == null || !TextUtils.equals(c4652bxM8829a.m9576G(), str3) || !TextUtils.equals(c4604ac.m8833c(), str2)) {
            return;
        }
        c4604ac.m8835e();
        m8069b(str);
    }

    /* JADX INFO: renamed from: a */
    public final C4604ac m8064a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C4604ac c4604acRemove = this.f11195c.remove(str);
        if (c4604acRemove != null) {
            C5173ad.m14306a(this.f11194b, C4570t.b.f11869o, str);
        }
        return c4604acRemove;
    }

    /* JADX INFO: renamed from: a */
    public final void m8065a(Context context) {
        C4604ac c4604acM8827a;
        this.f11194b = context;
        try {
            Map<String, ?> mapM14313b = C5173ad.m14313b(context, C4570t.b.f11869o);
            if (mapM14313b != null) {
                for (Map.Entry<String, ?> entry : mapM14313b.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if ((value instanceof String) && (c4604acM8827a = C4604ac.m8827a((String) value)) != null) {
                        this.f11195c.put(key, c4604acM8827a);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8069b(String str) {
        try {
            C4604ac c4604ac = this.f11195c.get(str);
            if (c4604ac != null) {
                C5173ad.m14315b(this.f11194b, C4570t.b.f11869o, str, c4604ac.m8839i().toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8067a(String str, String str2) {
        try {
            if (this.f11196d == null) {
                this.f11196d = new ConcurrentHashMap();
            }
            this.f11196d.put(str, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized String m8071c(String str) {
        Map<String, String> map = this.f11196d;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }
}
