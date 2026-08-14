package com.tmall.campus.and.abilityidl.ability;

import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CampusAI.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m86443d2 = {"Lcom/tmall/campus/and/abilityidl/ability/ICampusAIRequestEvents;", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "megability_idl_interface_for_tmall_campus_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface ICampusAIRequestEvents extends IAbilityCallback {

    /* JADX INFO: compiled from: CampusAI.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static void onError(@NotNull ICampusAIRequestEvents iCampusAIRequestEvents, @NotNull ErrorResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            IAbilityCallback.DefaultImpls.onError(iCampusAIRequestEvents, result);
        }
    }
}
