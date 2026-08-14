package com.smartdigimkt.p1383p1;

import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19253q;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.p1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18444d {

    /* JADX INFO: renamed from: j */
    public static volatile C18444d f68184j;

    /* JADX INFO: renamed from: c */
    public String f68187c;

    /* JADX INFO: renamed from: d */
    public File f68188d;

    /* JADX INFO: renamed from: h */
    public String f68192h;

    /* JADX INFO: renamed from: i */
    public String f68193i;

    /* JADX INFO: renamed from: a */
    public final String f68185a = C18444d.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final String f68186b = AbstractC19240d.m78247a("aHR0cHM6Ly9tb3Jlcy5hbnl0aGlua3RlY2guY29tL3RpbmlmeS90YWt1X2FkeF9leHRfcmVzX2pzb24udHh0");

    /* JADX INFO: renamed from: e */
    public boolean f68189e = false;

    /* JADX INFO: renamed from: f */
    public final Object f68190f = new Object();

    /* JADX INFO: renamed from: g */
    public Map f68191g = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C18444d m77410a() {
        if (f68184j == null) {
            synchronized (C18444d.class) {
                try {
                    if (f68184j == null) {
                        f68184j = new C18444d();
                    }
                } finally {
                }
            }
        }
        return f68184j;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77414b() {
        String str;
        if (this.f68189e) {
            return false;
        }
        String str2 = "";
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null && !c19181aM78058a.f70662f) {
            str2 = c19181aM78058a.f70651V;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = this.f68186b;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.equals(this.f68193i, str2)) {
            return false;
        }
        synchronized (this) {
            str = this.f68192h;
        }
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, str2)) {
            this.f68187c = str2;
            return true;
        }
        if (this.f68191g.isEmpty()) {
            this.f68191g = m77415c();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized HashMap m77415c() {
        synchronized (this.f68190f) {
            if (this.f68188d == null) {
                return new HashMap();
            }
            String strM78357c = "";
            try {
                File file = new File(this.f68188d, "adx_optional_res.txt");
                if (file.exists() && file.canRead()) {
                    strM78357c = AbstractC19253q.m78357c(file);
                }
            } catch (Throwable unused) {
            }
            return m77411a(strM78357c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized HashMap m77411a(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77416c(String str) {
        Map map = this.f68191g;
        if (map == null || map.isEmpty()) {
            return false;
        }
        String str2 = (String) this.f68191g.get(str);
        return (TextUtils.isEmpty(str2) || AbstractC19048a0.m77961a().m77462b(new C18480o(3, str2), 0, 0) == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m77412a(HashSet hashSet, String str) {
        String strM77413b = m77413b(str);
        if (TextUtils.isEmpty(strM77413b)) {
            return;
        }
        hashSet.add(strM77413b);
    }

    /* JADX INFO: renamed from: b */
    public final String m77413b(String str) {
        Map map = this.f68191g;
        if (map != null && !map.isEmpty()) {
            return (String) this.f68191g.get(str);
        }
        return "";
    }
}
