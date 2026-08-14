package com.huawei.agconnect.config.p841a;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.f */
/* JADX INFO: loaded from: classes4.dex */
class C12439f implements InterfaceC12437d {

    /* JADX INFO: renamed from: a */
    private final JSONObject f52778a;

    public C12439f(InputStream inputStream) {
        this.f52778a = m56083a(inputStream);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m56083a(InputStream inputStream) {
        String str;
        if (inputStream != null) {
            try {
                return new JSONObject(C12443j.m56092a(inputStream, "UTF-8"));
            } catch (IOException unused) {
                str = "IOException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            } catch (JSONException unused2) {
                str = "JSONException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    @Override // com.huawei.agconnect.config.p841a.InterfaceC12437d
    public String getString(String str, String str2) {
        JSONObject jSONObject;
        int i;
        if (str.endsWith("/")) {
            return str2;
        }
        String[] strArrSplit = str.split("/");
        try {
            jSONObject = this.f52778a;
        } catch (JSONException unused) {
            Log.w("InputStreamReader", "JSONException when reading 'path': " + str);
        }
        for (i = 1; i < strArrSplit.length; i++) {
            if (i == strArrSplit.length - 1) {
                str = jSONObject.get(strArrSplit[i]).toString();
                return str;
            }
            jSONObject = jSONObject.getJSONObject(strArrSplit[i]);
            return str2;
        }
        return str2;
    }
}
