package com.taobao.android.dinamicx.eventchain;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXOriginTreeProperty;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxcommon.func.DXFuncContext;
import com.taobao.android.dxcommon.func.DXFuncEngine;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import com.taobao.android.dxcommon.util.DXThreadUtil;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXKtChainEventHandler extends DXAbsEventHandler {
    public static final long DX_KT_EVENT_EVENTCHAIN = 4767677960174347083L;
    private static final String TAG = "dxKTEventHandler";
    private static final AtomicInteger chainExecutionId = new AtomicInteger(0);
    DXEventChainCallback callback;

    public interface DXEventChainCallback {
        void eventChainCallBack(DXEventChainResult dXEventChainResult);
    }

    public void after(String str, DXEventChainResult dXEventChainResult, DXEventChainContext dXEventChainContext) {
    }

    public void before(String str, DXEventChainContext dXEventChainContext) {
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void handleEvent(final DXEvent dXEvent, final Object[] objArr, final DXRuntimeContext dXRuntimeContext) {
        if (DXThreadUtil.isMainThread()) {
            runKTEventChain(dXEvent, objArr, dXRuntimeContext, null);
        } else {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.eventchain.DXKtChainEventHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    DXKtChainEventHandler.this.runKTEventChain(dXEvent, objArr, dXRuntimeContext, null);
                }
            });
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void runKTEventChain(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode) {
        DXExpressionVar[] dXExpressionVarArr;
        if (objArr == null || objArr.length == 0 || TextUtils.isEmpty(objArr[0].toString())) {
            return;
        }
        if (dXRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || dXRuntimeContext.getEngineContext().getEngine() == null) {
            DXLog.m78477e(TAG, "dx ktevnetchain handle error : Missing the necessary parameters(eventChainManage)");
            return;
        }
        DXFuncEngine funcEngine = dXRuntimeContext.getEngine().getFuncEngine();
        String string = objArr[0].toString();
        DXFuncModel funcModelByName = getFuncModelByName(dXRuntimeContext, string);
        if (funcModelByName == null) {
            DXLog.m78477e(TAG, "dx ktevnetchain handle error : 找不到对应的方法 " + string);
            return;
        }
        if (objArr.length > 1) {
            dXExpressionVarArr = new DXExpressionVar[objArr.length - 1];
            for (int i = 1; i < objArr.length; i++) {
                dXExpressionVarArr[i - 1] = DXExpressionVar.convertObjectToVar(objArr[i]);
            }
        } else {
            dXExpressionVarArr = null;
        }
        DXFuncContext dXFuncContext = new DXFuncContext(dXRuntimeContext.getExprBytes(), dXRuntimeContext.getConstantStringMap(), 3, dXRuntimeContext);
        DXLog.logEventChain(" 开始调用事件链 ", string);
        DXExpressionVar dXExpressionVarInvokeFunc = funcEngine.invokeFunc(funcModelByName, dXExpressionVarArr, dXFuncContext);
        if (dXExpressionVarInvokeFunc != null) {
            if (DinamicXEngine.isDebug()) {
                if (dXExpressionVarInvokeFunc.isNull()) {
                    DXLog.logEventChain(" 事件链执行结果为 null");
                    return;
                } else {
                    DXLog.logEventChain(" 事件链执行结果为 ", dXExpressionVarInvokeFunc.toString());
                    return;
                }
            }
            return;
        }
        DXLog.logEventChain(" 事件链执行结果为 null");
    }

    public DXUIAbilityRuntimeContext buildAbilityRuntimeContext(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return new DXUIAbilityRuntimeContext();
    }

    public DXFuncModel getFuncModelByName(DXRuntimeContext dXRuntimeContext, String str) {
        Short sh;
        DXOriginTreeProperty dxOriginTreeProperty = dXRuntimeContext.getWidgetNode().getDxOriginTreeProperty();
        if (dxOriginTreeProperty == null || dxOriginTreeProperty.getFunNameToIndexMap() == null || (sh = dxOriginTreeProperty.getFunNameToIndexMap().get(str)) == null) {
            return null;
        }
        return dXRuntimeContext.getFuncModelById(sh.shortValue());
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return TAG;
    }
}
