package com.taobao.android.dinamicx.muise;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;

/* JADX INFO: loaded from: classes6.dex */
public class DXCoreRenderModule extends MUSModule {
    public DXCoreRenderModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = true)
    public void render(JSONObject jSONObject, MUSCallback mUSCallback) throws Throwable {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode widgetNode;
        MUSInstance mUSModule = getInstance();
        if (mUSModule == null) {
            return;
        }
        Object executeContext = mUSModule.getExecuteContext();
        if (!(executeContext instanceof DXRuntimeContext) || (widgetNode = (dXRuntimeContext = (DXRuntimeContext) executeContext).getWidgetNode()) == null) {
            return;
        }
        DXWidgetUtil.render(jSONObject, widgetNode, false);
        if (mUSCallback != null) {
            JSONArray methods = DXWidgetUtil.getMethods(dXRuntimeContext);
            if (methods != null && !methods.isEmpty()) {
                mUSModule.register(methods, "__refs");
            }
            mUSCallback.invoke(new Object[0]);
        }
    }

    @MUSMethod(uiThread = true)
    public void refresh(JSONObject jSONObject, MUSCallback mUSCallback) throws Throwable {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode widgetNode;
        MUSInstance mUSModule = getInstance();
        if (mUSModule == null) {
            return;
        }
        Object executeContext = mUSModule.getExecuteContext();
        if (!(executeContext instanceof DXRuntimeContext) || (widgetNode = (dXRuntimeContext = (DXRuntimeContext) executeContext).getWidgetNode()) == null) {
            return;
        }
        DXWidgetUtil.refresh(jSONObject, widgetNode, false);
        if (mUSCallback != null) {
            JSONArray methods = DXWidgetUtil.getMethods(dXRuntimeContext);
            if (methods != null && !methods.isEmpty()) {
                mUSModule.register(methods, "__refs");
            }
            mUSCallback.invoke(new Object[0]);
        }
    }
}
