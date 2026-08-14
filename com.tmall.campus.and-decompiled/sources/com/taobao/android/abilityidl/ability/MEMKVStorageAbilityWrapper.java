package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.AbsAbilityWrapper;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MEMKVStorageAbilityWrapper extends AbsAbilityWrapper<AbsMEMKVStorageAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEMKVStorageAbilityWrapper(@NotNull AbsMEMKVStorageAbility impl) {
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
            case -1141913181:
                if (api.equals("getItemTTL")) {
                    try {
                        Result<Long, ErrorResult> itemTTL = getAbilityImpl().getItemTTL(context, new MEMKVStorageReadParam(params));
                        ErrorResult errorResult = (ErrorResult) itemTTL.getError();
                        return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", itemTTL.getData()))), null, 2, null);
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -75439223:
                if (api.equals("getItem")) {
                    try {
                        Result<String, ErrorResult> item = getAbilityImpl().getItem(context, new MEMKVStorageReadParam(params));
                        ErrorResult errorResult2 = (ErrorResult) item.getError();
                        return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", item.getData()))), null, 2, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 794892055:
                if (api.equals("setItemTTL")) {
                    try {
                        getAbilityImpl().setItemTTL(context, new MEMKVStorageWriteTTLParam(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case 1098253751:
                if (api.equals("removeItem")) {
                    try {
                        getAbilityImpl().removeItem(context, new MEMKVStorageReadParam(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            case 1984670357:
                if (api.equals("setItem")) {
                    try {
                        getAbilityImpl().setItem(context, new MEMKVStorageWriteParam(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th5) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
