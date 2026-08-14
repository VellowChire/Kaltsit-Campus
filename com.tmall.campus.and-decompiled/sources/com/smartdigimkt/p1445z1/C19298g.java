package com.smartdigimkt.p1445z1;

import android.graphics.Color;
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

/* JADX INFO: renamed from: com.smartdigimkt.z1.g */
/* JADX INFO: loaded from: classes6.dex */
public class C19298g extends AbstractC19292a {
    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: a */
    public final void mo78400a(ViewGroup viewGroup) {
        ScanningAnimButton scanningAnimButton = this.f71114b;
        if (scanningAnimButton != null) {
            scanningAnimButton.setTextColor(Color.parseColor("#FFFFFF"));
            this.f71114b.setBackgroundResource(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem_minor_white", "drawable"));
        }
    }

    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: b */
    public void mo78402b(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), viewGroup);
        this.f71113a = (ScanningAnimButton) viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.f71114b = (ScanningAnimButton) viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    @Override // com.smartdigimkt.p1445z1.InterfaceC19299h
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo78401a(ViewGroup viewGroup, AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, InterfaceC18331m interfaceC18331m) {
        boolean z2;
        if (abstractC18074c == null) {
            z2 = false;
        } else {
            int i = abstractC18074c.f66791w.f66829L0;
            if (i == 2) {
                z2 = z;
            } else if (i == 3) {
                z2 = !z;
            } else if (i == 4) {
                z2 = true;
            }
        }
        ScanningAnimButton scanningAnimButton = this.f71114b;
        if (scanningAnimButton != null) {
            if (z2) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                int i2 = layoutParams.width;
                if (i2 > 0 && i2 < AbstractC19247k.m78321a(viewGroup.getContext(), 240.0f)) {
                    layoutParams.width = AbstractC19247k.m78321a(viewGroup.getContext(), 296.0f);
                    viewGroup.setLayoutParams(layoutParams);
                }
                this.f71114b.setVisibility(0);
                if (!TextUtils.isEmpty(c18016a.f66605r.f66832M0)) {
                    this.f71114b.setText(c18016a.f66605r.f66832M0);
                }
                if (interfaceC18331m != null) {
                    this.f71114b.setOnClickListener(new ViewOnClickListenerC19296e(z, interfaceC18331m));
                }
            } else {
                scanningAnimButton.setVisibility(8);
            }
        }
        if (this.f71113a != null) {
            if (!TextUtils.isEmpty(abstractC18074c.f66776h)) {
                this.f71113a.setText(abstractC18074c.f66776h);
            } else {
                this.f71113a.setText(AbstractC19080z.m77984a(viewGroup.getContext(), abstractC18074c));
            }
            if (viewGroup.getParent() != null && (viewGroup.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
            }
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            if (abstractC18075d != null) {
                this.f71113a.startAnimation(abstractC18075d.f66802C0);
            }
            if (interfaceC18331m == null || !z2) {
                return;
            }
            this.f71113a.setOnClickListener(new ViewOnClickListenerC19297f(z, interfaceC18331m));
        }
    }
}
