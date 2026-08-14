package com.byazt.whp;

import com.anythink.core.p215e.C5273l;
import com.byazt.p503lk.C8798a;
import com.byazt.p503lk.C8799dt;
import com.byazt.p503lk.C8800i;
import com.byazt.p503lk.C8801t;
import com.byazt.p503lk.C8802vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.whp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 591, 16})
public class C10447vf {
    /* JADX INFO: renamed from: vf */
    public static C8799dt m51001vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8799dt c8799dt = new C8799dt();
        c8799dt.m40938vf(jSONObject.optString("type"));
        c8799dt.m40936a(jSONObject.optString("event"));
        return c8799dt;
    }

    /* JADX INFO: renamed from: a */
    public static C8800i m50997a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8800i c8800i = new C8800i();
        c8800i.m40944vf(jSONObject.optString("type"));
        c8800i.m40943vf(jSONObject.optLong("time"));
        c8800i.m40940a(jSONObject.optLong(C5273l.a.f18687ac));
        return c8800i;
    }

    /* JADX INFO: renamed from: dt */
    private static C8802vf m50998dt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8802vf c8802vf = new C8802vf();
        c8802vf.m40968vf(jSONObject.optString(AtomString.ATOM_function));
        c8802vf.m40962a(jSONObject.optString("as"));
        c8802vf.m40965t(jSONObject.optString(AtomString.ATOM_EXT_filter));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("trigger");
        if (jSONObjectOptJSONObject != null) {
            c8802vf.m40967vf(m51001vf(jSONObjectOptJSONObject));
        }
        return c8802vf;
    }

    /* JADX INFO: renamed from: t */
    public static C8798a m51000t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8798a c8798a = new C8798a();
        c8798a.m40935vf(jSONObject.optString("value"));
        c8798a.m40933a(jSONObject.optString("as"));
        return c8798a;
    }

    /* JADX INFO: renamed from: i */
    private static C8801t m50999i(JSONObject jSONObject) {
        C8798a c8798aM51000t;
        C8802vf c8802vfM50998dt;
        if (jSONObject == null) {
            return null;
        }
        C8801t c8801t = new C8801t();
        c8801t.m40956vf(jSONObject.optString("ruleId"));
        c8801t.m40958vf(jSONObject.optBoolean("getAds"));
        c8801t.m40954vf((float) jSONObject.optDouble("rate"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WeexContainerFragment.KEY_CONFIG);
        if (jSONObjectOptJSONObject != null) {
            c8801t.m40946a(jSONObjectOptJSONObject.optString(AtomString.ATOM_EXT_filter));
            c8801t.m40952t(jSONObjectOptJSONObject.optString("groupBy"));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(AtomString.ATOM_EXT_window);
            if (jSONObjectOptJSONObject2 != null) {
                c8801t.m40955vf(m50997a(jSONObjectOptJSONObject2));
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("aggregate");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject3 != null && (c8802vfM50998dt = m50998dt(jSONObjectOptJSONObject3)) != null) {
                        arrayList.add(c8802vfM50998dt);
                    }
                }
                c8801t.m40957vf(arrayList);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("outputs");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject4 != null && (c8798aM51000t = m51000t(jSONObjectOptJSONObject4)) != null) {
                        arrayList2.add(c8798aM51000t);
                    }
                }
                c8801t.m40947a(arrayList2);
            }
        }
        return c8801t;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C8801t> m51002vf(JSONArray jSONArray) {
        C8801t c8801tM50999i;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (c8801tM50999i = m50999i(jSONObjectOptJSONObject)) != null) {
                        arrayList.add(c8801tM50999i);
                    }
                }
                return arrayList;
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
