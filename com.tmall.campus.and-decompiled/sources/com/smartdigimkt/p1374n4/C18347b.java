package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1338h4.AbstractC18020a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18347b extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final int f68005a;

    /* JADX INFO: renamed from: b */
    public final List f68006b;

    public C18347b(int i, ArrayList arrayList) {
        this.f68005a = i;
        this.f68006b = arrayList;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: b */
    public final JSONObject mo76532b() {
        JSONObject jSONObjectM77025a = AbstractC18020a.m77025a(4);
        try {
            jSONObjectM77025a.put("app_id", C19229g.m78213f().m78214a());
            JSONArray jSONArray = new JSONArray();
            List list = this.f68006b;
            if (list != null && !list.isEmpty()) {
                for (String str : this.f68006b) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(new JSONObject(str));
                    }
                }
            }
            jSONObjectM77025a.put("data", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObjectM77025a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: c */
    public final int mo76533c() {
        return 4;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: g */
    public final JSONObject mo77361g() {
        JSONObject jSONObjectM77026a = AbstractC18020a.m77026a(4, (List) null);
        try {
            jSONObjectM77026a.put(C4902f.f15116S, this.f68005a);
        } catch (Throwable unused) {
        }
        return jSONObjectM77026a;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        return AbstractC18349d.m77363a(mo76537i());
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
        String str = c19181aM78058a != null ? c19181aM78058a.f70675o : "";
        return TextUtils.isEmpty(str) ? "https://da.statisticslinks.com/v1/open/da" : str;
    }
}
