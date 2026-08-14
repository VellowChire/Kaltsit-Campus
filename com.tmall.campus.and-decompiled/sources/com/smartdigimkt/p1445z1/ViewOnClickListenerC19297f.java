package com.smartdigimkt.p1445z1;

import android.view.View;
import com.smartdigimkt.p1372n2.InterfaceC18331m;

/* JADX INFO: renamed from: com.smartdigimkt.z1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC19297f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f71119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18331m f71120b;

    public ViewOnClickListenerC19297f(boolean z, InterfaceC18331m interfaceC18331m) {
        this.f71119a = z;
        this.f71120b = interfaceC18331m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f71119a) {
            this.f71120b.mo76466a(1, 41);
        } else {
            this.f71120b.mo76466a(1, 25);
        }
    }
}
