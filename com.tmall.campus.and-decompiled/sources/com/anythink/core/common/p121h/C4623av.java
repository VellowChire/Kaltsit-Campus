package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.av */
/* JADX INFO: loaded from: classes2.dex */
public final class C4623av {

    /* JADX INFO: renamed from: a */
    private final List<a> f12626a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final List<a> m9107a() {
        return this.f12626a;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h.av$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final String f12627a;

        /* JADX INFO: renamed from: b */
        private final long f12628b;

        /* JADX INFO: renamed from: c */
        private Map<String, Long> f12629c;

        public a(String str, long j) {
            this.f12627a = str;
            this.f12628b = j;
        }

        /* JADX INFO: renamed from: a */
        public final String m9108a() {
            return this.f12627a;
        }

        /* JADX INFO: renamed from: b */
        public final long m9110b() {
            return this.f12628b;
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, Long> m9111c() {
            return this.f12629c;
        }

        /* JADX INFO: renamed from: a */
        public final void m9109a(Map<String, Long> map) {
            this.f12629c = map;
        }

        public final String toString() {
            return "{errorCode='" + this.f12627a + DinamicTokenizer.TokenSQ + ", errorCodeInterval=" + this.f12628b + ", msgMap=" + this.f12629c + DinamicTokenizer.TokenRBR;
        }
    }

    public C4623av(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                            a aVar = new a(next, jSONObjectOptJSONObject.optLong("c_t", 0L));
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("msg");
                                if (jSONObjectOptJSONObject2 != null) {
                                    HashMap map = new HashMap();
                                    Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                    while (itKeys2.hasNext()) {
                                        try {
                                            String next2 = itKeys2.next();
                                            if (!TextUtils.isEmpty(next2)) {
                                                long jOptLong = jSONObjectOptJSONObject2.optLong(next2, 0L);
                                                if (jOptLong > 0) {
                                                    map.put(next2, Long.valueOf(jOptLong));
                                                }
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (!map.isEmpty()) {
                                        aVar.m9109a(map);
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            this.f12626a.add(aVar);
                        }
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }
}
