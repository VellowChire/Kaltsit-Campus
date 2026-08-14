package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ILocationRequestLocationEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Location.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull ILocationRequestLocationEvents iLocationRequestLocationEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iLocationRequestLocationEvents, result);
        }
    }

    void onSuccess(@NotNull LocationData locationData);
}
