package com.taobao.android.dinamicx.eventchain;

import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.analysis.p1452v3.FalcoAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoBusinessSpan;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoStage;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecutingResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKFullTracingRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dxcommon.util.DXThreadUtil;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXAtomicEventNode {
    private static final String FULL_TRACE_TAG = "DXFullTrace";
    private static final String TAG = "DXAtomicEventNode";
    private String atomEventContent;
    private Map<String, String> callbacks;
    private DXAtomicFTData ftData;
    private String jsonString;
    private JSONObject jsonStringJSONObject;
    private String megaApi;
    private String megaName;
    private String name;
    private JSONObject originAtomEventContent;
    private JSONObject params;
    private Long type;

    /* JADX INFO: renamed from: AK */
    public static final Byte f71228AK = (byte) 1;
    public static final Byte MEGA = (byte) 2;
    private final String PARAMS = "params";
    private final String FTDATA = "ftData";
    private final String CALLBACK = "callback";
    private final String EXPR_START_TAG = DinamicConstant.DINAMIC_PREFIX_AT;
    private final String EXPR_START_END = C3781i.f5608d;
    private final String NAME = "name";
    private final String API = "api";
    private final int MEGA_ERROR_MIN_CODE = 99;
    private final int MEGA_CODE_2 = 2;
    private final String ON_ERROR = MessageID.onError;
    private String next = "";
    private String extension = "";
    private String version = "1.0";
    private String nextList = "";
    private byte protocolType = f71228AK.byteValue();

    public final void beforeExecute() {
    }

    public DXAtomicEventNode(String str, Long l) {
        this.name = "";
        this.type = -1L;
        this.name = str;
        this.type = l;
    }

    public void setProtocolType(byte b) {
        this.protocolType = b;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public Long getType() {
        return this.type;
    }

    public void setType(Long l) {
        this.type = l;
    }

    public String getAtomEventContent() {
        return this.atomEventContent;
    }

    public void setAtomEventContent(String str) {
        this.atomEventContent = str;
        if (!TextUtils.isEmpty(str)) {
            this.originAtomEventContent = JSON.parseObject(this.atomEventContent);
        }
        if (this.protocolType == MEGA.byteValue()) {
            this.megaName = this.originAtomEventContent.getString("name");
            this.megaApi = this.originAtomEventContent.getString("api");
        }
    }

    public String getNext() {
        return this.next;
    }

    public void setNext(String str) {
        this.next = str;
    }

    public String getExtension() {
        return this.extension;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public String getVersion() {
        return this.version;
    }

    public JSONObject getParams() {
        return this.params;
    }

    public Map<String, String> getCallbacks() {
        return this.callbacks;
    }

    public String getNextList() {
        return this.nextList;
    }

    public void setNextList(String str) {
        this.nextList = str;
    }

    public DXEventChainResult execute(DXEventChainContext dXEventChainContext, DXEventChainCallback dXEventChainCallback) {
        if (dXEventChainContext == null) {
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ATOMIC_EXECUTE_CONTEXT_IS_NULL);
        }
        if (this.protocolType == MEGA.byteValue()) {
            AKIBuilderAbility megaAKAbility = dXEventChainContext.getDxRuntimeContext().getEngine().getMegaAKAbility(this.megaName, this.megaApi);
            if (megaAKAbility == null) {
                return executeForMega(dXEventChainContext, dXEventChainCallback);
            }
            AKBaseAbility aKBaseAbilityBuild = megaAKAbility.build(null);
            if (aKBaseAbilityBuild == null) {
                return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ABILITY_IS_NULL);
            }
            return executeAKAbility(dXEventChainContext, dXEventChainCallback, aKBaseAbilityBuild);
        }
        AKAbilityEngine abilityEngine = dXEventChainContext.getAbilityEngine();
        if (abilityEngine == null) {
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ATOMIC_EXECUTE_ABILITY_IS_NULL);
        }
        AKBaseAbility<AKAbilityRuntimeContext> ability = abilityEngine.getAbility(String.valueOf(this.type));
        if (ability == null) {
            DXTraceUtil.endSection(2);
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ABILITY_IS_NULL);
        }
        return executeAKAbility(dXEventChainContext, dXEventChainCallback, ability);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.taobao.android.dinamicx.eventchain.DXAtomicEventNode$1] */
    private DXEventChainResult executeAKAbility(final DXEventChainContext dXEventChainContext, final DXEventChainCallback dXEventChainCallback, final AKBaseAbility aKBaseAbility) {
        AKFullTracingRuntimeContext aKFullTracingRuntimeContext;
        DXRuntimeContext dxRuntimeContext;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        DXAtomicFTData dXAtomicFTData;
        final boolean zOptimizePerformance = DXOpenTracerUtil.optimizePerformance();
        DXTraceUtil.beginSection(2, DXTraceContant.DX_ATOMIC_EVENT_START, " : ", this.name);
        DXLog.m78476e(FULL_TRACE_TAG, "execute ", this.name, this.jsonString, this.callbacks);
        DXTraceUtil.beginSection(2, DXTraceContant.DX_ATOMIC_EVENT_PARSE_EVENT);
        parseEventInfoV2();
        DXTraceUtil.endSection(2);
        JSONObject jSONObject3 = this.jsonStringJSONObject;
        DXTraceUtil.beginSection(2, DXTraceContant.DX_ATOMIC_EVENT_EXECUTE_EXPRESSION);
        analysisJsonObject(jSONObject3, dXEventChainContext);
        this.params = jSONObject3;
        DXTraceUtil.endSection(2);
        FalcoAbilitySpan falcoAbilitySpanOpenFullTrace = null;
        if (!zOptimizePerformance) {
            if (dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && (dXAtomicFTData = this.ftData) != null && !TextUtils.isEmpty(dXAtomicFTData.getStage())) {
                DXOpenTracerUtil.finishStage(dXEventChainContext.getFalcoStage());
                FalcoStage falcoStageBuildStageWithSpan = DXOpenTracerUtil.buildStageWithSpan(dXEventChainContext.getContainerSpan(), this.ftData.getFtDataJObj());
                DXOpenTracerUtil.startStage(falcoStageBuildStageWithSpan);
                dXEventChainContext.setFalcoStage(falcoStageBuildStageWithSpan);
            }
            if (dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null) {
                falcoAbilitySpanOpenFullTrace = DXOpenTracerUtil.buildAbilityOpenTrackSpan(DXOpenTracerUtil.getOpenTracerContext(dXEventChainContext.getContainerSpan()), "DX", "Atomic");
                DXOpenTracerUtil.setTracerTag(falcoAbilitySpanOpenFullTrace, "DXEventChain_AbilityName", this.name);
                DXAtomicFTData dXAtomicFTData2 = this.ftData;
                if (dXAtomicFTData2 != null && dXAtomicFTData2.isForceParamsLog() && (jSONObject2 = this.params) != null) {
                    DXOpenTracerUtil.releaseLog(falcoAbilitySpanOpenFullTrace, JSON.toJSONString(jSONObject2));
                }
                DXAtomicFTData dXAtomicFTData3 = this.ftData;
                if (dXAtomicFTData3 != null && dXAtomicFTData3.isForceParamsLog() && (jSONObject = this.params) != null) {
                    DXOpenTracerUtil.releaseLog(falcoAbilitySpanOpenFullTrace, JSON.toJSONString(jSONObject));
                }
            }
            DXAtomicFTData dXAtomicFTData4 = this.ftData;
            if (dXAtomicFTData4 != null && !TextUtils.isEmpty(dXAtomicFTData4.getAction()) && !"none".equals(this.ftData.getAction()) && DXConfigCenter.isEnableEventChainFullTreace() && (dxRuntimeContext = dXEventChainContext.getDxRuntimeContext()) != null && dxRuntimeContext.getEngineContext().getConfig() != null && dxRuntimeContext.getEngineContext().getConfig().isEnableFullTrace()) {
                falcoAbilitySpanOpenFullTrace = openFullTrace(dXEventChainContext);
            }
            DXLog.m78476e(FULL_TRACE_TAG, "atomic ", this.name, this.callbacks);
            if (dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && this.callbacks != null) {
                dXEventChainContext.addReferenceCount();
            }
        }
        FalcoAbilitySpan falcoAbilitySpan = falcoAbilitySpanOpenFullTrace;
        JSONObject object = JSON.parseObject(this.atomEventContent);
        object.put("params", (Object) jSONObject3);
        if (falcoAbilitySpan != null) {
            DXOpenTracerUtil.setTracerTag(falcoAbilitySpan, "DXEventChain_AbilityParams", JSON.toJSONString(filtrationParams(object.getJSONObject("params"))));
        }
        if (aKBaseAbility == null) {
            DXTraceUtil.endSection(2);
            return DXEventChainResult.createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ABILITY_IS_NULL);
        }
        if (!zOptimizePerformance) {
            aKBaseAbility.setAbilitySpan(falcoAbilitySpan);
            DXOpenTracerUtil.setTracerTag(falcoAbilitySpan, "DXEventChain_AbilityType", aKBaseAbility.getClass().getSimpleName());
        }
        AKIAbilityCallback abilitySpan = new AKIAbilityCallback() { // from class: com.taobao.android.dinamicx.eventchain.DXAtomicEventNode.1
            FalcoAbilitySpan lAbilitySpan = null;

            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(final String str, final AKAbilityExecuteResult aKAbilityExecuteResult) {
                FalcoAbilitySpan falcoAbilitySpan2;
                if (dXEventChainCallback == null || aKAbilityExecuteResult == null) {
                    DXLog.m78477e(DXAtomicEventNode.TAG, "eventchain callback is null or abilityExecuteResult is null [ " + DXAtomicEventNode.this.name);
                    return;
                }
                if (DXABGlobalManager.isOpenEventChainLog()) {
                    DXLog.logEventChain("原子事件  ", DXAtomicEventNode.this.getName(), "  call back nextAbilityType", str, " ret ", JSON.toJSONString(aKAbilityExecuteResult));
                }
                if (DXAtomicEventNode.this.callbacks == null) {
                    return;
                }
                if (!zOptimizePerformance) {
                    dXEventChainContext.subReferenceCount();
                    if (dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && (falcoAbilitySpan2 = this.lAbilitySpan) != null) {
                        if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
                            DXOpenTracerUtil.setTracerTag(falcoAbilitySpan2, "DXEventChain_AbilityResult", JSON.toJSONString(aKAbilityExecuteResult));
                        }
                        AKBaseAbility aKBaseAbility2 = aKBaseAbility;
                        if (aKBaseAbility2 != null && aKBaseAbility2.shouldFinishAbilitySpan()) {
                            DXOpenTracerUtil.openTracerFinish(this.lAbilitySpan);
                        }
                    }
                    if (dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && TextUtils.isEmpty(str) && dXEventChainContext.getReferenceCount() <= 0) {
                        DXLog.m78477e(DXAtomicEventNode.FULL_TRACE_TAG, "EvnetChian finish callback ", TextNode.PADDING_TEXT, DXAtomicEventNode.this.name);
                        DXAtomicEventNode.this.finishEventChainFT(dXEventChainContext);
                    }
                }
                if (dXEventChainContext.isCancel()) {
                    DXLog.m78472d(DXAtomicEventNode.TAG, "eventchain callback: event cancle");
                } else if (Looper.getMainLooper() == Looper.myLooper()) {
                    dXEventChainCallback.callback(new NextEventInfo(str, (String) DXAtomicEventNode.this.callbacks.get(str)), DXEventChainResult.createResult(aKAbilityExecuteResult));
                } else {
                    DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.eventchain.DXAtomicEventNode.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C197441 c197441 = C197441.this;
                            dXEventChainCallback.callback(new NextEventInfo(str, (String) DXAtomicEventNode.this.callbacks.get(str)), DXEventChainResult.createResult(aKAbilityExecuteResult));
                        }
                    });
                }
            }

            public AKIAbilityCallback setAbilitySpan(FalcoAbilitySpan falcoAbilitySpan2) {
                this.lAbilitySpan = falcoAbilitySpan2;
                return this;
            }
        }.setAbilitySpan(falcoAbilitySpan);
        if (!zOptimizePerformance && dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && falcoAbilitySpan != null && (dXEventChainContext.getAbilityRuntimeContext() instanceof AKFullTracingRuntimeContext) && (aKFullTracingRuntimeContext = (AKFullTracingRuntimeContext) dXEventChainContext.getAbilityRuntimeContext()) != null) {
            aKFullTracingRuntimeContext.setSpan(falcoAbilitySpan);
        }
        if (DXABGlobalManager.isOpenEventChainLog()) {
            DXLog.logEventChain("开始执行原子事件 type ", getName());
        }
        AKAbilityExecuteResult aKAbilityExecuteResultExecuteWithData = aKBaseAbility.executeWithData(object, dXEventChainContext.getAbilityRuntimeContext(), abilitySpan);
        if (DXABGlobalManager.isOpenEventChainLog()) {
            DXLog.logEventChain("执行完毕原子事件  ", getName(), "  ret ", JSON.toJSONString(aKAbilityExecuteResultExecuteWithData));
        }
        if (!zOptimizePerformance) {
            if (this.callbacks == null && dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null && falcoAbilitySpan != null) {
                if (aKAbilityExecuteResultExecuteWithData instanceof AKAbilityErrorResult) {
                    DXOpenTracerUtil.setTracerTag(falcoAbilitySpan, "DXEventChain_AbilityResult", JSON.toJSONString(aKAbilityExecuteResultExecuteWithData));
                }
                if (!(aKAbilityExecuteResultExecuteWithData instanceof AKAbilityExecutingResult)) {
                    DXOpenTracerUtil.openTracerFinish(falcoAbilitySpan);
                }
            }
            if (TextUtils.isEmpty(this.next) && dXEventChainContext.getReferenceCount() <= 0 && dXEventChainContext.getBusinessSpan() != null && dXEventChainContext.getContainerSpan() != null) {
                DXLog.m78477e(FULL_TRACE_TAG, "EvnetChian finish  ", this.name);
                finishEventChainFT(dXEventChainContext);
            }
        }
        DXTraceUtil.endSection(2);
        return DXEventChainResult.createResult(aKAbilityExecuteResultExecuteWithData);
    }

    public DXAtomicEventNode deepClone() {
        DXAtomicEventNode dXAtomicEventNode = new DXAtomicEventNode(this.name, this.type);
        dXAtomicEventNode.atomEventContent = this.atomEventContent;
        dXAtomicEventNode.next = this.next;
        dXAtomicEventNode.extension = this.extension;
        dXAtomicEventNode.originAtomEventContent = this.originAtomEventContent;
        return dXAtomicEventNode;
    }

    private void parseEventInfoV2() {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(this.atomEventContent)) {
            DXLog.m78477e(TAG, "eventchain parse event info : atom event content is null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONUtils.deepCloneJSONObject(this.originAtomEventContent, jSONObject2);
        JSONObject jSONObject3 = jSONObject2.getJSONObject("callback");
        if (jSONObject3 != null) {
            this.callbacks = new HashMap();
            for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
                this.callbacks.put(entry.getKey(), entry.getValue() + "");
            }
        }
        if (jSONObject2.containsKey("params")) {
            this.jsonStringJSONObject = jSONObject2.getJSONObject("params");
            this.jsonString = jSONObject2.getJSONObject("params").toJSONString();
        }
        if (DXOpenTracerUtil.optimizePerformance() || !jSONObject2.containsKey("ftData") || (jSONObject = jSONObject2.getJSONObject("ftData")) == null) {
            return;
        }
        this.ftData = new DXAtomicFTData(jSONObject);
    }

    private void analysisJsonArray(JSONArray jSONArray, DXEventChainContext dXEventChainContext) {
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                analysisJsonObject((JSONObject) obj, dXEventChainContext);
            } else if (obj instanceof JSONArray) {
                analysisJsonArray((JSONArray) obj, dXEventChainContext);
            } else {
                jSONArray.set(i, calculateParam(obj.toString(), dXEventChainContext));
            }
        }
    }

    private void analysisJsonObject(JSONObject jSONObject, DXEventChainContext dXEventChainContext) {
        if (jSONObject == null || jSONObject.entrySet() == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                analysisJsonObject((JSONObject) value, dXEventChainContext);
            } else if (value instanceof JSONArray) {
                analysisJsonArray((JSONArray) value, dXEventChainContext);
            } else {
                Object objCalculateParam = calculateParam(value.toString(), dXEventChainContext);
                if (objCalculateParam == null) {
                    jSONObject.put(key, "");
                } else {
                    jSONObject.put(key, objCalculateParam);
                }
            }
        }
    }

    private Object calculateParam(String str, DXEventChainContext dXEventChainContext) {
        if (TextUtils.isEmpty(str) || !str.startsWith(DinamicConstant.DINAMIC_PREFIX_AT) || !str.endsWith(C3781i.f5608d)) {
            return str;
        }
        if (dXEventChainContext == null || dXEventChainContext.getEventChainList() == null || dXEventChainContext.getEventChainList().getCodeMap(str) == null) {
            return null;
        }
        return dXEventChainContext.getEventChainList().getCodeMap(str).evaluate(null, dXEventChainContext.getDxRuntimeContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishEventChainFT(DXEventChainContext dXEventChainContext) {
        DXLog.m78477e(FULL_TRACE_TAG, "EventChain finish");
        if (dXEventChainContext != null) {
            DXOpenTracerUtil.finishStage(dXEventChainContext.getFalcoStage());
            if (dXEventChainContext.getBusinessSpan() != null) {
                DXOpenTracerUtil.openTracerFinish(dXEventChainContext.getBusinessSpan());
            }
            if (dXEventChainContext.getContainerSpan() != null) {
                DXOpenTracerUtil.openTracerFinish(dXEventChainContext.getContainerSpan());
            }
            dXEventChainContext.setBusinessSpan(null);
            dXEventChainContext.setContainerSpan(null);
        }
        dXEventChainContext.clearReferenceCount();
    }

    private JSONObject filtrationParams(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof JSONObject) && !(value instanceof JSONArray)) {
                jSONObject2.put(key, value);
            }
        }
        return jSONObject2;
    }

    private FalcoAbilitySpan openFullTrace(DXEventChainContext dXEventChainContext) {
        FalcoStage falcoStageBuildStageWithSpan;
        DXLog.m78476e(FULL_TRACE_TAG, "Atomic ftData is not null ", this.ftData);
        if (dXEventChainContext == null || dXEventChainContext.getDxRuntimeContext() == null) {
            return null;
        }
        if (this.ftData.getAction() == "start") {
            FalcoBusinessSpan falcoBusinessSpanBuildBusinessOpenTrackSpan = DXOpenTracerUtil.buildBusinessOpenTrackSpan(dXEventChainContext.getDxRuntimeContext().getBizType(), this.ftData.getScene());
            if (falcoBusinessSpanBuildBusinessOpenTrackSpan == null) {
                return null;
            }
            dXEventChainContext.setBusinessSpan(falcoBusinessSpanBuildBusinessOpenTrackSpan);
            DXOpenTracerUtil.openTracerStartTime(falcoBusinessSpanBuildBusinessOpenTrackSpan);
            DXOpenTracerUtil.setTracerTag(falcoBusinessSpanBuildBusinessOpenTrackSpan, "DXEventChain_ChainName", dXEventChainContext.getEventChainName());
            FalcoContainerSpan falcoContainerSpanBuildContainerOpenTrackSpan = DXOpenTracerUtil.buildContainerOpenTrackSpan(falcoBusinessSpanBuildBusinessOpenTrackSpan.context(), "DX", this.ftData.getScene());
            dXEventChainContext.setContainerSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
            dXEventChainContext.getDxRuntimeContext().setOpenTracerSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
            DXOpenTracerUtil.openTracerStartTime(falcoContainerSpanBuildContainerOpenTrackSpan);
            if (TextUtils.isEmpty(this.ftData.getStage())) {
                falcoStageBuildStageWithSpan = DXOpenTracerUtil.buildSDefaultStageWithSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
            } else {
                falcoStageBuildStageWithSpan = DXOpenTracerUtil.buildStageWithSpan(falcoContainerSpanBuildContainerOpenTrackSpan, this.ftData.getFtDataJObj());
            }
            DXOpenTracerUtil.startStage(falcoStageBuildStageWithSpan);
            dXEventChainContext.setFalcoStage(falcoStageBuildStageWithSpan);
            FalcoAbilitySpan falcoAbilitySpanBuildAbilityOpenTrackSpan = DXOpenTracerUtil.buildAbilityOpenTrackSpan(falcoContainerSpanBuildContainerOpenTrackSpan.context(), "DX", "Atomic");
            DXOpenTracerUtil.setTracerTag(falcoAbilitySpanBuildAbilityOpenTrackSpan, "DXEventChain_AbilityName", this.name);
            DXOpenTracerUtil.setTracerTag(falcoAbilitySpanBuildAbilityOpenTrackSpan, "DXEventChain_AbilityType", this.type.longValue());
            return falcoAbilitySpanBuildAbilityOpenTrackSpan;
        }
        if (this.ftData.getAction() != DXAtomicFTData.FT_ACTION_FINISH) {
            return null;
        }
        DXOpenTracerUtil.finishStage(dXEventChainContext.getFalcoStage());
        finishEventChainFT(dXEventChainContext);
        return null;
    }

    public DXEventChainResult executeForMega(final DXEventChainContext dXEventChainContext, final DXEventChainCallback dXEventChainCallback) {
        if (dXEventChainContext.getDxRuntimeContext() == null || dXEventChainContext.getDxRuntimeContext().getEngine() == null || dXEventChainContext.getDxRuntimeContext().getEngine().getAbilityHubAdapter() == null) {
            return DXEventChainResult.createInterruptResult(-1, "executeForMega context null");
        }
        parseEventInfoV2();
        JSONObject jSONObject = this.jsonStringJSONObject;
        analysisJsonObject(jSONObject, dXEventChainContext);
        DXRuntimeContext dxRuntimeContext = dXEventChainContext.getDxRuntimeContext();
        AbilityHubAdapter abilityHubAdapter = dXEventChainContext.getDxRuntimeContext().getEngine().getAbilityHubAdapter();
        AbilityContext abilityContext = new AbilityContext();
        this.params = jSONObject;
        DXMegaUtil.buildAbilityContext(abilityContext, dxRuntimeContext);
        dXEventChainContext.isNeedInterrupterMega();
        IOnCallbackListener iOnCallbackListener = new IOnCallbackListener() { // from class: com.taobao.android.dinamicx.eventchain.DXAtomicEventNode.2
            @Override // com.alibaba.ability.callback.IOnCallbackListener
            public void onCallback(@NotNull final ExecuteResult executeResult) {
                final String str;
                if (DXABGlobalManager.isOpenEventChainLog()) {
                    DXLog.logEventChain(DXAtomicEventNode.this.megaName, DXAtomicEventNode.this.megaApi, " onCallback result ", JSON.toJSONString(executeResult));
                }
                if (dXEventChainCallback == null || executeResult == null) {
                    DXLog.logEventChain("eventchain callback is null or abilityExecuteResult is null  ", DXAtomicEventNode.this.name);
                    return;
                }
                if (DXAtomicEventNode.this.callbacks == null) {
                    return;
                }
                if (dXEventChainContext.isCancel()) {
                    DXLog.logEventChain("eventchain callback: event cancle");
                    return;
                }
                if (executeResult.getMStatusCode() == 2 || executeResult.getMStatusCode() == 99) {
                    return;
                }
                if (executeResult.getMStatusCode() > 99) {
                    str = (String) DXAtomicEventNode.this.callbacks.get(MessageID.onError);
                } else {
                    str = (String) DXAtomicEventNode.this.callbacks.get(executeResult.getType());
                    if (str == null) {
                        str = (String) DXAtomicEventNode.this.callbacks.get(executeResult.getModType());
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    DXLog.logEventChain("eventChianName is null ", executeResult.getType());
                    return;
                }
                if (DXABGlobalManager.isOpenEventChainLog()) {
                    DXLog.logEventChain(DXAtomicEventNode.this.megaName, TextNode.PADDING_TEXT, DXAtomicEventNode.this.megaApi, "异步返回结果 ", JSON.toJSONString(executeResult));
                }
                if (DXConfigCenter.fixMegaThread()) {
                    if (DXThreadUtil.isMainThread()) {
                        dXEventChainCallback.callback(new NextEventInfo("-999", str), DXEventChainResult.createResult(new MegaAbilityFinishResult(executeResult)));
                        return;
                    } else {
                        DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.eventchain.DXAtomicEventNode.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                dXEventChainCallback.callback(new NextEventInfo("-999", str), DXEventChainResult.createResult(new MegaAbilityFinishResult(executeResult)));
                            }
                        });
                        return;
                    }
                }
                dXEventChainCallback.callback(new NextEventInfo("-999", str), DXEventChainResult.createResult(new MegaAbilityFinishResult(executeResult)));
            }
        };
        if (DXABGlobalManager.isOpenEventChainLog()) {
            DXLog.logEventChain("开始执行原子能力 ", this.megaName, " - ", this.megaApi, " params ", JSON.toJSONString(this.params));
        }
        ExecuteResult executeResultCallInnerMega = DXMegaUtil.callInnerMega(this.megaName, dxRuntimeContext, this.megaApi, abilityContext, this.params, iOnCallbackListener);
        if (executeResultCallInnerMega != null) {
            return DXEventChainResult.createResult(new MegaAbilityFinishResult(executeResultCallInnerMega));
        }
        abilityHubAdapter.asyncCall(this.megaName, this.megaApi, abilityContext, this.params, iOnCallbackListener);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msg", (Object) "asyncCall");
        return DXEventChainResult.createResult(new MegaAbilityFinishResult(new FinishResult(jSONObject2)));
    }
}
