package com.taobao.android.dinamicx_v4.variable;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.model.variable.DXRuntimeContextVariable;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.dxv4common.v4protocol.IDXVariableProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVariableProvider implements IDXVariableProvider {
    @Override // com.taobao.android.dxv4common.v4protocol.IDXVariableProvider
    public DXVariableInfo getVariable(DXRuntimeContext dXRuntimeContext, String str) {
        Map<String, DXVariableInfo> variableNameMap;
        DXWidgetNode widgetNode = dXRuntimeContext.getWidgetNode();
        if (widgetNode == null || (variableNameMap = widgetNode.getVariableNameMap()) == null) {
            return null;
        }
        if ("runtimeContext".equals(str)) {
            return new DXRuntimeContextVariable(dXRuntimeContext);
        }
        return variableNameMap.get(str);
    }
}
