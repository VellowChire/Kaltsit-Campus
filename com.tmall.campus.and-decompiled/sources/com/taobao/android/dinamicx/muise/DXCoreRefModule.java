package com.taobao.android.dinamicx.muise;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXViewPager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class DXCoreRefModule extends MUSModule {
    private Handler mHandler;

    public DXCoreRefModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    @MUSMethod(uiThread = false)
    public JSONObject callRef(final String str, final String str2, final JSONArray jSONArray) {
        FutureTask futureTask = new FutureTask(new Callable<JSONObject>() { // from class: com.taobao.android.dinamicx.muise.DXCoreRefModule.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public JSONObject call() throws Exception {
                DXWidgetNode widgetNode;
                DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
                DXWidgetNode widgetNodeByRef;
                Object executeContext = DXCoreRefModule.this.getInstance().getExecuteContext();
                if (!(executeContext instanceof DXRuntimeContext) || TextUtils.isEmpty(str) || (widgetNode = ((DXRuntimeContext) executeContext).getWidgetNode()) == null || (dXWidgetNodeQueryRootWidgetNode = widgetNode.queryRootWidgetNode()) == null || (widgetNodeByRef = DXCoreRefModule.this.getWidgetNodeByRef(dXWidgetNodeQueryRootWidgetNode, str)) == null) {
                    return null;
                }
                if ("render".equals(str2)) {
                    JSONArray jSONArray2 = jSONArray;
                    if (jSONArray2 != null && jSONArray2.size() > 0) {
                        Object obj = jSONArray.get(0);
                        if (obj instanceof JSONObject) {
                            DXWidgetUtil.render((JSONObject) obj, widgetNodeByRef, true);
                        }
                    }
                } else if ("refresh".equals(str2)) {
                    JSONArray jSONArray3 = jSONArray;
                    if (jSONArray3 != null && jSONArray3.size() > 0) {
                        Object obj2 = jSONArray.get(0);
                        if (obj2 instanceof JSONObject) {
                            DXWidgetUtil.refresh((JSONObject) obj2, widgetNodeByRef, true);
                        }
                    }
                } else {
                    return widgetNodeByRef.invokeRefMethod(str2, jSONArray);
                }
                return null;
            }
        });
        this.mHandler.post(futureTask);
        try {
            return (JSONObject) futureTask.get(1000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            DXLog.m78473e("nativeApi err: timeout");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DXWidgetNode getWidgetNodeByRef(DXWidgetNode dXWidgetNode, String str) {
        List<DXWidgetNode> children;
        if (dXWidgetNode == null) {
            return null;
        }
        if (str.equals(dXWidgetNode.getRef())) {
            return dXWidgetNode;
        }
        if (dXWidgetNode instanceof DXViewPager) {
            children = ((DXViewPager) dXWidgetNode).getItemWidgetNodes();
        } else {
            children = dXWidgetNode.getChildren();
        }
        if (children == null) {
            return null;
        }
        Iterator<DXWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            DXWidgetNode widgetNodeByRef = getWidgetNodeByRef(it.next(), str);
            if (widgetNodeByRef != null) {
                return widgetNodeByRef;
            }
        }
        return null;
    }
}
