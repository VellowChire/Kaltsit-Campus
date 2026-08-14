package com.taobao.android.dinamicx.eventchain;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.monitor.EventChainRecord;
import com.taobao.android.dinamicx.monitor.RuntimeProfilingInfoCollector;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainEventHandler extends DXAbsEventHandler {
    public static final long DX_EVENT_EVENTCHAIN = -812009131795779670L;
    private static final String TAG = "DXEventChainEventHandler";
    private static final AtomicInteger chainExecutionId = new AtomicInteger(0);
    DXEventChainCallback callback;

    public interface DXEventChainCallback {
        void eventChainCallBack(DXEventChainResult dXEventChainResult);
    }

    public void after(String str, DXEventChainResult dXEventChainResult, DXEventChainContext dXEventChainContext) {
    }

    public void before(String str, DXEventChainContext dXEventChainContext) {
    }

    public DXEventChainEventHandler(DXEventChainCallback dXEventChainCallback) {
        this.callback = dXEventChainCallback;
    }

    public DXEventChainEventHandler() {
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
    public void handleEvent(final DXEvent dXEvent, final Object[] objArr, final DXRuntimeContext dXRuntimeContext) {
        if (DXConfigCenter.checkEventChainExecuteThread()) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runEventChain(dXEvent, objArr, dXRuntimeContext, null);
                return;
            } else {
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DXEventChainEventHandler.this.runEventChain(dXEvent, objArr, dXRuntimeContext, null);
                    }
                });
                return;
            }
        }
        runEventChain(dXEvent, objArr, dXRuntimeContext, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void runEventChain(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext, DXWidgetNode dXWidgetNode) {
        DXEventChainContext dXEventChainContext;
        long jNanoTime;
        DXUIAbilityRuntimeContext dXUIAbilityRuntimeContextBuildAbilityRuntimeContext;
        String string;
        Object obj;
        DXEventChainManager eventChainManager;
        DXEventChainContext dXEventChainContext2;
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        Map<String, DXExprVar> args;
        if (objArr == null || objArr.length == 0 || TextUtils.isEmpty(objArr[0].toString())) {
            return;
        }
        if (dXRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || dXRuntimeContext.getEngineContext().getEngine() == null || dXRuntimeContext.getEngineContext().getEngine().getEventChainManager() == null) {
            DXLog.m78477e(TAG, "dx evnetchain handle error : Missing the necessary parameters(eventChainManage)");
            return;
        }
        try {
            jNanoTime = System.nanoTime();
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext = buildAbilityRuntimeContext(dXEvent, objArr, dXRuntimeContext);
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext.setContext(dXRuntimeContext.getContext());
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext.setView(dXRuntimeContext.getNativeView());
            string = objArr[0].toString();
            obj = objArr.length > 1 ? objArr[1] : null;
            DXTraceUtil.beginSection(2, DXTraceContant.DX_EVENT_CHAIN_START, " : ", string);
            eventChainManager = dXRuntimeContext.getEngineContext().getEngine().getEventChainManager();
            dXEventChainContext2 = new DXEventChainContext();
        } catch (Throwable th) {
            th = th;
            dXEventChainContext = null;
        }
        try {
            dXEventChainContext2.setNativeView(dXRuntimeContext.getNativeView());
            dXEventChainContext2.setDxRuntimeContext(dXRuntimeContext);
            dXEventChainContext2.setAbilityRuntimeContext(dXUIAbilityRuntimeContextBuildAbilityRuntimeContext);
            dXEventChainContext2.setDxEventChainManager(eventChainManager);
            if (DXConfigCenter.useNewEventChainList() && (dXWidgetNode instanceof DXWidgetNode)) {
                dXEventChainContext2.setEventChainList(dXWidgetNode.getDxEventChains());
                dXEventChainContext2.setFromEngine(true);
            } else if (DXConfigCenter.useNewEventChainList() && dXRuntimeContext.getWidgetNode() == null && (dXWidgetNodeQueryRootWidgetNode = dXRuntimeContext.getWidgetNode().queryRootWidgetNode()) != null) {
                dXEventChainContext2.setEventChainList(dXWidgetNodeQueryRootWidgetNode.getDxEventChains());
            }
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext.setAbilityEngine(eventChainManager.getAbilityEngine());
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext.setDXRootView(dXRuntimeContext.getRootView());
            dXUIAbilityRuntimeContextBuildAbilityRuntimeContext.setWidgetNode(dXRuntimeContext.getWidgetNode());
            eventChainManager.putDxEventChainContext(dXEventChainContext2);
            JSONObject jSONObject = new JSONObject();
            if (dXEvent != null && (args = dXEvent.getArgs()) != null) {
                for (Map.Entry<String, DXExprVar> entry : args.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().getValue());
                }
            }
            DXEventChainExpressionSourceContext dXEventChainExpressionSourceContext = new DXEventChainExpressionSourceContext();
            dXEventChainExpressionSourceContext.setAbilityRuntimeContext(dXUIAbilityRuntimeContextBuildAbilityRuntimeContext);
            dXEventChainExpressionSourceContext.setEventChainData(obj);
            dXEventChainExpressionSourceContext.setEventChainEventData(jSONObject);
            dXEventChainExpressionSourceContext.setEvent(dXEvent);
            dXRuntimeContext.setEventChainExpressionSourceContext(dXEventChainExpressionSourceContext);
            dXEventChainContext2.setExpressionSourceContext(dXEventChainExpressionSourceContext);
            if (DinamicXEngine.isDebug()) {
                recordChainInfo(string, dXEventChainContext2, dXRuntimeContext.getWidgetNode() != null ? dXRuntimeContext.getWidgetNode().getClass().getName() : null, dXEvent);
            }
            dXEventChainContext2.setEventChainName(string);
            before(string, dXEventChainContext2);
            dXEventChainContext2.setNeedInterrupterMega(objArr.length > 3 ? "true".equals(objArr[2]) : false);
            if (DXABGlobalManager.isOpenEventChainLog()) {
                DXLog.logEventChain(" 开始执行事件链 ", string);
            }
            DXEventChainResult dXEventChainResultExecute = eventChainManager.execute("$(main)", string, dXEventChainContext2);
            if (DXABGlobalManager.isOpenEventChainLog()) {
                DXLog.logEventChain(" 结束执行事件链 ", string, " ret ", JSON.toJSONString(dXEventChainResultExecute));
            }
            DXEventChainCallback dXEventChainCallback = this.callback;
            if (dXEventChainCallback != null) {
                dXEventChainCallback.eventChainCallBack(dXEventChainResultExecute);
            }
            after(string, dXEventChainResultExecute, dXEventChainContext2);
            long jNanoTime2 = System.nanoTime();
            if (DXABGlobalManager.isOpenConsumeLog()) {
                DXLog.logConsume("执行事件链 " + string + " 耗时为 " + ((jNanoTime2 - jNanoTime) / 1000000.0d) + " ms");
            }
            DXTraceUtil.endSection(2);
        } catch (Throwable th2) {
            th = th2;
            dXEventChainContext = dXEventChainContext2;
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_EVENTCHAIN, DXMonitorConstant.DX_EVENTCHAIN_CRASH, DXError.EVENTCHAIN_EXECUTE_CRASH);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
            if (DinamicXEngine.isDebug()) {
                DXEventChainManager.collectErrorNodeInfo(dXEventChainContext != null ? dXEventChainContext.getNodeUniqueId() : -1, DXEventChainResult.createErrorResult(-1, th.getMessage()), dXEventChainContext);
            }
            DXExceptionUtil.printStack(th);
        }
    }

    public DXUIAbilityRuntimeContext buildAbilityRuntimeContext(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return new DXUIAbilityRuntimeContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void recordChainInfo(String str, DXEventChainContext dXEventChainContext, String str2, DXEvent dXEvent) {
        DXTemplateItem dxTemplateItem;
        if (DinamicXEngine.isDebug()) {
            int iIncrementAndGet = chainExecutionId.incrementAndGet();
            if (dXEventChainContext != null) {
                dXEventChainContext.resetNodeUniqueId();
                DXRuntimeContext dxRuntimeContext = dXEventChainContext.getDxRuntimeContext();
                dxTemplateItem = dxRuntimeContext != null ? dxRuntimeContext.getDxTemplateItem() : null;
            }
            EventChainRecord.EventChainInfo eventChainInfo = new EventChainRecord.EventChainInfo(iIncrementAndGet, str, dxTemplateItem, str2, dXEvent);
            if (dXEventChainContext != null) {
                dXEventChainContext.setEventChainInfo(eventChainInfo);
            }
            RuntimeProfilingInfoCollector.getInstance().onCollectChainStartInfo(eventChainInfo);
        }
    }

    @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dxEventHandler";
    }
}
