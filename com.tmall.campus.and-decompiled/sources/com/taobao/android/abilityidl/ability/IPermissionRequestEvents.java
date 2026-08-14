package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IPermissionRequestEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Permission.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IPermissionRequestEvents iPermissionRequestEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iPermissionRequestEvents, result);
        }
    }

    void onSuccess(@NotNull PermissionResult permissionResult);
}
