package com.taobao.themis.container.splash;

import android.view.KeyEvent;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.splash.loading.ILoadingPage;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.utils.TMSAppInfoExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TinyAppSplashView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TinyAppSplashView$updateLoadingInfo$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TinyAppSplashView this$0;

    public TinyAppSplashView$updateLoadingInfo$1(TinyAppSplashView tinyAppSplashView) {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (TinyAppSplashView.access$getMStatus$p(null).compareTo(ISplashView.Status.LOADING) > 0) {
            return;
        }
        TinyAppSplashView.access$getMSplashView$p(null).setVisibility(0);
        KeyEvent.Callback callbackFindViewById = TinyAppSplashView.access$getMSplashView$p(null).findViewById(R$id.tms_loading_view);
        ILoadingPage iLoadingPage = callbackFindViewById instanceof ILoadingPage ? (ILoadingPage) callbackFindViewById : null;
        if (iLoadingPage == null) {
            return;
        }
        String appName = TMSAppInfoExtKt.getAppName(TinyAppSplashView.access$getMInstance$p(null));
        if (appName == null) {
            appName = "";
        }
        iLoadingPage.setAppName(appName);
        String appLogo = TMSAppInfoExtKt.getAppLogo(TinyAppSplashView.access$getMInstance$p(null));
        if (appLogo == null) {
            appLogo = "";
        }
        iLoadingPage.setLogo(appLogo);
        String developer = TMSAppInfoExtKt.getDeveloper(TinyAppSplashView.access$getMInstance$p(null));
        iLoadingPage.setDeveloper(developer != null ? developer : "");
    }
}
