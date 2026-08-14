package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IImagePreviewShowEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: ImagePreview.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IImagePreviewShowEvents iImagePreviewShowEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iImagePreviewShowEvents, result);
        }
    }

    void onClose(@NotNull ImagePreviewCloseResult imagePreviewCloseResult);

    void onTapTopRight(@NotNull ImagePreviewInteractionParam imagePreviewInteractionParam);
}
