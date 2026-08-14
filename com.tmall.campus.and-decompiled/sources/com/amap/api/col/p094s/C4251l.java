package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearchQuery;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.l */
/* JADX INFO: compiled from: DistrictServerHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4251l extends AbstractC4143b<DistrictSearchQuery, DistrictResult> {
    public C4251l(Context context, DistrictSearchQuery districtSearchQuery) {
        super(context, districtSearchQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        stringBuffer.append("&page=");
        stringBuffer.append(((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).getPageNum());
        stringBuffer.append("&offset=");
        stringBuffer.append(((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).getPageSize());
        if (((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).isShowBoundary()) {
            stringBuffer.append("&extensions=all");
        } else {
            stringBuffer.append("&extensions=base");
        }
        if (((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).checkKeyWords()) {
            String strM5807b = AbstractC4143b.m5807b(((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).getKeywords());
            stringBuffer.append("&keywords=");
            stringBuffer.append(strM5807b);
        }
        stringBuffer.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        stringBuffer.append("&subdistrict=" + String.valueOf(((DistrictSearchQuery) ((AbstractC4116a) this).f8082b).getSubDistrict()));
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DistrictResult mo5698a(String str) throws AMapException {
        ArrayList arrayList = new ArrayList();
        DistrictResult districtResult = new DistrictResult((DistrictSearchQuery) ((AbstractC4116a) this).f8082b, arrayList);
        try {
            JSONObject jSONObject = new JSONObject(str);
            districtResult.setPageCount(jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("districts");
            if (jSONArrayOptJSONArray == null) {
                return districtResult;
            }
            C4257r.m6666a(jSONArrayOptJSONArray, arrayList, null);
        } catch (JSONException e) {
            C4249j.m6618a(e, "DistrictServerHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            C4249j.m6618a(e2, "DistrictServerHandler", "paseJSONException");
        }
        return districtResult;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/config/district?";
    }
}
