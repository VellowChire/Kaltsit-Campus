package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.aq */
/* JADX INFO: compiled from: ShareUrlSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4133aq extends AbstractC4116a<String, String> {

    /* JADX INFO: renamed from: g */
    public String f8146g;

    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String mo5698a(String str) throws AMapException {
        return m5788b(str);
    }

    public C4133aq(Context context, String str) {
        super(context, str);
        this.f8146g = str;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        byte[] bArrM5811a;
        StringBuilder sb = new StringBuilder();
        sb.append("channel=open_api&flag=1");
        sb.append("&address=" + URLEncoder.encode(this.f8146g));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("open_api1");
        stringBuffer.append(this.f8146g);
        stringBuffer.append("@8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac");
        String strM6091a = C4169bz.m6091a(stringBuffer.toString());
        sb.append("&sign=");
        sb.append(strM6091a.toUpperCase(Locale.US));
        sb.append("&output=json");
        try {
            bArrM5811a = C4144ba.m5811a(sb.toString().getBytes(SymbolExpUtil.CHARSET_UTF8), "Yaynpa84IKOfasFx".getBytes(SymbolExpUtil.CHARSET_UTF8));
        } catch (UnsupportedEncodingException e) {
            C4249j.m6618a(e, "ShareUrlSearchHandler", "getParams");
            bArrM5811a = null;
        }
        HashMap map = new HashMap();
        map.put("ent", "2");
        map.put(AtomString.ATOM_in, C4166bw.m6071b(bArrM5811a));
        map.put("keyt", "openapi");
        return map;
    }

    /* JADX INFO: renamed from: b */
    private static String m5788b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strM6653a = C4257r.m6653a(jSONObject, "code");
            String strM6653a2 = C4257r.m6653a(jSONObject, "message");
            if ("1".equals(strM6653a)) {
                return C4257r.m6653a(jSONObject, "transfer_url");
            }
            if ("0".equals(strM6653a)) {
                throw new AMapException(AMapException.AMAP_SERVICE_UNKNOWN_ERROR, 0, strM6653a2);
            }
            if ("2".equals(strM6653a)) {
                throw new AMapException(AMapException.AMAP_SHARE_FAILURE, 0, strM6653a2);
            }
            if ("3".equals(strM6653a)) {
                throw new AMapException(AMapException.AMAP_SERVICE_INVALID_PARAMS, 0, strM6653a2);
            }
            if ("4".equals(strM6653a)) {
                throw new AMapException("用户签名未通过", 0, strM6653a2);
            }
            if ("5".equals(strM6653a)) {
                throw new AMapException(AMapException.AMAP_SHARE_LICENSE_IS_EXPIRED, 0, strM6653a2);
            }
            return null;
        } catch (JSONException e) {
            C4249j.m6618a(e, "ShareUrlSearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6609f();
    }
}
