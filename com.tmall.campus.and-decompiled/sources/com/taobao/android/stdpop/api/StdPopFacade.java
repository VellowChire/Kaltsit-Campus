package com.taobao.android.stdpop.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.Fragment;
import androidx.room.FtsOptions;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.StdPopContext;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter;
import com.taobao.android.abilitykit.ability.pop.render.AKPopContainer;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.stdpop.PopConfigModel;
import com.taobao.android.stdpop.PopUtils;
import com.taobao.android.tbabilitykit.pop.StdPopActivityGroup;
import com.taobao.android.tbabilitykit.pop.StdPopContainerActivity;
import com.taobao.android.tbabilitykit.pop.StdPopRunnable;
import com.taobao.tao.log.TLog;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StdPopFacade.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class StdPopFacade {

    @NotNull
    public static final StdPopFacade INSTANCE = new StdPopFacade();

    private StdPopFacade() {
    }

    @JvmStatic
    @NotNull
    public static final Result showNativePopWithPadAutoRotateByFragment(@Nullable Context context, @Nullable Intent intent, @NotNull Fragment fromFragment, @Nullable final Callback callback) {
        Intrinsics.checkNotNullParameter(fromFragment, "fromFragment");
        StdPopContext stdPopContext = new StdPopContext();
        if (intent == null) {
            Result result = new Result();
            result.success = false;
            return result;
        }
        if (context == null) {
            Result result2 = new Result();
            result2.success = false;
            return result2;
        }
        if (OrangeUtil.downgradeToNav(context)) {
            try {
                fromFragment.startActivityForResult(intent, intent.getIntExtra("stdPopShowWithCode", -1));
            } catch (Throwable unused) {
            }
            Result result3 = new Result();
            result3.success = false;
            return result3;
        }
        stdPopContext.setContext(context);
        stdPopContext.setFromContainer(new WeakReference<>(fromFragment));
        AppMonitor.Counter.commit("AbilityKit", "showDrawerByFragment", intent.getDataString(), 1.0d);
        return showNativePop(stdPopContext, intent, INSTANCE.generatePopConfigForPad(intent, context), new StdPopCallBack() { // from class: com.taobao.android.stdpop.api.StdPopFacade.showNativePopWithPadAutoRotateByFragment.4
            @Override // com.taobao.android.stdpop.api.StdPopCallBack, com.taobao.android.stdpop.api.Callback
            public void onClose(@Nullable JSONObject jSONObject) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onClose(jSONObject);
                }
            }
        });
    }

    private final StdPopNativeParams generatePopConfigForPad(Intent intent, Context context) {
        String stringParamFromIntent = Utils.getStringParamFromIntent(intent, "stdPopAttachMode");
        float floatExtra = intent.getFloatExtra("stdPopMaxW", 1.0f);
        float floatExtra2 = intent.getFloatExtra("stdPopMaxH", 1.0f);
        int intExtra = intent.getIntExtra("stdPopCorner", 0);
        int intExtra2 = intent.getIntExtra("stdPopShowWithCode", -1);
        boolean booleanExtra = intent.getBooleanExtra("stdPopModal", false);
        boolean booleanExtra2 = intent.getBooleanExtra("stdPopPanEnable", true);
        boolean booleanExtra3 = intent.getBooleanExtra("stdPopHandleBack", true);
        boolean booleanExtra4 = intent.getBooleanExtra("stdPopBlockHandleBack", false);
        boolean booleanExtra5 = intent.getBooleanExtra("stdPopFullScreen", true);
        boolean booleanExtra6 = intent.getBooleanExtra("stdPopRecreateOnSysChanged", false);
        boolean booleanExtra7 = intent.getBooleanExtra("stdPopTapEnable", true);
        boolean booleanExtra8 = intent.getBooleanExtra("stdPopEnablePadActTransition", true);
        Boolean bool = Boolean.TRUE;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("maxWidth", Float.valueOf(floatExtra)), TuplesKt.m86450to("maxHeight", Float.valueOf(floatExtra2)), TuplesKt.m86450to("cornerRadius", Integer.valueOf(intExtra)), TuplesKt.m86450to("panEnable", Boolean.valueOf(booleanExtra2)), TuplesKt.m86450to("drawerNotModal", Boolean.valueOf(!booleanExtra)), TuplesKt.m86450to("droidFullScreen", Boolean.valueOf(booleanExtra5)), TuplesKt.m86450to("drawerMode", AKPopParams.PAD_FULL_SCREEN_DRAWER), TuplesKt.m86450to("recoverWindow", bool), TuplesKt.m86450to("adaptSpecificPadPop", bool), TuplesKt.m86450to("animation", "noAnimation"), TuplesKt.m86450to("droidShouldHandleBack", Boolean.valueOf(booleanExtra3)), TuplesKt.m86450to("droidBlockHandleBack", Boolean.valueOf(booleanExtra4)), TuplesKt.m86450to("tapEnable", Boolean.valueOf(booleanExtra7)), TuplesKt.m86450to("autoRotate", Boolean.valueOf(Utils.isLargeScreen(context))), TuplesKt.m86450to("enableWindowChangeNotify", Boolean.FALSE));
        if (mapMutableMapOf != null) {
            JSONObject jSONObject = new JSONObject((Map<String, Object>) mapMutableMapOf);
            if (stringParamFromIntent != null && stringParamFromIntent.length() != 0) {
                jSONObject.put("attachMode", stringParamFromIntent);
            }
            if (!booleanExtra) {
                jSONObject.put("backgroundMode", "color");
                jSONObject.put("backgroundStyle", "#00000000");
            }
            StdPopNativeParams stdPopNativeParams = new StdPopNativeParams(jSONObject);
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("showNativeWithCode", Integer.valueOf(intExtra2)), TuplesKt.m86450to("recreateOnSysChanged", Boolean.valueOf(booleanExtra6)), TuplesKt.m86450to("recoverWindow", bool), TuplesKt.m86450to("enablePadActTransition", Boolean.valueOf(booleanExtra8)));
            if (mapMutableMapOf2 != null) {
                return stdPopNativeParams.extConfig(new JSONObject(new JSONObject((Map<String, Object>) mapMutableMapOf2)));
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
    }

    @JvmStatic
    @NotNull
    public static final Result showNativePopWithPadAutoRotate(@Nullable Context context, @Nullable Intent intent, @Nullable final Callback callback) {
        if (intent == null) {
            Result result = new Result();
            result.success = false;
            return result;
        }
        if (context == null) {
            Result result2 = new Result();
            result2.success = false;
            return result2;
        }
        if (OrangeUtil.downgradeToNav(context)) {
            try {
                if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(intent, intent.getIntExtra("stdPopShowWithCode", -1));
                } else {
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                }
            } catch (Throwable unused) {
            }
            Result result3 = new Result();
            result3.success = false;
            return result3;
        }
        StdPopContext stdPopContext = new StdPopContext();
        stdPopContext.setContext(context);
        stdPopContext.setOriginIntent(intent);
        stdPopContext.setFromContainer(new WeakReference<>(context));
        AppMonitor.Counter.commit("AbilityKit", "showDrawerByCtx", intent.getDataString(), 1.0d);
        return showNativePop(stdPopContext, intent, INSTANCE.generatePopConfigForPad(intent, context), new StdPopCallBack() { // from class: com.taobao.android.stdpop.api.StdPopFacade.showNativePopWithPadAutoRotate.4
            @Override // com.taobao.android.stdpop.api.StdPopCallBack, com.taobao.android.stdpop.api.Callback
            public void onClose(@Nullable JSONObject jSONObject) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onClose(jSONObject);
                }
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final Result showNativePopWithPadAutoRotate(@NotNull Context appContext, @NotNull Fragment fragment, @Nullable Callback callback) {
        String str;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        AppMonitor.Counter.commit("AbilityKit", "showFragmentDrawer", fragment.getClass().getName(), 1.0d);
        Bundle arguments = fragment.getArguments();
        boolean z3 = arguments != null ? arguments.getBoolean("stdPopModal", true) : true;
        float f = arguments != null ? arguments.getFloat("stdPopMaxW", 1.0f) : 1.0f;
        float f2 = arguments != null ? arguments.getFloat("stdPopMaxH", 1.0f) : 1.0f;
        int i = arguments != null ? arguments.getInt("stdPopCorner", 0) : 0;
        String string = arguments != null ? arguments.getString("stdPopAttachMode") : null;
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("stdPopMatchContent", false)) : null;
        String string2 = arguments != null ? arguments.getString("stdPopPopId", null) : null;
        boolean z4 = arguments != null ? arguments.getBoolean("stdPopBlockClose", false) : false;
        boolean z5 = arguments != null ? arguments.getBoolean("stdPopHandleBack", true) : true;
        String string3 = arguments != null ? arguments.getString("stdPopAnimation", null) : null;
        String string4 = arguments != null ? arguments.getString("landScapeAnimation", null) : null;
        boolean z6 = arguments != null ? arguments.getBoolean("stdPopPanEnable", true) : true;
        boolean z7 = arguments != null ? arguments.getBoolean("stdPopBlockHandleBack", false) : false;
        if (arguments != null) {
            str = string2;
            z = true;
            z2 = arguments.getBoolean("stdPopTapEnable", true);
        } else {
            str = string2;
            z = true;
            z2 = true;
        }
        String str2 = string;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("maxWidth", Float.valueOf(f)), TuplesKt.m86450to("maxHeight", Float.valueOf(f2)), TuplesKt.m86450to("cornerRadius", Integer.valueOf(i)), TuplesKt.m86450to("panEnable", Boolean.valueOf(z6)), TuplesKt.m86450to("drawerNotModal", Boolean.valueOf(!z3)), TuplesKt.m86450to(AKPopConfig.TAK_ABILITY_MATCH_CONTENT, boolValueOf), TuplesKt.m86450to("adaptSpecificPadPop", Boolean.valueOf(arguments != null ? arguments.getBoolean("useDrawerMode", z) : true)), TuplesKt.m86450to("autoRotate", Boolean.valueOf(Utils.isLargeScreen(appContext))), TuplesKt.m86450to("shouldBlockClose", Boolean.valueOf(z4)), TuplesKt.m86450to("droidShouldHandleBack", Boolean.valueOf(z5)), TuplesKt.m86450to("droidBlockHandleBack", Boolean.valueOf(z7)), TuplesKt.m86450to("landScapeAnimation", string3), TuplesKt.m86450to("tapEnable", Boolean.valueOf(z2)), TuplesKt.m86450to("animation", string3), TuplesKt.m86450to("landScapeAnimation", string4));
        if (mapMutableMapOf != null) {
            JSONObject jSONObject = new JSONObject((Map<String, Object>) mapMutableMapOf);
            if (str2 != null && str2.length() != 0) {
                jSONObject.put("attachMode", (Object) str2);
            }
            if (!z3) {
                jSONObject.put("backgroundMode", "color");
                jSONObject.put("backgroundStyle", "#00000000");
            }
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to(AKPopParams.KEY_POP_ID, str), TuplesKt.m86450to(AKPopParams.KEY_POP_CONFIG, jSONObject));
            if (mapMutableMapOf2 != null) {
                return showFragmentPop(appContext, fragment, new JSONObject((Map<String, Object>) mapMutableMapOf2), callback);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
    }

    @JvmStatic
    private static final Result showNativePop(StdPopContext stdPopContext, Intent intent, StdPopNativeParams stdPopNativeParams, final StdPopCallBack stdPopCallBack) {
        StringBuilder sb = new StringBuilder();
        sb.append("intent = ");
        sb.append(intent != null ? intent.toString() : null);
        TLog.loge(AKConst.STD_POP_TAG, sb.toString());
        JSONObject jSONObject = new JSONObject(2);
        jSONObject.put("type", (Object) "showNativePop");
        jSONObject.put("params", (Object) stdPopNativeParams);
        Unit unit = Unit.INSTANCE;
        AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObject);
        AKAbilityExecuteResult<?> aKAbilityExecuteResultShowNativePopWithIntent = PopUtils.showNativePopWithIntent(intent, stdPopContext, new AKNativeParams(aKBaseAbilityData.getParams()), aKBaseAbilityData, new AKIAbilityCallback() { // from class: com.taobao.android.stdpop.api.StdPopFacade$showNativePop$akCb$1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public final void callback(String str, AKAbilityExecuteResult<Object> aKAbilityExecuteResult) {
                StdPopCallBack stdPopCallBack2;
                if (!Intrinsics.areEqual(str, "onClose") || (stdPopCallBack2 = stdPopCallBack) == null) {
                    return;
                }
                Object result = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                stdPopCallBack2.onClose((JSONObject) (result instanceof JSONObject ? result : null));
            }
        });
        Result result = new Result();
        if (aKAbilityExecuteResultShowNativePopWithIntent instanceof AKAbilityErrorResult) {
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) aKAbilityExecuteResultShowNativePopWithIntent;
            AKAbilityError result2 = aKAbilityErrorResult.getResult();
            result.errorCode = result2 != null ? String.valueOf(result2.getErrorId()) : null;
            AKAbilityError result3 = aKAbilityErrorResult.getResult();
            result.errorMsg = result3 != null ? result3.getErrorMsg() : null;
            result.success = false;
        } else {
            result.success = true;
        }
        return result;
    }

    @JvmStatic
    @NotNull
    public static final Result showFragmentPop(@NotNull Context appContext, @NotNull Fragment fragment, @NotNull JSONObject params, @Nullable final Callback callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        TLog.loge(AKConst.STD_POP_TAG, "showFragmentPop = " + fragment.getClass().getName());
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(appContext);
        JSONObject jSONObject = new JSONObject(2);
        jSONObject.put("type", (Object) "showNativePop");
        jSONObject.put("params", (Object) params);
        Unit unit = Unit.INSTANCE;
        AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObject);
        AKAbilityExecuteResult<?> aKAbilityExecuteResultShowNativePopWithFragment = PopUtils.showNativePopWithFragment(fragment, aKUIAbilityRuntimeContext, new AKNativeParams(aKBaseAbilityData.getParams()), aKBaseAbilityData, new AKIAbilityCallback() { // from class: com.taobao.android.stdpop.api.StdPopFacade$showFragmentPop$akCb$1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public final void callback(String str, AKAbilityExecuteResult<Object> aKAbilityExecuteResult) {
                Callback callback2;
                if (Intrinsics.areEqual(str, "onClose")) {
                    Callback callback3 = callback;
                    if (callback3 != null) {
                        Object result = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                        callback3.onClose((JSONObject) (result instanceof JSONObject ? result : null));
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(str, "onBlockBackDismissed") || (callback2 = callback) == null) {
                    return;
                }
                Object result2 = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                callback2.onBlockBackDismissed((JSONObject) (result2 instanceof JSONObject ? result2 : null));
            }
        });
        Result result = new Result();
        if (aKAbilityExecuteResultShowNativePopWithFragment instanceof AKAbilityErrorResult) {
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) aKAbilityExecuteResultShowNativePopWithFragment;
            AKAbilityError result2 = aKAbilityErrorResult.getResult();
            result.errorCode = result2 != null ? String.valueOf(result2.getErrorId()) : null;
            AKAbilityError result3 = aKAbilityErrorResult.getResult();
            result.errorMsg = result3 != null ? result3.getErrorMsg() : null;
            result.success = false;
        } else {
            result.success = true;
        }
        return result;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0130  */
    @JvmStatic
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Result showStdPop(@Nullable StdPopContext stdPopContext, @Nullable StdPopCallBack stdPopCallBack) {
        Uri data;
        Uri data2;
        Uri data3;
        Uri data4;
        String str;
        String str2;
        float f;
        float f2;
        PopConfigModel popConfigModel;
        int iIntValue;
        float f3;
        if (OrangeUtil.downgradeToOriginIntent()) {
            Result result = new Result();
            result.success = false;
            return result;
        }
        if (stdPopContext == null || stdPopContext.getOriginIntent() == null) {
            Result result2 = new Result();
            result2.success = false;
            return result2;
        }
        if (stdPopContext.getContext() == null) {
            Result result3 = new Result();
            result3.success = false;
            return result3;
        }
        WeakReference<Object> fromContainer = stdPopContext.getFromContainer();
        if ((fromContainer != null ? fromContainer.get() : null) == null) {
            stdPopContext.setFromContainer(new WeakReference<>(stdPopContext.getContext()));
        }
        Intent originIntent = stdPopContext.getOriginIntent();
        String stringParamFromIntent = Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_POP_ID);
        if (stringParamFromIntent == null || stringParamFromIntent.length() == 0) {
            stringParamFromIntent = Intrinsics.stringPlus((originIntent == null || (data2 = originIntent.getData()) == null) ? null : data2.getHost(), (originIntent == null || (data = originIntent.getData()) == null) ? null : data.getPath());
        }
        String stringParamFromIntent2 = Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_BIZ_ID);
        if (stringParamFromIntent2 == null || stringParamFromIntent2.length() == 0) {
            stringParamFromIntent2 = Intrinsics.stringPlus((originIntent == null || (data4 = originIntent.getData()) == null) ? null : data4.getHost(), (originIntent == null || (data3 = originIntent.getData()) == null) ? null : data3.getPath());
        }
        String stringParamFromIntent3 = Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_POP_MODE);
        String stringParamFromIntent4 = Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_POP_TYPE);
        if (!Intrinsics.areEqual(Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_POP_MASK_TYPE), "immersive")) {
            str = "";
            str2 = null;
        } else {
            str = "#1A000000";
            str2 = "color";
        }
        if (stringParamFromIntent3 != null) {
            int iHashCode = stringParamFromIntent3.hashCode();
            if (iHashCode != -1124179794) {
                if (iHashCode == 104069805) {
                    if (stringParamFromIntent3.equals(AKConst.TYPE_MODAL) && stringParamFromIntent4 != null) {
                        switch (stringParamFromIntent4.hashCode()) {
                            case -1039745817:
                                stringParamFromIntent4.equals("normal");
                                break;
                            case -902286926:
                                if (stringParamFromIntent4.equals(FtsOptions.TOKENIZER_SIMPLE)) {
                                    f = 0.45f;
                                }
                                break;
                            case 844740128:
                                if (stringParamFromIntent4.equals("maximum")) {
                                    f = 0.9f;
                                }
                                break;
                            case 1064538126:
                                if (stringParamFromIntent4.equals("minimum")) {
                                    f = 0.15f;
                                }
                                break;
                        }
                    }
                } else if (iHashCode == 110066619 && stringParamFromIntent3.equals(AKConst.TYPE_FULL_SCREEN)) {
                    f = 1.0f;
                }
                f = 0.75f;
            } else if (!stringParamFromIntent3.equals(AKConst.TYPE_OFFSET_FULLSCREEN)) {
                f = 0.75f;
            }
        }
        if (!Intrinsics.areEqual(stringParamFromIntent3, AKConst.TYPE_OFFSET_FULLSCREEN)) {
            f2 = 0.0f;
        } else if (stringParamFromIntent4 == null) {
            f3 = 0.75f;
            f2 = 1.0f - f3;
        } else {
            switch (stringParamFromIntent4.hashCode()) {
                case -1039745817:
                    stringParamFromIntent4.equals("normal");
                    f3 = 0.75f;
                    break;
                case -902286926:
                    if (stringParamFromIntent4.equals(FtsOptions.TOKENIZER_SIMPLE)) {
                        f3 = 0.45f;
                        break;
                    }
                    break;
                case 844740128:
                    if (stringParamFromIntent4.equals("maximum")) {
                        f3 = 0.9f;
                        break;
                    }
                    break;
                case 1064538126:
                    if (stringParamFromIntent4.equals("minimum")) {
                        f3 = 0.15f;
                        break;
                    }
                    break;
            }
            f2 = 1.0f - f3;
        }
        int i = (stringParamFromIntent3 != null && stringParamFromIntent3.hashCode() == 110066619 && stringParamFromIntent3.equals(AKConst.TYPE_FULL_SCREEN)) ? 0 : 16;
        String stringParamFromIntent5 = Utils.getStringParamFromIntent(originIntent, AKConst.KEY_STD_POP_CONFIG);
        if (stringParamFromIntent5 != null && stringParamFromIntent5.length() != 0) {
            try {
                TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "parse pop config = " + stringParamFromIntent5);
                popConfigModel = (PopConfigModel) JSON.parseObject(stringParamFromIntent5, PopConfigModel.class);
            } catch (Exception e) {
                TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "parse obj error = " + e);
                popConfigModel = new PopConfigModel();
            }
        } else {
            popConfigModel = new PopConfigModel();
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("maxWidth", 1), TuplesKt.m86450to("maxHeight", Float.valueOf(f)), TuplesKt.m86450to(TypedValues.CycleType.S_WAVE_OFFSET, Float.valueOf(f2)), TuplesKt.m86450to("panEnable", Boolean.valueOf(!Intrinsics.areEqual(stringParamFromIntent3, AKConst.TYPE_FULL_SCREEN))), TuplesKt.m86450to("tapEnable", Boolean.TRUE), TuplesKt.m86450to("droidFullScreen", Boolean.valueOf(popConfigModel.droidFullScreen)), TuplesKt.m86450to(AKPopConfig.DROID_PAN_ENABLE, Boolean.valueOf(popConfigModel.droidPanEnable)), TuplesKt.m86450to("enableSendEventToFromPage", Boolean.valueOf(popConfigModel.enableSendEventToFromPage)), TuplesKt.m86450to("recoverWindow", Boolean.valueOf(Intrinsics.areEqual(stringParamFromIntent3, AKConst.TYPE_FULL_SCREEN))), TuplesKt.m86450to("animation", popConfigModel.animation), TuplesKt.m86450to("animateBackground", Boolean.valueOf(popConfigModel.animateBackground)), TuplesKt.m86450to("droidShouldHandleBack", Boolean.valueOf(popConfigModel.droidShouldHandleBack)), TuplesKt.m86450to("enableBindingX", Boolean.valueOf(popConfigModel.enableBindingX)), TuplesKt.m86450to("cornerRadius", Integer.valueOf(i)), TuplesKt.m86450to("enableWindowChangeNotify", Boolean.valueOf(popConfigModel.enableWindowChangeNotify)), TuplesKt.m86450to("backgroundMode", str2), TuplesKt.m86450to("backgroundStyle", str));
        if (mapMutableMapOf != null) {
            StdPopNativeParams stdPopNativeParams = new StdPopNativeParams(new JSONObject((Map<String, Object>) mapMutableMapOf));
            stdPopNativeParams.popId(stringParamFromIntent);
            stdPopNativeParams.bizId(stringParamFromIntent2);
            Integer requestCode = stdPopContext.getRequestCode();
            if (requestCode != null && (iIntValue = requestCode.intValue()) > 0) {
                Object obj = stdPopNativeParams.get((Object) AKPopParams.KEY_EXT_CONFIG);
                if (((JSONObject) (!(obj instanceof JSONObject) ? null : obj)) == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("showNativeWithCode", Integer.valueOf(iIntValue));
                    Unit unit = Unit.INSTANCE;
                    stdPopNativeParams.extConfig(jSONObject);
                }
            }
            Intent originIntent2 = stdPopContext.getOriginIntent();
            Intrinsics.checkNotNull(originIntent2);
            return showNativePop(stdPopContext, originIntent2, stdPopNativeParams, stdPopCallBack);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
    }

    @JvmStatic
    public static final void disMissPop(@Nullable Context context, @Nullable String str) {
        AKBasePopPresenter.Companion.dismissById(context, str, null);
    }

    @JvmStatic
    public static final void disMissPop(@Nullable Context context, @Nullable String str, boolean z) {
        AKBasePopPresenter.Companion.dismissById(context, str, null, z);
    }

    @JvmStatic
    public static final boolean isActivityOpenByDrawerMode(@Nullable Activity activity) {
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        AKPopParams popParams2;
        AKPopConfig aKPopConfig2;
        String drawerMode = null;
        if (activity instanceof StdPopActivityGroup) {
            StdPopRunnable mRunnable = ((StdPopActivityGroup) activity).getMRunnable();
            if (mRunnable != null && (popParams2 = mRunnable.getPopParams()) != null && (aKPopConfig2 = popParams2.landScapePopConfig) != null) {
                drawerMode = aKPopConfig2.getDrawerMode();
            }
            return Intrinsics.areEqual(drawerMode, AKPopParams.DEFAULT_LANDSCAPE_DRAWER);
        }
        if (!(activity instanceof StdPopContainerActivity)) {
            return false;
        }
        StdPopRunnable mRunnable2 = ((StdPopContainerActivity) activity).getMRunnable();
        if (mRunnable2 != null && (popParams = mRunnable2.getPopParams()) != null && (aKPopConfig = popParams.landScapePopConfig) != null) {
            drawerMode = aKPopConfig.getDrawerMode();
        }
        return Intrinsics.areEqual(drawerMode, AKPopParams.DEFAULT_LANDSCAPE_DRAWER);
    }

    @JvmStatic
    public static final boolean isProxyByPopActivity(@Nullable Activity activity) {
        return isActivityInPopContainer(activity);
    }

    @JvmStatic
    public static final boolean isActivityInPopContainer(@Nullable Activity activity) {
        return (activity != null ? activity.getParent() : null) instanceof StdPopActivityGroup;
    }

    @JvmStatic
    @Nullable
    public static final View findPopContainer(@Nullable Activity activity) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.findViewWithTag(AKPopContainer.CONTAINER_TAG);
    }
}
