package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IAudioContextAudioEvent extends IAbilityCallback {

    /* JADX INFO: compiled from: AudioContext.kt */
    public static final class DefaultImpls {
        public static void onError(@NotNull IAudioContextAudioEvent iAudioContextAudioEvent, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iAudioContextAudioEvent, result);
        }
    }

    void onEnd();

    void onLoop();

    void onPause();

    void onPlay();

    void onReady(@NotNull AudioContextStatusInfo audioContextStatusInfo);

    void onSeekComplete();

    void onSeeking();

    void onStop();

    void onTimeUpdate(@NotNull AudioContextTimeUpdateInfo audioContextTimeUpdateInfo);
}
