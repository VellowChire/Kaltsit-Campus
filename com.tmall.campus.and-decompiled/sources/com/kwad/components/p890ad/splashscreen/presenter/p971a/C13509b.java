package com.kwad.components.p890ad.splashscreen.presenter.p971a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.sdk.core.response.helper.C15133b;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13509b extends C14177i {
    public C13509b(Context context, int i, int i2) {
        super(context, i, i2);
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: f */
    public final void mo59195f(String str, String str2) {
        if (TextUtils.isEmpty(str) || !str.equals(C15133b.m69110em(m65376zb()))) {
            return;
        }
        C13505b.m62406mv().m62409c(m65376zb(), str2);
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: g */
    public final void mo59196g(String str, String str2) {
        if (TextUtils.isEmpty(str) || !str.equals(C15133b.m69110em(m65376zb()))) {
            return;
        }
        C13505b.m62406mv().m62410d(m65376zb(), str2);
    }
}
