package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.col.p094s.C4127ak;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.ab */
/* JADX INFO: compiled from: PoiSearchKeywordsHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4118ab extends AbstractC4264y<C4122af, PoiResult> {

    /* JADX INFO: renamed from: g */
    public int f8089g;

    /* JADX INFO: renamed from: h */
    public boolean f8090h;

    /* JADX INFO: renamed from: i */
    public List<String> f8091i;

    /* JADX INFO: renamed from: j */
    public List<SuggestionCity> f8092j;

    public C4118ab(Context context, C4122af c4122af) {
        super(context, c4122af);
        this.f8089g = 0;
        this.f8090h = false;
        this.f8091i = new ArrayList();
        this.f8092j = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        String str = C4248i.m6604a() + "/place";
        T t = ((AbstractC4116a) this).f8082b;
        if (((C4122af) t).f8101b == null) {
            return str + "/text?";
        }
        if (((C4122af) t).f8101b.getShape().equals("Bound")) {
            String str2 = str + "/around?";
            this.f8090h = true;
            return str2;
        }
        if (!((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getShape().equals("Rectangle") && !((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getShape().equals("Polygon")) {
            return str;
        }
        return str + "/polygon?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final PoiResult mo5698a(String str) throws AMapException {
        JSONObject jSONObject;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((AbstractC4116a) this).f8082b;
            return PoiResult.createPagedResult(((C4122af) t).f8100a, ((C4122af) t).f8101b, this.f8091i, this.f8092j, ((C4122af) t).f8100a.getPageSize(), this.f8089g, arrayList);
        }
        try {
            jSONObject = new JSONObject(str);
            this.f8089g = jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
            arrayList = C4257r.m6678c(jSONObject);
        } catch (JSONException e) {
            C4249j.m6618a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            C4249j.m6618a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        if (!jSONObject.has("suggestion")) {
            T t2 = ((AbstractC4116a) this).f8082b;
            return PoiResult.createPagedResult(((C4122af) t2).f8100a, ((C4122af) t2).f8101b, this.f8091i, this.f8092j, ((C4122af) t2).f8100a.getPageSize(), this.f8089g, arrayList);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
        if (jSONObjectOptJSONObject == null) {
            T t3 = ((AbstractC4116a) this).f8082b;
            return PoiResult.createPagedResult(((C4122af) t3).f8100a, ((C4122af) t3).f8101b, this.f8091i, this.f8092j, ((C4122af) t3).f8100a.getPageSize(), this.f8089g, arrayList);
        }
        this.f8092j = C4257r.m6654a(jSONObjectOptJSONObject);
        this.f8091i = C4257r.m6670b(jSONObjectOptJSONObject);
        ArrayList<PoiItem> arrayList2 = arrayList;
        T t4 = ((AbstractC4116a) this).f8082b;
        return PoiResult.createPagedResult(((C4122af) t4).f8100a, ((C4122af) t4).f8101b, this.f8091i, this.f8092j, ((C4122af) t4).f8100a.getPageSize(), this.f8089g, arrayList2);
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return m5712a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private String m5712a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        T t = ((AbstractC4116a) this).f8082b;
        if (((C4122af) t).f8101b != null) {
            if (((C4122af) t).f8101b.getShape().equals("Bound")) {
                if (z) {
                    double dM6610a = C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getCenter().getLongitude());
                    double dM6610a2 = C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(dM6610a + SymbolExpUtil.SYMBOL_COMMA + dM6610a2);
                }
                sb.append("&radius=");
                sb.append(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getRange());
                sb.append("&sortrule=");
                sb.append(m5713b(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.isDistanceSort()));
            } else if (((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getLowerLeft();
                LatLonPoint upperRight = ((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getUpperRight();
                double dM6610a3 = C4249j.m6610a(lowerLeft.getLatitude());
                double dM6610a4 = C4249j.m6610a(lowerLeft.getLongitude());
                double dM6610a5 = C4249j.m6610a(upperRight.getLatitude());
                sb.append("&polygon=" + dM6610a4 + SymbolExpUtil.SYMBOL_COMMA + dM6610a3 + ";" + C4249j.m6610a(upperRight.getLongitude()) + SymbolExpUtil.SYMBOL_COMMA + dM6610a5);
            } else if (((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getShape().equals("Polygon") && (polyGonList = ((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getPolyGonList()) != null && polyGonList.size() > 0) {
                sb.append("&polygon=" + C4249j.m6615a(polyGonList));
            }
        }
        String city = ((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getCity();
        if (!AbstractC4264y.m6771c(city)) {
            String strM5807b = AbstractC4143b.m5807b(city);
            sb.append("&city=");
            sb.append(strM5807b);
        }
        String strM5807b2 = AbstractC4143b.m5807b(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getQueryString());
        if (!AbstractC4264y.m6771c(strM5807b2)) {
            sb.append("&keywords=");
            sb.append(strM5807b2);
        }
        sb.append("&offset=");
        sb.append(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getPageSize());
        sb.append("&page=");
        sb.append(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getPageNum());
        String building = ((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getBuilding());
        }
        String strM5807b3 = AbstractC4143b.m5807b(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getCategory());
        if (!AbstractC4264y.m6771c(strM5807b3)) {
            sb.append("&types=");
            sb.append(strM5807b3);
        }
        if (!AbstractC4264y.m6771c(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getExtensions())) {
            sb.append("&extensions=");
            sb.append(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&key=");
        sb.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (((C4122af) ((AbstractC4116a) this).f8082b).f8100a.isRequireSubPois()) {
            sb.append("&children=1");
        } else {
            sb.append("&children=0");
        }
        if (this.f8090h) {
            if (((C4122af) ((AbstractC4116a) this).f8082b).f8100a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        T t2 = ((AbstractC4116a) this).f8082b;
        if (((C4122af) t2).f8101b == null && ((C4122af) t2).f8100a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(m5713b(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.isDistanceSort()));
            double dM6610a6 = C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getLocation().getLongitude());
            double dM6610a7 = C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8100a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(dM6610a6 + SymbolExpUtil.SYMBOL_COMMA + dM6610a7);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m5713b(boolean z) {
        if (z) {
            return "distance";
        }
        return "weight";
    }

    /* JADX INFO: renamed from: j */
    private static C4127ak m5714j() {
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
        if (this.f8090h) {
            C4127ak c4127akM5714j = m5714j();
            double dM5751a = c4127akM5714j != null ? c4127akM5714j.m5751a() : 0.0d;
            bVar.f8111a = mo5711h() + m5712a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
            if (((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getShape().equals("Bound")) {
                bVar.f8112b = new C4127ak.a(C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getCenter().getLatitude()), C4249j.m6610a(((C4122af) ((AbstractC4116a) this).f8082b).f8101b.getCenter().getLongitude()), dM5751a);
            }
        } else {
            bVar.f8111a = mo5711h() + mo5710a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        }
        return bVar;
    }
}
