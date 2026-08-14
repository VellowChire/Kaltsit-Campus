package com.smartdigimkt.p1368m4;

import com.smartdigimkt.p1308d0.C17631d;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18355j;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1437y.C19209d;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m4.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18254l extends AbstractC18244b {

    /* JADX INFO: renamed from: j */
    public boolean f67811j;

    /* JADX INFO: renamed from: k */
    public final C18016a f67812k;

    public C18254l(int i, String str, AbstractC18079h abstractC18079h, LinkedHashMap linkedHashMap, C18016a c18016a) {
        super(new C18355j(i, abstractC18079h, str, linkedHashMap));
        this.f67811j = false;
        this.f67812k = c18016a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo77304a(int i) {
        boolean z;
        String string;
        if (i == 302 || i == 301 || i == 307) {
            AbstractC18349d abstractC18349d = this.f67801d;
            if (abstractC18349d != null) {
                C18355j c18355j = abstractC18349d instanceof C18355j ? (C18355j) abstractC18349d : null;
                if (c18355j != null && !c18355j.m77364l()) {
                    AbstractC18079h abstractC18079h = c18355j.f68021c;
                    if (abstractC18079h != null) {
                        int i2 = c18355j.f68019a;
                        String strMo76539k = c18355j.mo76539k();
                        if (i2 == 8) {
                            AbstractC19029h.m77925a(abstractC18079h, this.f67812k, "1", strMo76539k);
                            return;
                        } else {
                            if (i2 == 9) {
                                AbstractC19029h.m77925a(abstractC18079h, this.f67812k, "2", strMo76539k);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            }
        }
        if (this.f67811j) {
            this.f67801d.mo76539k();
            C19209d.m78170a().getClass();
            switch (i) {
                case -1003:
                case -1002:
                case -1001:
                case -1000:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            if ((z || ((i < -99 || i >= 200) && i < 400)) && !z) {
                return;
            }
            try {
                string = new JSONObject((Map<?, ?>) this.f67801d.mo76534e()).toString();
            } catch (Throwable unused) {
                string = new JSONObject().toString();
            }
            int iMo76538j = this.f67801d.mo76538j();
            AbstractC18349d abstractC18349d2 = this.f67801d;
            AbstractC18079h abstractC18079h2 = abstractC18349d2 instanceof C18355j ? ((C18355j) abstractC18349d2).f68021c : null;
            if (abstractC18079h2 != null) {
                C19209d c19209dM78170a = C19209d.m78170a();
                String str = this.f67798a;
                long j = abstractC18079h2.f67014s0;
                synchronized (c19209dM78170a) {
                    C17631d c17631d = new C17631d();
                    c17631d.f65390b = iMo76538j;
                    c17631d.f65392d = str;
                    c17631d.f65391c = string;
                    c17631d.f65394f = j;
                    c19209dM78170a.m78172a(c17631d, false);
                }
            }
        }
    }
}
