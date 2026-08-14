package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.col.p094s.C4127ak;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiResultV2;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.ac */
/* JADX INFO: compiled from: PoiSearchKeywordsHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4119ac extends AbstractC4264y<C4123ag, PoiResultV2> {

    /* JADX INFO: renamed from: g */
    public int f8093g;

    /* JADX INFO: renamed from: h */
    public boolean f8094h;

    public C4119ac(Context context, C4123ag c4123ag) {
        super(context, c4123ag);
        this.f8093g = 0;
        this.f8094h = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        String str = C4248i.m6606c() + "/place";
        T t = ((AbstractC4116a) this).f8082b;
        if (((C4123ag) t).f8103b == null) {
            return str + "/text?";
        }
        if (((C4123ag) t).f8103b.getShape().equals("Bound")) {
            String str2 = str + "/around?";
            this.f8094h = true;
            return str2;
        }
        if (!((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getShape().equals("Rectangle") && !((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getShape().equals("Polygon")) {
            return str;
        }
        return str + "/polygon?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final PoiResultV2 mo5698a(String str) throws AMapException {
        ArrayList<PoiItemV2> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((AbstractC4116a) this).f8082b;
            return PoiResultV2.createPagedResult(((C4123ag) t).f8102a, ((C4123ag) t).f8103b, this.f8093g, arrayList);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f8093g = jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
            arrayList = C4257r.m6683d(jSONObject);
        } catch (JSONException e) {
            C4249j.m6618a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            C4249j.m6618a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        T t2 = ((AbstractC4116a) this).f8082b;
        return PoiResultV2.createPagedResult(((C4123ag) t2).f8102a, ((C4123ag) t2).f8103b, this.f8093g, arrayList);
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return m5716a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private String m5716a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        T t = ((AbstractC4116a) this).f8082b;
        if (((C4123ag) t).f8103b != null) {
            if (((C4123ag) t).f8103b.getShape().equals("Bound")) {
                if (z) {
                    double dM6610a = C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getCenter().getLongitude());
                    double dM6610a2 = C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(dM6610a + SymbolExpUtil.SYMBOL_COMMA + dM6610a2);
                }
                sb.append("&radius=");
                sb.append(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getRange());
                sb.append("&sortrule=");
                sb.append(m5717b(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.isDistanceSort()));
            } else if (((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getLowerLeft();
                LatLonPoint upperRight = ((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getUpperRight();
                double dM6610a3 = C4249j.m6610a(lowerLeft.getLatitude());
                double dM6610a4 = C4249j.m6610a(lowerLeft.getLongitude());
                double dM6610a5 = C4249j.m6610a(upperRight.getLatitude());
                sb.append("&polygon=" + dM6610a4 + SymbolExpUtil.SYMBOL_COMMA + dM6610a3 + ";" + C4249j.m6610a(upperRight.getLongitude()) + SymbolExpUtil.SYMBOL_COMMA + dM6610a5);
            } else if (((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getShape().equals("Polygon") && (polyGonList = ((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getPolyGonList()) != null && polyGonList.size() > 0) {
                sb.append("&polygon=" + C4249j.m6615a(polyGonList));
            }
        }
        String city = ((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getCity();
        if (!AbstractC4264y.m6771c(city)) {
            String strM5807b = AbstractC4143b.m5807b(city);
            sb.append("&region=");
            sb.append(strM5807b);
        }
        String strM5807b2 = AbstractC4143b.m5807b(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getQueryString());
        if (!AbstractC4264y.m6771c(strM5807b2)) {
            sb.append("&keywords=");
            sb.append(strM5807b2);
        }
        sb.append("&page_size=");
        sb.append(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getPageSize());
        sb.append("&page_num=");
        sb.append(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getPageNum());
        String building = ((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getBuilding());
        }
        String strM5807b3 = AbstractC4143b.m5807b(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getCategory());
        if (!AbstractC4264y.m6771c(strM5807b3)) {
            sb.append("&types=");
            sb.append(strM5807b3);
        }
        String strM6770a = AbstractC4264y.m6770a(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getShowFields());
        if (strM6770a != null) {
            sb.append("&show_fields=");
            sb.append(strM6770a);
        }
        sb.append("&key=");
        sb.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (this.f8094h) {
            if (((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        String channel = ((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getChannel();
        if (!TextUtils.isEmpty(channel)) {
            sb.append("&channel=");
            sb.append(channel);
        }
        String premium = ((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getPremium();
        if (!TextUtils.isEmpty(premium)) {
            sb.append("&permium=");
            sb.append(premium);
        }
        T t2 = ((AbstractC4116a) this).f8082b;
        if (((C4123ag) t2).f8103b == null && ((C4123ag) t2).f8102a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(m5717b(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.isDistanceSort()));
            double dM6610a6 = C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getLocation().getLongitude());
            double dM6610a7 = C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8102a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(dM6610a6 + SymbolExpUtil.SYMBOL_COMMA + dM6610a7);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static String m5717b(boolean z) {
        if (z) {
            return "distance";
        }
        return "weight";
    }

    /* JADX INFO: renamed from: j */
    private static C4127ak m5718j() {
        C4126aj c4126ajM5726a = C4125ai.m5724a().m5726a("regeo");
        if (c4126ajM5726a == null) {
            return null;
        }
        return (C4127ak) c4126ajM5726a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: d */
    public final C4125ai.b mo5705d() {
        C4125ai.b bVar = new C4125ai.b();
        if (this.f8094h) {
            C4127ak c4127akM5718j = m5718j();
            double dM5751a = c4127akM5718j != null ? c4127akM5718j.m5751a() : 0.0d;
            bVar.f8111a = mo5711h() + m5716a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
            if (((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getShape().equals("Bound")) {
                bVar.f8112b = new C4127ak.a(C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getCenter().getLatitude()), C4249j.m6610a(((C4123ag) ((AbstractC4116a) this).f8082b).f8103b.getCenter().getLongitude()), dM5751a);
            }
        } else {
            bVar.f8111a = mo5711h() + mo5710a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        }
        return bVar;
    }
}
