package com.tmall.campus.p1490dx.impl;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.ability.AbsKVStorageAbility;
import com.taobao.android.abilityidl.ability.KVStorageBizParam;
import com.taobao.android.abilityidl.ability.KVStorageCurrentInfo;
import com.taobao.android.abilityidl.ability.KVStorageCurrentInfoAndKeys;
import com.taobao.android.abilityidl.ability.KVStorageReadParam;
import com.taobao.android.abilityidl.ability.KVStorageWriteParam;
import com.taobao.android.weex_framework.util.AtomString;
import com.tencent.mmkv.MMKV;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KVStorageAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0013H\u0016J$\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0019H\u0016¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/KVStorageAbility;", "Lcom/taobao/android/abilityidl/ability/AbsKVStorageAbility;", "()V", AtomString.ATOM_EXT_clear, "Lcom/alibaba/ability/result/Result;", "", "Lcom/alibaba/ability/result/ErrorResult;", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/KVStorageBizParam;", "getAllKeys", "", "", "getCurrentInfo", "Lcom/taobao/android/abilityidl/ability/KVStorageCurrentInfo;", "getCurrentInfoAndKeys", "Lcom/taobao/android/abilityidl/ability/KVStorageCurrentInfoAndKeys;", "getItem", "Lcom/taobao/android/abilityidl/ability/KVStorageReadParam;", "getKVInstance", "Lcom/tencent/mmkv/MMKV;", "bizID", "removeItem", "setItem", "Lcom/taobao/android/abilityidl/ability/KVStorageWriteParam;", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class KVStorageAbility extends AbsKVStorageAbility {
    public final MMKV getKVInstance(String bizID) {
        if (StringsKt__StringsJVMKt.isBlank(bizID)) {
            MMKV mmkvDefaultMMKV = MMKV.defaultMMKV();
            Intrinsics.checkNotNull(mmkvDefaultMMKV);
            return mmkvDefaultMMKV;
        }
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID(bizID);
        Intrinsics.checkNotNull(mmkvMmkvWithID);
        return mmkvMmkvWithID;
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<Object, ErrorResult> setItem(@NotNull IAbilityContext context, @NotNull KVStorageWriteParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String bizID = params.bizID;
            Intrinsics.checkNotNullExpressionValue(bizID, "bizID");
            getKVInstance(bizID).putString(params.key, params.value);
            return new Result<>(new Object(), null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "setItem failed";
            }
            return new Result<>(null, new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<String, ErrorResult> getItem(@NotNull IAbilityContext context, @NotNull KVStorageReadParam params) {
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String bizID = params.bizID;
            Intrinsics.checkNotNullExpressionValue(bizID, "bizID");
            String string = getKVInstance(bizID).getString(params.key, "");
            if (string != null) {
                str = string;
            }
            return new Result<>(str, null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "getItem failed";
            }
            return new Result<>(null, new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<Object, ErrorResult> removeItem(@NotNull IAbilityContext context, @NotNull KVStorageReadParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String bizID = params.bizID;
            Intrinsics.checkNotNullExpressionValue(bizID, "bizID");
            getKVInstance(bizID).remove(params.key);
            return new Result<>(new Object(), null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "removeItem failed";
            }
            return new Result<>(null, new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<List<String>, ErrorResult> getAllKeys(@NotNull IAbilityContext context, @NotNull KVStorageBizParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(null, new ErrorResult("500", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<Object, ErrorResult> clear(@NotNull IAbilityContext context, @NotNull KVStorageBizParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(null, new ErrorResult("500", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<KVStorageCurrentInfo, ErrorResult> getCurrentInfo(@NotNull IAbilityContext context, @NotNull KVStorageBizParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(null, new ErrorResult("500", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsKVStorageAbility
    @NotNull
    public Result<KVStorageCurrentInfoAndKeys, ErrorResult> getCurrentInfoAndKeys(@NotNull IAbilityContext context, @NotNull KVStorageBizParam params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new Result<>(null, new ErrorResult("500", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }
}
