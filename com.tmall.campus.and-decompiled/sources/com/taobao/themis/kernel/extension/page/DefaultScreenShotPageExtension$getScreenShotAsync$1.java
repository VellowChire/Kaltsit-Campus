package com.taobao.themis.kernel.extension.page;

import android.graphics.Bitmap;
import com.taobao.themis.kernel.extension.page.IScreenShotPageExtension;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class DefaultScreenShotPageExtension$getScreenShotAsync$1 extends FunctionReferenceImpl implements Function1<Bitmap, Unit> {
    public DefaultScreenShotPageExtension$getScreenShotAsync$1(Object obj) {
        super(1, obj, IScreenShotPageExtension.ScreenShotListener.class, "onScreenShot", "onScreenShot(Landroid/graphics/Bitmap;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Bitmap bitmap) {
        ((IScreenShotPageExtension.ScreenShotListener) this.receiver).onScreenShot(bitmap);
    }
}
