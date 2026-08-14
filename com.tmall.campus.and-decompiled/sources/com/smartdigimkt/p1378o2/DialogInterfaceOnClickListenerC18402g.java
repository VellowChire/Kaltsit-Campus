package com.smartdigimkt.p1378o2;

import android.content.DialogInterface;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC18402g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebLandPageActivity f68100b;

    public DialogInterfaceOnClickListenerC18402g(WebLandPageActivity webLandPageActivity, String str) {
        this.f68100b = webLandPageActivity;
        this.f68099a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        WebLandPageActivity webLandPageActivity = this.f68100b;
        AbstractC19029h.m77923a(webLandPageActivity.f69878s, webLandPageActivity.f69879t, 3, webLandPageActivity.f69859D > 0, 2, this.f68099a);
    }
}
