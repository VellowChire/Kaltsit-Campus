package com.amap.api.col.p0933l;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.hc */
/* JADX INFO: compiled from: PrivacyUploadRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3995hc extends AbstractC3951fm {

    /* JADX INFO: renamed from: a */
    public JSONObject f7189a = null;

    /* JADX INFO: renamed from: b */
    public Context f7190b = null;

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.f7189a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + "=" + URLEncoder.encode(this.f7189a.get(next).toString(), SymbolExpUtil.CHARSET_UTF8) + "&");
                }
            }
            stringBuffer.append("output=json");
            String strM4293f = C3945fg.m4293f(this.f7190b);
            stringBuffer.append("&key=".concat(String.valueOf(strM4293f)));
            String strM4359a = C3947fi.m4359a();
            stringBuffer.append("&ts=".concat(String.valueOf(strM4359a)));
            stringBuffer.append("&scode=" + C3947fi.m4361a(this.f7190b, strM4359a, "key=".concat(String.valueOf(strM4293f))));
            return stringBuffer.toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android core 4.3.2");
        map.put("X-INFO", C3947fi.m4367b(this.f7190b));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.2", "core"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        if (C3950fl.m4452a().m4460b()) {
            return "https://restsdk.amap.com/sdk/compliance/params";
        }
        return "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getSDKName() {
        return "core";
    }
}
