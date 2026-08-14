package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.district.DistrictSearchQuery;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.h */
/* JADX INFO: compiled from: CloudSearchKeywordsHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4247h extends AbstractC4245f<CloudSearch.Query, CloudResult> {

    /* JADX INFO: renamed from: g */
    public int f8976g;

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return null;
    }

    public C4247h(Context context, CloudSearch.Query query) {
        super(context, query);
        this.f8976g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        String str = C4248i.m6608e() + "/datasearch";
        String shape = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getShape();
        if (shape.equals("Bound")) {
            return str + "/around";
        }
        if (shape.equals("Polygon") || shape.equals("Rectangle")) {
            return str + "/polygon";
        }
        if (!shape.equals(CloudSearch.SearchBound.LOCAL_SHAPE)) {
            return str;
        }
        return str + "/local";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final CloudResult mo5698a(String str) throws AMapException {
        ArrayList<CloudItem> arrayListM6601d = null;
        if (str == null || str.equals("")) {
            T t = ((AbstractC4116a) this).f8082b;
            return CloudResult.createPagedResult((CloudSearch.Query) t, this.f8976g, ((CloudSearch.Query) t).getBound(), ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getPageSize(), null);
        }
        try {
            arrayListM6601d = m6601d(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        T t2 = ((AbstractC4116a) this).f8082b;
        return CloudResult.createPagedResult((CloudSearch.Query) t2, this.f8976g, ((CloudSearch.Query) t2).getBound(), ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getPageSize(), arrayListM6601d);
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<CloudItem> m6601d(JSONObject jSONObject) throws JSONException {
        ArrayList<CloudItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayM6587a = AbstractC4245f.m6587a(jSONObject);
        if (jSONArrayM6587a == null) {
            return arrayList;
        }
        this.f8976g = AbstractC4245f.m6589b(jSONObject);
        for (int i = 0; i < jSONArrayM6587a.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayM6587a.optJSONObject(i);
            CloudItemDetail cloudItemDetailM6590c = AbstractC4245f.m6590c(jSONObjectOptJSONObject);
            AbstractC4245f.m6588a(cloudItemDetailM6590c, jSONObjectOptJSONObject);
            arrayList.add(cloudItemDetailM6590c);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", C4161br.m5925f(((AbstractC4116a) this).f8085e));
        hashtable.put("output", "json");
        if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound() != null) {
            if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getShape().equals("Bound")) {
                hashtable.put("center", C4249j.m6610a(((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getCenter().getLongitude()) + SymbolExpUtil.SYMBOL_COMMA + C4249j.m6610a(((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getCenter().getLatitude()));
                StringBuilder sb = new StringBuilder();
                sb.append(((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getRange());
                hashtable.put(BQCCameraParam.FOCUS_AREA_RADIUS, sb.toString());
            } else if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getLowerLeft();
                LatLonPoint upperRight = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getUpperRight();
                double dM6610a = C4249j.m6610a(lowerLeft.getLatitude());
                double dM6610a2 = C4249j.m6610a(lowerLeft.getLongitude());
                double dM6610a3 = C4249j.m6610a(upperRight.getLatitude());
                hashtable.put("polygon", dM6610a2 + SymbolExpUtil.SYMBOL_COMMA + dM6610a + ";" + C4249j.m6610a(upperRight.getLongitude()) + SymbolExpUtil.SYMBOL_COMMA + dM6610a3);
            } else if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getShape().equals("Polygon")) {
                List<LatLonPoint> polyGonList = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getPolyGonList();
                if (polyGonList != null && polyGonList.size() > 0) {
                    hashtable.put("polygon", C4249j.m6616a(polyGonList, ";"));
                }
            } else if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getShape().equals(CloudSearch.SearchBound.LOCAL_SHAPE)) {
                hashtable.put(DistrictSearchQuery.KEYWORDS_CITY, ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getBound().getCity());
            }
        }
        hashtable.put("layerId", ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getTableID());
        if (!C4249j.m6619a(m6599j())) {
            hashtable.put("sortrule", m6599j());
        }
        String strM6602z = m6602z();
        if (!C4249j.m6619a(strM6602z)) {
            hashtable.put(AtomString.ATOM_EXT_filter, strM6602z);
        }
        String queryString = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getQueryString();
        if (queryString != null && !"".equals(queryString)) {
            hashtable.put("keywords", queryString);
        } else {
            hashtable.put("keywords", "");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getPageSize());
        hashtable.put("pageSize", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getPageNum());
        hashtable.put("pageNum", sb3.toString());
        String strM5991a = C4164bu.m5991a();
        String strM5993a = C4164bu.m5993a(((AbstractC4116a) this).f8085e, strM5991a, m6594a(hashtable));
        hashtable.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM5991a);
        hashtable.put("scode", strM5993a);
        return hashtable;
    }

    /* JADX INFO: renamed from: e */
    public static String m6596e(String str) {
        return str != null ? str.replace("&&", "%26%26") : str;
    }

    /* JADX INFO: renamed from: f */
    public static String m6597f(String str) {
        return str != null ? str.replace("%26%26", "&&") : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m6594a(Map<String, String> map) {
        return m6598g(m6595b(map));
    }

    /* JADX INFO: renamed from: g */
    public static String m6598g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            str = m6596e(str);
            String[] strArrSplit = str.split("&");
            Arrays.sort(strArrSplit);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str2 : strArrSplit) {
                stringBuffer.append(str2);
                stringBuffer.append("&");
            }
            String strM6597f = m6597f(stringBuffer.toString());
            if (strM6597f.length() > 1) {
                return (String) strM6597f.subSequence(0, strM6597f.length() - 1);
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "ut", "sPa");
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static String m6595b(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    private String m6599j() {
        if (((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getSortingrules() != null) {
            return ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getSortingrules().toString();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final String m6602z() {
        StringBuffer stringBuffer = new StringBuffer();
        String filterString = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getFilterString();
        String filterNumString = ((CloudSearch.Query) ((AbstractC4116a) this).f8082b).getFilterNumString();
        stringBuffer.append(filterString);
        if (!C4249j.m6619a(filterString) && !C4249j.m6619a(filterNumString)) {
            stringBuffer.append("&&");
        }
        stringBuffer.append(filterNumString);
        return stringBuffer.toString();
    }
}
