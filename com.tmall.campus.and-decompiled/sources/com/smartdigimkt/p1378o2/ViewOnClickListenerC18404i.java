package com.smartdigimkt.p1378o2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18404i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68104a;

    public ViewOnClickListenerC18404i(WebLandPageActivity webLandPageActivity) {
        this.f68104a = webLandPageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseWebView baseWebView = this.f68104a.f69861b;
        if (baseWebView == null || !baseWebView.canGoBack()) {
            this.f68104a.finish();
        } else {
            this.f68104a.f69861b.goBack();
        }
    }
}
