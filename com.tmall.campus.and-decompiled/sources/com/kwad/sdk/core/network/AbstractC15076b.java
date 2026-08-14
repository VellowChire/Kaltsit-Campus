package com.kwad.sdk.core.network;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.components.C14516g;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15137f;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15595bu;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15076b implements InterfaceC15086f {
    private static final String COOKIE_KEY = "cookie";
    private final Map<String, String> mHeader = new HashMap();
    public final JSONObject mBodyParams = new JSONObject();

    public abstract void buildBaseBody();

    public abstract void buildBaseHeader();

    public boolean enableCrashReport() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15086f
    public Map<String, String> getBodyMap() {
        return null;
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15086f
    @Nullable
    public SceneImpl getScene() {
        return null;
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15086f
    public abstract String getUrl();

    public void onCreate() {
    }

    public AbstractC15076b() {
        try {
            onCreate();
            buildBaseHeader();
            buildBaseBody();
            if (encryptDisable()) {
                addHeader("x-ksad-ignore-decrypt", "true");
            }
            addHeader(COOKIE_KEY, C15137f.m69196Nz().m69198NA());
            C14538d.m67045h(getHeader());
            addHeader(RequestParamsUtils.USER_AGENT_KEY, C15100p.getUserAgent());
            addHeader("BrowserUa", C15100p.m68671Mi());
            addHeader("SystemUa", C15100p.m68670Mh());
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
    }

    public void reportSdkCaughtException(Throwable th) {
        if (enableCrashReport()) {
            ServiceProvider.reportSdkCaughtException(th);
        } else {
            C14994c.printStackTrace(th);
        }
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15086f
    public Map<String, String> getHeader() {
        return this.mHeader;
    }

    public static String mergeCookies(String... strArr) {
        String strTrim;
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : strArr) {
            if (str != null && !str.trim().isEmpty()) {
                for (String str2 : str.split(";")) {
                    String strTrim2 = str2.trim();
                    if (!strTrim2.isEmpty()) {
                        int iIndexOf = strTrim2.indexOf(61);
                        if (iIndexOf <= 0) {
                            strTrim = "";
                        } else {
                            String strTrim3 = strTrim2.substring(0, iIndexOf).trim();
                            strTrim = strTrim2.substring(iIndexOf + 1).trim();
                            strTrim2 = strTrim3;
                        }
                        if (!strTrim2.isEmpty()) {
                            linkedHashMap.put(strTrim2, strTrim);
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append((String) entry.getKey());
            if (!((String) entry.getValue()).isEmpty()) {
                sb.append("=");
                sb.append((String) entry.getValue());
            }
        }
        return sb.toString();
    }

    public final void addHeader(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String str3 = str.equalsIgnoreCase(COOKIE_KEY) ? COOKIE_KEY : str;
        if (str.equalsIgnoreCase(COOKIE_KEY) && this.mHeader.containsKey(COOKIE_KEY)) {
            this.mHeader.put(COOKIE_KEY, mergeCookies(this.mHeader.get(COOKIE_KEY), str2));
        } else {
            this.mHeader.put(str3, str2);
        }
    }

    @Override // com.kwad.sdk.core.network.InterfaceC15086f
    public JSONObject getBody() {
        if (encryptDisable()) {
            return this.mBodyParams;
        }
        JSONObject jSONObject = new JSONObject();
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        C15548ac.putValue(jSONObject, "version", interfaceC15528f.getSDKVersion());
        if (!TextUtils.isEmpty(C15595bu.getAppId())) {
            C15548ac.putValue(jSONObject, "appId", C15595bu.getAppId());
        } else {
            C15548ac.putValue(jSONObject, "appId", interfaceC15528f.getAppId());
        }
        C15548ac.putValue(jSONObject, "message", C14538d.m67044ax(getBodyParamsString()));
        C14538d.m67043a(getUrl(), getHeader(), jSONObject.toString());
        return jSONObject;
    }

    public JSONObject getBodyParams() {
        return this.mBodyParams;
    }

    public String getBodyParamsString() {
        return this.mBodyParams.toString();
    }

    public boolean encryptDisable() {
        return C14516g.encryptDisable();
    }

    public String getRequestHost() {
        return C15352i.m69947EI();
    }

    public void putBody(String str, String str2) {
        C15548ac.putValue(this.mBodyParams, str, str2);
    }

    public void putBody(String str, double d) {
        C15548ac.putValue(this.mBodyParams, str, d);
    }

    public void putBody(String str, int i) {
        C15548ac.putValue(this.mBodyParams, str, i);
    }

    public void putBody(String str, float f) {
        C15548ac.putValue(this.mBodyParams, str, f);
    }

    public void putBody(String str, byte b) {
        C15548ac.putValue(this.mBodyParams, str, b);
    }

    public void putBody(String str, long j) {
        C15548ac.putValue(this.mBodyParams, str, j);
    }

    public void putBody(String str, boolean z) {
        C15548ac.putValue(this.mBodyParams, str, z);
    }

    public void putBody(String str, JSONObject jSONObject) {
        C15548ac.putValue(this.mBodyParams, str, jSONObject);
    }

    public void putBody(String str, JSONArray jSONArray) {
        C15548ac.putValue(this.mBodyParams, str, jSONArray);
    }

    public void putBody(String str, InterfaceC14555b interfaceC14555b) {
        C15548ac.m70816a(this.mBodyParams, str, interfaceC14555b);
    }

    public void putBody(String str, List<? extends InterfaceC14555b> list) {
        C15548ac.putValue(this.mBodyParams, str, list);
    }
}
