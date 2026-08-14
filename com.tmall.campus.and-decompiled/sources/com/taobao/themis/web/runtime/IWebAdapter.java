package com.taobao.themis.web.runtime;

import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.page.ITMSPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IWebAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IWebAdapter extends TMSAdapter {
    @NotNull
    String getUserAgent(@NotNull String str);

    @NotNull
    WebChromeClient getWebChromeClient(@NotNull ITMSPage iTMSPage);

    void onPageStarted(@NotNull ITMSPage iTMSPage, @NotNull WebView webView);

    void registerPlugins();

    @Nullable
    WebResourceResponse shouldInterceptRequest(@NotNull ITMSPage iTMSPage, @NotNull WebResourceRequest webResourceRequest);

    boolean shouldOverrideUrlLoading(@NotNull ITMSPage iTMSPage, @NotNull WebResourceRequest webResourceRequest);
}
