package com.taobao.android;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.ability.env.AbilityEnv;
import com.p1580ut.mini.UTPageHitHelper;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityToolInterface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TAKAbilityToolsImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TAKAbilityToolsImpl implements AKAbilityToolInterface {
    @Override // com.taobao.android.abilitykit.AKAbilityToolInterface
    @NotNull
    public String adjustedBizID(@Nullable AKAbilityEngine aKAbilityEngine) {
        Context context;
        AbilityEnv megaEnv = aKAbilityEngine != null ? aKAbilityEngine.getMegaEnv() : null;
        String businessID = megaEnv != null ? megaEnv.getBusinessID() : null;
        String name = "AbilityKit";
        if (businessID == null || Intrinsics.areEqual(businessID, "AbilityKit")) {
            UTPageHitHelper uTPageHitHelper = UTPageHitHelper.getInstance();
            Intrinsics.checkNotNullExpressionValue(uTPageHitHelper, "UTPageHitHelper.getInstance()");
            businessID = uTPageHitHelper.getCurrentPageName();
        }
        if (TextUtils.isEmpty(businessID)) {
            if (megaEnv != null && (context = megaEnv.getContext()) != null) {
                name = context.getClass().getName();
            }
            businessID = name;
        }
        Intrinsics.checkNotNull(businessID);
        return businessID;
    }
}
