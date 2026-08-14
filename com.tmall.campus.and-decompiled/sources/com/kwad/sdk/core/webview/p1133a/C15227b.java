package com.kwad.sdk.core.webview.p1133a;

import android.graphics.Bitmap;
import android.webkit.WebChromeClient;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15227b extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    @Nullable
    public final Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        if (defaultVideoPoster != null) {
            return defaultVideoPoster;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
        bitmapCreateBitmap.eraseColor(0);
        return bitmapCreateBitmap;
    }
}
