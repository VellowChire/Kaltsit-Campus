package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IContainerPageResizeEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Container.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IContainerPageResizeEvents iContainerPageResizeEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iContainerPageResizeEvents, result);
        }
    }

    void onResize(@NotNull ContainerWindowSize containerWindowSize);
}
