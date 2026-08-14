package com.smartdigimkt.p1374n4;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.n4.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18355j extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final int f68019a;

    /* JADX INFO: renamed from: b */
    public String f68020b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18079h f68021c;

    /* JADX INFO: renamed from: d */
    public final Map f68022d;

    public C18355j(int i, AbstractC18079h abstractC18079h, String str, LinkedHashMap linkedHashMap) {
        this.f68019a = i;
        this.f68020b = str;
        this.f68021c = abstractC18079h;
        this.f68022d = linkedHashMap;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: e */
    public final Map mo76534e() {
        if (this.f68021c == null) {
            return null;
        }
        HashMap map = new HashMap();
        AbstractC18075d abstractC18075d = this.f68021c.f66791w;
        if (abstractC18075d != null && AbstractC19070p.m77977a(abstractC18075d, this.f68019a)) {
            String strM78292p = AbstractC19244h.m78292p();
            if (!TextUtils.isEmpty(strM78292p)) {
                map.put(RequestParamsUtils.USER_AGENT_KEY, strM78292p);
            }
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
        if (this.f68022d != null && !TextUtils.isEmpty(this.f68020b)) {
            try {
                for (Map.Entry entry : this.f68022d.entrySet()) {
                    String str = (String) entry.getKey();
                    this.f68020b = this.f68020b.replaceAll("\\{" + str + "\\}", (String) entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
        return this.f68020b;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m77364l() {
        AbstractC18075d abstractC18075d;
        int i;
        boolean z = true;
        try {
            AbstractC18079h abstractC18079h = this.f68021c;
            if (abstractC18079h == null || (abstractC18075d = abstractC18079h.f66791w) == null) {
                return true;
            }
            int i2 = this.f68019a;
            if (i2 == 8) {
                int i3 = abstractC18075d.f66867Y;
                if (i3 != 1 && i3 == 2) {
                    z = false;
                }
            } else if (i2 == 9 && (i = abstractC18075d.f66864X) != 1 && i == 2) {
                z = false;
            }
        } catch (Throwable unused) {
        }
        return z;
    }
}
