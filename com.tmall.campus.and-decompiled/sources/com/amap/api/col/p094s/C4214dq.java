package com.amap.api.col.p094s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.dq */
/* JADX INFO: compiled from: HttpLimitUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4214dq {

    /* JADX INFO: renamed from: a */
    public static volatile ConcurrentHashMap<String, c> f8767a = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: b */
    public static volatile List<String> f8768b = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: c */
    public static volatile ConcurrentHashMap<String, b> f8769c = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: d */
    public static Random f8770d = new Random();

    /* JADX INFO: renamed from: e */
    public static ConcurrentHashMap<String, String> f8771e = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f */
    public static List<C4224ea> f8772f = Collections.synchronizedList(new ArrayList(16));

    /* JADX INFO: renamed from: a */
    public static synchronized void m6431a(C4173cc c4173cc, JSONObject jSONObject) {
        if (c4173cc == null) {
            return;
        }
        try {
            String strM6130b = c4173cc.m6130b();
            if (TextUtils.isEmpty(strM6130b)) {
                return;
            }
            if (jSONObject == null) {
                m6433a(strM6130b);
            }
            if (!C4162bs.m5948a(jSONObject.optString("able", null), false)) {
                m6433a(strM6130b);
            } else {
                C4201dd.m6340a(C4162bs.f8336c, "Yb3Blbl9odHRwX2NvbnRyb2w", strM6130b, jSONObject.toString());
                m6436a(strM6130b, jSONObject);
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "par");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6436a(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            m6432a(cVar, jSONObject);
            m6446b(cVar, jSONObject);
            if (cVar.f8779b == null && cVar.f8778a == null) {
                m6433a(str);
            } else {
                m6434a(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m6429a(String str, String str2) throws C4160bq {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = C4162bs.f8336c;
                        try {
                            if (f8768b == null) {
                                f8768b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !f8768b.contains(str2)) {
                                f8768b.add(str2);
                                String strM6339a = C4201dd.m6339a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strM6339a)) {
                                    m6436a(str2, new JSONObject(strM6339a));
                                }
                            }
                        } catch (Throwable th) {
                            C4194cx.m6297a(th, "hlUtil", "llhl");
                        }
                        if (f8767a != null && f8767a.size() > 0) {
                            if (!f8767a.containsKey(str2)) {
                                return str;
                            }
                            c cVar = f8767a.get(str2);
                            if (cVar == null) {
                                return str;
                            }
                            if (m6441a(str, cVar, str2)) {
                                throw new C4160bq("服务QPS超限");
                            }
                            return m6444b(str, cVar, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (C4160bq e) {
                    throw e;
                }
            } catch (Throwable th2) {
                C4194cx.m6297a(th2, "hlUtil", "pcr");
                return str;
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dq$b */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C4219dv f8776a;

        /* JADX INFO: renamed from: b */
        public long f8777b;

        public b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6437a(URL url, C4219dv c4219dv) {
        List<String> list;
        try {
            if (f8769c == null) {
                f8769c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = c4219dv.f8875b;
            if (map != null && map.containsKey("nb") && (list = c4219dv.f8875b.get("nb")) != null && list.size() > 0) {
                byte b2 = 0;
                String[] strArrSplit = list.get(0).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                long j = Integer.parseInt(strArrSplit[1]);
                b bVar = new b(b2);
                bVar.f8776a = c4219dv;
                if (j <= 0) {
                    j = 30;
                }
                bVar.f8777b = SystemClock.elapsedRealtime() + (j * 1000);
                if (i == 1) {
                    f8769c.put("app", bVar);
                } else {
                    if (i != 2 || url == null) {
                        return;
                    }
                    f8769c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4219dv m6443b(String str, String str2) {
        Uri uri;
        if (f8769c == null) {
            return null;
        }
        if (f8769c.containsKey("app")) {
            b bVar = f8769c.get("app");
            if (SystemClock.elapsedRealtime() > bVar.f8777b) {
                f8769c.remove("app");
            } else {
                C4219dv c4219dv = bVar.f8776a;
                if (c4219dv != null) {
                    c4219dv.f8878e = false;
                }
                m6439a(true, str2, str, 1);
                return c4219dv;
            }
        } else if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            String path = uri.getPath();
            if (f8769c.containsKey(path)) {
                b bVar2 = f8769c.get(path);
                if (SystemClock.elapsedRealtime() <= bVar2.f8777b) {
                    C4219dv c4219dv2 = bVar2.f8776a;
                    if (c4219dv2 != null) {
                        c4219dv2.f8878e = false;
                    }
                    m6439a(true, str2, str, 2);
                    return c4219dv2;
                }
                f8769c.remove(path);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m6434a(String str, c cVar) {
        try {
            if (f8767a == null) {
                f8767a = new ConcurrentHashMap<>(8);
            }
            f8767a.put(str, cVar);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "ucr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6432a(c cVar, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AtomString.ATOM_EXT_block);
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            HashMap map = new HashMap(8);
            byte b2 = 0;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("api");
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!strOptString.startsWith("/")) {
                            strOptString = "/".concat(strOptString);
                        }
                        if (strOptString.endsWith("/")) {
                            strOptString = strOptString.substring(0, strOptString.length() - 1);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 != null) {
                                a aVar = new a(b2);
                                aVar.f8773a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.f8774b = jSONObjectOptJSONObject2.optInt("duration");
                                aVar.f8775c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.f8778a = map;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "pbr");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6446b(c cVar, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domainMap");
            if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
                return;
            }
            HashMap map = new HashMap(8);
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayNames.optString(i);
                map.put(strOptString, jSONObjectOptJSONObject.optString(strOptString));
            }
            cVar.f8779b = map;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "pdr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6433a(String str) {
        try {
            if (f8767a.containsKey(str)) {
                f8767a.remove(str);
            }
            SharedPreferences.Editor editorM6338a = C4201dd.m6338a(C4162bs.f8336c, "Yb3Blbl9odHRwX2NvbnRyb2w");
            C4201dd.m6342a(editorM6338a, str);
            C4201dd.m6341a(editorM6338a);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "rc");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dq$c */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public Map<String, List<a>> f8778a;

        /* JADX INFO: renamed from: b */
        public Map<String, String> f8779b;

        public c() {
            this.f8778a = new HashMap(8);
            this.f8779b = new HashMap(8);
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f8778a.equals(cVar.f8778a) && this.f8779b.equals(cVar.f8779b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.f8778a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.f8779b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dq$a */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f8773a;

        /* JADX INFO: renamed from: b */
        public int f8774b;

        /* JADX INFO: renamed from: c */
        public double f8775c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6441a(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.f8778a;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey(AtomString.ATOM__star_)) {
                Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (m6442a(it.next().getValue())) {
                        m6439a(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && m6442a(map.get(path))) {
                    m6439a(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6442a(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (m6440a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6440a(a aVar) {
        if (aVar == null || aVar.f8775c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.f8773a) && aVar.f8774b > 0) {
            long timeInMillis = jCurrentTimeMillis - C4174cd.m6155a(aVar.f8773a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.f8774b * 1000) {
                if (aVar.f8775c == 0.0d) {
                    return true;
                }
                if (f8770d == null) {
                    f8770d = new Random();
                }
                f8770d.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                if (f8770d.nextDouble() > aVar.f8775c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m6444b(String str, c cVar, String str2) {
        try {
            Map<String, String> map = cVar.f8779b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (!map.containsKey(authority)) {
                    return str;
                }
                String str3 = map.get(authority);
                str = uri.buildUpon().authority(str3).toString();
                m6435a(str2, authority, str3);
                return str;
            }
            return str;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "hlUtil", "pdr");
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6438a(boolean z, String str) {
        try {
            Context context = C4162bs.f8336c;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    jSONObject.put("type", C4183cm.f8605g);
                } else {
                    jSONObject.put("type", C4183cm.f8604f);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", C4183cm.m6234a(str));
                String string = jSONObject.toString();
                C4224ea c4224ea = new C4224ea(context, "core", "2.0", "O005");
                c4224ea.m6531a(string);
                C4225eb.m6537a(c4224ea, context);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6435a(String str, String str2, String str3) {
        try {
            Context context = C4162bs.f8336c;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (f8771e == null) {
                    f8771e = new ConcurrentHashMap<>(8);
                }
                synchronized (f8771e) {
                    try {
                        if (f8771e.containsKey(str2)) {
                            return;
                        }
                        f8771e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("type", C4183cm.f8608j);
                        jSONObject.put("name", str);
                        jSONObject.put("version", C4183cm.m6234a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        C4224ea c4224ea = new C4224ea(context, "core", "2.0", "O005");
                        c4224ea.m6531a(string);
                        C4225eb.m6537a(c4224ea, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6439a(boolean z, String str, String str2, int i) {
        try {
            Context context = C4162bs.f8336c;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strM6234a = C4183cm.m6234a(str);
                if (z) {
                    jSONObject.put("type", C4183cm.f8607i);
                } else {
                    jSONObject.put("type", C4183cm.f8606h);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", strM6234a);
                jSONObject.put(ContentProviderManager.PROVIDER_URI, Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                C4224ea c4224ea = new C4224ea(context, "core", "2.0", "O005");
                c4224ea.m6531a(string);
                if (f8772f == null) {
                    f8772f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f8772f) {
                    try {
                        f8772f.add(c4224ea);
                        if (f8772f.size() >= 15) {
                            m6430a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6430a() {
        try {
            Context context = C4162bs.f8336c;
            if (context == null) {
                return;
            }
            C4225eb.m6538a(m6445b(), context);
        } catch (Throwable unused) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:12:0x001f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: b */
    public static java.util.List<com.amap.api.col.p094s.C4224ea> m6445b() {
        /*
            r0 = 0
            java.util.List<com.amap.api.col.s.ea> r1 = com.amap.api.col.p094s.C4214dq.f8772f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List<com.amap.api.col.s.ea> r2 = com.amap.api.col.p094s.C4214dq.f8772f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List<com.amap.api.col.s.ea> r0 = com.amap.api.col.p094s.C4214dq.f8772f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List<com.amap.api.col.s.ea> r0 = com.amap.api.col.p094s.C4214dq.f8772f     // Catch: java.lang.Throwable -> L1f
            r0.clear()     // Catch: java.lang.Throwable -> L1f
            r0 = r2
            goto L26
        L1f:
            r0 = move-exception
            goto L28
        L21:
            r2 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
            goto L28
        L26:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            goto L2b
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L2a
        L2a:
            r0 = r2
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p094s.C4214dq.m6445b():java.util.List");
    }
}
