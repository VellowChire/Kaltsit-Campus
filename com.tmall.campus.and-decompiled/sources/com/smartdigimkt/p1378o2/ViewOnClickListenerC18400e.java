package com.smartdigimkt.p1378o2;

import android.view.View;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18400e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68097a;

    public ViewOnClickListenerC18400e(WebLandPageActivity webLandPageActivity) {
        this.f68097a = webLandPageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC19107d.m78052a(this.f68097a.f69873n);
        BaseWebView baseWebView = this.f68097a.f69861b;
        if (baseWebView != null) {
            baseWebView.reload();
        }
    }
}
