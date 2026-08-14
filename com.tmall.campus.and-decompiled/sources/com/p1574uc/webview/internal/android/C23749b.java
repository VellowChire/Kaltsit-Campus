package com.p1574uc.webview.internal.android;

import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import com.p1574uc.webview.internal.interfaces.IGeolocationPermissions;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.android.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23749b implements IGeolocationPermissions {

    /* JADX INFO: renamed from: a */
    private GeolocationPermissions f74278a = GeolocationPermissions.getInstance();

    @Override // com.p1574uc.webview.internal.interfaces.IGeolocationPermissions
    public final void getOrigins(ValueCallback<Set<String>> valueCallback) {
        this.f74278a.getOrigins(valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IGeolocationPermissions
    public final void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        this.f74278a.getAllowed(str, valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IGeolocationPermissions
    public final void clear(String str) {
        this.f74278a.clear(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IGeolocationPermissions
    public final void allow(String str) {
        this.f74278a.allow(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IGeolocationPermissions
    public final void clearAll() {
        this.f74278a.clearAll();
    }
}
