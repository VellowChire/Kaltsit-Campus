package com.taobao.themis.fallback;

import android.webkit.ValueCallback;
import com.p1574uc.webview.export.WebView;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.web.runtime.TMSWebScripts;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ServerErrorDetector.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ServerErrorDetector {

    @NotNull
    public static final ServerErrorDetector INSTANCE = new ServerErrorDetector();

    @JvmStatic
    public static final void detect(@NotNull final WebView webView, @NotNull final AppManifest.PageFallbackStrategy fallbackStrategy, @NotNull final ServerErrorCallBack callback) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (webView.isDestroied()) {
            return;
        }
        webView.evaluateJavascript("document.documentElement.outerHTML.length", new ValueCallback() { // from class: com.taobao.themis.fallback.ServerErrorDetector.detect.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                Integer intOrNull;
                int iIntValue = (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue();
                if (iIntValue >= 0 && iIntValue <= fallbackStrategy.getMinDocumentSize()) {
                    callback.onError(new ServerError(ErrorType.DOCUMENT_SIZE_TOO_SMALL, Intrinsics.stringPlus("document size is too small, size: ", Integer.valueOf(iIntValue)), null));
                    return;
                }
                if (webView.isDestroied()) {
                    return;
                }
                WebView webView2 = webView;
                String requiredElementsCheckJS = TMSWebScripts.INSTANCE.getRequiredElementsCheckJS(fallbackStrategy.getRequiredElementsDetection());
                final ServerErrorCallBack serverErrorCallBack = callback;
                final AppManifest.PageFallbackStrategy pageFallbackStrategy = fallbackStrategy;
                webView2.evaluateJavascript(requiredElementsCheckJS, new ValueCallback() { // from class: com.taobao.themis.fallback.ServerErrorDetector.detect.1.1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str2) {
                        if (!Intrinsics.areEqual(str2, "true")) {
                            serverErrorCallBack.onError(new ServerError(ErrorType.REQUIRED_ELEMENTS_NOT_FOUND, Intrinsics.stringPlus("not all required elements exist, required elements: ", pageFallbackStrategy.getRequiredElementsDetection()), str2));
                        }
                        serverErrorCallBack.onSuccess();
                    }
                });
            }
        });
    }
}
