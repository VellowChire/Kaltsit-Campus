package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Accelerometer.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAccelerometerShakeListenerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Accelerometer.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAccelerometerShakeListenerEvents iAccelerometerShakeListenerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAccelerometerShakeListenerEvents, result);
        }
    }

    void onShake(@NotNull AccelerometerShakeRet accelerometerShakeRet);
}
