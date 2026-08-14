package org.json;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class CookieList {
    public static JSONObject toJSONObject(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONTokener jSONTokener = new JSONTokener(str);
        while (jSONTokener.more()) {
            String strUnescape = Cookie.unescape(jSONTokener.nextTo(C3734a.f5362h));
            jSONTokener.next(C3734a.f5362h);
            jSONObject.put(strUnescape, Cookie.unescape(jSONTokener.nextTo(DinamicTokenizer.TokenSEM)));
            jSONTokener.next();
        }
        return jSONObject;
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.isNull(next)) {
                if (z) {
                    sb.append(DinamicTokenizer.TokenSEM);
                }
                sb.append(Cookie.escape(next));
                sb.append("=");
                sb.append(Cookie.escape(jSONObject.getString(next)));
                z = true;
            }
        }
        return sb.toString();
    }
}
