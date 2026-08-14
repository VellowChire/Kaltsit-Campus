package com.smartdigimkt.p1378o2;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.h */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC18403h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68101a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68102b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WebLandPageActivity f68103c;

    public DialogInterfaceOnClickListenerC18403h(int i, WebLandPageActivity webLandPageActivity, String str) {
        this.f68103c = webLandPageActivity;
        this.f68101a = i;
        this.f68102b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f68101a;
        if (i2 == 7) {
            this.f68103c.f69858C = 2;
        }
        WebLandPageActivity webLandPageActivity = this.f68103c;
        String str = this.f68102b;
        int i3 = WebLandPageActivity.f69855E;
        webLandPageActivity.getClass();
        if (!TextUtils.isEmpty(str)) {
            AbstractC19311f.m78416a(str);
            webLandPageActivity.f69865f = i2;
        }
        WebLandPageActivity webLandPageActivity2 = this.f68103c;
        webLandPageActivity2.f69872m = 2;
        AbstractC19029h.m77923a(webLandPageActivity2.f69878s, webLandPageActivity2.f69879t, 3, webLandPageActivity2.f69859D > 0, 1, this.f68102b);
        this.f68103c.m77854a();
    }
}
