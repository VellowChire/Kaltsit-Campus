package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IPopCenterTriggerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: PopCenter.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IPopCenterTriggerEvents iPopCenterTriggerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iPopCenterTriggerEvents, result);
        }
    }

    void onSuccess(@NotNull PopCenterTriggerSuccessResult popCenterTriggerSuccessResult);
}
