package com.smartdigimkt.p1440y2;

import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.api.IntegrationCheckListener;
import com.smartdigimkt.sdk.api.SDMSDK;

/* JADX INFO: renamed from: com.smartdigimkt.y2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19225c implements IntegrationCheckListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SDMSDK.InitCallBack f70847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19229g f70848b;

    public C19225c(C19229g c19229g, SDMSDK.InitCallBack initCallBack) {
        this.f70848b = c19229g;
        this.f70847a = initCallBack;
    }

    @Override // com.smartdigimkt.sdk.api.IntegrationCheckListener
    public final void onValidationFail(String str) {
        this.f70848b.f70870e = true;
        this.f70848b.m78220a(this.f70847a, str);
    }

    @Override // com.smartdigimkt.sdk.api.IntegrationCheckListener
    public final void onValidationSucceed() {
        this.f70848b.f70870e = true;
        this.f70848b.m78220a(this.f70847a, "");
        AbstractC19244h.m78262a(this.f70848b.f70876k);
    }
}
