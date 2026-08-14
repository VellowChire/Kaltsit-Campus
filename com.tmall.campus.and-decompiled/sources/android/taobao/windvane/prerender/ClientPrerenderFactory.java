package android.taobao.windvane.prerender;

import android.app.Application;
import android.content.MutableContextWrapper;
import android.content.res.Resources;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.export.prerender.IPrerenderSuccessListener;
import android.taobao.windvane.export.prerender.PrerenderRequestParams;
import android.taobao.windvane.export.webview.IWebViewContext;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.util.DisplayMetrics;
import android.view.View;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ClientPrerenderFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m86443d2 = {"Landroid/taobao/windvane/prerender/ClientPrerenderFactory;", "", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "params", "Lkotlin/Function1;", "Landroid/taobao/windvane/prerender/PrerenderItem;", "", "callback", "createPrerenderItem", "(Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;Lkotlin/jvm/functions/Function1;)V", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class ClientPrerenderFactory {
    public void createPrerenderItem(@NotNull PrerenderRequestParams params, @NotNull Function1<? super PrerenderItem, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.getUrl().length() == 0 || params.getPreRenderType() != 1) {
            callback.invoke(null);
            return;
        }
        WVCore wVCore = WVCore.getInstance();
        Intrinsics.checkNotNullExpressionValue(wVCore, "WVCore.getInstance()");
        if (!wVCore.isUCSupport()) {
            RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "preRendering webview is not support");
            callback.invoke(null);
            return;
        }
        Application application = GlobalConfig.context;
        if (application == null) {
            callback.invoke(null);
            RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "context is null");
            return;
        }
        WVUCWebView wVUCWebView = new WVUCWebView(new MutableContextWrapper(application));
        final PrerenderItem prerenderItem = new PrerenderItem(wVUCWebView, params, false);
        IWebViewContext webViewContext = wVUCWebView.getWebViewContext();
        webViewContext.setIsClientPrerender(true);
        webViewContext.addPrerenderSuccessEventListener(new IPrerenderSuccessListener() { // from class: android.taobao.windvane.prerender.ClientPrerenderFactory$createPrerenderItem$$inlined$apply$lambda$1
            @Override // android.taobao.windvane.export.prerender.IPrerenderSuccessListener
            public void onSuccess() {
                prerenderItem.setReady(true);
                RVLLog.log(RVLLevel.Info, "Themis/Performance/Prerender", "preRendering webview is ready");
            }
        });
        callback.invoke(prerenderItem);
        Resources resources = application.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "context.resources.displayMetrics");
        View view = wVUCWebView.getView();
        Intrinsics.checkNotNullExpressionValue(view, "webview.view");
        view.setTop(0);
        view.setBottom(displayMetrics.heightPixels);
        view.setLeft(0);
        view.setRight(displayMetrics.widthPixels);
        view.measure(displayMetrics.widthPixels, displayMetrics.heightPixels);
        wVUCWebView.injectJsEarly("javascript:window.__tms_prerender__=true;");
        wVUCWebView.loadUrl(params.getUrl());
    }
}
