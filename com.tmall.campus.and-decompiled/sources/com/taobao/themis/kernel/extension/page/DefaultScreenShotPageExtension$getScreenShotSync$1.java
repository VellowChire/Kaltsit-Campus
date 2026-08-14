package com.taobao.themis.kernel.extension.page;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
final class DefaultScreenShotPageExtension$getScreenShotSync$1 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenShotPageExtension$getScreenShotSync$1(Ref.ObjectRef<Bitmap> objectRef, CountDownLatch countDownLatch) {
        super(1);
        this.$resultBitmap = objectRef;
        this.$latch = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.$resultBitmap.element = bitmap;
        this.$latch.countDown();
    }
}
