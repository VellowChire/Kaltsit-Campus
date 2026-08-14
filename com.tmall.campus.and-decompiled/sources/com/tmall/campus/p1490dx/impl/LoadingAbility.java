package com.tmall.campus.p1490dx.impl;

import android.content.Context;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.AbsLoadingAbility;
import com.taobao.android.abilityidl.ability.LoadingParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.base.BaseActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LoadingAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/LoadingAbility;", "Lcom/taobao/android/abilityidl/ability/AbsLoadingAbility;", "()V", AKConst.API_HIDE, "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "callback", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "show", "params", "Lcom/taobao/android/abilityidl/ability/LoadingParams;", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoadingAbility extends AbsLoadingAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsLoadingAbility
    public void show(@NotNull IAbilityContext context, @NotNull LoadingParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        BaseActivity baseActivity = context2 instanceof BaseActivity ? (BaseActivity) context2 : null;
        if (baseActivity == null) {
            callback.onError(new ErrorResult("400", "NoActivity", (Map) null, 4, (DefaultConstructorMarker) null));
        } else {
            BaseActivity.showLoading$default(baseActivity, params.message, null, null, null, null, null, params.style, 62, null);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLoadingAbility
    public void hide(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        BaseActivity baseActivity = context2 instanceof BaseActivity ? (BaseActivity) context2 : null;
        if (baseActivity == null) {
            callback.onError(new ErrorResult("400", "NoActivity", (Map) null, 4, (DefaultConstructorMarker) null));
        } else {
            baseActivity.hideLoading();
        }
    }
}
