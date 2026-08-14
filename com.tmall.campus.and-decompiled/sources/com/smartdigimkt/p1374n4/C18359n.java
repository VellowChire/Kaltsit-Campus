package com.smartdigimkt.p1374n4;

import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1367m3.C18241d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18359n extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final C18241d f68029a;

    /* JADX INFO: renamed from: b */
    public final boolean f68030b;

    public C18359n(C18241d c18241d, boolean z) {
        this.f68029a = c18241d;
        this.f68030b = z;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        String str = this.f68029a.f67791c;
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
        JSONObject jSONObject;
        try {
            String str = this.f68029a.f67791c;
            boolean z = str != null && str.contains("gzip");
            try {
                jSONObject = new JSONObject(this.f68029a.f67793e);
            } catch (Exception e) {
                e = e;
                jSONObject = null;
            }
            try {
                if (this.f68030b) {
                    jSONObject.put(C4902f.f15117T, 1);
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
            return z ? jSONObject != null ? AbstractC18349d.m77363a(jSONObject.toString()) : new byte[0] : jSONObject != null ? jSONObject.toString().getBytes() : new byte[0];
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return this.f68029a.f67790b;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        return this.f68029a.f67792d;
    }
}
