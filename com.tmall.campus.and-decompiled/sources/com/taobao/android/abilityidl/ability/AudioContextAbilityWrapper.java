package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.CommandID;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.abilityidl.ability.IAudioContextAudioEvent;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioContextAbilityWrapper extends AbsAbilityWrapper<AbsAudioContextAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioContextAbilityWrapper(@NotNull AbsAudioContextAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -430792441:
                if (!api.equals("setPauseInBackground")) {
                    return null;
                }
                try {
                    getAbilityImpl().setPauseInBackground(context, new AudioContextBoolProperty(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -318370553:
                if (!api.equals("prepare")) {
                    return null;
                }
                try {
                    getAbilityImpl().prepare(context, new AudioContextPrepareParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case 3443508:
                if (!api.equals(MUSEvent.ON_PLAY)) {
                    return null;
                }
                getAbilityImpl().play(context, new DefaultAbilityCallback(callback));
                return null;
            case 3526264:
                if (!api.equals("seek")) {
                    return null;
                }
                try {
                    getAbilityImpl().seek(context, new AudioContextSeekParams(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case 3540994:
                if (!api.equals(DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX)) {
                    return null;
                }
                getAbilityImpl().stop(context, new DefaultAbilityCallback(callback));
                return null;
            case 106440182:
                if (!api.equals("pause")) {
                    return null;
                }
                getAbilityImpl().pause(context, new DefaultAbilityCallback(callback));
                return null;
            case 670514716:
                if (!api.equals(CommandID.setVolume)) {
                    return null;
                }
                try {
                    getAbilityImpl().setVolume(context, new AudioContextDoubleProperty(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            case 783057964:
                if (!api.equals("setEventListener")) {
                    return null;
                }
                getAbilityImpl().setEventListener(context, new IAudioContextAudioEvent() { // from class: com.taobao.android.abilityidl.ability.AudioContextAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onPlay() {
                        callback.finishCallback(new FinishResult(null, MessageID.onPlay));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onReady(@NotNull AudioContextStatusInfo result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onReady"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onPause() {
                        callback.finishCallback(new FinishResult(null, MessageID.onPause));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onSeeking() {
                        callback.finishCallback(new FinishResult(null, "onSeeking"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onSeekComplete() {
                        callback.finishCallback(new FinishResult(null, MessageID.onSeekComplete));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onStop() {
                        callback.finishCallback(new FinishResult(null, MessageID.onStop));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onEnd() {
                        callback.finishCallback(new FinishResult(null, "onEnd"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onTimeUpdate(@NotNull AudioContextTimeUpdateInfo result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onTimeUpdate"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IAudioContextAudioEvent
                    public void onLoop() {
                        callback.finishCallback(new FinishResult(null, "onLoop"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IAudioContextAudioEvent.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            case 1398977065:
                if (!api.equals(CommandID.setMuted)) {
                    return null;
                }
                try {
                    getAbilityImpl().setMuted(context, new AudioContextBoolProperty(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th5) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                }
            case 1984755238:
                if (!api.equals("setLoop")) {
                    return null;
                }
                try {
                    getAbilityImpl().setLoop(context, new AudioContextBoolProperty(params), new DefaultAbilityCallback(callback));
                    return null;
                } catch (Throwable th6) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th6.getMessage());
                }
            default:
                return null;
        }
    }
}
