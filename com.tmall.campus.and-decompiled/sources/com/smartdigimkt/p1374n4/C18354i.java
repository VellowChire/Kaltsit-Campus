package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.n4.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18354i extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f68017a;

    /* JADX INFO: renamed from: b */
    public final boolean f68018b;

    public C18354i(String str, String str2, boolean z) {
        this.f68018b = z;
        this.f68017a = str.replaceAll("\\{req_id\\}", str2 == null ? "" : str2);
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        if (!this.f68018b) {
            return null;
        }
        HashMap map = new HashMap();
        String strM78292p = AbstractC19244h.m78292p();
        if (!TextUtils.isEmpty(strM78292p)) {
            map.put(RequestParamsUtils.USER_AGENT_KEY, strM78292p);
        }
        return map;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        return new byte[0];
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 2;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        return this.f68017a;
    }
}
