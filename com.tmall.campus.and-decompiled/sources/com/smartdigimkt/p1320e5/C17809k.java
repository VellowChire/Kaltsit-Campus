package com.smartdigimkt.p1320e5;

import android.text.TextUtils;
import com.anythink.core.common.C5077r;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18302a;
import com.smartdigimkt.p1371n1.C18303b;
import com.smartdigimkt.p1371n1.C18307f;
import com.smartdigimkt.p1371n1.C18314m;
import com.smartdigimkt.p1371n1.C18316o;
import com.smartdigimkt.p1371n1.C18318q;
import com.smartdigimkt.p1371n1.RunnableC18304c;
import com.smartdigimkt.p1377o1.C18393b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.e5.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17809k extends AbstractC17622c {
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        SDMAdRequest sDMAdRequest = c17620a.f65321b;
        int i = c17620a.f65322c;
        C18016a c18016a = c17620a.f65333n;
        String str = c17620a.f65331l == null ? "place strategy is null" : c17620a.f65332m == null ? "unit group info is null" : c18016a == null ? "ad request info is null" : "";
        if (!TextUtils.isEmpty(str)) {
            c17620a.m76588a(AbstractC17996b.m77003a("10010", "load fail:".concat(str)));
            return false;
        }
        c18016a.f66605r = c17620a.f65331l.f70702E;
        Map<String, Object> extraMap = sDMAdRequest.getExtraMap();
        String str2 = (String) AbstractC19247k.m78325a(extraMap, "my_oid", "");
        boolean zBooleanValue = ((Boolean) AbstractC19247k.m78325a(extraMap, C5077r.f16783b, Boolean.FALSE)).booleanValue();
        if (TextUtils.isEmpty(str2)) {
            c17620a.m76588a(AbstractC17996b.m77003a("10010", "load fail: offerId is null"));
            return false;
        }
        AbstractC18305d c18318q = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new C18318q(c17620a.f65320a, c18016a, str2, zBooleanValue) : new C18307f(c17620a.f65320a, c18016a, str2, zBooleanValue) : new C18302a(c17620a.f65320a, c18016a, str2, zBooleanValue) : new C18316o(c17620a.f65320a, c18016a, str2, zBooleanValue) : new C18314m(c17620a.f65320a, c18016a, str2, zBooleanValue);
        if (c18318q != null) {
            Map<String, Object> customEventMap = sDMAdRequest.getCustomEventMap();
            if (customEventMap == null) {
                customEventMap = new HashMap<>();
            }
            c18318q.f67889f = customEventMap;
            C17808j c17808j = new C17808j(this, c18318q, c17620a);
            try {
                C17633f c17633fM77337b = c18318q.m77337b();
                if (c17633fM77337b != null) {
                    c17808j.mo76785a(c17633fM77337b);
                } else {
                    Map map = c18318q.f67889f;
                    if (map == null || map.isEmpty() || ((Integer) AbstractC19247k.m78325a(c18318q.f67889f, SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, (Object) 0)).intValue() != 1) {
                        C18393b c18393bM77388a = C18393b.m77388a(c18318q.f67884a);
                        C18016a c18016a2 = c18318q.f67885b;
                        c18393bM77388a.m77389a(c18016a2.f66588a, c18318q.f67888e, c18016a2, new C18303b(c18318q, c17808j));
                    } else {
                        C19202e.m78157a().m78165c(new RunnableC18304c(c18318q, c17808j));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                String message = e.getMessage();
                c17808j.f65925b.m76588a(AbstractC17996b.m77003a("10010", "code[ -9999 ],desc[ " + message + " ]"));
                c17808j.f65926c.m76592d(c17808j.f65925b);
            }
        } else {
            c17620a.m76588a(AbstractC17996b.m77003a("10010", "not support format:" + c18016a.f66589b));
        }
        return false;
    }
}
