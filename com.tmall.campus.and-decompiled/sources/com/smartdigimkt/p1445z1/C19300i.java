package com.smartdigimkt.p1445z1;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.smartdigimkt.z1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C19300i extends C19298g {
    @Override // com.smartdigimkt.p1445z1.C19298g, com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: a */
    public final void mo78401a(ViewGroup viewGroup, AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, InterfaceC18331m interfaceC18331m) {
        super.mo78401a(viewGroup, abstractC18074c, c18016a, z, interfaceC18331m);
        if (this.f71113a != null) {
            if (TextUtils.isEmpty(abstractC18074c.f66776h)) {
                this.f71113a.setText(AbstractC19080z.m77984a(viewGroup.getContext(), abstractC18074c));
            } else {
                this.f71113a.setText(abstractC18074c.f66776h);
            }
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            if (abstractC18075d != null) {
                this.f71113a.startAnimation(abstractC18075d.f66802C0);
            }
        }
    }

    @Override // com.smartdigimkt.p1445z1.C19298g, com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: b */
    public final void mo78402b(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_large_cta_button_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), viewGroup);
        this.f71113a = (ScanningAnimButton) viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
    }
}
