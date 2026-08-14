package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OpenContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IOpenContainerLoadAppInfoCallbackEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: OpenContainer.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IOpenContainerLoadAppInfoCallbackEvents iOpenContainerLoadAppInfoCallbackEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iOpenContainerLoadAppInfoCallbackEvents, result);
        }
    }

    void onData(@NotNull OpenContainerLoadAppInfoResult openContainerLoadAppInfoResult);
}
