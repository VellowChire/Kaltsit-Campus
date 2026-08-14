package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IFileRenameFileEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: File.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IFileRenameFileEvents iFileRenameFileEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iFileRenameFileEvents, result);
        }
    }

    void onData(@NotNull FileRenameFileResult fileRenameFileResult);
}
