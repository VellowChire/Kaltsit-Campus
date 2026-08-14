package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleMediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18634h5 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleMediaATView f68598b;

    public C18634h5(SimpleMediaATView simpleMediaATView, String str) {
        this.f68598b = simpleMediaATView;
        this.f68597a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68597a)) {
            this.f68598b.post(new RunnableC18626g5(this, bitmap));
        }
    }
}
