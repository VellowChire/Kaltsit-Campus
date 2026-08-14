package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ISharePannelOpenEvent;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SharePannel.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class SharePannelAbilityWrapper extends AbsAbilityWrapper<AbsSharePannelAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePannelAbilityWrapper(@NotNull AbsSharePannelAbility impl) {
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
        if (api.hashCode() != 3417674 || !api.equals("open")) {
            return null;
        }
        try {
            getAbilityImpl().open(context, new SharePannelOpenParams(params), new ISharePannelOpenEvent() { // from class: com.taobao.android.abilityidl.ability.SharePannelAbilityWrapper.execute.1
                @Override // com.taobao.android.abilityidl.ability.ISharePannelOpenEvent
                public void onSuccess(@NotNull String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", result))), "onSuccess"));
                }

                @Override // com.taobao.android.abilityidl.ability.ISharePannelOpenEvent
                public void onFail(@NotNull String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", result))), "onFail"));
                }

                @Override // com.taobao.android.abilityidl.ability.ISharePannelOpenEvent
                public void onCancel(@NotNull String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    callback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", result))), "onCancel"));
                }

                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    ISharePannelOpenEvent.DefaultImpls.onError(this, result);
                    callback.errorCallback(result);
                }
            });
            return null;
        } catch (Throwable th) {
            return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
        }
    }
}
