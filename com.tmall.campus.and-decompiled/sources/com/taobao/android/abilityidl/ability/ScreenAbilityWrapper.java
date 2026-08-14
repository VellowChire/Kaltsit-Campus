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
import com.taobao.android.abilityidl.ability.IScreenBrightnessRequestEvents;
import com.taobao.android.abilityidl.ability.IScreenSetCaptureListenerEvents;
import com.taobao.android.abilityidl.ability.IScreenSetOrientationListenerEvents;
import com.taobao.android.abilityidl.callback.DefaultAbilityCallback;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScreenAbilityWrapper extends AbsAbilityWrapper<AbsScreenAbility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAbilityWrapper(@NotNull AbsScreenAbility impl) {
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
            case -2079769446:
                if (api.equals("getOrientation")) {
                    Result<String, ErrorResult> orientation = getAbilityImpl().getOrientation(context);
                    ErrorResult errorResult = (ErrorResult) orientation.getError();
                    return errorResult != null ? errorResult : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", orientation.getData()))), null, 2, null);
                }
                return null;
            case -2003857565:
                if (api.equals("setCaptureEnabledForAndroid")) {
                    try {
                        getAbilityImpl().setCaptureEnabledForAndroid(context, new ScreenCaptureEnabledParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th.getMessage());
                    }
                }
                return null;
            case -1135253436:
                if (api.equals("keepOn")) {
                    try {
                        getAbilityImpl().keepOn(context, new ScreenKeepOnParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th2) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th2.getMessage());
                    }
                }
                return null;
            case -449556206:
                if (api.equals("getStatusBarHeight")) {
                    Result<Integer, ErrorResult> statusBarHeight = getAbilityImpl().getStatusBarHeight(context);
                    ErrorResult errorResult2 = (ErrorResult) statusBarHeight.getError();
                    return errorResult2 != null ? errorResult2 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", statusBarHeight.getData()))), null, 2, null);
                }
                return null;
            case -297880232:
                if (api.equals("setCaptureListener")) {
                    getAbilityImpl().setCaptureListener(context, new IScreenSetCaptureListenerEvents() { // from class: com.taobao.android.abilityidl.ability.ScreenAbilityWrapper.execute.6
                        @Override // com.taobao.android.abilityidl.ability.IScreenSetCaptureListenerEvents
                        public void onCapture() {
                            callback.finishCallback(new FinishResult(null, "onCapture"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IScreenSetCaptureListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                }
                return null;
            case -277154275:
                if (api.equals("setCaptureEnabled")) {
                    try {
                        getAbilityImpl().setCaptureEnabled(context, new ScreenCaptureEnabledParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th3) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th3.getMessage());
                    }
                }
                return null;
            case -75444956:
                if (api.equals("getInfo")) {
                    Result<ScreenInfoResult, ErrorResult> info = getAbilityImpl().getInfo(context);
                    ErrorResult errorResult3 = (ErrorResult) info.getError();
                    if (errorResult3 != null) {
                        return errorResult3;
                    }
                    Object json = JSON.toJSON(info.getData());
                    if (!(json instanceof JSONObject)) {
                        json = null;
                    }
                    return new FinishResult((JSONObject) json, null, 2, null);
                }
                return null;
            case 350413895:
                if (api.equals("getBrightness")) {
                    Result<Integer, ErrorResult> brightness = getAbilityImpl().getBrightness(context);
                    ErrorResult errorResult4 = (ErrorResult) brightness.getError();
                    return errorResult4 != null ? errorResult4 : new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("result", brightness.getData()))), null, 2, null);
                }
                return null;
            case 443461646:
                if (api.equals("setOrientation")) {
                    try {
                        getAbilityImpl().setOrientation(context, new ScreenSetOrientationParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th4) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th4.getMessage());
                    }
                }
                return null;
            case 711700401:
                if (api.equals("unsetCaptureListener")) {
                    getAbilityImpl().unsetCaptureListener(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case 1124545107:
                if (api.equals("setBrightness")) {
                    try {
                        getAbilityImpl().setBrightness(context, new ScreenSetBrightnessParams(params), new DefaultAbilityCallback(callback));
                    } catch (Throwable th5) {
                        return ErrorResult.StandardError.INSTANCE.paramsInvalid(th5.getMessage());
                    }
                }
                return null;
            case 1217653474:
                if (api.equals("setOrientationListener")) {
                    getAbilityImpl().setOrientationListener(context, new IScreenSetOrientationListenerEvents() { // from class: com.taobao.android.abilityidl.ability.ScreenAbilityWrapper.execute.7
                        @Override // com.taobao.android.abilityidl.ability.IScreenSetOrientationListenerEvents
                        public void onChange(@NotNull ScreenOrientationChangeResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json2 = JSON.toJSON(result);
                            if (!(json2 instanceof JSONObject)) {
                                json2 = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json2, DAttrConstant.VIEW_EVENT_CHANGE));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IScreenSetOrientationListenerEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                }
                return null;
            case 1452937403:
                if (api.equals("unsetOrientationListener")) {
                    getAbilityImpl().unsetOrientationListener(context, new DefaultAbilityCallback(callback));
                }
                return null;
            case 1912362048:
                if (api.equals("requestBrightness")) {
                    getAbilityImpl().requestBrightness(context, new IScreenBrightnessRequestEvents() { // from class: com.taobao.android.abilityidl.ability.ScreenAbilityWrapper.execute.5
                        @Override // com.taobao.android.abilityidl.ability.IScreenBrightnessRequestEvents
                        public void onData(@NotNull ScreenSetBrightnessParams result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Object json2 = JSON.toJSON(result);
                            if (!(json2 instanceof JSONObject)) {
                                json2 = null;
                            }
                            callback.finishCallback(new FinishResult((JSONObject) json2, "onData"));
                        }

                        @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                        public void onError(@NotNull ErrorResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            IScreenBrightnessRequestEvents.DefaultImpls.onError(this, result);
                            callback.errorCallback(result);
                        }
                    });
                }
                return null;
            default:
                return null;
        }
    }
}
