package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Open.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IOpenCallback extends IAbilityCallback {

    /* JADX INFO: compiled from: Open.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IOpenCallback iOpenCallback, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iOpenCallback, result);
        }
    }

    void onSuccess(@NotNull Map<String, ? extends Object> map);
}
