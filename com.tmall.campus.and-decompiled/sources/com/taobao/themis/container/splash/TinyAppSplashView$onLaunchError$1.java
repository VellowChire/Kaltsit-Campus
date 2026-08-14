package com.taobao.themis.container.splash;

import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TinyAppSplashView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TinyAppSplashView$onLaunchError$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TMSError $error;
    final /* synthetic */ TinyAppSplashView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TinyAppSplashView$onLaunchError$1(TinyAppSplashView tinyAppSplashView, TMSError tMSError) {
        super(0);
        this.$error = tMSError;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISplashView.Status statusAccess$getMStatus$p = TinyAppSplashView.access$getMStatus$p(null);
        ISplashView.Status status = ISplashView.Status.ERROR;
        if (statusAccess$getMStatus$p == status) {
            return;
        }
        TinyAppSplashView.access$setMStatus$p(null, status);
        TinyAppSplashView.access$getMSplashView$p(null).removeAllViews();
        TinyAppSplashView.access$getMSplashView$p(null).setVisibility(0);
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorPage(TinyAppSplashView.access$getMInstance$p(null));
        TMSLogger.m78603e("DefaultSplashView", "create error page is null");
    }
}
