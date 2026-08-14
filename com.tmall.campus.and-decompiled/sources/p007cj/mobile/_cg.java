package p007cj.mobile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _cg {

    /* JADX INFO: renamed from: _f */
    public String f499_f;

    /* JADX INFO: renamed from: _e */
    public HashMap f498_e = new HashMap();

    /* JADX INFO: renamed from: _d */
    public HashMap f497_d = new HashMap();

    /* JADX INFO: renamed from: _a */
    public HashMap f494_a = new HashMap();

    /* JADX INFO: renamed from: _b */
    public HashMap f495_b = new HashMap();

    /* JADX INFO: renamed from: _c */
    public HashMap f496_c = new HashMap();

    /* JADX INFO: renamed from: cj.mobile._cg$_a */
    public static class C1482_a {

        /* JADX INFO: renamed from: _a */
        public boolean f500_a;

        /* JADX INFO: renamed from: _b */
        public int f501_b;

        public C1482_a(boolean z, int i) {
            this.f500_a = z;
            this.f501_b = i;
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m508_a(String str, _ck _ckVar) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("slotBiddings");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        _cj _cjVar = new _cj();
                        _cjVar.m520_a(jSONObjectOptJSONObject, _ckVar);
                        String str2 = _cjVar.f553_a;
                        this.f496_c.put(str2, new C1482_a(_cjVar.f555_c, _cjVar.f556_d));
                        this.f497_d.put(str2, Integer.valueOf(_cjVar.f558_f));
                        for (_ci _ciVar : _cjVar.f575_w) {
                            List arrayList = (List) this.f494_a.get(str2);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                this.f494_a.put(str2, arrayList);
                            }
                            arrayList.add(_ciVar);
                        }
                        HashMap map = _cjVar.f576_x;
                        if (map != null) {
                            this.f495_b.put(str2, map);
                        }
                        this.f498_e.put(str2, _cjVar);
                    }
                }
            }
            this.f499_f = str;
            return true;
        } catch (JSONException e) {
            Logger.m1205e(e.getMessage());
            return false;
        }
    }
}
