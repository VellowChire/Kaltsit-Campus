package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusAI.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/CampusAIFailResult;", "Lcom/alibaba/ability/result/IAbilityResult;", "()V", "errorCode", "", "Ljava/lang/Integer;", MediationConstant.KEY_ERROR_MSG, "", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class CampusAIFailResult implements IAbilityResult {

    @JvmField
    @Nullable
    public Integer errorCode;

    @JvmField
    @Nullable
    public String errorMsg;
}
