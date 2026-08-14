package com.kwad.components.p890ad.reward.p940c;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13266e implements InterfaceC15240a {
    private String TAG;

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f56559re;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.c.e$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: vk */
        public String f56560vk;
    }

    public C13266e() {
        String str = "ExtraDialogListener" + hashCode();
        this.TAG = str;
        C14994c.m68247d(str, "create: ");
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerExtraDialogListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14994c.m68247d(this.TAG, "handleJsCall: " + interfaceC15242c);
        this.f56559re = interfaceC15242c;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        C14994c.m68247d(this.TAG, "onDestroy: ");
        this.f56559re = null;
    }

    /* JADX INFO: renamed from: im */
    public final void m60967im() {
        C14994c.m68247d(this.TAG, "notifyDialogClose: ");
        m60966M("close");
    }

    /* JADX INFO: renamed from: M */
    private void m60966M(String str) {
        if (TextUtils.isEmpty(str) || this.f56559re == null) {
            return;
        }
        a aVar = new a();
        aVar.f56560vk = str;
        this.f56559re.mo64925b(aVar);
    }
}
