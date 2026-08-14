package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GlobalMenu.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IGlobalMenuEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: GlobalMenu.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IGlobalMenuEvents iGlobalMenuEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iGlobalMenuEvents, result);
        }
    }

    void onResult(@NotNull GlobalMenuMenuClickResult globalMenuMenuClickResult);
}
