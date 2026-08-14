package com.taobao.android.tbabilitykit;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKIUTAbility;
import com.taobao.android.tbabilitykit.utils.BizUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TAKUTAbilityImpl implements AKIUTAbility {
    private static final String actionType1 = "updatePageName";
    private static final String actionType2 = "updateNextPageProperties";
    private static final String actionType3 = "updatePageProperties";
    private static final String actionType4 = "updateNextPageUtparam";
    private static final String actionType5 = "updateNextPageUtparamCnt";
    private static final String actionType6 = "click";
    private static final String actionType7 = "componentExposure";
    private static final String actionType8 = "pageExposure";
    private static final String actionType9 = "updatePageUtparam";

    @Override // com.taobao.android.abilitykit.AKIUTAbility
    public AKAbilityExecuteResult tracker(AKAbilityRuntimeContext aKAbilityRuntimeContext, String str, String str2, JSONObject jSONObject) {
        int i;
        if (aKAbilityRuntimeContext == null) {
            return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error context为空"), false);
        }
        if (actionType1.equals(str)) {
            if (TextUtils.isEmpty(str2)) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageName pageName为空"), false);
            }
            Context context = aKAbilityRuntimeContext.getContext();
            if (context == null) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageName activity 为空"), false);
            }
            try {
                UTAnalytics.getInstance().getDefaultTracker().updatePageName(context, str2);
                return new AKAbilityFinishedResult();
            } catch (Throwable unused) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageName"), false);
            }
        }
        if (actionType2.equals(str)) {
            try {
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(buildProperties(jSONObject));
                return new AKAbilityFinishedResult();
            } catch (Throwable unused2) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updateNextPageProperties"), false);
            }
        }
        if (actionType3.equals(str)) {
            Context context2 = aKAbilityRuntimeContext.getContext();
            if (context2 == null) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageProperties activity 为空"), false);
            }
            try {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(context2, buildProperties(jSONObject));
                return new AKAbilityFinishedResult();
            } catch (Throwable unused3) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageProperties"), false);
            }
        }
        if (actionType4.equals(str)) {
            try {
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(JSON.toJSONString(buildProperties(jSONObject)));
                return new AKAbilityFinishedResult();
            } catch (Throwable unused4) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updateNextPageUtparam"), false);
            }
        }
        if (actionType5.equals(str)) {
            try {
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparamCnt(JSON.toJSONString(buildProperties(jSONObject)));
                return new AKAbilityFinishedResult();
            } catch (Throwable unused5) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updateNextPageUtparamCnt"), false);
            }
        }
        if (actionType9.equals(str)) {
            try {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(aKAbilityRuntimeContext.getContext(), JSON.toJSONString(buildProperties(jSONObject)));
                return new AKAbilityFinishedResult();
            } catch (Throwable unused6) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "ut异常error updatePageUtparamCnt"), false);
            }
        }
        if ("click".equals(str)) {
            i = 2101;
        } else if ("componentExposure".equals(str)) {
            i = 2201;
        } else if ("pageExposure".equals(str)) {
            i = 2001;
        } else {
            if (TextUtils.isEmpty(str)) {
                return new AKAbilityErrorResult(new AKAbilityError(10004, "utAction 为空"), false);
            }
            i = parseInt(str);
        }
        if (i == -1) {
            return new AKAbilityErrorResult(new AKAbilityError(10004, "utAction 不符合eventId规则"), false);
        }
        return BizUtils.sendUt(i, str2, jSONObject);
    }

    private Map<String, String> buildProperties(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null) {
                    map.put(key, String.valueOf(value));
                }
            }
        }
        return map;
    }

    private int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
