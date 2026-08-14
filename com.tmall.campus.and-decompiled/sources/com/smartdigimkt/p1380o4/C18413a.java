package com.smartdigimkt.p1380o4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.o4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18413a extends AbstractC18416d {

    /* JADX INFO: renamed from: c */
    public final List f68111c;

    /* JADX INFO: renamed from: d */
    public final int f68112d;

    /* JADX INFO: renamed from: e */
    public boolean f68113e;

    public C18413a(ArrayList arrayList) {
        this.f68111c = arrayList;
        this.f68112d = arrayList.size();
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final int mo77395a() {
        return 2;
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: b */
    public final byte[] mo77397b() {
        return AbstractC18416d.m77401a(m77398c());
    }

    /* JADX INFO: renamed from: c */
    public final String m77398c() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(4);
        JSONObject jSONObjectM77026a = AbstractC18020a.m77026a(4, (List) null);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            JSONArray jSONArray = new JSONArray();
            List list = this.f68111c;
            if (list != null && list.size() > 0) {
                for (String str : this.f68111c) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(new JSONObject(str));
                    }
                }
            }
            jSONObjectM77025a.put("data", jSONArray);
        } catch (Exception unused) {
        }
        try {
            jSONObjectM77026a.put(C4902f.f15116S, this.f68116a);
            jSONObjectM77026a.put(C4902f.f15118U, this.f68117b);
        } catch (Exception unused2) {
        }
        HashMap map = new HashMap();
        String strM78249b = AbstractC19240d.m78249b(jSONObjectM77025a.toString());
        String strM78249b2 = AbstractC19240d.m78249b(jSONObjectM77026a.toString());
        map.put(C4902f.f15113P, "1.0");
        map.put("p", strM78249b);
        map.put(C4902f.f15121X, strM78249b2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str2 : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
        }
        map.put("sign", AbstractC19245i.m78313a(C19229g.m78213f().m78222b() + sb.toString()));
        return new JSONObject((Map<?, ?>) map).toString();
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final void mo77396a(int i, String str, String str2) {
        if (this.f68113e) {
            C19040s.m77953a().m77954a(3, "", "", m77398c(), C18241d.m77299a(1001));
        }
    }
}
