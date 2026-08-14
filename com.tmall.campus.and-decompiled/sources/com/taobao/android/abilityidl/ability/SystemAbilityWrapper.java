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
import com.taobao.android.abilityidl.ability.ISystemNotificationEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: System.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class SystemAbilityWrapper extends AbsAbilityWrapper<AbsSystemAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemAbilityWrapper(@NotNull AbsSystemAbility impl) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.alibaba.ability.AbsAbilityWrapper, com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull final AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        switch (api.hashCode()) {
            case -1582326245:
                if (api.equals("isVoiceOverOn")) {
                    Result<Boolean, ErrorResult> resultIsVoiceOverOn = getAbilityImpl().isVoiceOverOn(context);
                    ErrorResult errorResult = (ErrorResult) resultIsVoiceOverOn.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsVoiceOverOn.getData()))), null, 2, null);
                }
                return null;
            case -821636766:
                if (api.equals("openLocationSettings")) {
                    getAbilityImpl().openLocationSettings(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case -45886082:
                if (api.equals("openBrowser")) {
                    try {
                        getAbilityImpl().openBrowser(context, new SystemOpenBrowserParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case 20734173:
                if (api.equals("checkLocation")) {
                    Result<String, ErrorResult> resultCheckLocation = getAbilityImpl().checkLocation(context);
                    ErrorResult errorResult2 = (ErrorResult) resultCheckLocation.getError();
                    return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultCheckLocation.getData()))), null, 2, null);
                }
                return null;
            case 193924596:
                if (api.equals("checkAppInstallStatus")) {
                    try {
                        Result<String, ErrorResult> resultCheckAppInstallStatus = getAbilityImpl().checkAppInstallStatus(context, new SystemCheckAppInstallStatusParams(params));
                        ErrorResult errorResult3 = (ErrorResult) resultCheckAppInstallStatus.getError();
                        return errorResult3 != null ? errorResult3 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultCheckAppInstallStatus.getData()))), null, 2, null);
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case 339335005:
                if (api.equals("requestNotificationSettings")) {
                    getAbilityImpl().requestNotificationSettings(context, new ISystemNotificationEvents() { // from class: com.taobao.android.abilityidl.ability.SystemAbilityWrapper.execute.5
                        @Override // com.taobao.android.abilityidl.ability.ISystemNotificationEvents
                        public void onResult(@NotNull SystemNotificationStatusResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json = JSON.toJSON(result);
                            if (!(json instanceof JSONObject)) {
                                json = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json, "onResult"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            ISystemNotificationEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                }
                return null;
            case 347240634:
                if (api.equals("openAppSettings")) {
                    getAbilityImpl().openAppSettings(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case 354860483:
                if (api.equals("isNFCReadingSupported")) {
                    Result<Boolean, ErrorResult> resultIsNFCReadingSupported = getAbilityImpl().isNFCReadingSupported(context);
                    ErrorResult errorResult4 = (ErrorResult) resultIsNFCReadingSupported.getError();
                    return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", resultIsNFCReadingSupported.getData()))), null, 2, null);
                }
                return null;
            case 457367448:
                if (api.equals("openNotificationSettings")) {
                    getAbilityImpl().openNotificationSettings(context, new DefaultAbilityCallback(callback));
                }
                return null;
            default:
                return null;
        }
    }
}
