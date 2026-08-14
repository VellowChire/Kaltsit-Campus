package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.page.IScreenShotPageExtension;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
final class DefaultScreenShotPageExtension$getScreenShotAsync$2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ IScreenShotPageExtension.ScreenShotListener $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenShotPageExtension$getScreenShotAsync$2(IScreenShotPageExtension.ScreenShotListener screenShotListener) {
        super(1);
        this.$listener = screenShotListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        TMSLogger.m78603e("DefaultScreenShotPageExtension", Intrinsics.stringPlus("getScreenShotAsync Failed: ", Integer.valueOf(i)));
        this.$listener.onScreenShot(null);
    }
}
