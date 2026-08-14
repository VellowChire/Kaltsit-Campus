package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IDetailEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Detail.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DetailAbilityWrapper extends AbsAbilityWrapper<AbsDetailAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailAbilityWrapper(@NotNull AbsDetailAbility impl) {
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
        if (iHashCode != -1408046255) {
            if (iHashCode != 2133235287 || !api.equals("requestPicGallery")) {
                return null;
            }
            try {
                getAbilityImpl().requestPicGallery(context, new DetailGetPicGalleryParams(params), new IDetailEvents() { // from class: com.taobao.android.abilityidl.ability.DetailAbilityWrapper.execute.1
                    @Override // com.taobao.android.abilityidl.ability.IDetailEvents
                    public void onSuccess(@NotNull DetailResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                    }

                    @Override // com.taobao.android.abilityidl.ability.IDetailEvents
                    public void onFailed(@NotNull DetailError result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        Object json = JSON.toJSON(result);
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        callback.finishCallback(new FinishResult((JSONObject) json, "onFailed"));
                    }

                    @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                    public void onError(@NotNull ErrorResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IDetailEvents.DefaultImpls.onError(this, result);
                        callback.errorCallback(result);
                    }
                });
                return null;
            } catch (Throwable th) {
                return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
            }
        }
        if (!api.equals("openInnerSKU")) {
            return null;
        }
        try {
            getAbilityImpl().openInnerSKU(context, new DetailOpenSKUParams(params), new IDetailEvents() { // from class: com.taobao.android.abilityidl.ability.DetailAbilityWrapper.execute.2
                @Override // com.taobao.android.abilityidl.ability.IDetailEvents
                public void onSuccess(@NotNull DetailResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                }

                @Override // com.taobao.android.abilityidl.ability.IDetailEvents
                public void onFailed(@NotNull DetailError result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Object json = JSON.toJSON(result);
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    callback.finishCallback(new FinishResult((JSONObject) json, "onFailed"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IDetailEvents.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th2) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
        }
    }
}
