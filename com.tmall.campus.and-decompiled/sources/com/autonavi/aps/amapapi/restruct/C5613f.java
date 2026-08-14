package com.autonavi.aps.amapapi.restruct;

import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.maps.model.MyLocationStyle;
import com.anythink.core.common.p157m.C4902f;
import com.autonavi.aps.amapapi.utils.C5628b;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.f */
/* JADX INFO: compiled from: HistoryLocation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5613f {

    /* JADX INFO: renamed from: a */
    public int f20661a = 0;

    /* JADX INFO: renamed from: b */
    public double f20662b = 0.0d;

    /* JADX INFO: renamed from: c */
    public double f20663c = 0.0d;

    /* JADX INFO: renamed from: d */
    public long f20664d = 0;

    /* JADX INFO: renamed from: e */
    public int f20665e = 0;

    /* JADX INFO: renamed from: f */
    public int f20666f = 0;

    /* JADX INFO: renamed from: g */
    public int f20667g = 63;

    /* JADX INFO: renamed from: h */
    public int f20668h = 0;

    /* JADX INFO: renamed from: a */
    public final String m17452a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("time", this.f20664d);
            jSONObject.put(C4902f.f15101D, this.f20663c);
            jSONObject.put("lat", this.f20662b);
            jSONObject.put(BQCCameraParam.FOCUS_AREA_RADIUS, this.f20665e);
            jSONObject.put(MyLocationStyle.LOCATION_TYPE, this.f20661a);
            jSONObject.put("reType", this.f20667g);
            jSONObject.put("reSubType", this.f20668h);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m17453a(JSONObject jSONObject) {
        try {
            this.f20662b = jSONObject.optDouble("lat", this.f20662b);
            this.f20663c = jSONObject.optDouble(C4902f.f15101D, this.f20663c);
            this.f20661a = jSONObject.optInt(MyLocationStyle.LOCATION_TYPE, this.f20661a);
            this.f20667g = jSONObject.optInt("reType", this.f20667g);
            this.f20668h = jSONObject.optInt("reSubType", this.f20668h);
            this.f20665e = jSONObject.optInt(BQCCameraParam.FOCUS_AREA_RADIUS, this.f20665e);
            this.f20664d = jSONObject.optLong("time", this.f20664d);
        } catch (Throwable th) {
            C5628b.m17647a(th, "CoreUtil", "transformLocation");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5613f.class == obj.getClass()) {
            C5613f c5613f = (C5613f) obj;
            if (this.f20661a == c5613f.f20661a && Double.compare(c5613f.f20662b, this.f20662b) == 0 && Double.compare(c5613f.f20663c, this.f20663c) == 0 && this.f20664d == c5613f.f20664d && this.f20665e == c5613f.f20665e && this.f20666f == c5613f.f20666f && this.f20667g == c5613f.f20667g && this.f20668h == c5613f.f20668h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f20661a), Double.valueOf(this.f20662b), Double.valueOf(this.f20663c), Long.valueOf(this.f20664d), Integer.valueOf(this.f20665e), Integer.valueOf(this.f20666f), Integer.valueOf(this.f20667g), Integer.valueOf(this.f20668h));
    }
}
