package com.taobao.themis.web.runtime;

import android.taobao.windvane.extra.p001uc.WVUCWebView;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.web.external.IWebControllerExtension;
import com.taobao.themis.web.external.WebGestureEventListener;
import com.taobao.themis.web.external.WebGestureListener;
import com.taobao.themis.web.external.WebHttpErrorListener;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IWebPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IWebPageExtension extends IPageExtension, IWebControllerExtension {
    void attachWebView(@NotNull WVUCWebView wVUCWebView);

    @NotNull
    List<String> consumeInjectJS();

    @Nullable
    WebGestureEventListener getGestureEventListener();

    @Nullable
    WebGestureListener getGestureListener();

    @Nullable
    Map<String, Object> getProperties();

    @Nullable
    Map<String, Long> getStages();

    @Nullable
    WebHttpErrorListener getWebHttpErrorListener();

    /* JADX INFO: compiled from: IWebPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IWebPageExtension iWebPageExtension) {
            Intrinsics.checkNotNullParameter(iWebPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iWebPageExtension);
        }

        public static void onRegister(@NotNull IWebPageExtension iWebPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iWebPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iWebPageExtension, page);
        }

        public static void onUnRegister(@NotNull IWebPageExtension iWebPageExtension) {
            Intrinsics.checkNotNullParameter(iWebPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iWebPageExtension);
        }
    }
}
