package com.taobao.android.dinamicx;

import android.text.TextUtils;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxEventProp;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXBuiltinProvider;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprDxMethodProxy;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXJSMethodProxy;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.script.IDXJSEngine;
import com.taobao.android.dinamicx.template.DXJSCacheManager;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprImpl implements DXJSMethodProxy, DXExprDxMethodProxy, DXBuiltinProvider {
    public static final int CALL_DATA_PARSER = 1;
    public static final int CALL_EVENT = 0;
    private static final String TAG = "DXScriptImpl";
    private HashMap<String, IDXFunction> dxFunctionMap;
    private IDXJSEngine idxjsEngine;

    public DXExprImpl(HashMap<String, IDXFunction> map, IDXJSEngine iDXJSEngine) {
        this.dxFunctionMap = map;
        this.idxjsEngine = iDXJSEngine;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.DXJSMethodProxy
    public boolean isValid() {
        return this.idxjsEngine != null;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.DXBuiltinProvider
    public DXExprVar getFunction(DXRuntimeContext dXRuntimeContext, String str) {
        HashMap<String, IDXFunction> map;
        IDXFunction iDXFunction;
        if (TextUtils.isEmpty(str) || (map = this.dxFunctionMap) == null || map.size() == 0 || (iDXFunction = this.dxFunctionMap.get(str)) == null) {
            return null;
        }
        return DXExprVar.ofFunction(iDXFunction);
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.DXExprDxMethodProxy
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXEvent dXEvent, long j, int i, int i2, DXExprVar[] dXExprVarArr) {
        Object objEvalWithArgs;
        Object[] objArr;
        int i3 = 0;
        Object[] objArr2 = null;
        if (i == 0) {
            IDXEventHandler eventHandlerWithId = dXRuntimeContext.getEventHandlerWithId(j);
            if (eventHandlerWithId == null) {
                DXAppMonitor.trackerError(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SCRIPT, DXMonitorConstant.DX_MONITOR_SCRIPT_ERROR, DXError.DXSCRIPT_EVENT_NOTFOUND_2, "事件: " + j + "找不到");
                return null;
            }
            if (i2 < 0 || dXExprVarArr == null || dXExprVarArr.length != i2) {
                objArr = null;
            } else {
                objArr = new Object[i2];
                while (i3 < i2) {
                    objArr[i3] = dXExprVarArr[i3].getValue();
                    i3++;
                }
            }
            if (dXEvent != null && dXEvent.isPrepareBind()) {
                eventHandlerWithId.prepareBindEventWithArgs(objArr, dXRuntimeContext.getWidgetNode().getDXRuntimeContext());
            } else {
                eventHandlerWithId.handleEvent(dXEvent, objArr, dXRuntimeContext.getWidgetNode().getDXRuntimeContext());
            }
            return null;
        }
        if (i == 1) {
            IDXDataParser iDXDataParser = dXRuntimeContext.getParserMap().get(j);
            if (iDXDataParser == null) {
                DXAppMonitor.trackerError(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SCRIPT, DXMonitorConstant.DX_MONITOR_SCRIPT_ERROR, DXError.DXSCRIPT_DATAPARSER_NOTFOUND_2, "表达式: " + j + "找不到");
                return null;
            }
            if (i2 >= 0) {
                objArr2 = new Object[i2];
                while (i3 < i2) {
                    objArr2[i3] = dXExprVarArr[i3].getValue();
                    i3++;
                }
            }
            if (iDXDataParser instanceof DXDataParserDxEventProp) {
                objEvalWithArgs = ((DXDataParserDxEventProp) iDXDataParser).evalWithEvent(dXEvent, objArr2, dXRuntimeContext);
            } else {
                objEvalWithArgs = iDXDataParser.evalWithArgs(objArr2, dXRuntimeContext);
            }
            return DXExprVar.convertObjectToVar(objEvalWithArgs);
        }
        DXAppMonitor.trackerError(dXRuntimeContext, DXMonitorConstant.DX_MONITOR_SCRIPT, DXMonitorConstant.DX_MONITOR_SCRIPT_ERROR, DXError.DXSCRIPT_CALLBACK_ERROR, "调用为不认识的type：  " + i);
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.DXJSMethodProxy
    public void call(DXRuntimeContext dXRuntimeContext, DXEvent dXEvent, String str, String str2, int i, DXExprVar[] dXExprVarArr) {
        DXJSCacheManager.DXLoadJSBytesTask dXLoadJSBytesTask;
        if (this.idxjsEngine == null) {
            DXLog.m78477e("DinamicX", "call js 失败 idxjsEngine == null");
            return;
        }
        if (dXEvent == null || !dXEvent.isPrepareBind()) {
            if (dXRuntimeContext == null) {
                DXLog.m78477e("DinamicX", "call js 失败 runtimeContext == null");
                return;
            }
            if (dXRuntimeContext.getWidgetNode() == null) {
                DXLog.m78477e("DinamicX", "call js 失败 runtimeContext widgetNode == null");
                return;
            }
            DXRuntimeContext dXRuntimeContextFindRootRuntimeContext = findRootRuntimeContext(dXRuntimeContext.getWidgetNode());
            if (dXRuntimeContextFindRootRuntimeContext == null) {
                DXLog.m78477e("DinamicX", "call js 失败 rootRuntimeContext == null");
                return;
            }
            if (dXRuntimeContextFindRootRuntimeContext.getInstanceId() <= 0) {
                if (dXRuntimeContext.getDxTemplateItem() == null) {
                    DXLog.m78477e("DinamicX", "call js 失败 runtimeContext.getDxTemplateItem() == null");
                    return;
                }
                byte[] cache = DXJSCacheManager.getInstance().getCache(dXRuntimeContext.getDxTemplateItem().getIdentifier());
                if (cache == null) {
                    if (dXRuntimeContext.getWidgetNode().isChildWidgetNode()) {
                        dXLoadJSBytesTask = new DXJSCacheManager.DXLoadJSBytesTask(dXRuntimeContext, false);
                    } else {
                        dXLoadJSBytesTask = new DXJSCacheManager.DXLoadJSBytesTask(dXRuntimeContext, true);
                    }
                    dXLoadJSBytesTask.run();
                    DXLog.print("主线程加载 " + dXRuntimeContext.getDxTemplateItem().getIdentifier() + " 的js文件");
                    byte[] jsBytes = dXLoadJSBytesTask.getJsBytes();
                    if (jsBytes != null) {
                        DXJSCacheManager.getInstance().putCache(dXRuntimeContext.getDxTemplateItem().getIdentifier(), dXLoadJSBytesTask.getJsBytes());
                    }
                    cache = jsBytes;
                }
                dXRuntimeContextFindRootRuntimeContext.setInstanceId(this.idxjsEngine.decode(dXRuntimeContext, cache));
            }
            DXLog.m78471d("开始调用js的函数  module: " + str + "  method:  " + str2);
            this.idxjsEngine.run(dXRuntimeContextFindRootRuntimeContext.getInstanceId(), dXRuntimeContext, str, str2, i, dXExprVarArr);
        }
    }

    private DXRuntimeContext findRootRuntimeContext(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXWidgetNode == null || (dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode()) == null) {
            return null;
        }
        if ((dXWidgetNodeQueryRootWidgetNode instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNodeQueryRootWidgetNode).get__StorageType() == 1) {
            return findRootRuntimeContext(dXWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext();
    }
}
