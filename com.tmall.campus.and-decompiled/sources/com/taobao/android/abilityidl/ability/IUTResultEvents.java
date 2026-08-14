package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IUTResultEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: UT.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IUTResultEvents iUTResultEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iUTResultEvents, result);
        }
    }

    void onResult(@NotNull UTResult uTResult);
}
