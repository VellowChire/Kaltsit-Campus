package com.taobao.themis.kernel.extension.page;

import android.graphics.Bitmap;
import com.taobao.themis.kernel.basic.TMSLogger;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
final class DefaultScreenShotPageExtension$getScreenShotSync$2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenShotPageExtension$getScreenShotSync$2(Ref.ObjectRef<Bitmap> objectRef, CountDownLatch countDownLatch) {
        super(1);
        this.$resultBitmap = objectRef;
        this.$latch = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        TMSLogger.m78603e("DefaultScreenShotPageExtension", Intrinsics.stringPlus("getScreenShotSync Failed: ", Integer.valueOf(i)));
        this.$resultBitmap.element = null;
        this.$latch.countDown();
    }
}
