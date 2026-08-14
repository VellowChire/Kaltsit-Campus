package com.taobao.android.weex_ability.mtop;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_ability.mtop.MUSMtopPrefetchManager;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;

/* JADX INFO: loaded from: classes6.dex */
public class MUSMtopModule extends MUSModule {
    public static final String NAME = "mtop";

    public enum MTOP_VERSION {
        V1,
        V2
    }

    public MUSMtopModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = false)
    public void send(String str, MUSCallback mUSCallback) {
        if (getInstance() == null || getInstance().isDestroyed()) {
            return;
        }
        new MUSMtopRequest(MTOP_VERSION.V1).send(getInstance(), str, mUSCallback, null);
    }

    @MUSMethod(uiThread = false)
    public void request(JSONObject jSONObject, final MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        JSONObject jSONObject2;
        MUSMtopPrefetchManager.MUSMtopPrefetchResult result;
        if (getInstance() == null || getInstance().isDestroyed()) {
            return;
        }
        if (getInstance() instanceof MUSDKInstance) {
            String instanceEnv = ((MUSDKInstance) getInstance()).getInstanceEnv("bundleUrl");
            if (!TextUtils.isEmpty(instanceEnv) && jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("data")) != null && "XSearch".equals(jSONObject2.getString("__prefetch")) && (result = MUSMtopPrefetchManager.getInstance().getResult(instanceEnv, jSONObject)) != null) {
                JSONObject jSONObject3 = result.result;
                if (jSONObject3 != null) {
                    mUSCallback.invoke(jSONObject3);
                    return;
                } else {
                    result.setCallback(new MUSMtopPrefetchManager.MUSMtopPrefetchResultCallback() { // from class: com.taobao.android.weex_ability.mtop.MUSMtopModule.1
                        @Override // com.taobao.android.weex_ability.mtop.MUSMtopPrefetchManager.MUSMtopPrefetchResultCallback
                        public void onCallback(JSONObject jSONObject4) {
                            mUSCallback.invoke(jSONObject4);
                        }
                    });
                    return;
                }
            }
        }
        new MUSMtopRequest(MTOP_VERSION.V2).request(getInstance(), jSONObject, mUSCallback, mUSCallback2);
    }
}
