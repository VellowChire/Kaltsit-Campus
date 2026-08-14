package com.byazt.nqo;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.nqo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 16})
public final class C9206vf {

    /* JADX INFO: renamed from: a */
    public static volatile long f40982a;

    /* JADX INFO: renamed from: dt */
    public static final Map<String, a<JSONArray>> f40983dt;

    /* JADX INFO: renamed from: t */
    public static final Map<String, a<vf>> f40984t;

    /* JADX INFO: renamed from: vf */
    public static volatile long f40985vf;

    static {
        int i = 16;
        float f = 0.75f;
        boolean z = false;
        f40984t = Collections.synchronizedMap(new LinkedHashMap<String, a<vf>>(i, f, z) { // from class: com.byazt.nqo.vf.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, a<vf>> entry) {
                return size() > 256;
            }
        });
        f40983dt = Collections.synchronizedMap(new LinkedHashMap<String, a<JSONArray>>(i, f, z) { // from class: com.byazt.nqo.vf.2
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, a<JSONArray>> entry) {
                return size() > 256;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m43416vf(String str, vf vfVar) {
        if (str == null || vfVar == null) {
            return;
        }
        f40984t.put(str, new a<>(vfVar, m43414vf()));
        m43411a();
    }

    /* JADX INFO: renamed from: vf */
    public static vf m43415vf(String str) {
        a<vf> aVarRemove;
        if (str == null || (aVarRemove = f40984t.remove(str)) == null || m43420vf(aVarRemove.f40986a, 300000L)) {
            return null;
        }
        return aVarRemove.f40987vf;
    }

    /* JADX INFO: renamed from: a */
    public static vf m43410a(String str) {
        Map<String, a<vf>> map;
        a<vf> aVar;
        if (str == null || (aVar = (map = f40984t).get(str)) == null) {
            return null;
        }
        if (m43420vf(aVar.f40986a, 300000L)) {
            map.remove(str);
            return null;
        }
        return aVar.f40987vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43418vf(String str, JSONArray jSONArray, String str2) {
        if (str == null) {
            return;
        }
        Map<String, a<vf>> map = f40984t;
        synchronized (map) {
            try {
                a<vf> aVar = map.get(str);
                if (aVar == null) {
                    return;
                }
                if (m43420vf(aVar.f40986a, 300000L)) {
                    map.remove(str);
                    return;
                }
                vf vfVar = aVar.f40987vf;
                if (vfVar == null) {
                    return;
                }
                vfVar.f40990i = jSONArray;
                if (TextUtils.isEmpty(str2)) {
                    str2 = TextNode.PADDING_TEXT;
                }
                vfVar.f40994w = str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43417vf(String str, JSONArray jSONArray) {
        if (str == null || jSONArray == null) {
            return;
        }
        f40983dt.put(str, new a<>(jSONArray, m43414vf()));
        m43413t();
    }

    /* JADX INFO: renamed from: t */
    public static JSONArray m43412t(String str) {
        a<JSONArray> aVarRemove;
        if (str == null || (aVarRemove = f40983dt.remove(str)) == null || m43420vf(aVarRemove.f40986a, 600000L)) {
            return null;
        }
        return aVarRemove.f40987vf;
    }

    /* JADX INFO: renamed from: vf */
    private static long m43414vf() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43420vf(long j, long j2) {
        return j2 > 0 && m43414vf() - j >= j2;
    }

    /* JADX INFO: renamed from: a */
    private static void m43411a() {
        long jM43414vf = m43414vf();
        if (jM43414vf - f40985vf < 30000) {
            return;
        }
        f40985vf = jM43414vf;
        m43419vf(f40984t, 300000L, jM43414vf);
    }

    /* JADX INFO: renamed from: t */
    private static void m43413t() {
        long jM43414vf = m43414vf();
        if (jM43414vf - f40982a < 30000) {
            return;
        }
        f40982a = jM43414vf;
        m43419vf(f40983dt, 600000L, jM43414vf);
    }

    /* JADX INFO: renamed from: vf */
    private static <T> void m43419vf(Map<String, a<T>> map, long j, long j2) {
        if (j <= 0) {
            return;
        }
        synchronized (map) {
            try {
                Iterator<Map.Entry<String, a<T>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    a<T> value = it.next().getValue();
                    if (value == null || j2 - value.f40986a >= j) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.nqo.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final long f40986a;

        /* JADX INFO: renamed from: vf */
        public final T f40987vf;

        public a(T t, long j) {
            this.f40987vf = t;
            this.f40986a = j;
        }
    }

    /* JADX INFO: renamed from: com.byazt.nqo.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 303})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public final String f40988a;

        /* JADX INFO: renamed from: dt */
        public final Boolean f40989dt;

        /* JADX INFO: renamed from: i */
        public JSONArray f40990i;

        /* JADX INFO: renamed from: mj */
        public final String f40991mj;

        /* JADX INFO: renamed from: t */
        public final String f40992t;

        /* JADX INFO: renamed from: vf */
        public final String f40993vf;

        /* JADX INFO: renamed from: w */
        public String f40994w;

        public vf(String str, String str2, String str3, Boolean bool, JSONArray jSONArray, String str4, String str5) {
            this.f40993vf = TextUtils.isEmpty(str) ? TextNode.PADDING_TEXT : str;
            this.f40988a = TextUtils.isEmpty(str2) ? TextNode.PADDING_TEXT : str2;
            this.f40992t = TextUtils.isEmpty(str3) ? TextNode.PADDING_TEXT : str3;
            this.f40989dt = bool;
            this.f40990i = jSONArray;
            this.f40994w = TextUtils.isEmpty(str4) ? TextNode.PADDING_TEXT : str4;
            this.f40991mj = TextUtils.isEmpty(str5) ? TextNode.PADDING_TEXT : str5;
        }
    }
}
