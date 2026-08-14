package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TinyApp.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ITinyAppCheckAddIconButtonEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: TinyApp.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull ITinyAppCheckAddIconButtonEvents iTinyAppCheckAddIconButtonEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iTinyAppCheckAddIconButtonEvents, result);
        }
    }

    void onReuslt(@NotNull TinyAppCheckAddIconButtonResult tinyAppCheckAddIconButtonResult);
}
