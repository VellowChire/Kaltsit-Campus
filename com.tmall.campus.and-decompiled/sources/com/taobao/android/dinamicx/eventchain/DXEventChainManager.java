package com.taobao.android.dinamicx.eventchain;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.env.AbilityEnv;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXBaseClass;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.EventChainRecord;
import com.taobao.android.dinamicx.monitor.RuntimeProfilingInfoCollector;
import com.taobao.android.dinamicx.util.DXWeakUtil;
import com.taobao.android.dinamicx.util.Predicate;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainManager extends DXBaseClass {
    private static final String TAG = "DXEventChainManager";
    private final String ATOMIC_EVENT_START_TAG;
    private final String EVENT_CHAIN_END;
    private final String EVENT_CHAIN_START_EVENT;
    private final String EVENT_CHAIN_START_TAG;
    private final String EXPR_END;
    private final String EXPR_START_TAG;
    private AKAbilityEngine abilityEngine;
    private List<WeakReference<DXEventChainContext>> dxEventChainContextList;
    private WeakHashMap<DXEventChainContext, Integer> dxEventChainContextMap;

    public DXEventChainManager(@NonNull DXEngineContext dXEngineContext) {
        super(dXEngineContext);
        this.EVENT_CHAIN_START_EVENT = "main";
        this.EVENT_CHAIN_START_TAG = "$$(";
        this.ATOMIC_EVENT_START_TAG = "$(";
        this.EXPR_START_TAG = DinamicConstant.DINAMIC_PREFIX_AT;
        this.EVENT_CHAIN_END = ")";
        this.EXPR_END = C3781i.f5608d;
        AKAbilityEngine abilityEngine = dXEngineContext.getConfig().getAbilityEngine();
        if (abilityEngine == null) {
            AbilityEnv abilityEnv = new AbilityEnv(getBizType(), "dx");
            AKAbilityEngine aKAbilityEngine = new AKAbilityEngine();
            this.abilityEngine = aKAbilityEngine;
            aKAbilityEngine.setMegaEnvIfUnset(abilityEnv);
        } else {
            this.abilityEngine = abilityEngine;
            this.abilityEngine.setMegaEnvIfUnset(new AbilityEnv(getBizType(), "dx"));
        }
        this.dxEventChainContextMap = new WeakHashMap<>();
        this.dxEventChainContextList = new ArrayList();
    }

    public AKAbilityEngine getAbilityEngine() {
        return this.abilityEngine;
    }

    public void reset() {
        this.abilityEngine.reset();
    }

    public void putDxEventChainContext(DXEventChainContext dXEventChainContext) {
        if (DXConfigCenter.useNewEventChainContext()) {
            this.dxEventChainContextList.add(new WeakReference<>(dXEventChainContext));
            DXWeakUtil.removeWeakNullInList(this.dxEventChainContextList);
        } else {
            this.dxEventChainContextMap.put(dXEventChainContext, Integer.valueOf(dXEventChainContext.hashCode()));
        }
    }

    public void cancelEventChain() {
        cancelEventChainIf(null);
    }

    public void cancelEventChainIf(@Nullable Predicate<DXEventChainContext> predicate) {
        DXEventChainContext dXEventChainContext;
        try {
            if (DXConfigCenter.useNewEventChainContext()) {
                if (this.dxEventChainContextList == null) {
                    return;
                }
                this.dxEventChainContextList.size();
                Iterator<WeakReference<DXEventChainContext>> it = this.dxEventChainContextList.iterator();
                if (it == null) {
                    return;
                }
                while (it.hasNext()) {
                    WeakReference<DXEventChainContext> next = it.next();
                    if (next != null && (dXEventChainContext = next.get()) != null && (predicate == null || predicate.isHit(dXEventChainContext))) {
                        dXEventChainContext.cancel();
                    }
                }
                return;
            }
            if (this.dxEventChainContextMap == null) {
                return;
            }
            this.dxEventChainContextMap.size();
            for (Map.Entry<DXEventChainContext, Integer> entry : this.dxEventChainContextMap.entrySet()) {
                if (entry != null && entry.getKey() != null && (predicate == null || predicate.isHit(entry.getKey()))) {
                    entry.getKey().cancel();
                }
            }
        } catch (Throwable th) {
            DXRemoteLog.remoteLoge("DXEventChainException", "", "cancel event chain error : " + th.getMessage());
        }
    }

    public void cancelEventChainByWidgetNode(@Nullable final DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        cancelEventChainIf(new Predicate<DXEventChainContext>() { // from class: com.taobao.android.dinamicx.eventchain.DXEventChainManager.1
            @Override // com.taobao.android.dinamicx.util.Predicate
            public boolean isHit(DXEventChainContext dXEventChainContext) {
                DXRuntimeContext dxRuntimeContext;
                if (dXEventChainContext == null || (dxRuntimeContext = dXEventChainContext.getDxRuntimeContext()) == null) {
                    return false;
                }
                DXWidgetNode widgetNode = dxRuntimeContext.getWidgetNode();
                if (!(widgetNode instanceof DXRecyclerLayout)) {
                    return false;
                }
                boolean z = widgetNode == dXWidgetNode;
                if (z && DinamicXEngine.isDebug()) {
                    DXLog.m78477e("EventChainCancel", "cancel eventChain $(" + dXEventChainContext.getEventChainName() + ") by " + dXWidgetNode.getClass().getSimpleName());
                }
                return z;
            }
        });
    }

    public DXEventChainResult execute(String str, String str2, DXEventChainContext dXEventChainContext) {
        Object objEvaluate;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || dXEventChainContext == null) {
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_CONTEXT_IS_NULL);
        }
        dXEventChainContext.updateRuntimeContext();
        if (str.startsWith("$(") && str.endsWith(")")) {
            return executeAtomicEvent(str2, str.substring(2, str.length() - 1), dXEventChainContext);
        }
        if (str.startsWith("$$(") && str.endsWith(")")) {
            return executeEventChain(str.substring(3, str.length() - 1), dXEventChainContext);
        }
        if (str.startsWith(DinamicConstant.DINAMIC_PREFIX_AT) && str.endsWith(C3781i.f5608d) && (objEvaluate = dXEventChainContext.getEventChainList().getCodeMap(str).evaluate(null, dXEventChainContext.getDxRuntimeContext())) != null) {
            return execute(objEvaluate.toString(), str2, dXEventChainContext);
        }
        return null;
    }

    private DXEventChainResult executeEventChain(String str, DXEventChainContext dXEventChainContext) {
        if (TextUtils.isEmpty(str) || dXEventChainContext == null) {
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_EVENTCHIAN_CONTEXT_IS_NULL);
        }
        dXEventChainContext.setEventChainName(str);
        return executeAtomicEvent(str, "main", dXEventChainContext);
    }

    private DXEventChainResult executeAtomicEvent(final String str, String str2, final DXEventChainContext dXEventChainContext) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || dXEventChainContext == null) {
            if (DinamicXEngine.isDebug()) {
                collectErrorNodeInfo(dXEventChainContext != null ? dXEventChainContext.getNodeUniqueId() + 1 : -1, DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_ATOMIC_EVENT_CONTEXT_IS_NULL), dXEventChainContext);
            }
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_ATOMIC_EVENT_CONTEXT_IS_NULL);
        }
        final int andIncrementNodeUniqueId = dXEventChainContext.getAndIncrementNodeUniqueId();
        DXAtomicEventNode dXAtomicEventNode = dXEventChainContext.getDXAtomicEventNode(str, str2);
        if (dXAtomicEventNode == null) {
            if (DinamicXEngine.isDebug()) {
                collectErrorNodeInfo(andIncrementNodeUniqueId, DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_ATOMIC_EVENT_NODE_IS_NULL), dXEventChainContext);
            }
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_EXECUTE_ATOMIC_EVENT_NODE_IS_NULL);
        }
        EventChainRecord.EventChainNodeInfo eventChainNodeInfoGenerateBeforeExecutionNodeInfo = DinamicXEngine.isDebug() ? generateBeforeExecutionNodeInfo(andIncrementNodeUniqueId, dXAtomicEventNode, dXEventChainContext) : null;
        DXEventChainResult dXEventChainResultExecute = dXAtomicEventNode.execute(dXEventChainContext, new DXEventChainCallback() { // from class: com.taobao.android.dinamicx.eventchain.DXEventChainManager.2
            @Override // com.taobao.android.dinamicx.eventchain.DXEventChainCallback
            public void callback(NextEventInfo nextEventInfo, DXEventChainResult dXEventChainResult) {
                if (dXEventChainResult.getState() == 2) {
                    DXRemoteLog.remoteLoge("event chain interrupt");
                    return;
                }
                if (dXEventChainContext.getDxRuntimeContext() == null) {
                    DXRemoteLog.remoteLoge("callback dxRuntimeContext recycled");
                    return;
                }
                DXEventChainExpressionSourceContext expressionSourceContext = dXEventChainContext.getExpressionSourceContext();
                if (expressionSourceContext != null) {
                    expressionSourceContext.setLastData(dXEventChainResult.getResultData());
                    if (dXEventChainContext.getExpressionSourceContext() != null) {
                        expressionSourceContext.setEventChainData(dXEventChainContext.getExpressionSourceContext().getEventChainData());
                        expressionSourceContext.setEventChainEventData(dXEventChainContext.getExpressionSourceContext().getEventChainEventData());
                    }
                }
                if (DinamicXEngine.isDebug()) {
                    dXEventChainContext.setLastNodeInfo(new EventChainRecord.LastNodeInfo(andIncrementNodeUniqueId, "callback_" + nextEventInfo.getAbilityType(), dXEventChainResult));
                }
                if (nextEventInfo != null) {
                    DXEventChainManager.this.execute(nextEventInfo.getEventName(), str, dXEventChainContext);
                }
            }
        });
        if (DinamicXEngine.isDebug()) {
            collectNodeInfo(eventChainNodeInfoGenerateBeforeExecutionNodeInfo, dXAtomicEventNode, dXEventChainResultExecute, dXEventChainContext);
        }
        if (dXEventChainResultExecute == null || dXEventChainResultExecute.getState() == 2) {
            DXRemoteLog.remoteLoge("event chain interrupt");
            return dXEventChainResultExecute;
        }
        DXRuntimeContext dxRuntimeContext = dXEventChainContext.getDxRuntimeContext();
        if (dxRuntimeContext == null) {
            DXRemoteLog.remoteLoge("callback dxRuntimeContext recycled");
            return dXEventChainResultExecute;
        }
        DXEventChainExpressionSourceContext eventChainExpressionSourceContext = dxRuntimeContext.getEventChainExpressionSourceContext();
        if (eventChainExpressionSourceContext != null) {
            eventChainExpressionSourceContext.setLastData(dXEventChainResultExecute.getResultData());
            if (dXEventChainContext.getExpressionSourceContext() != null) {
                eventChainExpressionSourceContext.setEventChainData(dXEventChainContext.getExpressionSourceContext().getEventChainData());
                eventChainExpressionSourceContext.setEventChainEventData(dXEventChainContext.getExpressionSourceContext().getEventChainEventData());
            }
        }
        if (DinamicXEngine.isDebug()) {
            dXEventChainContext.setLastNodeInfo(new EventChainRecord.LastNodeInfo(andIncrementNodeUniqueId, "next", dXEventChainResultExecute));
        }
        return !TextUtils.isEmpty(dXAtomicEventNode.getNext()) ? execute(dXAtomicEventNode.getNext(), str, dXEventChainContext) : dXEventChainResultExecute;
    }

    public static EventChainRecord.EventChainNodeInfo generateBeforeExecutionNodeInfo(int i, DXAtomicEventNode dXAtomicEventNode, DXEventChainContext dXEventChainContext) {
        EventChainRecord.EventChainNodeInfo eventChainNodeInfo;
        if (dXAtomicEventNode == null) {
            eventChainNodeInfo = new EventChainRecord.EventChainNodeInfo(i, "unknown", -1L, null);
        } else {
            eventChainNodeInfo = new EventChainRecord.EventChainNodeInfo(i, dXAtomicEventNode.getName(), dXAtomicEventNode.getType().longValue(), null);
        }
        if (dXEventChainContext != null) {
            eventChainNodeInfo.setLastNodeInfo(dXEventChainContext.getLastNodeInfo());
            AKAbilityRuntimeContext abilityRuntimeContext = dXEventChainContext.getAbilityRuntimeContext();
            if (abilityRuntimeContext != null) {
                eventChainNodeInfo.setChainStorage(abilityRuntimeContext.getChainStorage());
                AKAbilityEngine abilityEngine = abilityRuntimeContext.getAbilityEngine();
                if (abilityEngine != null) {
                    eventChainNodeInfo.setEngineStorage(abilityEngine.getEngineStorage());
                }
            }
            DXEventChainExpressionSourceContext expressionSourceContext = dXEventChainContext.getExpressionSourceContext();
            if (expressionSourceContext != null) {
                eventChainNodeInfo.setLastData(expressionSourceContext.getLastData());
                eventChainNodeInfo.setEventChainData(expressionSourceContext.getEventChainData());
            }
            DXRuntimeContext dxRuntimeContext = dXEventChainContext.getDxRuntimeContext();
            if (dxRuntimeContext != null) {
                eventChainNodeInfo.setRuntimeData(dxRuntimeContext.getData());
                eventChainNodeInfo.setRuntimeSubData(dxRuntimeContext.getSubData());
            }
        }
        return eventChainNodeInfo;
    }

    public static void collectNodeInfo(EventChainRecord.EventChainNodeInfo eventChainNodeInfo, DXAtomicEventNode dXAtomicEventNode, DXEventChainResult dXEventChainResult, DXEventChainContext dXEventChainContext) {
        if (eventChainNodeInfo != null) {
            eventChainNodeInfo.setResult(dXEventChainResult);
            if (dXAtomicEventNode != null) {
                eventChainNodeInfo.setParams(dXAtomicEventNode.getParams());
                eventChainNodeInfo.setNextNodeName(dXAtomicEventNode.getNext());
                eventChainNodeInfo.setCallbacks(dXAtomicEventNode.getCallbacks());
            }
        }
        RuntimeProfilingInfoCollector.getInstance().onCollectChainNodeInfo(dXEventChainContext != null ? dXEventChainContext.getEventChainInfo() : null, eventChainNodeInfo);
    }

    public static void collectErrorNodeInfo(int i, DXEventChainResult dXEventChainResult, DXEventChainContext dXEventChainContext) {
        collectNodeInfo(generateBeforeExecutionNodeInfo(i, null, dXEventChainContext), null, dXEventChainResult, dXEventChainContext);
    }
}
