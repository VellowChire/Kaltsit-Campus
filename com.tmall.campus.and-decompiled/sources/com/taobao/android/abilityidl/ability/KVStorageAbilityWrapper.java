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
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class KVStorageAbilityWrapper extends AbsAbilityWrapper<AbsKVStorageAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVStorageAbilityWrapper(@NotNull AbsKVStorageAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -75439223:
                if (api.equals("getItem")) {
                    try {
                        Result<String, ErrorResult> item = getAbilityImpl().getItem(context, new KVStorageReadParam(params));
                        ErrorResult errorResult = (ErrorResult) item.getError();
                        return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", item.getData()))), null, 2, null);
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -39356271:
                if (api.equals("getCurrentInfo")) {
                    try {
                        Result<KVStorageCurrentInfo, ErrorResult> currentInfo = getAbilityImpl().getCurrentInfo(context, new KVStorageBizParam(params));
                        ErrorResult errorResult2 = (ErrorResult) currentInfo.getError();
                        if (errorResult2 != null) {
                            return errorResult2;
                        }
                        Object json = JSON.toJSON(currentInfo.getData());
                        if (!(json instanceof JSONObject)) {
                            json = null;
                        }
                        return new FinishResult((JSONObject) json, null, 2, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 94746189:
                if (api.equals(AtomString.ATOM_EXT_clear)) {
                    try {
                        ErrorResult errorResult3 = (ErrorResult) getAbilityImpl().clear(context, new KVStorageBizParam(params)).getError();
                        return errorResult3 != null ? errorResult3 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case 124428031:
                if (api.equals("getAllKeys")) {
                    try {
                        Result<List<String>, ErrorResult> allKeys = getAbilityImpl().getAllKeys(context, new KVStorageBizParam(params));
                        ErrorResult errorResult4 = (ErrorResult) allKeys.getError();
                        return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", allKeys.getData()))), null, 2, null);
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            case 1004200602:
                if (api.equals("getCurrentInfoAndKeys")) {
                    try {
                        Result<KVStorageCurrentInfoAndKeys, ErrorResult> currentInfoAndKeys = getAbilityImpl().getCurrentInfoAndKeys(context, new KVStorageBizParam(params));
                        ErrorResult errorResult5 = (ErrorResult) currentInfoAndKeys.getError();
                        if (errorResult5 != null) {
                            return errorResult5;
                        }
                        Object json2 = JSON.toJSON(currentInfoAndKeys.getData());
                        if (!(json2 instanceof JSONObject)) {
                            json2 = null;
                        }
                        return new FinishResult((JSONObject) json2, null, 2, null);
                    } catch (Throwable th5) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                    }
                }
                return null;
            case 1098253751:
                if (api.equals("removeItem")) {
                    try {
                        ErrorResult errorResult6 = (ErrorResult) getAbilityImpl().removeItem(context, new KVStorageReadParam(params)).getError();
                        return errorResult6 != null ? errorResult6 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th6) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th6.getMessage());
                    }
                }
                return null;
            case 1984670357:
                if (api.equals("setItem")) {
                    try {
                        ErrorResult errorResult7 = (ErrorResult) getAbilityImpl().setItem(context, new KVStorageWriteParam(params)).getError();
                        return errorResult7 != null ? errorResult7 : new FinishResult(null, null, 3, null);
                    } catch (Throwable th7) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th7.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
