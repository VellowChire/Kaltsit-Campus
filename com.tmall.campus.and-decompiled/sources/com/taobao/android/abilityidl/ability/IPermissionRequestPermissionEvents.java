package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IPermissionRequestPermissionEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Permission.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IPermissionRequestPermissionEvents iPermissionRequestPermissionEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iPermissionRequestPermissionEvents, result);
        }
    }

    void onResult(@NotNull PermissionRequestPermissionEvent permissionRequestPermissionEvent);

    void onSuccess(@NotNull PermissionRequestPermissionEvent permissionRequestPermissionEvent);
}
