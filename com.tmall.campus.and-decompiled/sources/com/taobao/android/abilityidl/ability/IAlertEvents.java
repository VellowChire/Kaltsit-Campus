package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Alert.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAlertEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Alert.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAlertEvents iAlertEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAlertEvents, result);
        }
    }

    void onCancel(@NotNull AlertConfirmInfo alertConfirmInfo);

    void onConfirm(@NotNull AlertConfirmInfo alertConfirmInfo);

    void onOther(@NotNull AlertConfirmInfo alertConfirmInfo);
}
