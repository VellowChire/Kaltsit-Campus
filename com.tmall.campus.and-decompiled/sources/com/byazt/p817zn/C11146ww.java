package com.byazt.p817zn;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p610qo.C9628w;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.ww */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 30})
public final class C11146ww {

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f51136a = new AtomicBoolean(true);

    /* JADX INFO: renamed from: vf */
    public static volatile Map<String, Boolean> f51137vf = new ConcurrentHashMap();

    private C11146ww() {
    }

    /* JADX INFO: renamed from: com.byazt.zn.ww$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 1327})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public static final InterfaceSharedPreferencesC9951i f51138vf = C9628w.getKVStore("tt_scheme_check_list_cache");
    }

    /* JADX INFO: renamed from: vf */
    public static void m54686vf(String str, Boolean bool) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (bool == null) {
            string = "";
        } else {
            try {
                string = bool.toString();
            } catch (Throwable unused) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", string);
        jSONObject.put("time", System.currentTimeMillis());
        vf.f51138vf.put(str, jSONObject.toString());
        f51136a.set(true);
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Boolean> m54684vf(long j) {
        try {
            if (f51136a.get()) {
                synchronized (C11146ww.class) {
                    try {
                        if (f51136a.get()) {
                            Map<String, Boolean> mapM54680a = m54680a(j);
                            f51136a.set(false);
                            return mapM54680a;
                        }
                    } finally {
                    }
                }
            }
            return new HashMap(f51137vf);
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Boolean> m54680a(long j) {
        HashMap map = new HashMap();
        try {
            Map all = vf.f51138vf.getAll();
            if (all != null && !all.isEmpty()) {
                for (Map.Entry entry : all.entrySet()) {
                    JSONObject jSONObject = new JSONObject(entry.getValue().toString());
                    long jCurrentTimeMillis = System.currentTimeMillis() - jSONObject.getLong("time");
                    String str = (String) entry.getKey();
                    if (jCurrentTimeMillis > 259200000) {
                        m54685vf(str);
                    } else if (jCurrentTimeMillis <= j) {
                        map.put(str, Boolean.valueOf(Boolean.parseBoolean(jSONObject.get("value").toString())));
                    }
                }
                if (f51137vf == null) {
                    f51137vf = new ConcurrentHashMap();
                } else {
                    f51137vf.clear();
                }
                f51137vf.putAll(map);
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static Boolean m54682vf(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectM54681a = m54681a(str);
            if (jSONObjectM54681a == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectM54681a.getLong("time") <= j) {
                return Boolean.valueOf(Boolean.parseBoolean(jSONObjectM54681a.getString("value")));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m54685vf(String str) {
        vf.f51138vf.remove(str);
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m54681a(String str) {
        String str2 = vf.f51138vf.get(str, "");
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return new JSONObject(str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m54683vf(Uri uri) {
        if (uri == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getScheme());
        sb.append("://");
        sb.append(uri.getHost());
        int port = uri.getPort();
        if (port > 0) {
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(port);
        }
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            sb.append(path);
        }
        return sb.toString();
    }
}
