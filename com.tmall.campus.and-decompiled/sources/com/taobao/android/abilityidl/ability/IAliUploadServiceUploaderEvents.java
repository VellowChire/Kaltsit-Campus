package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AliUploadService.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAliUploadServiceUploaderEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: AliUploadService.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAliUploadServiceUploaderEvents iAliUploadServiceUploaderEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAliUploadServiceUploaderEvents, result);
        }
    }

    void onCancel();

    void onComplete(@NotNull AliUploadServiceCompleteResult aliUploadServiceCompleteResult);

    void onProgress(@NotNull AliUploadServiceProgressResult aliUploadServiceProgressResult);
}
