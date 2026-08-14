package com.taobao.android.weex_ability.page;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;

/* JADX INFO: loaded from: classes6.dex */
public class MUSEventModule extends MUSModule {
    public static final String NAME = "event";

    public MUSEventModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = true)
    public void openURL(String str) {
        if (getInstance() == null) {
            return;
        }
        MUSDKInstance mUSDKInstance = (MUSDKInstance) getInstance();
        if (mUSDKInstance.getActivityNav() == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) str);
        mUSDKInstance.getActivityNav().push(getInstance().getUIContext(), getInstance(), jSONObject.toString());
    }
}
