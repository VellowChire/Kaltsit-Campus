package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.ILocationRequestLocationEvents;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LocationAbilityWrapper extends AbsAbilityWrapper<AbsLocationAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationAbilityWrapper(@NotNull AbsLocationAbility impl) {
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
        if (iHashCode == 1095692943) {
            if (api.equals("request")) {
                try {
                    getAbilityImpl().request(context, new LocationRequestLocationParams(params), new ILocationRequestLocationEvents() { // from class: com.taobao.android.abilityidl.ability.LocationAbilityWrapper.execute.1
                        @Override // com.taobao.android.abilityidl.ability.ILocationRequestLocationEvents
                        public void onSuccess(@NotNull LocationData result) {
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
                            ILocationRequestLocationEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                } catch (Throwable th) {
                    return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                }
            }
        } else if (iHashCode == 1950242252 && api.equals("getCache")) {
            Result<LocationData, ErrorResult> cache = getAbilityImpl().getCache(context);
            ErrorResult errorResult = (ErrorResult) cache.getError();
            if (errorResult != null) {
                return errorResult;
            }
            Object json = JSON.toJSON(cache.getData());
            if (!(json instanceof JSONObject)) {
                json = null;
            }
            return new FinishResult((JSONObject) json, null, 2, null);
        }
        return null;
    }
}
