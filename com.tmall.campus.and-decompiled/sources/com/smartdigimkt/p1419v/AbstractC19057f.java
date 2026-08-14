package com.smartdigimkt.p1419v;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18080i;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19057f {
    /* JADX INFO: renamed from: a */
    public static HashMap m77971a(AbstractC18074c abstractC18074c) {
        if (abstractC18074c == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("offer_id", abstractC18074c.f66765a);
        map.put("creative_id", abstractC18074c.f66767b);
        map.put("is_deeplink", Integer.valueOf((TextUtils.isEmpty(abstractC18074c.f66785q) && TextUtils.isEmpty(abstractC18074c.f66779k)) ? 0 : 1));
        if (abstractC18074c instanceof AbstractC18079h) {
            AbstractC18079h abstractC18079h = (AbstractC18079h) abstractC18074c;
            map.put("dsp_id", abstractC18079h.f67010o0);
            AbstractC18075d abstractC18075d = abstractC18079h.f66791w;
            if (abstractC18075d instanceof C18080i) {
                map.put("ws_imp_switch", Integer.valueOf(((C18080i) abstractC18075d).f67018a2));
            }
            if (abstractC18074c instanceof C18073b) {
                if (!abstractC18074c.m77082g()) {
                    AbstractC18075d abstractC18075d2 = abstractC18079h.f66791w;
                    if (abstractC18075d2.f66905l0 == 1) {
                        map.put("rv_anim_type", "6");
                    } else if (abstractC18075d2.f66908m0 > 0) {
                        map.put("rv_anim_type", "" + abstractC18079h.f66791w.f66908m0);
                    }
                }
                C18073b c18073b = (C18073b) abstractC18074c;
                map.put("app_name", c18073b.f67005j0);
                map.put("app_publisher", c18073b.f66786r);
                map.put("app_version", c18073b.f66787s);
                map.put("app_privacy", c18073b.f66788t);
                map.put("app_permission", c18073b.f66789u);
                map.put(C4582g.a.f12047N, c18073b.f66790v);
                map.put("app_url", c18073b.f66780l);
            }
        }
        return map;
    }
}
