package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.SuggestionCity;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.e */
/* JADX INFO: compiled from: BusSearchServerHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4223e<T> extends AbstractC4143b<T, Object> {

    /* JADX INFO: renamed from: g */
    public int f8897g;

    /* JADX INFO: renamed from: h */
    public List<String> f8898h;

    /* JADX INFO: renamed from: i */
    public List<SuggestionCity> f8899i;

    public C4223e(Context context, T t) {
        super(context, t);
        this.f8897g = 0;
        this.f8898h = new ArrayList();
        this.f8899i = new ArrayList();
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        String str;
        T t = ((AbstractC4116a) this).f8082b;
        if (t instanceof BusLineQuery) {
            if (((BusLineQuery) t).getCategory() == BusLineQuery.SearchType.BY_LINE_ID) {
                str = "lineid";
            } else if (((BusLineQuery) ((AbstractC4116a) this).f8082b).getCategory() != BusLineQuery.SearchType.BY_LINE_NAME) {
                str = "";
            } else {
                str = "linename";
            }
        } else {
            str = "stopname";
        }
        return C4248i.m6604a() + "/bus/" + str + "?";
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final Object mo5698a(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
            if (jSONObjectOptJSONObject != null) {
                this.f8899i = C4257r.m6654a(jSONObjectOptJSONObject);
                this.f8898h = C4257r.m6670b(jSONObjectOptJSONObject);
            }
            this.f8897g = jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
            if (((AbstractC4116a) this).f8082b instanceof BusLineQuery) {
                return BusLineResult.createPagedResult((BusLineQuery) ((AbstractC4116a) this).f8082b, this.f8897g, this.f8899i, this.f8898h, C4257r.m6699h(jSONObject));
            }
            return BusStationResult.createPagedResult((BusStationQuery) ((AbstractC4116a) this).f8082b, this.f8897g, this.f8899i, this.f8898h, C4257r.m6696g(jSONObject));
        } catch (Exception e) {
            C4249j.m6618a(e, "BusSearchServerHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        T t = ((AbstractC4116a) this).f8082b;
        if (t instanceof BusLineQuery) {
            BusLineQuery busLineQuery = (BusLineQuery) t;
            if (!TextUtils.isEmpty(busLineQuery.getExtensions())) {
                sb.append("&extensions=");
                sb.append(busLineQuery.getExtensions());
            } else {
                sb.append("&extensions=base");
            }
            if (busLineQuery.getCategory() == BusLineQuery.SearchType.BY_LINE_ID) {
                sb.append("&id=");
                sb.append(AbstractC4143b.m5807b(((BusLineQuery) ((AbstractC4116a) this).f8082b).getQueryString()));
            } else {
                String city = busLineQuery.getCity();
                if (!C4257r.m6702i(city)) {
                    String strM5807b = AbstractC4143b.m5807b(city);
                    sb.append("&city=");
                    sb.append(strM5807b);
                }
                sb.append("&keywords=" + AbstractC4143b.m5807b(busLineQuery.getQueryString()));
                sb.append("&offset=" + busLineQuery.getPageSize());
                sb.append("&page=" + busLineQuery.getPageNumber());
            }
        } else {
            BusStationQuery busStationQuery = (BusStationQuery) t;
            String city2 = busStationQuery.getCity();
            if (!C4257r.m6702i(city2)) {
                String strM5807b2 = AbstractC4143b.m5807b(city2);
                sb.append("&city=");
                sb.append(strM5807b2);
            }
            sb.append("&keywords=" + AbstractC4143b.m5807b(busStationQuery.getQueryString()));
            sb.append("&offset=" + busStationQuery.getPageSize());
            sb.append("&page=" + busStationQuery.getPageNumber());
        }
        sb.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return sb.toString();
    }
}
