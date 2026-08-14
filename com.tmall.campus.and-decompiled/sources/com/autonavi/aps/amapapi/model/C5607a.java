package com.autonavi.aps.amapapi.model;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.model.a */
/* JADX INFO: compiled from: AMapLocationServer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5607a extends AMapLocation {

    /* JADX INFO: renamed from: d */
    protected String f20571d;

    /* JADX INFO: renamed from: e */
    boolean f20572e;

    /* JADX INFO: renamed from: f */
    String f20573f;

    /* JADX INFO: renamed from: g */
    private String f20574g;

    /* JADX INFO: renamed from: h */
    private String f20575h;

    /* JADX INFO: renamed from: i */
    private int f20576i;

    /* JADX INFO: renamed from: j */
    private String f20577j;

    /* JADX INFO: renamed from: k */
    private int f20578k;

    /* JADX INFO: renamed from: l */
    private String f20579l;

    /* JADX INFO: renamed from: m */
    private JSONObject f20580m;

    /* JADX INFO: renamed from: n */
    private String f20581n;

    /* JADX INFO: renamed from: o */
    private String f20582o;

    /* JADX INFO: renamed from: p */
    private String f20583p;

    public C5607a(String str) {
        super(str);
        this.f20571d = "";
        this.f20574g = null;
        this.f20575h = "";
        this.f20577j = "";
        this.f20578k = 0;
        this.f20579l = AtomString.ATOM_new;
        this.f20580m = null;
        this.f20581n = "";
        this.f20572e = true;
        this.f20573f = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);
        this.f20582o = "";
        this.f20583p = null;
    }

    /* JADX INFO: renamed from: a */
    public final String m17333a() {
        return this.f20574g;
    }

    /* JADX INFO: renamed from: a */
    public final void m17335a(String str) {
        this.f20574g = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m17338b() {
        return this.f20575h;
    }

    /* JADX INFO: renamed from: b */
    public final void m17339b(String str) {
        this.f20575h = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m17341c() {
        return this.f20576i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17342c(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.equals("0")) {
                this.f20576i = 0;
            } else if (str.equals("1")) {
                this.f20576i = 1;
            }
        } else {
            this.f20576i = -1;
        }
        if (this.f20576i == 0) {
            super.setCoordType(AMapLocation.COORD_TYPE_WGS84);
        } else {
            super.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m17343d() {
        return this.f20577j;
    }

    /* JADX INFO: renamed from: d */
    public final void m17344d(String str) {
        this.f20577j = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m17345e() {
        return this.f20579l;
    }

    /* JADX INFO: renamed from: e */
    public final void m17346e(String str) {
        this.f20579l = str;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m17347f() {
        return this.f20580m;
    }

    /* JADX INFO: renamed from: a */
    public final void m17336a(JSONObject jSONObject) {
        this.f20580m = jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public final String m17349g() {
        return this.f20581n;
    }

    /* JADX INFO: renamed from: i */
    private void m17331i(String str) {
        this.f20581n = str;
    }

    /* JADX INFO: renamed from: h */
    public final C5607a m17351h() {
        String strM17349g = m17349g();
        if (TextUtils.isEmpty(strM17349g)) {
            return null;
        }
        String[] strArrSplit = strM17349g.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length != 3) {
            return null;
        }
        C5607a c5607a = new C5607a("");
        c5607a.setProvider(getProvider());
        c5607a.setLongitude(C5635i.m17770c(strArrSplit[0]));
        c5607a.setLatitude(C5635i.m17770c(strArrSplit[1]));
        c5607a.setAccuracy(C5635i.m17775d(strArrSplit[2]));
        c5607a.setCityCode(getCityCode());
        c5607a.setAdCode(getAdCode());
        c5607a.setCountry(getCountry());
        c5607a.setProvince(getProvince());
        c5607a.setCity(getCity());
        c5607a.setTime(getTime());
        c5607a.m17346e(m17345e());
        c5607a.m17342c(String.valueOf(m17341c()));
        if (C5635i.m17752a(c5607a)) {
            return c5607a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m17353i() {
        return this.f20572e;
    }

    /* JADX INFO: renamed from: a */
    public final void m17337a(boolean z) {
        this.f20572e = z;
    }

    /* JADX INFO: renamed from: j */
    public final String m17354j() {
        return this.f20573f;
    }

    /* JADX INFO: renamed from: f */
    public final void m17348f(String str) {
        this.f20573f = str;
    }

    /* JADX INFO: renamed from: j */
    private void m17332j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\*");
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str2 = strArrSplit[i];
            if (!TextUtils.isEmpty(str2)) {
                String[] strArrSplit2 = str2.split(SymbolExpUtil.SYMBOL_COMMA);
                setLongitude(C5635i.m17770c(strArrSplit2[0]));
                setLatitude(C5635i.m17770c(strArrSplit2[1]));
                setAccuracy(C5635i.m17779e(strArrSplit2[2]));
                break;
            }
            i++;
        }
        this.f20582o = str;
    }

    @Override // com.amap.api.location.AMapLocation
    public final JSONObject toJson(int i) {
        try {
            JSONObject json = super.toJson(i);
            if (i == 1) {
                json.put("retype", this.f20577j);
                json.put("cens", this.f20582o);
                json.put("coord", this.f20576i);
                json.put("mcell", this.f20581n);
                json.put("desc", this.f20571d);
                json.put("address", getAddress());
                if (this.f20580m != null && C5635i.m17755a(json, "offpct")) {
                    json.put("offpct", this.f20580m.getString("offpct"));
                }
            } else if (i != 2 && i != 3) {
                return json;
            }
            json.put("type", this.f20579l);
            json.put("isReversegeo", this.f20572e);
            json.put("geoLanguage", this.f20573f);
            return json;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17340b(JSONObject jSONObject) {
        try {
            C5628b.m17645a(this, jSONObject);
            m17346e(jSONObject.optString("type", this.f20579l));
            m17344d(jSONObject.optString("retype", this.f20577j));
            m17332j(jSONObject.optString("cens", this.f20582o));
            m17350g(jSONObject.optString("desc", this.f20571d));
            m17342c(jSONObject.optString("coord", String.valueOf(this.f20576i)));
            m17331i(jSONObject.optString("mcell", this.f20581n));
            m17337a(jSONObject.optBoolean("isReversegeo", this.f20572e));
            m17348f(jSONObject.optString("geoLanguage", this.f20573f));
            if (C5635i.m17755a(jSONObject, "poiid")) {
                setBuildingId(jSONObject.optString("poiid"));
            }
            if (C5635i.m17755a(jSONObject, "pid")) {
                setBuildingId(jSONObject.optString("pid"));
            }
            if (C5635i.m17755a(jSONObject, AtomString.ATOM_EXT_floor)) {
                setFloor(jSONObject.optString(AtomString.ATOM_EXT_floor));
            }
            if (C5635i.m17755a(jSONObject, "flr")) {
                setFloor(jSONObject.optString("flr"));
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AmapLoc", "AmapLoc");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m17350g(String str) {
        this.f20571d = str;
    }

    /* JADX INFO: renamed from: k */
    public final String m17355k() {
        return this.f20583p;
    }

    /* JADX INFO: renamed from: h */
    public final void m17352h(String str) {
        this.f20583p = str;
    }

    /* JADX INFO: renamed from: l */
    public final int m17356l() {
        return this.f20578k;
    }

    /* JADX INFO: renamed from: a */
    public final void m17334a(int i) {
        this.f20578k = i;
    }

    @Override // com.amap.api.location.AMapLocation
    public final String toStr() {
        return toStr(1);
    }

    @Override // com.amap.api.location.AMapLocation
    public final String toStr(int i) {
        JSONObject json;
        try {
            json = toJson(i);
            json.put("nb", this.f20583p);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapLocation", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return json.toString();
    }
}
