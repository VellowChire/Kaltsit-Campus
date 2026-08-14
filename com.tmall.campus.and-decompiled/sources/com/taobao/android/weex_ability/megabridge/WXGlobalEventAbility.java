package com.taobao.android.weex_ability.megabridge;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.ExecutingResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WXGlobalEventAbility implements IAbility {
    @Override // com.alibaba.ability.IAbility
    public ExecuteResult execute(String str, IAbilityContext iAbilityContext, Map<String, ?> map, AbilityCallback abilityCallback) {
        str.hashCode();
        if (str.equals("addEventListener")) {
            return addEventListener(iAbilityContext, map, abilityCallback);
        }
        if (str.equals("removeEventListener")) {
            return removeEventListener(iAbilityContext, map, abilityCallback);
        }
        return new ErrorResult(C5761cm.f21435b, "error", (Map<String, ? extends Object>) null);
    }

    private ExecuteResult addEventListener(IAbilityContext iAbilityContext, Map<String, ?> map, final AbilityCallback abilityCallback) {
        String str = (String) map.get("eventName");
        MUSCallback mUSCallback = new MUSCallback() { // from class: com.taobao.android.weex_ability.megabridge.WXGlobalEventAbility.1
            @Override // com.taobao.android.weex_framework.bridge.MUSCallback
            public void invoke(Object... objArr) {
            }

            @Override // com.taobao.android.weex_framework.bridge.MUSCallback
            public void release() {
            }

            @Override // com.taobao.android.weex_framework.bridge.MUSCallback
            public void invokeAndKeepAlive(Object... objArr) {
                if (objArr != null && objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof HashMap) {
                        abilityCallback.ongoingCallback(new ExecutingResult((HashMap) obj, "result"));
                        return;
                    }
                }
                abilityCallback.ongoingCallback(new ExecutingResult());
            }
        };
        if (iAbilityContext == null) {
            sendErrorMsg(C5761cm.f21435b, "context = null", abilityCallback);
            return null;
        }
        Map<String, Object> userDataMap = iAbilityContext.getUserDataMap();
        if (userDataMap == null) {
            sendErrorMsg(C5761cm.f21435b, "userDataMap = null", abilityCallback);
            return null;
        }
        MUSInstance mUSInstance = (MUSInstance) userDataMap.get(MUSConfig.INSTANCE);
        if (mUSInstance != null) {
            mUSInstance.addEventListener(str, mUSCallback);
            abilityCallback.finishCallback(new FinishResult(new JSONObject(), "result"));
        }
        return null;
    }

    private ExecuteResult removeEventListener(IAbilityContext iAbilityContext, Map<String, ?> map, AbilityCallback abilityCallback) {
        String str = (String) map.get("eventName");
        if (iAbilityContext == null) {
            sendErrorMsg(C5761cm.f21435b, "context = null", abilityCallback);
            return null;
        }
        Map<String, Object> userDataMap = iAbilityContext.getUserDataMap();
        if (userDataMap == null) {
            sendErrorMsg(C5761cm.f21435b, "userDataMap = null", abilityCallback);
            return null;
        }
        MUSInstance mUSInstance = (MUSInstance) userDataMap.get(MUSConfig.INSTANCE);
        if (mUSInstance != null) {
            mUSInstance.removeEventListener(str);
            abilityCallback.finishCallback(new FinishResult(new JSONObject(), "result"));
        }
        return null;
    }

    private void sendErrorMsg(String str, String str2, AbilityCallback abilityCallback) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", (Object) str);
        jSONObject.put(ErrorMessageInfo.KEY, (Object) str2);
        abilityCallback.errorCallback(new ErrorResult("500", "", jSONObject));
    }
}
