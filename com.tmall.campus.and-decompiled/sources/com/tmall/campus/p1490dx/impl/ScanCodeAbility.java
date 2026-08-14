package com.tmall.campus.p1490dx.impl;

import android.app.Activity;
import android.content.Context;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.AbsScanCodeAbility;
import com.taobao.android.abilityidl.ability.IScanCodeCompletedEvents;
import com.taobao.android.abilityidl.ability.ScanCodeResult;
import com.taobao.android.abilityidl.ability.ScanCodeScanParams;
import com.taobao.android.abilityidl.ability.ScanCodeSuccessResult;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.route.MegaCallbackManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanCodeAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/ScanCodeAbility;", "Lcom/taobao/android/abilityidl/ability/AbsScanCodeAbility;", "()V", "scan", "", "abilityContext", "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/ScanCodeScanParams;", "events", "Lcom/taobao/android/abilityidl/ability/IScanCodeCompletedEvents;", "Companion", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ScanCodeAbility extends AbsScanCodeAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsScanCodeAbility
    public void scan(@NotNull IAbilityContext abilityContext, @NotNull ScanCodeScanParams params, @NotNull final IScanCodeCompletedEvents events) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(events, "events");
        Context context = abilityContext.getAbilityEnv().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            Logger.e$default(Logger.INSTANCE, "ScanCodeAbility", "scan: context is not Activity", null, 4, null);
            events.onError(new ErrorResult("500", "Context is not Activity", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        try {
            MegaCallbackManager.INSTANCE.openUriForResult(activity, "/tools/scan", new MegaCallbackManager.MegaCallback() { // from class: com.tmall.campus.dx.impl.ScanCodeAbility$scan$callback$1
                @Override // com.tmall.campus.route.MegaCallbackManager.MegaCallback
                public void onSuccess(@Nullable String result) {
                    if (result != null) {
                        try {
                            if (!StringsKt__StringsJVMKt.isBlank(result)) {
                                ScanCodeResult scanCodeResult = new ScanCodeResult();
                                scanCodeResult.code = result;
                                ScanCodeSuccessResult scanCodeSuccessResult = new ScanCodeSuccessResult();
                                scanCodeSuccessResult.results = CollectionsKt__CollectionsJVMKt.listOf(scanCodeResult);
                                events.onSuccess(scanCodeSuccessResult);
                            } else {
                                events.onError(new ErrorResult("500", "result is empty", (Map) null, 4, (DefaultConstructorMarker) null));
                            }
                        } catch (Exception e) {
                            IScanCodeCompletedEvents iScanCodeCompletedEvents = events;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "Parse result failed";
                            }
                            iScanCodeCompletedEvents.onError(new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
                        }
                    } else {
                        events.onError(new ErrorResult("500", "result is empty", (Map) null, 4, (DefaultConstructorMarker) null));
                    }
                }

                @Override // com.tmall.campus.route.MegaCallbackManager.MegaCallback
                public void onError(@Nullable String errorMsg, @Nullable String errorCode) {
                    if (errorMsg == null) {
                        errorMsg = "Scan failed";
                    }
                    events.onError(new ErrorResult("500", errorMsg, (Map) null, 4, (DefaultConstructorMarker) null));
                }
            }, TuplesKt.m86450to("needNoAction", "true"), TuplesKt.m86450to("type", "mega"));
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Scan failed";
            }
            events.onError(new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }
}
