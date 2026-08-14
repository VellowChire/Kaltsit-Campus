package com.taobao.themis.container.splash;

import android.view.ViewGroup;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.splash.loading.ILoadingPage;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.utils.TMSAppInfoExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TinyAppSplashView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TinyAppSplashView$showLoading$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TinyAppSplashView this$0;

    public TinyAppSplashView$showLoading$1(TinyAppSplashView tinyAppSplashView) {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISplashView.Status statusAccess$getMStatus$p = TinyAppSplashView.access$getMStatus$p(null);
        ISplashView.Status status = ISplashView.Status.LOADING;
        if (statusAccess$getMStatus$p.compareTo(status) > 0) {
            return;
        }
        TinyAppSplashView.access$getMSplashView$p(null).removeAllViews();
        ILoadingPage iLoadingPageCreateLoadingPage = ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createLoadingPage(TinyAppSplashView.access$getMInstance$p(null));
        if (iLoadingPageCreateLoadingPage == 0) {
            TMSLogger.m78603e("DefaultSplashView", "create loading page is null");
            return;
        }
        TinyAppSplashView.access$setMStatus$p(null, status);
        TinyAppSplashView.access$getMSplashView$p(null).setVisibility(0);
        ViewGroup viewGroupAccess$getMSplashView$p = TinyAppSplashView.access$getMSplashView$p(null);
        ViewGroup viewGroup = (ViewGroup) iLoadingPageCreateLoadingPage;
        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.setId(R$id.tms_loading_view);
        viewGroupAccess$getMSplashView$p.addView(viewGroup);
        String appName = TMSAppInfoExtKt.getAppName(TinyAppSplashView.access$getMInstance$p(null));
        if (appName == null) {
            appName = "";
        }
        iLoadingPageCreateLoadingPage.setAppName(appName);
        String appLogo = TMSAppInfoExtKt.getAppLogo(TinyAppSplashView.access$getMInstance$p(null));
        if (appLogo == null) {
            appLogo = "";
        }
        iLoadingPageCreateLoadingPage.setLogo(appLogo);
        String developer = TMSAppInfoExtKt.getDeveloper(TinyAppSplashView.access$getMInstance$p(null));
        iLoadingPageCreateLoadingPage.setDeveloper(developer != null ? developer : "");
        if (TinyAppSplashView.access$getMSplashView$p(null).findViewById(R$id.tms_loading_title_bar) != null) {
            return;
        }
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createTitleBar(TinyAppSplashView.access$getMInstance$p(null));
        TMSLogger.m78603e("DefaultSplashView", "create title bar is null");
    }
}
