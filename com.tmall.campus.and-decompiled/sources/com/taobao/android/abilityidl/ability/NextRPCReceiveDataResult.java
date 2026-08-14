package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.result.IAbilityResult;
import java.util.List;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NextRPC.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NextRPCReceiveDataResult implements IAbilityResult {

    @JvmField
    @Nullable
    public List<NextRPCAttachedResponse> attachedResponses;

    @JvmField
    @Nullable
    public NextRPCMtopResponse mtopResponse;
}
