package com.taobao.android.tbabilitykit.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.p215e.C5263b;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTPageHitHelper;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.PopConfiguration;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter;
import com.taobao.android.abilitykit.ability.pop.presenter.AKPopViewPresenter;
import com.taobao.android.abilitykit.ability.pop.presenter.AKPopWindowPresenter;
import com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.nav.Nav;
import com.taobao.android.tbabilitykit.pop.ActivityCtnUtils;
import com.taobao.android.tbabilitykit.pop.StdPopRunnable;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class BizUtils {
    public static final String KEY_ARG1 = "arg1";
    public static final String KEY_ARG2 = "arg2";
    public static final String KEY_ARG3 = "arg3";
    public static final String KEY_ARGS = "args";

    public static Intent intentForUri(Context context, String str) {
        Intent intentIntentForUri = Nav.from(context).intentForUri(Uri.parse(str));
        if (intentIntentForUri != null) {
            intentIntentForUri.putExtra(Nav.NAV_TO_URL_START_UPTIME, SystemClock.uptimeMillis());
            intentIntentForUri.putExtra(Nav.NAV_TO_URL_START_TIME, System.currentTimeMillis());
        }
        return intentIntentForUri;
    }

    public static JSONObject genHubSucCallbackData(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (Object) str);
        jSONObject.put("data", obj);
        return jSONObject;
    }

    public static JSONObject genHubFailCallbackData(String str, int i, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (Object) str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", (Object) Integer.valueOf(i));
        jSONObject2.put(C5263b.a.f18272H, (Object) "ability-kit");
        jSONObject2.put("description", (Object) str2);
        jSONObject.put("data", (Object) jSONObject2);
        return jSONObject;
    }

    public static <PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> AKAbilityExecuteResult showPop(@NonNull PARAMS params, @NonNull IAKPopRender<PARAMS, CONTEXT> iAKPopRender, @Nullable AKBaseAbilityData aKBaseAbilityData, @NonNull CONTEXT context, @Nullable AKIAbilityCallback aKIAbilityCallback) {
        AKBasePopPresenter aKPopViewPresenter;
        String attachMode = params.popConfig.getAttachMode();
        if ("view".equals(attachMode) || "activity".equals(attachMode)) {
            aKPopViewPresenter = new AKPopViewPresenter();
        } else {
            if (attachMode != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("inputJson", (Object) aKBaseAbilityData.getInputJson().toJSONString());
                jSONObject.put(Constants.KEY_MODE, (Object) attachMode);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("arg1", (Object) "WindowAttachMode");
                jSONObject2.put("args", (Object) jSONObject);
                sendUt(2201, AKConst.PAGE_SEMI_POP, jSONObject2);
            }
            if (OrangeUtil.enableStdPopModeOpt()) {
                aKPopViewPresenter = new AKPopViewPresenter();
            } else {
                aKPopViewPresenter = new AKPopWindowPresenter();
            }
        }
        aKPopViewPresenter.setRender(iAKPopRender);
        return showPop(aKPopViewPresenter, params, aKBaseAbilityData, context, aKIAbilityCallback);
    }

    public static <PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> AKAbilityExecuteResult showPop(@NonNull final IAKPopPresenter<PARAMS, CONTEXT> iAKPopPresenter, @NonNull final PARAMS params, @Nullable AKBaseAbilityData aKBaseAbilityData, @NonNull final CONTEXT context, @Nullable final AKIAbilityCallback aKIAbilityCallback) {
        Context context2 = context.getContext();
        if (context2 == null) {
            AKAbilityError aKAbilityError = new AKAbilityError(90001, "AppCtxNull");
            AppMonitorUtils.alarmStdPopFail(aKBaseAbilityData, aKAbilityError);
            return new AKAbilityErrorResult(aKAbilityError, true);
        }
        params.initScreenRotateConfig(context2);
        PopConfiguration.init(context2);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
        if (TextUtils.isEmpty(currentPageName)) {
            currentPageName = context2.getClass().getName();
        }
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("fromPageName", (Object) currentPageName);
        jSONObject.put("inputJson", (Object) aKBaseAbilityData.getInputJson().toJSONString());
        final JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("arg1", (Object) AKConst.SEMI_POP_CALL);
        jSONObject2.put("args", (Object) jSONObject);
        sendUt(2201, AKConst.PAGE_SEMI_POP, jSONObject2);
        iAKPopPresenter.setOnDismissListener(new IAKPopPresenter.IAkPopDismissListener() { // from class: com.taobao.android.tbabilitykit.utils.BizUtils.1
            @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter.IAkPopDismissListener
            public void onDismissed(@Nullable JSONObject jSONObject3) {
                AKIAbilityCallback aKIAbilityCallback2 = aKIAbilityCallback;
                if (aKIAbilityCallback2 != null) {
                    aKIAbilityCallback2.callback("onClose", new AKAbilityFinishedResult(jSONObject3));
                }
                jSONObject.put("showTime", (Object) Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                jSONObject2.put("arg1", (Object) AKConst.SEMI_POP_EXPOSURE);
                BizUtils.sendUt(2201, AKConst.PAGE_SEMI_POP, jSONObject2);
            }

            @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter.IAkPopDismissListener
            public void onBlockBackDismissed(@Nullable JSONObject jSONObject3) {
                AKIAbilityCallback aKIAbilityCallback2 = aKIAbilityCallback;
                if (aKIAbilityCallback2 != null) {
                    aKIAbilityCallback2.callback("onBlockBackDismissed", new AKAbilityFinishedResult(jSONObject3));
                }
            }
        });
        if (params.isUseActivity()) {
            ActivityCtnUtils.show(context, new StdPopRunnable() { // from class: com.taobao.android.tbabilitykit.utils.BizUtils.2
                @Override // com.taobao.android.tbabilitykit.pop.StdPopRunnable
                @NotNull
                public IAKPopPresenter<PARAMS, CONTEXT> getPopPresenter() {
                    return iAKPopPresenter;
                }

                @Override // com.taobao.android.tbabilitykit.pop.StdPopRunnable
                @NotNull
                public AKPopParams getPopParams() {
                    return params;
                }

                @Override // com.taobao.android.tbabilitykit.pop.StdPopRunnable
                public void run(@NotNull Activity activity) {
                    context.setContext(activity);
                    if (iAKPopPresenter.show(context, params, null, 0)) {
                        BizUtils.callBackOnPopAppear(params, aKIAbilityCallback);
                    }
                }
            }, params.useActivityGroup);
        } else if (iAKPopPresenter.show(context, params, null, 0)) {
            callBackOnPopAppear(params, aKIAbilityCallback);
        }
        return new AKAbilityExecutingResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callBackOnPopAppear(AKPopParams aKPopParams, AKIAbilityCallback aKIAbilityCallback) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AKPopParams.KEY_POP_ID, (Object) aKPopParams.popId);
        if (aKIAbilityCallback != null) {
            aKIAbilityCallback.callback("onPopAppear", new AKAbilityExecutingResult(jSONObject));
        }
    }

    public static AKAbilityExecuteResult sendUt(int i, String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error send pageName 不为空"), false);
        }
        String string = jSONObject.getString("arg1");
        String string2 = jSONObject.getString("arg2");
        String string3 = jSONObject.getString("arg3");
        String str2 = TextUtils.isEmpty(string2) ? "" : string2;
        String str3 = TextUtils.isEmpty(string3) ? "" : string3;
        JSONObject jSONObject2 = jSONObject.getJSONObject("args");
        HashMap map = new HashMap();
        if (jSONObject2 != null) {
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null) {
                    map.put(key, String.valueOf(value));
                }
            }
        }
        try {
            UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str, i, string, str2, str3, map).build());
            return new AKAbilityFinishedResult();
        } catch (Throwable unused) {
            return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error send"), false);
        }
    }

    private BizUtils() {
    }
}
