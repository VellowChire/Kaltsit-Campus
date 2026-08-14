package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FilePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IFilePickerEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: FilePicker.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IFilePickerEvents iFilePickerEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iFilePickerEvents, result);
        }
    }

    void onCancel();

    void onSuccess(@NotNull FilePickerResult filePickerResult);
}
