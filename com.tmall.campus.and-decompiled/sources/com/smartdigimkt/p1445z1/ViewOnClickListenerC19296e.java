package com.smartdigimkt.p1445z1;

import android.view.View;
import com.smartdigimkt.p1372n2.InterfaceC18331m;

/* JADX INFO: renamed from: com.smartdigimkt.z1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC19296e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f71117a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18331m f71118b;

    public ViewOnClickListenerC19296e(boolean z, InterfaceC18331m interfaceC18331m) {
        this.f71117a = z;
        this.f71118b = interfaceC18331m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f71117a) {
            this.f71118b.mo76466a(1, 40);
        } else {
            this.f71118b.mo76466a(1, 24);
        }
    }
}
