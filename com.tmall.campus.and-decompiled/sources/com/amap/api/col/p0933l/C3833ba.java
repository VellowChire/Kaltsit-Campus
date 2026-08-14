package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.maps.AMapException;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONObject;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.amap.api.col.3l.ba */
/* JADX INFO: compiled from: OfflineInitHandlerAbstract.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3833ba extends AbstractC3855bw<String, C3831az> {
    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3831az mo3483a(JSONObject jSONObject) throws AMapException {
        return m3482b(jSONObject);
    }

    public C3833ba(Context context, String str) {
        super(context, str);
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: a */
    public final JSONObject mo3485a(C3946fh.b bVar) {
        JSONObject jSONObject;
        if (bVar == null || (jSONObject = bVar.f6729f) == null) {
            return null;
        }
        return jSONObject.optJSONObject("016");
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: a */
    public final String mo3484a() {
        return "016";
    }

    @Override // com.amap.api.col.p0933l.AbstractC3855bw
    /* JADX INFO: renamed from: b */
    public final Map<String, String> mo3486b() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("mapver", this.f6104a);
        return hashtable;
    }

    /* JADX INFO: renamed from: b */
    public static C3831az m3482b(JSONObject jSONObject) throws AMapException {
        C3831az c3831az = new C3831az();
        try {
            String strOptString = jSONObject.optString(C25842a.f78984d, "");
            if (strOptString.equals("0")) {
                c3831az.m3475a(false);
            } else if (strOptString.equals("1")) {
                c3831az.m3475a(true);
            }
            c3831az.m3474a(jSONObject.optString("version", ""));
        } catch (Throwable th) {
            C3987gv.m4789b(th, "OfflineInitHandlerAbstract", "loadData parseJson");
        }
        return c3831az;
    }
}
