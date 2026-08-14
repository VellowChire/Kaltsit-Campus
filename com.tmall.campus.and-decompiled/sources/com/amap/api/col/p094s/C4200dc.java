package com.amap.api.col.p094s;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.dc */
/* JADX INFO: compiled from: PrivacyUploadRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4200dc extends AbstractC4168by {

    /* JADX INFO: renamed from: a */
    public JSONObject f8703a = null;

    /* JADX INFO: renamed from: b */
    public Context f8704b = null;

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        return null;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.f8703a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    stringBuffer.append(next + "=" + URLEncoder.encode(this.f8703a.get(next).toString(), SymbolExpUtil.CHARSET_UTF8) + "&");
                }
            }
            stringBuffer.append("output=json");
            String strM5925f = C4161br.m5925f(this.f8704b);
            stringBuffer.append("&key=".concat(String.valueOf(strM5925f)));
            String strM5991a = C4164bu.m5991a();
            stringBuffer.append("&ts=".concat(String.valueOf(strM5991a)));
            stringBuffer.append("&scode=" + C4164bu.m5993a(this.f8704b, strM5991a, "key=".concat(String.valueOf(strM5925f))));
            return stringBuffer.toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public final Map<String, String> mo5706f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android core 4.3.2");
        map.put("X-INFO", C4164bu.m5992a(this.f8704b));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.2", "core"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        if (C4167bx.m6077a().m6085b()) {
            return "https://restsdk.amap.com/sdk/compliance/params";
        }
        return "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: c */
    public final String mo5704c() {
        return "core";
    }
}
