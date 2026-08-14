package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1349j3.C18107a;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18356k extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final JSONObject f68023a;

    /* JADX INFO: renamed from: b */
    public final int f68024b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18079h f68025c;

    public C18356k(int i, AbstractC18079h abstractC18079h, String str, LinkedHashMap linkedHashMap) {
        this.f68024b = i;
        this.f68025c = abstractC18079h;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f68023a = new JSONObject(str);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                this.f68023a.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        AbstractC18075d abstractC18075d;
        Map mapMo76534e = super.mo76534e();
        AbstractC18079h abstractC18079h = this.f68025c;
        if (abstractC18079h != null && (abstractC18075d = abstractC18079h.f66791w) != null && AbstractC19070p.m77977a(abstractC18075d, this.f68024b)) {
            String strM78292p = AbstractC19244h.m78292p();
            if (!TextUtils.isEmpty(strM78292p)) {
                ((HashMap) mapMo76534e).put(RequestParamsUtils.USER_AGENT_KEY, strM78292p);
            }
        }
        return mapMo76534e;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        return AbstractC18349d.m77363a(this.f68023a.toString());
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C18107a c18107a;
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        String str = "";
        if (c19181aM78058a != null && (c18107a = c19181aM78058a.f70635F) != null) {
            str = c18107a.f67138c;
        }
        return TextUtils.isEmpty(str) ? "https://adx-tk-sz.statisticslinks.com/v1" : str;
    }
}
