package com.p1574uc.webview.internal.android;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebView;

/* JADX INFO: renamed from: com.uc.webview.internal.android.i */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23756i extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    protected WebView f74295a;

    /* JADX INFO: renamed from: b */
    protected com.p1574uc.webview.export.WebChromeClient f74296b;

    /* JADX INFO: renamed from: com.uc.webview.internal.android.i$a */
    /* JADX INFO: compiled from: U4Source */
    public class a extends WebChromeClient.FileChooserParams {

        /* JADX INFO: renamed from: b */
        private WebChromeClient.FileChooserParams f74298b;

        public a(WebChromeClient.FileChooserParams fileChooserParams) {
            this.f74298b = fileChooserParams;
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final int getMode() {
            return this.f74298b.getMode();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final String[] getAcceptTypes() {
            return this.f74298b.getAcceptTypes();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final boolean isCaptureEnabled() {
            return this.f74298b.isCaptureEnabled();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final CharSequence getTitle() {
            return this.f74298b.getTitle();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final String getFilenameHint() {
            return this.f74298b.getFilenameHint();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final Intent createIntent() {
            return this.f74298b.createIntent();
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(android.webkit.WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return this.f74296b.onShowFileChooser(this.f74295a, valueCallback, fileChooserParams == null ? null : new a(fileChooserParams));
    }
}
