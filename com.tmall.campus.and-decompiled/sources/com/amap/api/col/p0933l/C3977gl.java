package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3948fj;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.gl */
/* JADX INFO: compiled from: NetReuestParam.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3977gl {

    /* JADX INFO: renamed from: a */
    public static final String f7060a = C3957fs.m4543c("SRFZHZUVZT3BOa0ZiemZRQQ");

    /* JADX INFO: renamed from: b */
    public static final String f7061b = C3957fs.m4543c("FbGJzX3Nkaw");

    /* JADX INFO: renamed from: c */
    public static final String f7062c = C3957fs.m4543c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");

    /* JADX INFO: renamed from: d */
    public static final String f7063d = C3957fs.m4543c("FQU5EU0RLMTA");

    /* JADX INFO: renamed from: e */
    public static final String f7064e = C3957fs.m4543c("FMTAw");

    /* JADX INFO: renamed from: f */
    public static boolean f7065f = false;

    /* JADX INFO: renamed from: g */
    public String f7066g = "";

    /* JADX INFO: renamed from: a */
    public static C3948fj.a m4722a() {
        return new C3948fj.a() { // from class: com.amap.api.col.3l.gl.1

            /* JADX INFO: renamed from: a */
            public C3977gl f7067a = new C3977gl();

            @Override // com.amap.api.col.p0933l.C3948fj.a
            /* JADX INFO: renamed from: a */
            public final AbstractC4020ia mo4434a(byte[] bArr, Map<String, String> map) {
                return new C4011hs(bArr, map);
            }

            @Override // com.amap.api.col.p0933l.C3948fj.a
            /* JADX INFO: renamed from: a */
            public final String mo4435a() {
                return C3977gl.m4724c();
            }

            @Override // com.amap.api.col.p0933l.C3948fj.a
            /* JADX INFO: renamed from: a */
            public final String mo4436a(Context context, String str) {
                return C3977gl.m4723a(context, str);
            }

            @Override // com.amap.api.col.p0933l.C3948fj.a
            /* JADX INFO: renamed from: b */
            public final Map<String, String> mo4438b() {
                return this.f7067a.m4726b();
            }

            @Override // com.amap.api.col.p0933l.C3948fj.a
            /* JADX INFO: renamed from: a */
            public final String mo4437a(String str, String str2, String str3, String str4) {
                return this.f7067a.m4725a(str, str2, str3, str4);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static String m4723a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(C3957fs.m4543c("UY29kZQ")) == 1) {
                String strOptString = new JSONObject(jSONObject.optString(C3957fs.m4543c("FZGF0YQ"))).optString(C3957fs.m4543c("FYWRpdQ"));
                if (!TextUtils.isEmpty(strOptString)) {
                    C3978gm.m4729a(strOptString);
                    C3973gh.m4704a(context).m4706a(strOptString);
                    return strOptString;
                }
                return "";
            }
            return "";
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Map<String, String> m4726b() {
        if (f7065f) {
            return null;
        }
        f7065f = true;
        HashMap map = new HashMap();
        map.put(C3957fs.m4543c("FZW50"), C3957fs.m4543c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(C3957fs.m4543c("SY2hhbm5lbD0"));
        String str = f7061b;
        sb.append(str);
        sb.append(C3957fs.m4543c("SJmRpdj0"));
        String str2 = f7063d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(C3957fs.m4543c("FQA"));
        stringBuffer.append(f7062c);
        String strM4735a = C3980go.m4735a(stringBuffer.toString());
        sb.append(C3957fs.m4543c("FJnNpZ249"));
        sb.append(strM4735a.toUpperCase(Locale.US));
        sb.append(C3957fs.m4543c("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(C3957fs.m4543c("FaW4"), C3975gj.m4714a(C4008hp.m4905a(sb.toString().getBytes(), f7060a.getBytes())));
        map.put(C3957fs.m4543c("Sa2V5dA"), f7064e);
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final String m4727d() {
        if (!TextUtils.isEmpty(this.f7066g)) {
            return this.f7066g;
        }
        String strM4441a = C3949fk.m4441a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strM4441a.length(); i++) {
            stringBuffer.append((char) (strM4441a.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.f7066g = string2;
        return string2;
    }

    /* JADX INFO: renamed from: a */
    public final String m4725a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C3957fs.m4543c("LdGlk"), str);
            jSONObject.put(C3957fs.m4543c("FZGl1"), str2);
            jSONObject.put(C3957fs.m4543c("AZGl1Mg"), str3);
            jSONObject.put(C3957fs.m4543c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strM4733a = C3980go.m4733a();
        if (!TextUtils.isEmpty(strM4733a)) {
            String strM4714a = C3975gj.m4714a(C4008hp.m4905a((string + "\u0000").getBytes(), strM4733a.getBytes()));
            if (!TextUtils.isEmpty(strM4714a)) {
                try {
                    return C3957fs.m4543c("Fa2V5PQ") + URLEncoder.encode(C3975gj.m4714a(C3979gn.m4731a(strM4733a.getBytes(SymbolExpUtil.CHARSET_UTF8), C3979gn.m4730a(m4727d())))) + C3957fs.m4543c("SJmRhdGE9") + URLEncoder.encode(strM4714a);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m4724c() {
        return C3978gm.m4728a();
    }
}
