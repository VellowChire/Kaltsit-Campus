package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1303c2.AbstractC17592d;
import com.smartdigimkt.p1303c2.C17595g;
import com.smartdigimkt.p1303c2.C17599k;
import com.smartdigimkt.p1303c2.C17603o;
import com.smartdigimkt.p1303c2.C17610v;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17957g extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public AbstractC17592d f66473i;

    /* JADX INFO: renamed from: j */
    public boolean f66474j = false;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        int i2 = c18016a.f66605r.f66835N0;
        if (i2 == 2) {
            this.f66473i = new C17595g(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
            return;
        }
        if (i2 == 3) {
            this.f66473i = new C17599k(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
        } else if (i2 == 4) {
            this.f66473i = new C17610v(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
        } else {
            if (i2 != 5) {
                return;
            }
            this.f66473i = new C17603o(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
        }
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        AbstractC17592d abstractC17592d;
        Object obj;
        AbstractC17592d abstractC17592d2;
        if (i == 102) {
            if (this.f66474j || (abstractC17592d = this.f66473i) == null) {
                return;
            }
            abstractC17592d.mo76575d();
            return;
        }
        if (i == 103) {
            if (!this.f66474j) {
                AbstractC17592d abstractC17592d3 = this.f66473i;
                if (abstractC17592d3 != null) {
                    abstractC17592d3.mo76570a(this.f66468f);
                    return;
                }
                return;
            }
            if (AbstractC19080z.m77992b(this.f66464b, this.f66465c)) {
                return;
            }
            int iM77985a = AbstractC19080z.m77985a(this.f66465c, this.f66466d.getContext());
            AbstractC18074c abstractC18074c = this.f66464b;
            C18016a c18016a = this.f66465c;
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            AbstractC19029h.m77924a(abstractC18074c, c18016a, iM77985a, false, 0, "", 0, abstractC18075d != null ? abstractC18075d.f66835N0 : 1);
            return;
        }
        if (i == 112) {
            AbstractC17592d abstractC17592d4 = this.f66473i;
            if (abstractC17592d4 != null) {
                abstractC17592d4.f65255j = false;
                abstractC17592d4.f65256k = null;
                this.f66473i = null;
                return;
            }
            return;
        }
        if (i != 113) {
            if (i == 125 && (obj = map.get("video_reset_player_view_type")) != null && (obj instanceof Integer) && ((Integer) obj).intValue() == 1 && (abstractC17592d2 = this.f66473i) != null) {
                abstractC17592d2.f65255j = false;
                abstractC17592d2.f65256k = null;
                this.f66473i = null;
                return;
            }
            return;
        }
        this.f66474j = true;
        AbstractC17592d abstractC17592d5 = this.f66473i;
        if (abstractC17592d5 != null) {
            abstractC17592d5.mo76568a();
        }
    }
}
