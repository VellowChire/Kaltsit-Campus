package com.smartdigimkt.p1430w4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.w4.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19182b {

    /* JADX INFO: renamed from: a */
    public JSONObject f70687a;

    /* JADX INFO: renamed from: b */
    public HashMap f70688b;

    /* JADX INFO: renamed from: c */
    public HashMap f70689c;

    /* JADX INFO: renamed from: d */
    public HashMap f70690d;

    /* JADX INFO: renamed from: a */
    public final void m78141a(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("cached");
        Map mapM78140a = m78140a();
        if (!TextUtils.isEmpty(strOptString) && this.f70687a != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString2 = jSONObject2.optString(next);
                    String str2 = (String) ((HashMap) mapM78140a).get(next);
                    jSONObject.put(next, this.f70687a.opt(next));
                    if (!TextUtils.equals(strOptString2, str2)) {
                        String str3 = TextUtils.isEmpty(str) ? "1" : "2";
                        C18240c c18240c = new C18240c(null, null);
                        c18240c.f67763a = "3000007";
                        if (!TextUtils.isEmpty(str)) {
                            c18240c.f67765c = str;
                        }
                        c18240c.f67774l = str3;
                        c18240c.f67775m = next;
                        c18240c.f67776n = strOptString2;
                        c18240c.f67777o = str2;
                        AbstractC19029h.m77931a(c18240c);
                        jSONObject2.put(next, str2);
                    }
                }
                jSONObject.put("cached", jSONObject2.toString());
            } catch (Throwable unused) {
            }
        }
        if (this instanceof C19181a) {
            try {
                if (!TextUtils.isEmpty(((C19181a) this).f70655Z)) {
                    if (((C19181a) this).f70658c0 == null) {
                        new ArrayList();
                    }
                    ArrayList arrayList = ((C19181a) this).f70658c0;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.size() > 0 && !TextUtils.equals(((C19181a) this).f70655Z, jSONObject.optString("at_a_cg", ""))) {
                        ArrayList arrayList2 = ((C19181a) this).f70658c0;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            C18479n.m77464a().m77468a(AbstractC19245i.m78314b((String) it.next()));
                        }
                    }
                }
                if (!TextUtils.isEmpty(((C19181a) this).f70656a0)) {
                    if (((C19181a) this).f70659d0 == null) {
                        new ArrayList();
                    }
                    ArrayList arrayList3 = ((C19181a) this).f70659d0;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    if (arrayList3.size() > 0 && !TextUtils.equals(((C19181a) this).f70656a0, jSONObject.optString("at_a_re", ""))) {
                        ArrayList arrayList4 = ((C19181a) this).f70659d0;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            C18479n.m77464a().m77468a(AbstractC19245i.m78314b((String) it2.next()));
                        }
                    }
                }
                if (TextUtils.isEmpty(((C19181a) this).f70657b0)) {
                    return;
                }
                if (((C19181a) this).f70661e0 == null) {
                    new ArrayList();
                }
                ArrayList arrayList5 = ((C19181a) this).f70661e0;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                if (arrayList5.size() <= 0 || TextUtils.equals(((C19181a) this).f70657b0, jSONObject.optString("at_a_rc", ""))) {
                    return;
                }
                ArrayList arrayList6 = ((C19181a) this).f70661e0;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    C18479n.m77464a().m77468a(AbstractC19245i.m78314b((String) it3.next()));
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78143b(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("cached");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.f70688b = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m78142a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(C4902f.f15167aq);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.f70689c = map;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Map m78140a() {
        try {
            if (this.f70690d == null) {
                HashMap map = new HashMap();
                this.f70690d = map;
                HashMap map2 = this.f70688b;
                if (map2 != null) {
                    map.putAll(map2);
                }
                HashMap map3 = this.f70689c;
                if (map3 != null) {
                    this.f70690d.putAll(map3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f70690d;
    }
}
