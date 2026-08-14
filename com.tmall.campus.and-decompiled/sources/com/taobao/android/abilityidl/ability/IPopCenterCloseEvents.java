package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IPopCenterCloseEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: PopCenter.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IPopCenterCloseEvents iPopCenterCloseEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iPopCenterCloseEvents, result);
        }
    }

    void onSuccess(@NotNull PopCenterCloseSuccessResult popCenterCloseSuccessResult);
}
