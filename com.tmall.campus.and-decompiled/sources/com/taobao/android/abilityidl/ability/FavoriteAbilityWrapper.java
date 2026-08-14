package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.IFavoriteResultListenerEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Favorite.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FavoriteAbilityWrapper extends AbsAbilityWrapper<AbsFavoriteAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteAbilityWrapper(@NotNull AbsFavoriteAbility impl) {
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
            case -1256843383:
                if (!api.equals("markFavorite")) {
                    return null;
                }
                try {
                    getAbilityImpl().markFavorite(context, new FavoriteRequestParams(params), new IFavoriteResultListenerEvents() { // from class: com.taobao.android.abilityidl.ability.FavoriteAbilityWrapper.execute.4
                        @Override // com.taobao.android.abilityidl.ability.IFavoriteResultListenerEvents
                        public void onSuccess(@NotNull FavoriteResultData result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFavoriteResultListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            case -671319779:
                if (!api.equals("requestFavoriteStatus")) {
                    return null;
                }
                try {
                    getAbilityImpl().requestFavoriteStatus(context, new FavoriteRequestParams(params), new IFavoriteResultListenerEvents() { // from class: com.taobao.android.abilityidl.ability.FavoriteAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.IFavoriteResultListenerEvents
                        public void onSuccess(@NotNull FavoriteResultData result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFavoriteResultListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th2) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                }
            case -543661504:
                if (!api.equals("removeFavorite")) {
                    return null;
                }
                try {
                    getAbilityImpl().removeFavorite(context, new FavoriteRequestParams(params), new IFavoriteResultListenerEvents() { // from class: com.taobao.android.abilityidl.ability.FavoriteAbilityWrapper.execute.3
                        @Override // com.taobao.android.abilityidl.ability.IFavoriteResultListenerEvents
                        public void onSuccess(@NotNull FavoriteResultData result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFavoriteResultListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th3) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                }
            case 76510557:
                if (!api.equals("addFavorite")) {
                    return null;
                }
                try {
                    getAbilityImpl().addFavorite(context, new FavoriteRequestParams(params), new IFavoriteResultListenerEvents() { // from class: com.taobao.android.abilityidl.ability.FavoriteAbilityWrapper.execute.2
                        @Override // com.taobao.android.abilityidl.ability.IFavoriteResultListenerEvents
                        public void onSuccess(@NotNull FavoriteResultData result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onSuccess"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IFavoriteResultListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                    return null;
                } catch (Throwable th4) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                }
            default:
                return null;
        }
    }
}
