package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Downloader.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IDownloaderEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: Downloader.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IDownloaderEvents iDownloaderEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iDownloaderEvents, result);
        }
    }

    void onCancel();

    void onComplete(@NotNull DownloaderCompleteResult downloaderCompleteResult);

    void onProgress(@NotNull DownloaderProgressResult downloaderProgressResult);
}
