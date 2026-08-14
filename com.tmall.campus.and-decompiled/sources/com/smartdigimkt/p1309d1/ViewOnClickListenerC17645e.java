package com.smartdigimkt.p1309d1;

import android.view.View;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.d1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17645e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65444a;

    public ViewOnClickListenerC17645e(DialogC17649i dialogC17649i) {
        this.f65444a = dialogC17649i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogC17649i dialogC17649i = this.f65444a;
        dialogC17649i.getClass();
        C19202e.m78157a().m78160a(30L, (Runnable) new RunnableC17648h(dialogC17649i));
    }
}
