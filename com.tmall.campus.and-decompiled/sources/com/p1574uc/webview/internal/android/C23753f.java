package com.p1574uc.webview.internal.android;

import android.webkit.MimeTypeMap;
import com.p1574uc.webview.internal.interfaces.IMimeTypeMap;

/* JADX INFO: renamed from: com.uc.webview.internal.android.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23753f implements IMimeTypeMap {

    /* JADX INFO: renamed from: a */
    private MimeTypeMap f74281a = MimeTypeMap.getSingleton();

    @Override // com.p1574uc.webview.internal.interfaces.IMimeTypeMap
    public final String getFileExtensionFromUrlEx(String str) {
        return MimeTypeMap.getFileExtensionFromUrl(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IMimeTypeMap
    public final boolean hasMimeType(String str) {
        return this.f74281a.hasMimeType(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IMimeTypeMap
    public final String getMimeTypeFromExtension(String str) {
        return this.f74281a.getMimeTypeFromExtension(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IMimeTypeMap
    public final boolean hasExtension(String str) {
        return this.f74281a.hasExtension(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IMimeTypeMap
    public final String getExtensionFromMimeType(String str) {
        return this.f74281a.getExtensionFromMimeType(str);
    }
}
