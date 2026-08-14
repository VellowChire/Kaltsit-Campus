package com.kwad.components.core.webview.jshandler;

import android.os.Vibrator;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C14092w implements InterfaceC15240a {

    /* JADX INFO: renamed from: hw */
    private Vibrator f59483hw;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "startVibrate";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59483hw = (Vibrator) ServiceProvider.getContext().getSystemService("vibrator");
        C15599by.m71275a(ServiceProvider.getContext(), this.f59483hw);
        interfaceC15242c.mo64925b(null);
    }
}
