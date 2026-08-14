package com.smartdigimkt.p1368m4;

import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18350e;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1430w4.C19185e;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18248f extends AbstractC18244b {
    public C18248f(C18350e c18350e) {
        super(c18350e);
    }

    @Override // com.smartdigimkt.p1368m4.AbstractC18244b
    /* JADX INFO: renamed from: a */
    public final Object mo76527a(Object obj) {
        C19185e c19185e;
        try {
            AbstractC18349d abstractC18349d = this.f67801d;
            String str = "";
            if ((abstractC18349d instanceof C18350e) && (c19185e = ((C18350e) abstractC18349d).f68009b) != null) {
                str = c19185e.f70706e;
            }
            AbstractC19029h.m77913a(this.f67806i, System.currentTimeMillis(), C4875g.f14994i, str);
            return new JSONObject(obj.toString());
        } catch (Throwable unused) {
            return null;
        }
    }
}
