package com.smartdigimkt.p1374n4;

import com.smartdigimkt.p1308d0.C17631d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18358m extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final C17631d f68028a;

    public C18358m(C17631d c17631d) {
        this.f68028a = c17631d;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        String str = this.f68028a.f65391c;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception unused) {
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
        C17631d c17631d = this.f68028a;
        if (c17631d != null) {
            return c17631d.f65390b;
        }
        return 2;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        C17631d c17631d = this.f68028a;
        return c17631d != null ? c17631d.f65392d : "";
    }
}
