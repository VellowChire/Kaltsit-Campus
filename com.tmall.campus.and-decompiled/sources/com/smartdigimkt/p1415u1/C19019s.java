package com.smartdigimkt.p1415u1;

import android.app.Activity;
import android.content.Intent;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.luck.picture.lib.config.SelectMimeType;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C19019s extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandpagePlayerView f70168a;

    public C19019s(WebLandpagePlayerView webLandpagePlayerView) {
        this.f70168a = webLandpagePlayerView;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        AbstractC18344z.m77356a(this.f70168a.getContext(), str, callback);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            this.f70168a.f69543K = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE, SelectMimeType.SYSTEM_VIDEO, SelectMimeType.SYSTEM_AUDIO});
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/* video/* audio/*");
            if (this.f70168a.getContext() instanceof Activity) {
                ((Activity) this.f70168a.getContext()).startActivityForResult(Intent.createChooser(intent, "File Chooser"), 512);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
