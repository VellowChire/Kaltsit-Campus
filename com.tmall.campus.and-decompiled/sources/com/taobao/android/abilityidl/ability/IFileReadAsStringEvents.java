package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IFileReadAsStringEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: File.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IFileReadAsStringEvents iFileReadAsStringEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iFileReadAsStringEvents, result);
        }
    }

    void onData(@NotNull FileReadAsStringResult fileReadAsStringResult);
}
