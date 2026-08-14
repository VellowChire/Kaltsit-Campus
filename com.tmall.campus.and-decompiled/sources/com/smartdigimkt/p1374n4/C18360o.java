package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1367m3.C18239b;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18360o extends AbstractC18349d {

    /* JADX INFO: renamed from: c */
    public final List f68033c;

    /* JADX INFO: renamed from: e */
    public final int f68035e;

    /* JADX INFO: renamed from: d */
    public boolean f68034d = false;

    /* JADX INFO: renamed from: a */
    public final String f68031a = C19229g.m78213f().m78214a();

    /* JADX INFO: renamed from: b */
    public final String f68032b = C19229g.m78213f().m78222b();

    public C18360o(int i, ArrayList arrayList) {
        this.f68035e = i;
        this.f68033c = arrayList;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(6);
        JSONObject jSONObjectM77026a = AbstractC18020a.m77026a(6, (List) null);
        try {
            jSONObjectM77025a.put("app_id", this.f68031a);
            jSONObjectM77025a.put(C4902f.f15116S, this.f68035e);
            Iterator<String> itKeys = jSONObjectM77026a.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM77025a.put(next, jSONObjectM77026a.opt(next));
            }
        } catch (Throwable unused) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return 6;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        return AbstractC18349d.m77363a(mo76537i());
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: i */
    public final String mo76537i() {
        JSONObject jSONObject = new JSONObject();
        String strM78249b = AbstractC19240d.m78249b(mo76532b().toString());
        JSONArray jSONArray = new JSONArray();
        List list = this.f68033c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM77295a = ((C18239b) it.next()).m77295a();
                if (this.f68034d) {
                    try {
                        jSONObjectM77295a.put(C4902f.f15117T, 1);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                jSONArray.put(jSONObjectM77295a);
            }
        }
        String strM78249b2 = AbstractC19240d.m78249b(jSONArray.toString());
        String strM78313a = AbstractC19245i.m78313a(this.f68032b + "api_ver=1.0&common=" + strM78249b + "&data=" + strM78249b2);
        try {
            jSONObject.put("common", strM78249b);
            jSONObject.put("data", strM78249b2);
            jSONObject.put(C4902f.f15113P, "1.0");
            jSONObject.put("sign", strM78313a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        String str = c19181aM78058a != null ? c19181aM78058a.f70672l : "";
        return TextUtils.isEmpty(str) ? "https://tk.statisticslinks.com/v2/open/a_tk" : str;
    }
}
