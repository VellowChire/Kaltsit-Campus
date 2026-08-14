package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.bf */
/* JADX INFO: compiled from: OfflineUpdateCityHandlerAbstract.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3838bf extends AbstractC3855bw<String, List<OfflineMapProvince>> {

    /* JADX INFO: renamed from: d */
    public Context f6044d;

    public C3838bf(Context context, String str) {
        super(context, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m3527a(Context context) {
        this.f6044d = context;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List<OfflineMapProvince> mo3483a(JSONObject jSONObject) throws AMapException {
        try {
            if (this.f6044d != null) {
                C3854bv.m3627c(jSONObject.toString(), this.f6044d);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "OfflineUpdateCityHandlerAbstract", "loadData jsonInit");
            th.printStackTrace();
        }
        try {
            Context context = this.f6044d;
            if (context != null) {
                return C3854bv.m3618a(jSONObject, context);
            }
            return null;
        } catch (JSONException e) {
            C3987gv.m4789b(e, "OfflineUpdateCityHandlerAbstract", "loadData parseJson");
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: a */
    public final JSONObject mo3485a(C3946fh.b bVar) {
        JSONObject jSONObject;
        if (bVar == null || (jSONObject = bVar.f6729f) == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("015");
        if (!jSONObjectOptJSONObject.has("result")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("result", new JSONObject().put("offlinemap_with_province_vfour", jSONObjectOptJSONObject));
                return jSONObject2;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObjectOptJSONObject;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: a */
    public final String mo3484a() {
        return "015";
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: b */
    public final Map<String, String> mo3486b() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("mapver", this.f6104a);
        return hashtable;
    }
}
