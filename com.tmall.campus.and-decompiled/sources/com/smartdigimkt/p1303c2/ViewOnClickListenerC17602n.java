package com.smartdigimkt.p1303c2;

import android.view.View;
import com.smartdigimkt.p1396r1.C18707r0;

/* JADX INFO: renamed from: com.smartdigimkt.c2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17602n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17603o f65274a;

    public ViewOnClickListenerC17602n(C17603o c17603o) {
        this.f65274a = c17603o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17603o c17603o = this.f65274a;
        if (c17603o.f65279t || c17603o.f65277r != 4) {
            C18707r0 c18707r0 = c17603o.f65253h;
            if (c18707r0 != null) {
                c18707r0.f68690a.mo77768u();
                return;
            }
            return;
        }
        C17589a c17589a = c17603o.f65250e;
        if (c17589a != null) {
            c17589a.mo76567a(1, 39);
        }
    }
}
