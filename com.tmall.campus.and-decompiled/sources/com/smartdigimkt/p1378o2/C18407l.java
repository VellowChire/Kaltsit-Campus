package com.smartdigimkt.p1378o2;

import android.content.Intent;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;
import com.luck.picture.lib.config.SelectMimeType;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18407l extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68107a;

    public C18407l(WebLandPageActivity webLandPageActivity) {
        this.f68107a = webLandPageActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        AbstractC18344z.m77356a(this.f68107a, str, callback);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        WebLandPageActivity webLandPageActivity = this.f68107a;
        if (webLandPageActivity.f69860a != null) {
            if (!webLandPageActivity.f69866g.isRunning()) {
                this.f68107a.f69860a.setProgress(((i * 30) / 100) + 70);
            }
            if (i == 100) {
                if (this.f68107a.f69866g.isRunning()) {
                    this.f68107a.f69866g.cancel();
                    this.f68107a.f69860a.setProgress(100);
                }
                C19202e.m78157a().m78160a(200L, (Runnable) new RunnableC18406k(this));
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        TextView textView;
        super.onReceivedTitle(webView, str);
        if (TextUtils.isEmpty(str) || (textView = this.f68107a.f69864e) == null || textView.getText().toString().length() != 0) {
            return;
        }
        this.f68107a.f69864e.setText(str);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            this.f68107a.f69885z = valueCallback;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE, SelectMimeType.SYSTEM_VIDEO, SelectMimeType.SYSTEM_AUDIO});
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/* video/* audio/*");
            this.f68107a.startActivityForResult(Intent.createChooser(intent, "File Chooser"), 512);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
