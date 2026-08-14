package android.taobao.windvane.prerender;

import android.app.Application;
import android.content.MutableContextWrapper;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.export.prerender.PrerenderRequestParams;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.extra.storage.FirstChunkStorage;
import android.taobao.windvane.extra.storage.ResponseContext;
import android.taobao.windvane.prerender.SnapShotPrerenderFactory;
import android.taobao.windvane.thread.WVThreadPool;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5688a;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.themis.kernel.utils.CommonExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SnapShotPrerenderFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Landroid/taobao/windvane/prerender/SnapShotPrerenderFactory;", "", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "params", "Lkotlin/Function1;", "Landroid/taobao/windvane/prerender/PrerenderItem;", "", "callback", "createPrerenderItem", "(Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;Lkotlin/jvm/functions/Function1;)V", "", "url", "readValidSnapshotAsync", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class SnapShotPrerenderFactory {

    /* JADX INFO: renamed from: android.taobao.windvane.prerender.SnapShotPrerenderFactory$createPrerenderItem$1 */
    /* JADX INFO: compiled from: SnapShotPrerenderFactory.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", C5688a.f20924f, "", "invoke"}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class C01681 extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ PrerenderRequestParams $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01681(Function1 function1, PrerenderRequestParams prerenderRequestParams) {
            super(1);
            this.$callback = function1;
            this.$params = prerenderRequestParams;
        }

        /* JADX INFO: renamed from: android.taobao.windvane.prerender.SnapShotPrerenderFactory$createPrerenderItem$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: SnapShotPrerenderFactory.kt */
        @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 4, 1})
        public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
            final /* synthetic */ String $html;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str) {
                super(0);
                this.$html = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final Application application = GlobalConfig.context;
                if (application == null) {
                    C01681.this.$callback.invoke(null);
                    RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "context is null");
                    return;
                }
                WVUCWebView wVUCWebView = new WVUCWebView(new MutableContextWrapper(application));
                final PrerenderItem prerenderItem = new PrerenderItem(wVUCWebView, C01681.this.$params, false);
                wVUCWebView.setWebViewClient(new WVUCWebViewClient(application) { // from class: android.taobao.windvane.prerender.SnapShotPrerenderFactory$createPrerenderItem$1$1$webviewClient$1
                    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
                    public void onPageFinished(@Nullable WebView view, @Nullable String url) {
                        super.onPageFinished(view, url);
                        RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "preRendered webview is ready, url: " + SnapShotPrerenderFactory.C01681.this.$params.getUrl());
                        prerenderItem.setReady(true);
                    }
                });
                wVUCWebView.loadDataWithBaseURL(C01681.this.$params.getUrl(), this.$html, "text/html", "UTF-8", null);
                C01681.this.$callback.invoke(prerenderItem);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                this.$callback.invoke(null);
                RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "readValidSnapshotAsync complete, htmlEmpty: " + TextUtils.isEmpty(str) + ", url: " + this.$params.getUrl());
                return;
            }
            CommonExtKt.runInMainThread(new AnonymousClass1(str));
        }
    }

    public void createPrerenderItem(@NotNull PrerenderRequestParams params, @NotNull Function1<? super PrerenderItem, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(params.getUrl()) || params.getPreRenderType() != 2) {
            callback.invoke(null);
            return;
        }
        WVCore wVCore = WVCore.getInstance();
        Intrinsics.checkNotNullExpressionValue(wVCore, "WVCore.getInstance()");
        if (!wVCore.isUCSupport()) {
            RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "preRendering webview is not support");
            callback.invoke(null);
        } else {
            readValidSnapshotAsync(params.getUrl(), new C01681(callback, params));
        }
    }

    public final void readValidSnapshotAsync(final String url, final Function1<? super String, Unit> callback) {
        WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.prerender.SnapShotPrerenderFactory.readValidSnapshotAsync.1
            @Override // java.lang.Runnable
            public final void run() {
                ResponseContext responseContext = new FirstChunkStorage(url).read(url);
                if (responseContext != null && responseContext.isEnable() && !responseContext.isExpired()) {
                    callback.invoke(responseContext.getHtml());
                } else {
                    callback.invoke(null);
                }
            }
        });
    }
}
