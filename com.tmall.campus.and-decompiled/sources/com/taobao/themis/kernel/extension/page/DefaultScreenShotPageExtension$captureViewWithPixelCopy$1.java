package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.basic.TMSLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
final class DefaultScreenShotPageExtension$captureViewWithPixelCopy$1 extends Lambda implements Function1<Integer, Unit> {
    public static final DefaultScreenShotPageExtension$captureViewWithPixelCopy$1 INSTANCE = new DefaultScreenShotPageExtension$captureViewWithPixelCopy$1();

    public DefaultScreenShotPageExtension$captureViewWithPixelCopy$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        TMSLogger.m78603e("PixelCopy", Intrinsics.stringPlus("Failed: ", Integer.valueOf(i)));
    }
}
