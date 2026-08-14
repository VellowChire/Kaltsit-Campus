package com.taobao.android.dinamicx.bindingx;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXEventHandler extends DXAbsEventHandler {
    public static final long DX_EVENT_BINDINGX = 1454898448112604731L;

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void handleEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DXRootView rootView = dXRuntimeContext.getRootView();
        if (rootView == null || objArr == null || objArr.length == 0) {
            return;
        }
        DXWidgetNode widgetNode = dXRuntimeContext.getWidgetNode();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (Object) DXMsgConstant.DX_MSG_TYPE_BNDX);
        JSONObject jSONObject2 = new JSONObject();
        processArgs(jSONObject2, objArr);
        jSONObject2.put(DXMsgConstant.DX_MSG_WIDGET, (Object) widgetNode);
        jSONObject.put("params", (Object) jSONObject2);
        if (dXRuntimeContext.getEngineContext() != null) {
            dXRuntimeContext.getEngineContext().postMessage(rootView, jSONObject);
        }
    }

    public void processArgs(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || jSONObject == null) {
            return;
        }
        int length = objArr.length;
        if (objArr.length >= 2) {
            JSONArray jSONArray = new JSONArray();
            Object obj = objArr[0];
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    jSONArray.add(objArr[0]);
                }
            } else if (obj instanceof JSONArray) {
                jSONArray.addAll((JSONArray) obj);
            } else if (obj != null) {
                jSONArray.add(obj);
            }
            jSONObject.put(DXMsgConstant.DX_MSG_SPEC, (Object) jSONArray);
            String str = (String) objArr[1];
            if ("start".equalsIgnoreCase(str)) {
                jSONObject.put("action", "start");
            } else if (DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX.equalsIgnoreCase(str)) {
                jSONObject.put("action", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX);
            }
        }
        HashMap map = null;
        for (int i = 2; i < length; i += 2) {
            if (map == null) {
                map = new HashMap();
            }
            int i2 = i + 1;
            if (i2 >= length) {
                break;
            }
            map.put((String) objArr[i], objArr[i2]);
        }
        if (map != null) {
            jSONObject.put("args", (Object) map);
        }
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "bindingX";
    }
}
