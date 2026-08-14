package com.alibaba.ability.impl.screen;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.impl.screen.observer.ScreenOrientationObserver;
import com.alibaba.ability.impl.screen.observer.ScreenShotObserver;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.ability.AbsScreenAbility;
import com.taobao.android.abilityidl.ability.IScreenBrightnessRequestEvents;
import com.taobao.android.abilityidl.ability.IScreenSetCaptureListenerEvents;
import com.taobao.android.abilityidl.ability.IScreenSetOrientationListenerEvents;
import com.taobao.android.abilityidl.ability.ScreenCaptureEnabledParams;
import com.taobao.android.abilityidl.ability.ScreenInfoResult;
import com.taobao.android.abilityidl.ability.ScreenKeepOnParams;
import com.taobao.android.abilityidl.ability.ScreenOrientationChangeResult;
import com.taobao.android.abilityidl.ability.ScreenSetBrightnessParams;
import com.taobao.android.abilityidl.ability.ScreenSetOrientationParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.megautils.ScreenUtil;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScreenAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenAbility extends AbsScreenAbility {
    public ScreenOrientationObserver screenOrientationObserver;
    public ScreenShotObserver screenShotObserver;

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void keepOn(@NotNull IAbilityContext context, @NotNull ScreenKeepOnParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            callback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
        } else if (params.f71207on) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    @NotNull
    public Result<String, ErrorResult> getOrientation(@NotNull IAbilityContext context) {
        String str;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
        }
        Resources resources = activity.getResources();
        Integer numValueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            str = "landscape";
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            str = "portrait";
        } else {
            str = "unknown";
        }
        return new Result<>(str, null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    @NotNull
    public Result<ScreenInfoResult, ErrorResult> getInfo(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Context context = abilityContext.getAbilityEnv().getContext();
        if (context == null) {
            return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
        }
        DisplayMetrics screenSize = ScreenUtil.getScreenSize(context);
        ScreenInfoResult screenInfoResult = new ScreenInfoResult();
        screenInfoResult.dpr = Double.valueOf(screenSize.density);
        screenInfoResult.width = Integer.valueOf(screenSize.widthPixels);
        screenInfoResult.height = Integer.valueOf(screenSize.heightPixels);
        screenInfoResult.statusBarHeight = Integer.valueOf(ScreenUtil.getStatusBarHeight(context));
        return new Result<>(screenInfoResult, null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    @NotNull
    public Result<Integer, ErrorResult> getStatusBarHeight(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Context context = abilityContext.getAbilityEnv().getContext();
        if (context == null) {
            return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
        }
        return new Result<>(Integer.valueOf(ScreenUtil.getStatusBarHeight(context)), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    @NotNull
    public Result<Integer, ErrorResult> getBrightness(@NotNull IAbilityContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
        }
        try {
            return new Result<>(Integer.valueOf(getBrightness(activity)), null, 2, null);
        } catch (Exception unused) {
            return new Result<>(null, new ErrorResult("500", "getBrightness 获取失败", (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void requestBrightness(@NotNull IAbilityContext context, @NotNull IScreenBrightnessRequestEvents events) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(events, "events");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
            return;
        }
        try {
            ScreenSetBrightnessParams screenSetBrightnessParams = new ScreenSetBrightnessParams();
            screenSetBrightnessParams.brightness = Integer.valueOf(getBrightness(activity));
            Unit unit = Unit.INSTANCE;
            events.onData(screenSetBrightnessParams);
        } catch (Exception unused) {
            events.onError(new ErrorResult("500", "getBrightness 获取失败", (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void setBrightness(@NotNull IAbilityContext context, @NotNull ScreenSetBrightnessParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        Integer num = null;
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            callback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
            return;
        }
        Integer num2 = params.brightness;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (iIntValue >= 0 && 100 >= iIntValue) {
                num = num2;
            }
            if (num != null) {
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(-1.0f, RangesKt___RangesKt.coerceAtMost(1.0f, num.intValue() / 100.0f));
                Window window = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "activity.window");
                try {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.screenBrightness = fCoerceAtLeast;
                    window.setAttributes(attributes);
                    return;
                } catch (Exception unused) {
                    callback.onError(new ErrorResult("500", "setBrightness 设置失败", (Map) null, 4, (DefaultConstructorMarker) null));
                    return;
                }
            }
        }
        callback.onError(new ErrorResult("INVALID_BRIGHTNESS", "brightness 为空或值不合法", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void setCaptureEnabledForAndroid(@NotNull IAbilityContext context, @NotNull ScreenCaptureEnabledParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        setCaptureEnabled(context, params, callback);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void setCaptureEnabled(@NotNull IAbilityContext context, @NotNull ScreenCaptureEnabledParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            callback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
            return;
        }
        Boolean bool = params.enabled;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "activity.window");
        try {
            if (zBooleanValue) {
                window.clearFlags(8192);
            } else {
                window.addFlags(8192);
            }
        } catch (Exception unused) {
            callback.onError(new ErrorResult("500", "setCaptureEnabled 设置失败", (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void setOrientation(@NotNull IAbilityContext context, @NotNull ScreenSetOrientationParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        Activity activity = (Activity) context2;
        if (activity == null) {
            callback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
            return;
        }
        String str = params.orientation;
        if (str == null) {
            str = "portrait";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1626174665) {
            if (iHashCode != 729267099) {
                if (iHashCode == 1430647483 && str.equals("landscape")) {
                    activity.setRequestedOrientation(0);
                    return;
                }
            } else if (str.equals("portrait")) {
                activity.setRequestedOrientation(1);
                return;
            }
        } else if (str.equals("unspecified")) {
            activity.setRequestedOrientation(-1);
            return;
        }
        callback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("orientation 为空或值不合法"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public synchronized void setCaptureListener(@NotNull IAbilityContext abilityContext, @NotNull final IScreenSetCaptureListenerEvents events) {
        try {
            Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
            Intrinsics.checkNotNullParameter(events, "events");
            Context context = abilityContext.getAbilityEnv().getContext();
            if (context == null) {
                events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空"));
                return;
            }
            if (this.screenShotObserver == null) {
                ContentResolver contentResolver = context.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "context.contentResolver");
                ScreenShotObserver screenShotObserver = new ScreenShotObserver(contentResolver);
                this.screenShotObserver = screenShotObserver;
                screenShotObserver.setOnScreenCapture(new Function0<Unit>() { // from class: com.alibaba.ability.impl.screen.ScreenAbility.setCaptureListener.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        events.onCapture();
                    }
                });
                ScreenShotObserver screenShotObserver2 = this.screenShotObserver;
                if (screenShotObserver2 != null) {
                    screenShotObserver2.start();
                }
            } else {
                events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("already set capture listener"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void unsetCaptureListener(@NotNull IAbilityContext abilityContext, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        stopScreenCaptureObserver();
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public synchronized void setOrientationListener(@NotNull IAbilityContext abilityContext, @NotNull final IScreenSetOrientationListenerEvents events) {
        try {
            Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
            Intrinsics.checkNotNullParameter(events, "events");
            Context context = abilityContext.getAbilityEnv().getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            Activity activity = (Activity) context;
            if (activity == null) {
                events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("Context 为空, 或者 Context 不为 Activity"));
                return;
            }
            if (this.screenOrientationObserver == null) {
                ScreenOrientationObserver screenOrientationObserver = new ScreenOrientationObserver(activity, new Function1<Integer, Unit>() { // from class: com.alibaba.ability.impl.screen.ScreenAbility.setOrientationListener.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final int i) {
                        MegaUtils.runOnNonMain(new Runnable() { // from class: com.alibaba.ability.impl.screen.ScreenAbility.setOrientationListener.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                String str;
                                IScreenSetOrientationListenerEvents iScreenSetOrientationListenerEvents = events;
                                ScreenOrientationChangeResult screenOrientationChangeResult = new ScreenOrientationChangeResult();
                                int i2 = i;
                                if (i2 == 0) {
                                    str = "unspecified";
                                } else if (i2 == 1) {
                                    str = "portrait";
                                } else if (i2 == 2) {
                                    str = "landscape";
                                } else {
                                    str = "unknown";
                                }
                                screenOrientationChangeResult.orientation = str;
                                Unit unit = Unit.INSTANCE;
                                iScreenSetOrientationListenerEvents.onChange(screenOrientationChangeResult);
                            }
                        });
                    }
                });
                screenOrientationObserver.start();
                Unit unit = Unit.INSTANCE;
                this.screenOrientationObserver = screenOrientationObserver;
            } else {
                events.onError(new ErrorResult("ORIENTATION_LISTENER_ALREADY_SET", (String) null, (Map) null, 6, (DefaultConstructorMarker) null));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsScreenAbility
    public void unsetOrientationListener(@NotNull IAbilityContext abilityContext, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        stopScreenOrientationObserver();
    }

    @Override // com.taobao.android.abilityidl.AbsAbilityLifecycle, com.taobao.android.abilityidl.IAbilityLifecycle
    public void onDestroy() {
        super.onDestroy();
        stopScreenCaptureObserver();
        stopScreenOrientationObserver();
    }

    public final synchronized void stopScreenCaptureObserver() {
        try {
            ScreenShotObserver screenShotObserver = this.screenShotObserver;
            if (screenShotObserver != null) {
                screenShotObserver.stop();
            }
            this.screenShotObserver = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void stopScreenOrientationObserver() {
        try {
            ScreenOrientationObserver screenOrientationObserver = this.screenOrientationObserver;
            if (screenOrientationObserver != null) {
                screenOrientationObserver.stop();
            }
            this.screenOrientationObserver = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int getBrightness(Activity activity) {
        int i;
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        Float fValueOf = attributes != null ? Float.valueOf(attributes.screenBrightness) : null;
        if (fValueOf == null || fValueOf.floatValue() < 0.0f) {
            try {
                i = Settings.System.getInt(activity.getContentResolver(), "screen_brightness");
            } catch (Exception unused) {
                i = 0;
            }
            fValueOf = Float.valueOf(i / 255);
        }
        return (int) (fValueOf.floatValue() * 100);
    }
}
