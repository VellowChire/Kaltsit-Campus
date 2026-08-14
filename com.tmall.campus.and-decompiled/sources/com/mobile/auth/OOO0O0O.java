package com.mobile.auth;

import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class OOO0O0O {
    public static String O000000o(String str, String str2) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                boolean z = true;
                for (Map.Entry<?, ?> entry : O000000o(new JSONObject(str).toString()).entrySet()) {
                    stringBuffer.append(z ? "" : str2);
                    stringBuffer.append((String) entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(entry.getValue() != null ? entry.getValue() : "");
                    z = false;
                }
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private static TreeMap<?, ?> O000000o(String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                TreeMap<?, ?> treeMap = new TreeMap<>();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    treeMap.put(next, jSONObject.getString(next));
                }
                return treeMap;
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
                return null;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
