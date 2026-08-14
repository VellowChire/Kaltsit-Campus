package com.smartdigimkt.p1445z1;

import android.content.Context;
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

/* JADX INFO: renamed from: com.smartdigimkt.z1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19295d extends AbstractC19292a {
    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: a */
    public final void mo78400a(ViewGroup viewGroup) {
    }

    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: a */
    public final void mo78401a(ViewGroup viewGroup, AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, InterfaceC18331m interfaceC18331m) {
        if (this.f71114b != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            int i = layoutParams.width;
            if (i > 0 && i < AbstractC19247k.m78321a(viewGroup.getContext(), 240.0f)) {
                layoutParams.width = AbstractC19247k.m78321a(viewGroup.getContext(), 296.0f);
                viewGroup.setLayoutParams(layoutParams);
            }
            this.f71114b.setVisibility(0);
            if (!TextUtils.isEmpty(c18016a.f66605r.f66891g1)) {
                this.f71114b.setText(c18016a.f66605r.f66891g1);
            }
            this.f71114b.setOnClickListener(new ViewOnClickListenerC19293b(interfaceC18331m));
            this.f71114b.setEnabled(false);
        }
        if (this.f71113a != null) {
            if (TextUtils.isEmpty(abstractC18074c.f66776h)) {
                this.f71113a.setText(AbstractC19080z.m77984a(viewGroup.getContext(), abstractC18074c));
            } else {
                this.f71113a.setText(abstractC18074c.f66776h);
            }
            if (viewGroup.getParent() != null && (viewGroup.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
            }
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            if (abstractC18075d != null) {
                this.f71113a.startAnimation(abstractC18075d.f66802C0);
            }
            if (interfaceC18331m != null) {
                this.f71113a.setOnClickListener(new ViewOnClickListenerC19294c(interfaceC18331m));
            }
        }
    }

    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: b */
    public final void mo78402b(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_close_cta_button_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), viewGroup);
        this.f71113a = (ScanningAnimButton) viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.f71114b = (ScanningAnimButton) viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    @Override // com.smartdigimkt.p1445z1.AbstractC19292a, com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: c */
    public final void mo78399c(ViewGroup viewGroup) {
        ScanningAnimButton scanningAnimButton = this.f71114b;
        if (scanningAnimButton != null) {
            scanningAnimButton.setEnabled(true);
            Context context = viewGroup.getContext();
            this.f71114b.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_splash_bg_rectangle_btn_cta_close_minor_active", "drawable"));
            this.f71114b.setTextColor(context.getResources().getColor(AbstractC19247k.m78322a(context, "color_cta_text", "color")));
        }
    }
}
