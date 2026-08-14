package com.anythink.core.p109c;

import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.p109c.p110a.C4502a;
import com.anythink.core.p109c.p110a.C4503b;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4518g extends AbstractC4516e {
    public C4518g(C4601a c4601a) {
        super(c4601a);
    }

    @Override // com.anythink.core.p109c.AbstractC4516e
    /* JADX INFO: renamed from: a */
    public final void mo7628a(List<JSONObject> list, InterfaceC4915s interfaceC4915s) {
        C4619ar c4619ar;
        C4503b c4503b = new C4503b();
        c4503b.f10729f = this.f10802f.f12367n.m9907a().m15640aJ();
        C4601a c4601a = this.f10802f;
        c4503b.f10743t = (c4601a == null || (c4619ar = c4601a.f12356c) == null) ? null : c4619ar.m9078b();
        C4502a c4502a = new C4502a(this.f10901r, this.f10900q, this.f10899p, list, 1, this.f10802f.f12367n.m9907a());
        c4502a.m7589a(c4503b);
        c4502a.mo7194a(0, interfaceC4915s);
    }

    @Override // com.anythink.core.p109c.AbstractC4516e
    /* JADX INFO: renamed from: b */
    public final String mo7630b() {
        return this.f10802f.f12369p;
    }
}
