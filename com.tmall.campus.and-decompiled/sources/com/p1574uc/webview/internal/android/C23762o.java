package com.p1574uc.webview.internal.android;

import android.content.Context;
import android.webkit.WebViewDatabase;
import com.p1574uc.webview.internal.interfaces.IWebViewDatabase;

/* JADX INFO: renamed from: com.uc.webview.internal.android.o */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23762o implements IWebViewDatabase {

    /* JADX INFO: renamed from: a */
    private WebViewDatabase f74310a;

    public C23762o(Context context) {
        this.f74310a = WebViewDatabase.getInstance(context);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasUsernamePassword() {
        return this.f74310a.hasUsernamePassword();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearUsernamePassword() {
        this.f74310a.clearUsernamePassword();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasHttpAuthUsernamePassword() {
        return this.f74310a.hasHttpAuthUsernamePassword();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearHttpAuthUsernamePassword() {
        this.f74310a.clearHttpAuthUsernamePassword();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasFormData() {
        return this.f74310a.hasFormData();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearFormData() {
        this.f74310a.clearFormData();
    }
}
