package com.smartdigimkt.p1380o4;

import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1367m3.C18239b;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.smartdigimkt.o4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18418f extends AbstractC18416d {

    /* JADX INFO: renamed from: c */
    public final List f68122c;

    public C18418f(ArrayList arrayList) {
        this.f68122c = arrayList;
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final int mo77395a() {
        return 8;
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: b */
    public final byte[] mo77397b() {
        List list = this.f68122c;
        return (list == null || list.size() <= 0) ? new byte[0] : AbstractC18416d.m77401a(m77404a(false));
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final void mo77396a(int i, String str, String str2) {
        String str3 = str2 + SymbolExpUtil.SYMBOL_COLON + i;
        List list = this.f68122c;
        AbstractC19029h.m77937a(Common.tkStr, "", str, str3, (String) null, String.valueOf(list != null ? list.size() : 0), String.valueOf(1));
        C19040s.m77953a().m77954a(3, "", "", m77404a(true), C18241d.m77299a(1000));
    }

    /* JADX INFO: renamed from: a */
    public final String m77404a(boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(6);
        JSONObject jSONObjectM77026a = AbstractC18020a.m77026a(6, (List) null);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            jSONObjectM77025a.put(C4902f.f15116S, this.f68116a);
            jSONObjectM77025a.put(C4902f.f15118U, this.f68117b);
            Iterator<String> itKeys = jSONObjectM77026a.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM77025a.put(next, jSONObjectM77026a.opt(next));
            }
        } catch (JSONException unused) {
        }
        String strM78249b = AbstractC19240d.m78249b(jSONObjectM77025a.toString());
        JSONArray jSONArray = new JSONArray();
        List list = this.f68122c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM77295a = ((C18239b) it.next()).m77295a();
                if (z) {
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
        String strM78313a = AbstractC19245i.m78313a(C19229g.m78213f().m78222b() + "api_ver=1.0&common=" + strM78249b + "&data=" + strM78249b2);
        try {
            jSONObject.put("common", strM78249b);
            jSONObject.put("data", strM78249b2);
            jSONObject.put(C4902f.f15113P, "1.0");
            jSONObject.put("sign", strM78313a);
        } catch (Exception unused2) {
        }
        return jSONObject.toString();
    }
}
