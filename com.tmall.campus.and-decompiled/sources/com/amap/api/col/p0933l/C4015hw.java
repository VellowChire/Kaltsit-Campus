package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.hw */
/* JADX INFO: compiled from: HttpLimitUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4015hw {

    /* JADX INFO: renamed from: a */
    public static volatile ConcurrentHashMap<String, c> f7262a = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: b */
    public static volatile List<String> f7263b = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: c */
    public static volatile ConcurrentHashMap<String, b> f7264c = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: d */
    public static Random f7265d = new Random();

    /* JADX INFO: renamed from: e */
    public static ConcurrentHashMap<String, String> f7266e = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f */
    public static List<C4028ii> f7267f = Collections.synchronizedList(new ArrayList(16));

    /* JADX INFO: renamed from: a */
    public static synchronized void m4986a(C3956fr c3956fr, JSONObject jSONObject) {
        if (c3956fr == null) {
            return;
        }
        try {
            String strM4505a = c3956fr.m4505a();
            if (TextUtils.isEmpty(strM4505a)) {
                return;
            }
            if (jSONObject == null) {
                m4988a(strM4505a);
            }
            if (!C3946fh.m4319a(jSONObject.optString("able", null), false)) {
                m4988a(strM4505a);
            } else {
                C4001hi.m4890a(C3946fh.f6696c, "Yb3Blbl9odHRwX2NvbnRyb2w", strM4505a, jSONObject.toString());
                m4991a(strM4505a, jSONObject);
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "par");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4991a(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            m4987a(cVar, jSONObject);
            m5001b(cVar, jSONObject);
            if (cVar.f7274b == null && cVar.f7273a == null) {
                m4988a(str);
            } else {
                m4989a(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m4984a(String str, String str2) throws C3944ff {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = C3946fh.f6696c;
                        try {
                            if (f7263b == null) {
                                f7263b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !f7263b.contains(str2)) {
                                f7263b.add(str2);
                                String strM4889a = C4001hi.m4889a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strM4889a)) {
                                    m4991a(str2, new JSONObject(strM4889a));
                                }
                            }
                        } catch (Throwable th) {
                            C3984gs.m4765a(th, "hlUtil", "llhl");
                        }
                        if (f7262a != null && f7262a.size() > 0) {
                            if (!f7262a.containsKey(str2)) {
                                return str;
                            }
                            c cVar = f7262a.get(str2);
                            if (cVar == null) {
                                return str;
                            }
                            if (m4996a(str, cVar, str2)) {
                                throw new C3944ff("服务QPS超限");
                            }
                            return m4999b(str, cVar, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (C3944ff e) {
                    throw e;
                }
            } catch (Throwable th2) {
                C3984gs.m4765a(th2, "hlUtil", "pcr");
                return str;
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hw$b */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C4021ib f7271a;

        /* JADX INFO: renamed from: b */
        public long f7272b;

        public b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4992a(URL url, C4021ib c4021ib) {
        List<String> list;
        try {
            if (f7264c == null) {
                f7264c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = c4021ib.f7382b;
            if (map != null && map.containsKey("nb") && (list = c4021ib.f7382b.get("nb")) != null && list.size() > 0) {
                byte b2 = 0;
                String[] strArrSplit = list.get(0).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                long j = Integer.parseInt(strArrSplit[1]);
                b bVar = new b(b2);
                bVar.f7271a = c4021ib;
                if (j <= 0) {
                    j = 30;
                }
                bVar.f7272b = SystemClock.elapsedRealtime() + (j * 1000);
                if (i == 1) {
                    f7264c.put("app", bVar);
                } else {
                    if (i != 2 || url == null) {
                        return;
                    }
                    f7264c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4021ib m4998b(String str, String str2) {
        Uri uri;
        if (f7264c == null) {
            return null;
        }
        if (f7264c.containsKey("app")) {
            b bVar = f7264c.get("app");
            if (SystemClock.elapsedRealtime() > bVar.f7272b) {
                f7264c.remove("app");
            } else {
                C4021ib c4021ib = bVar.f7271a;
                if (c4021ib != null) {
                    c4021ib.f7385e = false;
                }
                m4994a(true, str2, str, 1);
                return c4021ib;
            }
        } else if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            String path = uri.getPath();
            if (f7264c.containsKey(path)) {
                b bVar2 = f7264c.get(path);
                if (SystemClock.elapsedRealtime() <= bVar2.f7272b) {
                    C4021ib c4021ib2 = bVar2.f7271a;
                    if (c4021ib2 != null) {
                        c4021ib2.f7385e = false;
                    }
                    m4994a(true, str2, str, 2);
                    return c4021ib2;
                }
                f7264c.remove(path);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m4989a(String str, c cVar) {
        try {
            if (f7262a == null) {
                f7262a = new ConcurrentHashMap<>(8);
            }
            f7262a.put(str, cVar);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "ucr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4987a(c cVar, JSONObject jSONObject) {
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
                                aVar.f7268a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.f7269b = jSONObjectOptJSONObject2.optInt("duration");
                                aVar.f7270c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.f7273a = map;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "pbr");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5001b(c cVar, JSONObject jSONObject) {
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
            cVar.f7274b = map;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "pdr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4988a(String str) {
        try {
            if (f7262a.containsKey(str)) {
                f7262a.remove(str);
            }
            SharedPreferences.Editor editorM4888a = C4001hi.m4888a(C3946fh.f6696c, "Yb3Blbl9odHRwX2NvbnRyb2w");
            C4001hi.m4892a(editorM4888a, str);
            C4001hi.m4891a(editorM4888a);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "rc");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hw$c */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public Map<String, List<a>> f7273a;

        /* JADX INFO: renamed from: b */
        public Map<String, String> f7274b;

        public c() {
            this.f7273a = new HashMap(8);
            this.f7274b = new HashMap(8);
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
                if (this.f7273a.equals(cVar.f7273a) && this.f7274b.equals(cVar.f7274b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.f7273a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.f7274b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hw$a */
    /* JADX INFO: compiled from: HttpLimitUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f7268a;

        /* JADX INFO: renamed from: b */
        public int f7269b;

        /* JADX INFO: renamed from: c */
        public double f7270c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4996a(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.f7273a;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey(AtomString.ATOM__star_)) {
                Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (m4997a(it.next().getValue())) {
                        m4994a(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && m4997a(map.get(path))) {
                    m4994a(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4997a(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (m4995a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4995a(a aVar) {
        if (aVar == null || aVar.f7270c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.f7268a) && aVar.f7269b > 0) {
            long timeInMillis = jCurrentTimeMillis - C3957fs.m4530a(aVar.f7268a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.f7269b * 1000) {
                if (aVar.f7270c == 0.0d) {
                    return true;
                }
                if (f7265d == null) {
                    f7265d = new Random();
                }
                f7265d.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                if (f7265d.nextDouble() > aVar.f7270c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m4999b(String str, c cVar, String str2) {
        try {
            Map<String, String> map = cVar.f7274b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (!map.containsKey(authority)) {
                    return str;
                }
                String str3 = map.get(authority);
                str = uri.buildUpon().authority(str3).toString();
                m4990a(str2, authority, str3);
                return str;
            }
            return str;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "hlUtil", "pdr");
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4993a(boolean z, String str) {
        try {
            Context context = C3946fh.f6696c;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    jSONObject.put("type", C3972gg.f7031g);
                } else {
                    jSONObject.put("type", C3972gg.f7030f);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", C3972gg.m4701a(str));
                String string = jSONObject.toString();
                C4028ii c4028ii = new C4028ii(context, "core", "2.0", "O005");
                c4028ii.m5087a(string);
                C4029ij.m5093a(c4028ii, context);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4990a(String str, String str2, String str3) {
        try {
            Context context = C3946fh.f6696c;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (f7266e == null) {
                    f7266e = new ConcurrentHashMap<>(8);
                }
                synchronized (f7266e) {
                    try {
                        if (f7266e.containsKey(str2)) {
                            return;
                        }
                        f7266e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("type", C3972gg.f7034j);
                        jSONObject.put("name", str);
                        jSONObject.put("version", C3972gg.m4701a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        C4028ii c4028ii = new C4028ii(context, "core", "2.0", "O005");
                        c4028ii.m5087a(string);
                        C4029ij.m5093a(c4028ii, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4994a(boolean z, String str, String str2, int i) {
        try {
            Context context = C3946fh.f6696c;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strM4701a = C3972gg.m4701a(str);
                if (z) {
                    jSONObject.put("type", C3972gg.f7033i);
                } else {
                    jSONObject.put("type", C3972gg.f7032h);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", strM4701a);
                jSONObject.put(ContentProviderManager.PROVIDER_URI, Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                C4028ii c4028ii = new C4028ii(context, "core", "2.0", "O005");
                c4028ii.m5087a(string);
                if (f7267f == null) {
                    f7267f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f7267f) {
                    try {
                        f7267f.add(c4028ii);
                        if (f7267f.size() >= 15) {
                            m4985a();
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
    public static void m4985a() {
        try {
            Context context = C3946fh.f6696c;
            if (context == null) {
                return;
            }
            C4029ij.m5094a(m5000b(), context);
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
    public static java.util.List<com.amap.api.col.p0933l.C4028ii> m5000b() {
        /*
            r0 = 0
            java.util.List<com.amap.api.col.3l.ii> r1 = com.amap.api.col.p0933l.C4015hw.f7267f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List<com.amap.api.col.3l.ii> r2 = com.amap.api.col.p0933l.C4015hw.f7267f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List<com.amap.api.col.3l.ii> r0 = com.amap.api.col.p0933l.C4015hw.f7267f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List<com.amap.api.col.3l.ii> r0 = com.amap.api.col.p0933l.C4015hw.f7267f     // Catch: java.lang.Throwable -> L1f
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
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0933l.C4015hw.m5000b():java.util.List");
    }
}
