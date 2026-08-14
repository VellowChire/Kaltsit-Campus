package com.taobao.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.eventchain.DXEventChainExpressionSourceContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.widget.DXOriginTreeProperty;
import com.taobao.android.dinamicx.widget.DXV3VariableInfo;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dxcommon.IDXRuntimeContext;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import com.taobao.android.dxv4common.v4protocol.IDXAttrProxy;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXRuntimeContext implements Cloneable, IDXRuntimeContext {
    public static final int REFRESH_ALL = 0;
    public static final int REFRESH_PART = 1;
    public static final int REFRESH_PART_FROM_WINDOW_CHANGED = 2;
    protected String cacheIdentify;
    private WeakReference<JSONObject> dataWRef;
    DXButterContext dxButterContext;
    protected DXError dxError;
    DXTemplateItem dxTemplateItem;
    private Map<String, DXExprVar> env;
    private DXEventChainExpressionSourceContext eventChainExpressionSourceContext;
    int instanceId;
    int refreshType;
    DXRuntimeContextBase runtimeContextBase;
    protected String subCacheIdentify;
    protected Object subData;
    protected int subdataIndex;
    DXV3VariableInfo subdataVariableInfo;
    protected DXWidgetNode widgetNode;
    private int parentDirectionSpec = 0;
    private int viewPagerIndex = -1;
    private int vpHash = -1;

    public static class DXButterContext {
        JSONObject data;
        DXError dxError;
        DXTemplateItem templateItem;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXRefreshType {
    }

    public DXRuntimeContext(@NonNull DXEngineContext dXEngineContext) {
    }

    public void setDxError(DXError dXError) {
        this.dxError = dXError;
    }

    public DXRuntimeContext cloneWithWidgetNode(DXWidgetNode dXWidgetNode) {
        DXRuntimeContext dXRuntimeContext = new DXRuntimeContext(getEngineContext());
        dXRuntimeContext.runtimeContextBase = this.runtimeContextBase;
        dXRuntimeContext.dxButterContext = this.dxButterContext;
        dXRuntimeContext.widgetNode = dXWidgetNode;
        dXRuntimeContext.dataWRef = this.dataWRef;
        dXRuntimeContext.subData = this.subData;
        dXRuntimeContext.subdataIndex = this.subdataIndex;
        dXRuntimeContext.dxError = this.dxError;
        dXRuntimeContext.setParentDirectionSpec(this.parentDirectionSpec);
        dXRuntimeContext.refreshType = this.refreshType;
        dXRuntimeContext.instanceId = this.instanceId;
        dXRuntimeContext.env = this.env;
        dXRuntimeContext.viewPagerIndex = this.viewPagerIndex;
        dXRuntimeContext.dxTemplateItem = this.dxTemplateItem;
        dXRuntimeContext.vpHash = this.vpHash;
        dXRuntimeContext.subdataVariableInfo = this.subdataVariableInfo;
        return dXRuntimeContext;
    }

    @Deprecated
    public Object getDxUserContext() {
        return this.runtimeContextBase.dxUserContext;
    }

    public DXUserContext getUserContext() {
        return this.runtimeContextBase.userContext;
    }

    public DXTemplateItem getDxTemplateItem() {
        DXButterContext dXButterContext = this.dxButterContext;
        if (dXButterContext != null) {
            return dXButterContext.templateItem;
        }
        return this.dxTemplateItem;
    }

    public DXWidgetNode getWidgetNode() {
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null) {
            return null;
        }
        if (!dXWidgetNode.isFlatten()) {
            return this.widgetNode;
        }
        return this.widgetNode.getReferenceNode();
    }

    private DXWidgetNode getFlatten() {
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null) {
            return null;
        }
        if (dXWidgetNode.isFlatten()) {
            return this.widgetNode;
        }
        return this.widgetNode.getReferenceNode();
    }

    public JSONObject getData() {
        DXButterContext dXButterContext = this.dxButterContext;
        if (dXButterContext != null) {
            return dXButterContext.data;
        }
        WeakReference<JSONObject> weakReference = this.dataWRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Object getSubData() {
        return this.subData;
    }

    public void setData(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.dataWRef = new WeakReference<>(jSONObject);
        }
    }

    public Map<String, DXExprVar> getEnv() {
        return this.env;
    }

    public int getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(int i) {
        this.instanceId = i;
    }

    public void setEnv(Map<String, DXExprVar> map) {
        this.env = map;
    }

    public void setSubdataIndex(int i) {
        this.subdataIndex = i;
    }

    public void setSubData(Object obj) {
        this.subData = obj;
    }

    public int getSubdataIndex() {
        return this.subdataIndex;
    }

    public DXLongSparseArray<IDXBuilderWidgetNode> getWidgetNodeMap() {
        return this.runtimeContextBase.widgetNodeMap;
    }

    public DXLongSparseArray<IDXEventHandler> getEventHandlerMap() {
        WeakReference<DXLongSparseArray<IDXEventHandler>> weakReference = this.runtimeContextBase.eventHandlerMapWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public DXLongSparseArray<IDXDataParser> getParserMap() {
        return this.runtimeContextBase.parserMap;
    }

    public void setWidgetNode(DXWidgetNode dXWidgetNode) {
        this.widgetNode = dXWidgetNode;
    }

    @NonNull
    public Context getContext() {
        WeakReference<Context> weakReference = this.runtimeContextBase.contextWeakReference;
        if (weakReference != null && weakReference.get() != null) {
            return this.runtimeContextBase.contextWeakReference.get();
        }
        return DinamicXEngine.getApplicationContext();
    }

    public DXError getDxError() {
        DXButterContext dXButterContext = this.dxButterContext;
        if (dXButterContext != null) {
            return dXButterContext.dxError;
        }
        return this.dxError;
    }

    public boolean hasError() {
        DXError dXError;
        List<DXError.DXErrorInfo> list;
        DXButterContext dXButterContext = this.dxButterContext;
        if (dXButterContext != null) {
            dXError = dXButterContext.dxError;
        } else {
            dXError = this.dxError;
        }
        return (dXError == null || (list = dXError.dxErrorInfoList) == null || list.size() <= 0) ? false : true;
    }

    public FalcoContainerSpan getOpenTracerSpan() {
        return this.runtimeContextBase.openTracerSpan;
    }

    public void setOpenTracerSpan(FalcoContainerSpan falcoContainerSpan) {
        this.runtimeContextBase.openTracerSpan = falcoContainerSpan;
    }

    public DXNotificationCenter getDxNotificationCenter() {
        WeakReference<DXNotificationCenter> weakReference = this.runtimeContextBase.dxNotificationCenterWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public IDXEventHandler getEventHandlerWithId(long j) {
        WeakReference<DXLongSparseArray<IDXEventHandler>> weakReference = this.runtimeContextBase.eventHandlerMapWeakReference;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.runtimeContextBase.eventHandlerMapWeakReference.get().get(j);
    }

    public DXControlEventCenter getDxControlEventCenter() {
        WeakReference<DXControlEventCenter> weakReference = this.runtimeContextBase.dxControlEventCenterWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public DXRenderPipeline getDxRenderPipeline() {
        WeakReference<DXRenderPipeline> weakReference = this.runtimeContextBase.dxRenderPipelineWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public DXButterV35RenderPipeline getDxButterV35RenderPipeline() {
        WeakReference<DXButterV35RenderPipeline> weakReference = this.runtimeContextBase.dxButterV35RenderPipelineWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public DXRootView getRootView() {
        WeakReference<DXRootView> weakReference = this.runtimeContextBase.rootViewWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setRootView(DXRootView dXRootView) {
        DXRuntimeContextBase dXRuntimeContextBase = this.runtimeContextBase;
        if (dXRuntimeContextBase == null) {
            return;
        }
        dXRuntimeContextBase.rootViewWeakReference = new WeakReference<>(dXRootView);
    }

    public String getIdentify() {
        if (getDxTemplateItem() != null && getData() != null) {
            return getDxTemplateItem().name + "_" + getDxTemplateItem().version + "_" + System.identityHashCode(getData()) + "w:" + getRootWidthSpec() + "h:" + getRootHeightSpec();
        }
        return "";
    }

    public String getCacheIdentify() {
        if (TextUtils.isEmpty(this.cacheIdentify) && getDxTemplateItem() != null && getData() != null) {
            this.cacheIdentify = getDxTemplateItem().name + "_" + getDxTemplateItem().version + "_" + System.identityHashCode(getData()) + "w:" + getRootWidthSpec() + "h:" + getRootHeightSpec();
        }
        return this.cacheIdentify;
    }

    public String getCacheIdentifyWithSubData() {
        if (TextUtils.isEmpty(this.subCacheIdentify) && getDxTemplateItem() != null && getSubData() != null) {
            this.subCacheIdentify = getDxTemplateItem().name + "_" + getDxTemplateItem().version + "_" + System.identityHashCode(getSubData()) + "w:" + getRootWidthSpec() + "h:" + getRootHeightSpec();
        }
        return this.subCacheIdentify;
    }

    public View getNativeView() {
        DXWidgetNode dXWidgetNode = this.widgetNode;
        if (dXWidgetNode == null) {
            return null;
        }
        if (this.dxButterContext != null) {
            return dXWidgetNode.getNativeView();
        }
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            DXWidgetNode dXWidgetNode2 = this.widgetNode;
            if (dXWidgetNode2 == null || dXWidgetNode2.getFlattenNode() == null) {
                return null;
            }
            return this.widgetNode.getFlattenNode().getView();
        }
        DXWidgetNode flatten = getFlatten();
        if (flatten == null || flatten.getWRView() == null) {
            return null;
        }
        return flatten.getWRView().get();
    }

    public int getParentDirectionSpec() {
        return this.parentDirectionSpec;
    }

    public void setParentDirectionSpec(int i) {
        this.parentDirectionSpec = i;
    }

    public int getRenderType() {
        return this.runtimeContextBase.renderType;
    }

    public void setDxRenderPipeline(WeakReference<DXRenderPipeline> weakReference) {
        this.runtimeContextBase.dxRenderPipelineWeakReference = weakReference;
    }

    public void setContext(Context context) {
        this.runtimeContextBase.contextWeakReference = new WeakReference<>(context);
    }

    public void setDXButterV35RenderPipeline(DXButterV35RenderPipeline dXButterV35RenderPipeline) {
        this.runtimeContextBase.dxButterV35RenderPipelineWeakReference = new WeakReference<>(dXButterV35RenderPipeline);
    }

    public int getRootWidthSpec() {
        int i = this.runtimeContextBase.rootWidthSpec;
        return i == 0 ? DXScreenTool.getDefaultWidthSpec() : i;
    }

    public int getRootHeightSpec() {
        int i = this.runtimeContextBase.rootHeightSpec;
        return i == 0 ? DXScreenTool.getDefaultHeightSpec() : i;
    }

    public void updateRootHeightSpec(int i) {
        this.runtimeContextBase.rootHeightSpec = i;
    }

    public void updateRootWidthSpec(int i) {
        this.runtimeContextBase.rootWidthSpec = i;
    }

    public String getBizType() {
        return this.runtimeContextBase.bizType;
    }

    public DXEngineConfig getConfig() {
        if (getEngineContext() == null) {
            return null;
        }
        return getEngineContext().getConfig();
    }

    public DXEngineContext getEngineContext() {
        return this.runtimeContextBase.engineContext;
    }

    public DinamicXEngine getEngine() {
        DXEngineContext engineContext = getEngineContext();
        if (engineContext == null) {
            return null;
        }
        return engineContext.getEngine();
    }

    public DXEventChainExpressionSourceContext getEventChainExpressionSourceContext() {
        return this.eventChainExpressionSourceContext;
    }

    public void setEventChainExpressionSourceContext(DXEventChainExpressionSourceContext dXEventChainExpressionSourceContext) {
        this.eventChainExpressionSourceContext = dXEventChainExpressionSourceContext;
    }

    public void setDxTemplateItem(DXTemplateItem dXTemplateItem) {
        this.dxTemplateItem = dXTemplateItem;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isEnableButter(String str) {
        if (!getDxTemplateItem().isEnableButter(str)) {
            return false;
        }
        if (getRootView() instanceof DXButterRootView) {
            return true;
        }
        DXRemoteLog.remoteLoge("开关不一致，createview 阶段关闭，renderTemplate 阶段开启" + getTemplateId());
        return false;
    }

    public int getRefreshType() {
        return this.refreshType;
    }

    public void setRefreshType(int i) {
        this.refreshType = i;
    }

    public boolean isRefreshPart() {
        int i = this.refreshType;
        return i == 1 || i == 2;
    }

    public boolean isRefreshByWindowChanged() {
        return this.refreshType == 2;
    }

    public boolean isOpenNewFastReturnLogic() {
        if (getEngineContext() == null || getEngineContext().getConfig() == null || !getEngineContext().getConfig().isOpenNewFastReturnLogic()) {
            return getWidgetNode() != null && getWidgetNode().isOpenNewFastReturnLogic();
        }
        return true;
    }

    public DXWidgetNode getRealRootExpandWidget() {
        if (getRootView() == null) {
            return null;
        }
        return getRootView().getExpandWidgetNode();
    }

    public DXRuntimeContext putPerformTrackerData(String str, String str2) {
        DXRuntimeContextBase dXRuntimeContextBase = this.runtimeContextBase;
        if (dXRuntimeContextBase.dxPerformTrackerData == null) {
            dXRuntimeContextBase.dxPerformTrackerData = new ConcurrentHashMap();
        }
        this.runtimeContextBase.dxPerformTrackerData.put(str, str2);
        return this;
    }

    public Map<String, String> getDxPerformTrackerData() {
        return this.runtimeContextBase.dxPerformTrackerData;
    }

    public String getTemplateId() {
        DXTemplateItem dXTemplateItem;
        DXButterContext dXButterContext = this.dxButterContext;
        if (dXButterContext != null) {
            dXTemplateItem = dXButterContext.templateItem;
        } else {
            dXTemplateItem = this.dxTemplateItem;
        }
        if (dXTemplateItem == null) {
            return "tplNUll";
        }
        return dXTemplateItem.getIdentifier();
    }

    public IDXDataProxy getDataProxy() {
        if (getEngineContext() == null) {
            return null;
        }
        return getEngineContext().getIdxDataProxy();
    }

    public IDXAttrProxy getIdxAttrProxy() {
        if (getEngineContext() == null) {
            return null;
        }
        return getEngineContext().getIdxAttrProxy();
    }

    public boolean supportDataProxy() {
        return getDataProxy() != null;
    }

    public int getViewRecycleStrategy() {
        if (getConfig() == null) {
            return 0;
        }
        return getConfig().getViewRecycleStrategy();
    }

    public void setViewPagerIndex(int i) {
        this.viewPagerIndex = i;
    }

    public void setVpHash(int i) {
        this.vpHash = i;
    }

    public int getViewPagerIndex() {
        return this.viewPagerIndex;
    }

    public int getVpHash() {
        return this.vpHash;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String getWidgetMapInfo() {
        if (this.runtimeContextBase.widgetNodeMap == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.runtimeContextBase.widgetNodeMap.size(); i++) {
            jSONObject.put(String.valueOf(this.runtimeContextBase.widgetNodeMap.keyAt(i)), (Object) this.runtimeContextBase.widgetNodeMap.valueAt(i).getClass().getName());
        }
        return jSONObject.toJSONString();
    }

    public DXRuntimeContextBase getRuntimeContextBase() {
        return this.runtimeContextBase;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void bindBase(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null) {
            return;
        }
        this.runtimeContextBase = dXRuntimeContext.runtimeContextBase;
    }

    public DXV3VariableInfo getSubdataVariableInfo() {
        return this.subdataVariableInfo;
    }

    public void setSubdataVariableInfo(DXV3VariableInfo dXV3VariableInfo) {
        this.subdataVariableInfo = dXV3VariableInfo;
    }

    public SparseArray<byte[]> getExprBytes() {
        DXOriginTreeProperty dxOriginTreeProperty = this.widgetNode.getDxOriginTreeProperty();
        if (dxOriginTreeProperty != null) {
            return dxOriginTreeProperty.getExprGroupArray();
        }
        return null;
    }

    public SparseArray<String> getConstantStringMap() {
        DXOriginTreeProperty dxOriginTreeProperty = this.widgetNode.getDxOriginTreeProperty();
        if (dxOriginTreeProperty != null) {
            return dxOriginTreeProperty.getConstantContent();
        }
        return null;
    }

    public DXFuncModel getFuncModelById(int i) {
        DXOriginTreeProperty dxOriginTreeProperty = this.widgetNode.getDxOriginTreeProperty();
        if (dxOriginTreeProperty == null || dxOriginTreeProperty.getFuncModels() == null) {
            return null;
        }
        return dxOriginTreeProperty.getFuncModels().get(i);
    }
}
