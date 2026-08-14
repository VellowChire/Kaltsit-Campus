package com.amap.api.col.p094s;

import android.content.Context;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.f */
/* JADX INFO: compiled from: CloudHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4245f<T, V> extends AbstractC4143b<T, V> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        return null;
    }

    public AbstractC4245f(Context context, T t) {
        super(context, t);
        ((AbstractC4116a) this).f8081a = false;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m6587a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optJSONArray("list");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static int m6589b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(ApiConstants.ApiField.INFO)) == null) {
            return 0;
        }
        return jSONObjectOptJSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
    }

    /* JADX INFO: renamed from: c */
    public static CloudItemDetail m6590c(JSONObject jSONObject) throws JSONException {
        CloudItemDetail cloudItemDetail = new CloudItemDetail(C4257r.m6653a(jSONObject, "id"), new LatLonPoint(jSONObject.optDouble("point_y"), jSONObject.optDouble("point_x")), C4257r.m6653a(jSONObject, "title"), C4257r.m6653a(jSONObject, "address"));
        cloudItemDetail.setCreatetime(C4257r.m6653a(jSONObject, "gmt_create"));
        cloudItemDetail.setUpdatetime(C4257r.m6653a(jSONObject, "gmt_modified"));
        if (jSONObject.has("_distance")) {
            String strOptString = jSONObject.optString("_distance");
            if (!m6591c(strOptString)) {
                cloudItemDetail.setDistance(Integer.parseInt(strOptString));
            }
        }
        return cloudItemDetail;
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public final Map<String, String> mo5706f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android Search 9.5.0");
        map.put("X-INFO", C4164bu.m5992a(((AbstractC4116a) this).f8085e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.5.0", "cloud"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m6588a(CloudItem cloudItem, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, String> map = new HashMap<>();
        if (itKeys == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                map.put(next.toString(), jSONObject.optString(next.toString()));
            }
        }
        cloudItem.setCustomfield(map);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m6591c(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }

    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final V mo5699a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e) {
            C4249j.m6618a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        C4249j.m6622c(str);
        return mo5698a(str);
    }
}
