package com.smartdigimkt.p1378o2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLoadFailRefrshView;

/* JADX INFO: renamed from: com.smartdigimkt.o2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18410o implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLoadFailRefrshView f68110a;

    public ViewOnClickListenerC18410o(WebLoadFailRefrshView webLoadFailRefrshView) {
        this.f68110a = webLoadFailRefrshView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f68110a.f69886a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
