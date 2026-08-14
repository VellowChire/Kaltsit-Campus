package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXRemoteChildTemplateManager;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXTemplateManager;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXJSONObjectForVM;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.loader.binary.DXSlotLoaderUtil;
import com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateWidgetNode extends DXLinearLayoutWidgetNode {
    public static final long DXTEMPLATE_ASPECTRATIO = 7594222789952419722L;
    public static final long DXTEMPLATE_BINDSLOT = 1454898352104842311L;
    public static final long DXTEMPLATE_CELLTYPE = 1744786664651967082L;
    public static final long DXTEMPLATE_COLSPAN = 4730601489860228727L;
    public static final long DXTEMPLATE_HASPARAMS = -1664973152736847703L;
    public static final long DXTEMPLATE_HASSLOT = 4914428794176997221L;
    public static final long DXTEMPLATE_HEADER = 9346574058106415L;
    public static final long DXTEMPLATE_IF = 795925;
    public static final int DXTEMPLATE_IF_FALSE = 0;
    public static final int DXTEMPLATE_IF_TRUE = 1;
    public static final long DXTEMPLATE_I_F = 754805;
    public static final long DXTEMPLATE_NAME = 36442092789L;
    public static final long DXTEMPLATE_NEEDRESETSTICKYHEIGHT_ANDROID = -714078668611843156L;
    public static final long DXTEMPLATE_ONSTICKYCHANGE = 2228800223520853672L;
    public static final long DXTEMPLATE_REUSEIDENTIFIER = 7681326167334452278L;
    public static final long DXTEMPLATE_SLOTID = 10150200245776565L;
    public static final long DXTEMPLATE_STICKY = 10152462037879005L;
    public static final long DXTEMPLATE_STICKYOFFSET = 2669229465858660874L;
    public static final int DXTEMPLATE_STICKY_FALSE = 0;
    public static final int DXTEMPLATE_STICKY_TRUE = 1;
    public static final long DXTEMPLATE_TEMPLATE = -2672413305820574652L;
    public static final long DXTEMPLATE_UNIQUEID = 7055731275164326220L;
    public static final long DXTEMPLATE_URL = 528128262;
    public static final long DXTEMPLATE_VERSION = 5435381891761953165L;
    public static final long DXTEMPLATE__SLOTINFOLIST = 7864077457524918358L;
    public static final long DXTEMPLATE__TEMPLATEDATA = 324196793780517186L;
    public static final long DXTEMPLATE__TEMPLATEDATAV4 = -1939491623719046706L;
    public static final long DXTEMPLATE___STORAGETYPE = -4416109363904538046L;
    public static final int STORAGE_TYPE_RESULT_TYPE_CONSTANT_DESCRIPTION = 2;
    public static final int STORAGE_TYPE_RESULT_TYPE_DYNAMIC_DESCRIPTION = 3;
    public static final int STORAGE_TYPE_RESULT_TYPE_INLINE = 1;
    private static DXRemoteChildTemplateManager dxRemoteChildTemplateManager = new DXRemoteChildTemplateManager();
    private int __StorageType;
    private JSONArray _slotInfoList;
    private JSONObject _templateData;
    private boolean appearing;
    private String bindSlot;
    private String celltype;
    private int colspan;
    private Object data;
    int dataIndex;
    private int hasParams;
    private boolean hasProcessContainsSlotIdTemplate;
    private boolean hasSlot;
    private boolean header;
    private String name;
    private boolean needResetStickyHeight_Android;
    private List<String> parsedKey;
    private JSONObject parsedTemplateData;
    private String reuseIdentifier;
    private String slotId;
    private JSONObject slotInfoJObj;
    private FalcoContainerSpan span;
    private int sticky;
    private int stickyOffset;
    private String uniqueId;
    private String url;
    private String version;
    private int attrIf = 1;
    private double aspectRatio = 0.0d;

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 6;
    }

    public void setData(Object obj) {
    }

    public DXTemplateWidgetNode() {
        this.disableFlatten = true;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXTemplateWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXTemplateWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        super.onBeforeBindChildData();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXTemplateWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode;
        this.celltype = dXTemplateWidgetNode.celltype;
        this.colspan = dXTemplateWidgetNode.colspan;
        this.attrIf = dXTemplateWidgetNode.attrIf;
        this.name = dXTemplateWidgetNode.name;
        this.sticky = dXTemplateWidgetNode.sticky;
        this.stickyOffset = dXTemplateWidgetNode.stickyOffset;
        this.url = dXTemplateWidgetNode.url;
        this.version = dXTemplateWidgetNode.version;
        this.__StorageType = dXTemplateWidgetNode.__StorageType;
        this.span = dXTemplateWidgetNode.span;
        this._templateData = dXTemplateWidgetNode._templateData;
        this.parsedTemplateData = dXTemplateWidgetNode.parsedTemplateData;
        this.parsedKey = dXTemplateWidgetNode.parsedKey;
        this.bindSlot = dXTemplateWidgetNode.bindSlot;
        this.hasParams = dXTemplateWidgetNode.hasParams;
        this.hasSlot = dXTemplateWidgetNode.hasSlot;
        this.slotId = dXTemplateWidgetNode.slotId;
        this._slotInfoList = dXTemplateWidgetNode._slotInfoList;
        this.slotInfoJObj = dXTemplateWidgetNode.slotInfoJObj;
        this.hasProcessContainsSlotIdTemplate = dXTemplateWidgetNode.hasProcessContainsSlotIdTemplate;
        this.reuseIdentifier = dXTemplateWidgetNode.reuseIdentifier;
        this.dataIndex = dXTemplateWidgetNode.dataIndex;
        this.needResetStickyHeight_Android = dXTemplateWidgetNode.needResetStickyHeight_Android;
        this.aspectRatio = dXTemplateWidgetNode.aspectRatio;
        this.uniqueId = dXTemplateWidgetNode.uniqueId;
        this.header = dXTemplateWidgetNode.header;
    }

    public double getAspectRatio() {
        return this.aspectRatio;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return super.onCreateView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXRootView rootView;
        DXNestedScrollerView dxNestedScrollerView;
        super.onRenderView(context, view);
        if (getDXRuntimeContext() == null || (rootView = getDXRuntimeContext().getRootView()) == null || (dxNestedScrollerView = rootView.getDxNestedScrollerView(getDXRuntimeContext())) == null) {
            return;
        }
        if (isSticky()) {
            dxNestedScrollerView.setStickyHeight(getMeasuredHeight() + this.stickyOffset, DXScreenConfig.isFoldDevice() && this.dXRuntimeContext.isRefreshPart());
        } else if (this.needResetStickyHeight_Android) {
            dxNestedScrollerView.resetStickyHeight();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext, boolean z) {
        Object subData;
        int subdataIndex;
        if (dXRuntimeContext == null) {
            return;
        }
        if (z) {
            subData = this.dXRuntimeContext.getSubData();
            subdataIndex = this.dXRuntimeContext.getSubdataIndex();
        } else {
            subData = null;
            subdataIndex = 0;
        }
        DXRuntimeContext dXRuntimeContext2 = this.dXRuntimeContext;
        if (dXRuntimeContext2 != dXRuntimeContext) {
            Map<String, DXExprVar> env = dXRuntimeContext2.getEnv();
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(this);
            this.dXRuntimeContext = dXRuntimeContextCloneWithWidgetNode;
            dXRuntimeContextCloneWithWidgetNode.setEnv(env);
            if (z) {
                this.dXRuntimeContext.setSubData(subData);
                this.dXRuntimeContext.setSubdataIndex(subdataIndex);
            }
        }
        DXWidgetNode childAt = getChildAt(0);
        if (childAt != null && childAt.getDXRuntimeContext() != null) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode2 = childAt.getDXRuntimeContext().cloneWithWidgetNode(childAt);
            dXRuntimeContextCloneWithWidgetNode2.bindBase(dXRuntimeContext);
            if (dXRuntimeContextCloneWithWidgetNode2.getRootView() == null || dXRuntimeContextCloneWithWidgetNode2.getRootView() != dXRuntimeContext.getRootView()) {
                dXRuntimeContextCloneWithWidgetNode2.setRootView(dXRuntimeContext.getRootView());
            }
            if (subData instanceof JSONObject) {
                dXRuntimeContextCloneWithWidgetNode2.setData((JSONObject) subData);
            } else if (dXRuntimeContext.supportDataProxy() && (dXRuntimeContext.getSubData() instanceof Object)) {
                DXJSONObjectForVM dXJSONObjectForVM = new DXJSONObjectForVM();
                dXJSONObjectForVM.setData(dXRuntimeContext.getSubData());
                dXRuntimeContextCloneWithWidgetNode2.setData(dXJSONObjectForVM);
                setData(dXJSONObjectForVM);
            }
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            dXTemplateItem.name = this.name;
            dXTemplateItem.version = Long.parseLong(this.version);
            dXRuntimeContextCloneWithWidgetNode2.setDxTemplateItem(dXTemplateItem);
            childAt.bindRuntimeContext(dXRuntimeContextCloneWithWidgetNode2, z);
            return;
        }
        DXLog.m78477e("DinamicX", "template deepCopyChildNode child or child runtimeContext is null!!!");
    }

    public DXWidgetNode deepCopyChildNode(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode childAt;
        DXWidgetNode dXWidgetNode = (DXWidgetNode) shallowClone(dXRuntimeContext, true);
        dXWidgetNode.setSourceWidget(getSourceWidget());
        DXLayoutUtil.bindCopiedWidgetAutoId(dXWidgetNode);
        if (!isRemote() && (childAt = getChildAt(0)) != null && childAt.getDXRuntimeContext() != null) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = childAt.getDXRuntimeContext().cloneWithWidgetNode(childAt);
            if (dXRuntimeContext.getSubData() instanceof JSONObject) {
                dXRuntimeContextCloneWithWidgetNode.setData((JSONObject) dXRuntimeContext.getSubData());
            } else if (dXRuntimeContext.supportDataProxy() && (dXRuntimeContext.getSubData() instanceof Object)) {
                DXJSONObjectForVM dXJSONObjectForVM = new DXJSONObjectForVM();
                dXJSONObjectForVM.setData(dXRuntimeContext.getSubData());
                dXRuntimeContextCloneWithWidgetNode.setData(dXJSONObjectForVM);
                setData(dXJSONObjectForVM);
            }
            if (dXRuntimeContextCloneWithWidgetNode.getSubData() == null) {
                dXRuntimeContextCloneWithWidgetNode.setSubData(dXRuntimeContext.getSubData());
            }
            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(dXRuntimeContext.getSubdataIndex());
            dXWidgetNode.addChild(DXLayoutUtil.deepCopyChildNodeWithNeedCloneParentContext(childAt, dXRuntimeContextCloneWithWidgetNode, false), false);
        }
        return dXWidgetNode;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public Object shallowClone(@NonNull DXRuntimeContext dXRuntimeContext, boolean z) {
        DXWidgetNode dXWidgetNodeBuild = build(null);
        if (dXWidgetNodeBuild == null) {
            return null;
        }
        if (dXRuntimeContext != null) {
            dXWidgetNodeBuild.dXRuntimeContext = dXRuntimeContext.cloneWithWidgetNode(dXWidgetNodeBuild);
        }
        dXWidgetNodeBuild.onClone(this, z);
        return dXWidgetNodeBuild;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void updateRefreshType(int i) {
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext != null) {
            dXRuntimeContext.setRefreshType(i);
        }
        if (getChildrenCount() > 0) {
            Iterator<DXWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXTEMPLATE_CELLTYPE) {
            this.celltype = str;
            return;
        }
        if (j == DXTEMPLATE_NAME) {
            this.name = str;
            return;
        }
        if (j == 528128262) {
            this.url = str;
            return;
        }
        if (j == DXTEMPLATE_VERSION) {
            this.version = str;
            return;
        }
        if (j == DXTEMPLATE_BINDSLOT) {
            this.bindSlot = str;
            return;
        }
        if (j == DXTEMPLATE_SLOTID) {
            this.slotId = str;
            return;
        }
        if (j == DXTEMPLATE_REUSEIDENTIFIER) {
            this.reuseIdentifier = str;
            return;
        }
        if (j == DXTEMPLATE_UNIQUEID) {
            this.uniqueId = str;
            return;
        }
        if (j != DXTEMPLATE__TEMPLATEDATAV4) {
            super.onSetStringAttribute(j, str);
        } else if (str == null) {
            onSetMapAttribute(DXTEMPLATE__TEMPLATEDATA, null);
        } else {
            onSetMapAttribute(DXTEMPLATE__TEMPLATEDATA, JSON.parseObject(str));
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (j == DXTEMPLATE__SLOTINFOLIST) {
            this._slotInfoList = jSONArray;
            this.slotInfoJObj = DXSlotLoaderUtil.transformArrayToMap(jSONArray);
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode deepClone(DXRuntimeContext dXRuntimeContext) {
        return deepCloneTemplate(dXRuntimeContext, false);
    }

    public DXWidgetNode deepCloneTemplate(DXRuntimeContext dXRuntimeContext, boolean z) {
        DXWidgetNode dXWidgetNode = (DXWidgetNode) shallowClone(dXRuntimeContext, true);
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(this);
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        dXTemplateItem.name = this.name;
        try {
            if (!TextUtils.isEmpty(this.version)) {
                dXTemplateItem.version = Long.valueOf(this.version).longValue();
            }
        } catch (NumberFormatException e) {
            DXExceptionUtil.printStack(e);
        }
        dXTemplateItem.templateUrl = this.url;
        if (isV4Node() && getChildrenCount() > 0 && get__StorageType() == 2) {
            DXWidgetNode childAt = getChildAt(0);
            if (childAt != null) {
                DXTemplatePackageInfo dXTemplatePackageInfo = new DXTemplatePackageInfo();
                dXTemplatePackageInfo.mainFilePath = childAt.getDXRuntimeContext().getDxTemplateItem().packageInfo.mainFilePath;
                dXTemplatePackageInfo.subFilePathDict = childAt.getDXRuntimeContext().getDxTemplateItem().packageInfo.subFilePathDict;
                dXTemplateItem.packageInfo = dXTemplatePackageInfo;
                DinamicXEngine.isDebug();
            }
        } else if (dXRuntimeContext.getDxTemplateItem() != null && dXRuntimeContext.getDxTemplateItem().packageInfo != null) {
            DXTemplatePackageInfo dXTemplatePackageInfo2 = new DXTemplatePackageInfo();
            dXTemplatePackageInfo2.mainFilePath = dXRuntimeContext.getDxTemplateItem().packageInfo.mainFilePath;
            dXTemplatePackageInfo2.subFilePathDict = dXRuntimeContext.getDxTemplateItem().packageInfo.subFilePathDict;
            dXTemplateItem.packageInfo = dXTemplatePackageInfo2;
            DinamicXEngine.isDebug();
        }
        dXRuntimeContextCloneWithWidgetNode.setDxTemplateItem(dXTemplateItem);
        if (this.children != null) {
            dXWidgetNode.children = new ArrayList();
            for (int i = 0; i < this.children.size(); i++) {
                if (z) {
                    dXWidgetNode.addChild(this.children.get(i).deepCloneForEmbed(dXRuntimeContextCloneWithWidgetNode), false);
                } else {
                    dXWidgetNode.addChild(this.children.get(i).deepClone(dXRuntimeContextCloneWithWidgetNode), false);
                }
            }
        }
        return dXWidgetNode;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode deepCloneForEmbed(DXRuntimeContext dXRuntimeContext) {
        return deepCloneTemplate(dXRuntimeContext, true);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXTEMPLATE___STORAGETYPE) {
            DXLog.m78471d("onSetIntAttribute");
            this.__StorageType = i;
            return;
        }
        if (j == 4730601489860228727L) {
            this.colspan = i;
            return;
        }
        if (j == 795925 || j == 754805) {
            this.attrIf = i;
            return;
        }
        if (j == DXTEMPLATE_STICKY) {
            this.sticky = i;
            return;
        }
        if (j == DXTEMPLATE_STICKYOFFSET) {
            this.stickyOffset = i;
            return;
        }
        if (j == DXTEMPLATE_HASPARAMS) {
            this.hasParams = i;
            return;
        }
        if (j == DXTEMPLATE_HASSLOT) {
            this.hasSlot = i == 1;
            return;
        }
        if (j == DXTEMPLATE_NEEDRESETSTICKYHEIGHT_ANDROID) {
            this.needResetStickyHeight_Android = i == 1;
        } else if (j == DXTEMPLATE_HEADER) {
            this.header = i == 1;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public int getAttrIf() {
        return this.attrIf;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        if (j == DXTEMPLATE__TEMPLATEDATA) {
            processTemplateData(jSONObject);
        } else {
            super.onSetMapAttribute(j, jSONObject);
        }
    }

    private void processTemplateData(JSONObject jSONObject) {
        this.parsedTemplateData = null;
        this.parsedKey = null;
        if (jSONObject == null) {
            return;
        }
        this._templateData = jSONObject;
    }

    public void triggerOnStickyChange(int i, boolean z) {
        DXEvent dXEvent = new DXEvent(2228800223520853672L);
        HashMap map = new HashMap();
        map.put("index", DXExprVar.ofInt(i));
        map.put(AtomString.ATOM_EXT_sticky, DXExprVar.ofBool(z));
        dXEvent.setArgs(map);
        postEvent(dXEvent);
    }

    public final void onProcessRemoteTemplate(int i) {
        try {
            if (isRemote() && getChildrenCount() <= 0) {
                if (!TextUtils.isEmpty(this.slotId)) {
                    processContainsSlotIdTemplate();
                }
                removeAllChild();
                DXTemplateItem dXTemplateItem = new DXTemplateItem();
                dXTemplateItem.name = getName();
                if (!TextUtils.isEmpty(getVersion())) {
                    dXTemplateItem.version = Long.parseLong(getVersion());
                }
                dXTemplateItem.templateUrl = getUrl();
                DXRemoteChildTemplateManager dXRemoteChildTemplateManager = getDXRemoteChildTemplateManager();
                if (dXRemoteChildTemplateManager == null) {
                    return;
                }
                DXTemplateManager templateManger = dXRemoteChildTemplateManager.getTemplateManger(getDXRuntimeContext());
                if (templateManger == null) {
                    DXRemoteLog.remoteLoge("dxRemoteChildTemplateManager.getTemplateManger(getDXRuntimeContext()) == null");
                }
                DXTemplateItem dXTemplateItemFetchTemplateItem = dXRemoteChildTemplateManager.fetchTemplateItem(templateManger, dXTemplateItem);
                if (dXRemoteChildTemplateManager.isTemplateExist(dXTemplateItemFetchTemplateItem, dXTemplateItem)) {
                    DXWidgetNode dXWidgetNodeCreateExpandWtSync = dXRemoteChildTemplateManager.createExpandWtSync(dXTemplateItemFetchTemplateItem, getDXRuntimeContext(), templateManger, i);
                    if (dXWidgetNodeCreateExpandWtSync != null) {
                        addChild(dXWidgetNodeCreateExpandWtSync, false);
                        return;
                    }
                    DXRemoteLog.remoteLoge("同步获取模版失败" + dXTemplateItem.getIdentifier());
                    return;
                }
                if (dXTemplateItemFetchTemplateItem != null) {
                    DXWidgetNode dXWidgetNodeCreateExpandWtSync2 = dXRemoteChildTemplateManager.createExpandWtSync(dXTemplateItemFetchTemplateItem, getDXRuntimeContext(), templateManger, i);
                    if (dXWidgetNodeCreateExpandWtSync2 != null) {
                        addChild(dXWidgetNodeCreateExpandWtSync2, false);
                    } else {
                        DXRemoteLog.remoteLoge("同步获取模版失败" + dXTemplateItem.getIdentifier());
                    }
                }
                DXEngineConfig config = getDXRuntimeContext().getEngineContext().getConfig();
                if (config != null && config.getRemoteTemplateDownloadNotificationType() != 1) {
                    dXRemoteChildTemplateManager.loadRemoteTemplate(dXTemplateItem, getDXRuntimeContext(), this, templateManger, i);
                    return;
                }
                dXRemoteChildTemplateManager.downLoadRemoteTemplate(dXTemplateItem, getDXRuntimeContext(), this, templateManger);
            }
        } catch (Throwable th) {
            if (DinamicXEngine.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    public void processContainsSlotIdTemplate() {
        if (this.hasProcessContainsSlotIdTemplate && DinamicXEngine.isDebug()) {
            DXLog.m78473e("hasProcessContainsSlotIdTemplate: " + getTemplateInfo());
        }
        JSONObject jSONObjectProcessSlotInfo = processSlotInfo(this);
        if (jSONObjectProcessSlotInfo != null) {
            this.name = DXSlotLoaderUtil.evaluateValue(getDXRuntimeContext(), "name", jSONObjectProcessSlotInfo);
            this.version = DXSlotLoaderUtil.evaluateValue(getDXRuntimeContext(), "version", jSONObjectProcessSlotInfo);
            this.url = DXSlotLoaderUtil.evaluateValue(getDXRuntimeContext(), "url", jSONObjectProcessSlotInfo);
            this._templateData = jSONObjectProcessSlotInfo;
        }
        this.hasProcessContainsSlotIdTemplate = true;
    }

    private JSONObject processSlotInfo(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode != null) {
            DXWidgetNode dXWidgetNode2 = dXWidgetNodeQueryRootWidgetNode.parentWidget;
            if (dXWidgetNode2 instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode2;
                JSONObject jSONObject = dXTemplateWidgetNode.slotInfoJObj;
                if (jSONObject != null) {
                    String name = getDXRuntimeContext().getDxTemplateItem().getName();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(name);
                    if (jSONObject2 == null) {
                        DXRemoteLog.remoteLoge("对应的父节点 " + name + "找不到slot信息");
                        return null;
                    }
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(this.slotId);
                    if (jSONObject3 == null) {
                        DXRemoteLog.remoteLoge("对应的slotId " + this.slotId + " 找不到slot信息");
                    }
                    DXLog.m78471d("找到slot信息" + JSON.toJSONString(jSONObject3));
                    return jSONObject3;
                }
                return processSlotInfo(dXTemplateWidgetNode);
            }
        }
        DXLog.m78473e("坑位 " + this.slotId + " 发生错误 找不到slot信息");
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeginParser(boolean z) {
        this.parsedTemplateData = null;
        this.parsedKey = null;
    }

    public boolean isSticky() {
        return this.sticky == 1;
    }

    public String getCelltype() {
        return this.celltype;
    }

    public boolean isFullSpan() {
        return this.colspan > 1 || isSticky();
    }

    public int get__StorageType() {
        return this.__StorageType;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVersion() {
        return this.version;
    }

    public int getStickyOffset() {
        return this.stickyOffset;
    }

    private DXRemoteChildTemplateManager getDXRemoteChildTemplateManager() {
        DXTemplateItem dxTemplateItem;
        if (DXConfigCenter.optimiseTemplateManager()) {
            return dxRemoteChildTemplateManager;
        }
        if (getDXRuntimeContext() == null || getDXRuntimeContext().getEngineContext() == null || getDXRuntimeContext().getEngineContext().getEngine() == null) {
            return null;
        }
        DinamicXEngine engine = getDXRuntimeContext().getEngineContext().getEngine();
        DXRootView rootView = getDXRuntimeContext().getRootView();
        if (rootView == null || (dxTemplateItem = rootView.getDxTemplateItem()) == null) {
            return null;
        }
        DXRemoteChildTemplateManager dXRemoteChildTemplateManager = engine.getDxRemoteChildTemplateManagerMap().get(dxTemplateItem.getIdentifier());
        if (dXRemoteChildTemplateManager != null) {
            return dXRemoteChildTemplateManager;
        }
        DXRemoteChildTemplateManager dXRemoteChildTemplateManager2 = new DXRemoteChildTemplateManager();
        engine.getDxRemoteChildTemplateManagerMap().put(dxTemplateItem.getIdentifier(), dXRemoteChildTemplateManager2);
        return dXRemoteChildTemplateManager2;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setDoubleAttribute(long j, double d) {
        if (7594222789952419722L == j) {
            this.aspectRatio = d;
        } else {
            super.setDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void processUserId() {
        if (TextUtils.isEmpty(this.userId)) {
            return;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if ((dXWidgetNodeQueryRootWidgetNode instanceof DXLayout) || (dXWidgetNodeQueryRootWidgetNode instanceof DXV3WrapperLayout)) {
            Map<String, WeakReference<DXWidgetNode>> dxUserIdMap = dXWidgetNodeQueryRootWidgetNode.getDxUserIdMap();
            WeakReference<DXWidgetNode> weakReference = dxUserIdMap.get(this.userId);
            if (weakReference != null) {
                DXWidgetNode dXWidgetNode = weakReference.get();
                if (dXWidgetNode == null || !(getParentWidget() instanceof DXAbsContainerBaseLayout)) {
                    return;
                }
                DXAbsContainerBaseLayout dXAbsContainerBaseLayout = (DXAbsContainerBaseLayout) getParentWidget();
                if (dXAbsContainerBaseLayout.getItemWidgetNodes() == null || dXAbsContainerBaseLayout.getItemWidgetNodes().indexOf(dXWidgetNode) == -1) {
                    dxUserIdMap.put(this.userId, new WeakReference<>(this));
                    return;
                }
                return;
            }
            dxUserIdMap.put(this.userId, new WeakReference<>(this));
        }
    }

    public boolean isRemote() {
        return this.__StorageType == 3;
    }

    public FalcoContainerSpan getSpan() {
        return this.span;
    }

    public void setSpan(FalcoContainerSpan falcoContainerSpan) {
        this.span = falcoContainerSpan;
    }

    public JSONObject get_templateData() {
        return this._templateData;
    }

    public JSONObject getParsedTemplateData() {
        return this.parsedTemplateData;
    }

    public void setParsedTemplateData(JSONObject jSONObject) {
        this.parsedTemplateData = jSONObject;
    }

    public List<String> getParsedKey() {
        return this.parsedKey;
    }

    public void setParsedKey(List<String> list) {
        this.parsedKey = list;
    }

    public String getTemplateInfo() {
        return this.name + "_" + this.version;
    }

    public boolean getHasSlot() {
        return this.hasSlot;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public String getReuseIdentifier() {
        return this.reuseIdentifier;
    }

    public void setDataIndex(int i) {
        this.dataIndex = i;
    }

    public boolean isKeepInRecyclerLru() {
        return isSticky() || this.appearing;
    }

    public void setAppearing(boolean z) {
        this.appearing = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == 795925 || j == 754805) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXTemplateWidgetNode.class;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public boolean isHeader() {
        return this.header;
    }
}
