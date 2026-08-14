package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RUM.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IRUMResultEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: RUM.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IRUMResultEvents iRUMResultEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iRUMResultEvents, result);
        }
    }

    void onResult(@NotNull RUMResultCallbackParams rUMResultCallbackParams);
}
