package com.smartdigimkt.p1378o2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.j */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18405j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68105a;

    public ViewOnClickListenerC18405j(WebLandPageActivity webLandPageActivity) {
        this.f68105a = webLandPageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f68105a.finish();
    }
}
