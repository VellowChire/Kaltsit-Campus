package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4165bv;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.cr */
/* JADX INFO: compiled from: NetReuestParam.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4188cr {

    /* JADX INFO: renamed from: a */
    public static final String f8634a = C4174cd.m6167c("SRFZHZUVZT3BOa0ZiemZRQQ");

    /* JADX INFO: renamed from: b */
    public static final String f8635b = C4174cd.m6167c("FbGJzX3Nkaw");

    /* JADX INFO: renamed from: c */
    public static final String f8636c = C4174cd.m6167c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");

    /* JADX INFO: renamed from: d */
    public static final String f8637d = C4174cd.m6167c("FQU5EU0RLMTA");

    /* JADX INFO: renamed from: e */
    public static final String f8638e = C4174cd.m6167c("FMTAw");

    /* JADX INFO: renamed from: f */
    public static boolean f8639f = false;

    /* JADX INFO: renamed from: g */
    public String f8640g = "";

    /* JADX INFO: renamed from: a */
    public static C4165bv.a m6255a() {
        return new C4165bv.a() { // from class: com.amap.api.col.s.cr.1

            /* JADX INFO: renamed from: a */
            public C4188cr f8641a = new C4188cr();

            @Override // com.amap.api.col.p094s.C4165bv.a
            /* JADX INFO: renamed from: a */
            public final AbstractC4218du mo6059a(byte[] bArr, Map<String, String> map) {
                return new C4211dn(bArr, map);
            }

            @Override // com.amap.api.col.p094s.C4165bv.a
            /* JADX INFO: renamed from: a */
            public final String mo6060a() {
                return C4188cr.m6257c();
            }

            @Override // com.amap.api.col.p094s.C4165bv.a
            /* JADX INFO: renamed from: a */
            public final String mo6061a(Context context, String str) {
                return C4188cr.m6256a(context, str);
            }

            @Override // com.amap.api.col.p094s.C4165bv.a
            /* JADX INFO: renamed from: b */
            public final Map<String, String> mo6063b() {
                return this.f8641a.m6259b();
            }

            @Override // com.amap.api.col.p094s.C4165bv.a
            /* JADX INFO: renamed from: a */
            public final String mo6062a(String str, String str2, String str3, String str4) {
                return this.f8641a.m6258a(str, str2, str3, str4);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static String m6256a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(C4174cd.m6167c("UY29kZQ")) == 1) {
                String strOptString = new JSONObject(jSONObject.optString(C4174cd.m6167c("FZGF0YQ"))).optString(C4174cd.m6167c("FYWRpdQ"));
                if (!TextUtils.isEmpty(strOptString)) {
                    C4189cs.m6262a(strOptString);
                    C4184cn.m6237a(context).m6239a(strOptString);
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
    public final synchronized Map<String, String> m6259b() {
        if (f8639f) {
            return null;
        }
        f8639f = true;
        HashMap map = new HashMap();
        map.put(C4174cd.m6167c("FZW50"), C4174cd.m6167c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(C4174cd.m6167c("SY2hhbm5lbD0"));
        String str = f8635b;
        sb.append(str);
        sb.append(C4174cd.m6167c("SJmRpdj0"));
        String str2 = f8637d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(C4174cd.m6167c("FQA"));
        stringBuffer.append(f8636c);
        String strM6268a = C4191cu.m6268a(stringBuffer.toString());
        sb.append(C4174cd.m6167c("FJnNpZ249"));
        sb.append(strM6268a.toUpperCase(Locale.US));
        sb.append(C4174cd.m6167c("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(C4174cd.m6167c("FaW4"), C4186cp.m6247a(C4208dk.m6355a(sb.toString().getBytes(), f8634a.getBytes())));
        map.put(C4174cd.m6167c("Sa2V5dA"), f8638e);
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final String m6260d() {
        if (!TextUtils.isEmpty(this.f8640g)) {
            return this.f8640g;
        }
        String strM6066a = C4166bw.m6066a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strM6066a.length(); i++) {
            stringBuffer.append((char) (strM6066a.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.f8640g = string2;
        return string2;
    }

    /* JADX INFO: renamed from: a */
    public final String m6258a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C4174cd.m6167c("LdGlk"), str);
            jSONObject.put(C4174cd.m6167c("FZGl1"), str2);
            jSONObject.put(C4174cd.m6167c("AZGl1Mg"), str3);
            jSONObject.put(C4174cd.m6167c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strM6266a = C4191cu.m6266a();
        if (!TextUtils.isEmpty(strM6266a)) {
            String strM6247a = C4186cp.m6247a(C4208dk.m6355a((string + "\u0000").getBytes(), strM6266a.getBytes()));
            if (!TextUtils.isEmpty(strM6247a)) {
                try {
                    return C4174cd.m6167c("Fa2V5PQ") + URLEncoder.encode(C4186cp.m6247a(C4190ct.m6264a(strM6266a.getBytes(SymbolExpUtil.CHARSET_UTF8), C4190ct.m6263a(m6260d())))) + C4174cd.m6167c("SJmRhdGE9") + URLEncoder.encode(strM6247a);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m6257c() {
        return C4189cs.m6261a();
    }
}
