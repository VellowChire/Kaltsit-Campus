package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScanCode.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IScanCodeCompletedEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: ScanCode.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IScanCodeCompletedEvents iScanCodeCompletedEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iScanCodeCompletedEvents, result);
        }
    }

    void onSuccess(@NotNull ScanCodeSuccessResult scanCodeSuccessResult);
}
