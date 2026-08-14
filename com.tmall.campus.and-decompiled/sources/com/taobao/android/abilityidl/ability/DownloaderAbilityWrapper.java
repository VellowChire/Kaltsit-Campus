package com.taobao.android.abilityidl.ability;

import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IDownloaderEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.sopatch.common.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Downloader.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DownloaderAbilityWrapper extends AbsAbilityWrapper<AbsDownloaderAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloaderAbilityWrapper(@NotNull AbsDownloaderAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iHashCode = api.hashCode();
        if (iHashCode != -1367724422) {
            if (iHashCode != 1427818632 || !api.equals(Constants.Stage.DOWNLOAD)) {
                return null;
            }
            try {
                getAbilityImpl().download(context, new DownloaderParams(params), new IDownloaderEvents() { // from class: com.taobao.android.abilityidl.ability.DownloaderAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IDownloaderEvents
                    public void onProgress(@NotNull DownloaderProgressResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onProgress"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IDownloaderEvents
                    public void onComplete(@NotNull DownloaderCompleteResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onComplete"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IDownloaderEvents
                    public void onCancel() {
                        callback.finishCallback(new FinishResult(null, "onCancel"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IDownloaderEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (!api.equals(EventBusEnum.ResultType.RESULT_CANCEL)) {
            return null;
        }
        getAbilityImpl().cancel(context, new DefaultAbilityCallback(callback));
        return null;
    }
}
