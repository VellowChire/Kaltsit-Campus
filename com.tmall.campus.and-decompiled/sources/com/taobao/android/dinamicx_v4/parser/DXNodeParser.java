package com.taobao.android.dinamicx_v4.parser;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx_v4.animation.DXAnimator;
import com.taobao.android.dinamicx_v4.responsive.impl.DXReactiveStateImpl;
import com.taobao.android.dxv4common.exception.DXParserException;
import com.taobao.android.dxv4common.model.animation.DXAnimationModel;
import com.taobao.android.dxv4common.model.command.DXCommandInfo;
import com.taobao.android.dxv4common.model.command.DXExeExprCommandInfo;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.node.IDXDynamicProperty;
import com.taobao.android.dxv4common.model.responsive.IDXStateProtocol;
import com.taobao.android.dxv4common.model.variable.DXDynamicVariable;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.dxv4common.model.variable.annotation.DXAnnotationInfo;
import com.taobao.android.dxv4common.model.variable.result.DXVariableBooleanResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableDoubleResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableFloatResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableIntResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableLongResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableObjectResult;
import com.taobao.android.dxv4common.model.variable.result.DXVariableResult;
import com.taobao.android.dxv4common.util.DXNodeParserUtil;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.dxv4common.v4protocol.IDXNodeParser;
import com.taobao.android.dxv4common.widget.DXConditionalNodeWidgetNodeV4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DXNodeParser implements IDXNodeParser {
    private static final String TAG = "DXParser";

    public void recursiveParseWT(DXWidgetNode dXWidgetNode, int i, DXRenderOptions dXRenderOptions) {
        boolean z;
        if (dXWidgetNode == null || isWidgetNodeGone(dXWidgetNode)) {
            return;
        }
        boolean zNeedParse = needParse(dXWidgetNode);
        dXWidgetNode.beginParser(zNeedParse);
        if (dXWidgetNode.getDXRuntimeContext() != null && dXWidgetNode.needParseAP()) {
            dXWidgetNode.parseAp();
        }
        if (zNeedParse) {
            processProperties(dXWidgetNode);
        }
        processFlag(dXWidgetNode, zNeedParse);
        if (!processConditionalNode(dXWidgetNode)) {
            processRemoteTemplate(dXWidgetNode);
            processOnBeforeChildData(dXWidgetNode, zNeedParse);
        }
        int direction = dXWidgetNode.getDirection();
        for (int i2 = 0; i2 < dXWidgetNode.getChildrenCount(); i2++) {
            DXWidgetNode childAt = dXWidgetNode.getChildAt(i2);
            childAt.getDXRuntimeContext().setParentDirectionSpec(direction);
            if (childAt.isV4Node() && (!((z = dXWidgetNode instanceof DXTemplateWidgetNode)) || (z && ((DXTemplateWidgetNode) dXWidgetNode).get__StorageType() == 1))) {
                childAt.getDxv4Properties().setStateMap(dXWidgetNode.getDxv4Properties().getStateMap());
                childAt.getDxv4Properties().setLogicData(dXWidgetNode.getDxv4Properties().getLogicData());
                childAt.getDxv4Properties().setDxNativeLogicEngine(dXWidgetNode.getDxv4Properties().getDxNativeLogicEngine());
            }
            if (childAt.isRootNode()) {
                if (childAt.getDXRuntimeContext() != null && childAt.getDXRuntimeContext().getDxRenderPipeline() != null) {
                    if (i == 2) {
                        childAt.getDXRuntimeContext().getDxRenderPipeline().parseWTSimpleOnlySync(childAt, childAt.getDXRuntimeContext(), dXRenderOptions);
                    } else {
                        childAt.getDXRuntimeContext().getDxRenderPipeline().parseWTOnlySync(childAt, childAt.getDXRuntimeContext(), dXRenderOptions);
                    }
                }
            } else {
                recursiveParseWT(childAt, i, dXRenderOptions);
            }
        }
        dXWidgetNode.endParser(zNeedParse);
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXNodeParser
    public DXWidgetNode parseWT(DXWidgetNode dXWidgetNode, int i, DXRenderOptions dXRenderOptions) {
        prepare(dXWidgetNode);
        recursiveParseWT(dXWidgetNode, i, dXRenderOptions);
        return dXWidgetNode;
    }

    public void prepare(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getStatInPrivateFlags(131072)) {
            return;
        }
        processVariable(dXWidgetNode);
        processResponsive(dXWidgetNode);
        processAnimation(dXWidgetNode);
        dXWidgetNode.setStatFlag(131072);
    }

    public void processResponsive(DXWidgetNode dXWidgetNode) {
        DXVariableInfo.DXResponsiveInfo dxResponsiveInfo;
        byte responsiveType;
        if (dXWidgetNode == null || dXWidgetNode.getDxv4Properties() == null || dXWidgetNode.getVariableNameMap() == null) {
            return;
        }
        HashMap map = null;
        for (Map.Entry<String, DXVariableInfo> entry : dXWidgetNode.getVariableNameMap().entrySet()) {
            DXVariableInfo value = entry.getValue();
            if (value != null && value.getDxResponsiveInfo() != null && (responsiveType = (dxResponsiveInfo = value.getDxResponsiveInfo()).getResponsiveType()) != 1) {
                if (responsiveType == 2) {
                    DXReactiveStateImpl dXReactiveStateImpl = new DXReactiveStateImpl(value);
                    dXReactiveStateImpl.linkToLocation(dXWidgetNode);
                    dXReactiveStateImpl.addNodeForViewGraph(dXWidgetNode);
                    if (dXReactiveStateImpl.needWriteBack()) {
                        short associatedAnnotationType = dxResponsiveInfo.getAssociatedAnnotationType();
                        if (associatedAnnotationType == 1) {
                            dXReactiveStateImpl.mountDataSource(dXWidgetNode.getDXRuntimeContext().getData());
                        } else if (associatedAnnotationType == 3) {
                            dXReactiveStateImpl.mountDataSource(value);
                        }
                        dXReactiveStateImpl.registerForChangeNotifier(dXWidgetNode.getDxv4Properties().getIdxChangeNotificationProtocol());
                    }
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(entry.getKey(), dXReactiveStateImpl);
                } else if (DinamicXEngine.isDebug()) {
                    throw new DXParserException("不认识的响应式类型" + ((int) dxResponsiveInfo.getResponsiveType()));
                }
            }
        }
        dXWidgetNode.getDxv4Properties().setStateMap(map);
    }

    public void processAnimation(DXWidgetNode dXWidgetNode) {
        List<DXAnimationModel> animationModels;
        List<DXVariableInfo.DXAnimationInfo> dxAnimationInfo;
        DXAnimationModel dXAnimationModel;
        if (dXWidgetNode == null) {
            return;
        }
        DXV4Properties dxv4Properties = dXWidgetNode.getDxv4Properties();
        Map<String, DXVariableInfo> variableNameMap = dXWidgetNode.getVariableNameMap();
        if (dxv4Properties == null || variableNameMap == null || (animationModels = dxv4Properties.getAnimationModels()) == null) {
            return;
        }
        for (Map.Entry<String, DXVariableInfo> entry : variableNameMap.entrySet()) {
            String key = entry.getKey();
            DXVariableInfo value = entry.getValue();
            if (key != null && value != null && (dxAnimationInfo = value.getDxAnimationInfo()) != null && !dxAnimationInfo.isEmpty()) {
                Iterator<DXVariableInfo.DXAnimationInfo> it = dxAnimationInfo.iterator();
                while (it.hasNext()) {
                    int relationAnimationIndex = it.next().getRelationAnimationIndex();
                    if (relationAnimationIndex >= 0 && relationAnimationIndex < animationModels.size() && (dXAnimationModel = animationModels.get(relationAnimationIndex)) != null) {
                        dXAnimationModel.setAnimator(parseAnimationModel(dXWidgetNode, dXAnimationModel));
                    }
                }
            }
        }
    }

    public DXAnimator parseAnimationModel(@NonNull DXWidgetNode dXWidgetNode, @NonNull DXAnimationModel dXAnimationModel) {
        DXAnimator dXAnimator;
        if (dXAnimationModel.getAnimator() != null) {
            dXAnimator = dXAnimationModel.getAnimator();
        } else {
            dXAnimator = new DXAnimator(dXAnimationModel.getAnimationType(), dXAnimationModel.getTargetValueExprIndex(), dXAnimationModel.getAnimationSpecExprIndex());
        }
        if (dXAnimator != null) {
            IDXStateProtocol iDXStateProtocol = dXWidgetNode.getDxv4Properties().getStateMap().get(dXAnimationModel.getRelevanceVariableName());
            if (iDXStateProtocol != null) {
                dXAnimator.upgrade(dXWidgetNode, iDXStateProtocol);
            } else if (DinamicXEngine.isDebug()) {
                throw new DXParserException("动画不存在绑定的响应式变量");
            }
        }
        return dXAnimator;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x019c A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #6 {all -> 0x017e, blocks: (B:88:0x0162, B:90:0x0168, B:93:0x016f, B:95:0x0175, B:98:0x0180, B:100:0x018a, B:101:0x0193, B:102:0x019c), top: B:170:0x0162 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d3 A[Catch: Exception -> 0x01c8, TRY_LEAVE, TryCatch #2 {Exception -> 0x01c8, blocks: (B:106:0x01ac, B:108:0x01b2, B:111:0x01b9, B:113:0x01bf, B:116:0x01ca, B:117:0x01d3), top: B:162:0x01ac }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0202 A[Catch: all -> 0x0200, TRY_LEAVE, TryCatch #0 {all -> 0x0200, blocks: (B:121:0x01ea, B:123:0x01f0, B:126:0x01f7, B:129:0x0202), top: B:158:0x01ea }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x022e A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #5 {all -> 0x022c, blocks: (B:133:0x0217, B:135:0x021d, B:138:0x0224, B:141:0x022e), top: B:168:0x0217 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x025a A[Catch: all -> 0x0258, TRY_LEAVE, TryCatch #1 {all -> 0x0258, blocks: (B:145:0x0243, B:147:0x0249, B:150:0x0250, B:153:0x025a), top: B:160:0x0243 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084 A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #8 {Exception -> 0x0082, blocks: (B:31:0x006c, B:33:0x0072, B:36:0x0079, B:39:0x0084), top: B:174:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7 A[Catch: Exception -> 0x00b5, TRY_LEAVE, TryCatch #4 {Exception -> 0x00b5, blocks: (B:43:0x009b, B:45:0x00a1, B:48:0x00a8, B:50:0x00b0, B:53:0x00b7), top: B:166:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8 A[Catch: Exception -> 0x00e6, TRY_LEAVE, TryCatch #3 {Exception -> 0x00e6, blocks: (B:57:0x00ce, B:59:0x00d4, B:62:0x00db, B:64:0x00e1, B:67:0x00e8), top: B:164:0x00ce }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processProperties(DXWidgetNode dXWidgetNode) {
        DXLongSparseArray<IDXDynamicProperty> dynamicPropertyMap = dXWidgetNode.getDxv4Properties().getDynamicPropertyMap();
        if (dynamicPropertyMap == null) {
            return;
        }
        int size = dynamicPropertyMap.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = dynamicPropertyMap.keyAt(i);
            IDXDynamicProperty iDXDynamicPropertyValueAt = dynamicPropertyMap.valueAt(i);
            DXExpressionVar dXExpressionVarExeExprDynamicProperty = exeExprDynamicProperty(dXWidgetNode, iDXDynamicPropertyValueAt);
            short propertyType = iDXDynamicPropertyValueAt.getPropertyType();
            if (propertyType != 1) {
                if (propertyType != 2) {
                    if (propertyType != 4) {
                        if (propertyType != 8) {
                            if (propertyType != 16) {
                                if (propertyType != 32) {
                                    if (propertyType != 128) {
                                        if (propertyType != 256) {
                                            if (propertyType != 1024) {
                                                if (DinamicXEngine.isDebug()) {
                                                    throw new DXParserException("不支持的数据类型: " + ((int) iDXDynamicPropertyValueAt.getPropertyType()));
                                                }
                                            } else if (dXExpressionVarExeExprDynamicProperty != null) {
                                                try {
                                                    if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isJavaObject()) {
                                                        dXWidgetNode.setObjAttribute(jKeyAt, dXWidgetNode.getDefaultValueForObjectAttr(jKeyAt));
                                                    } else {
                                                        dXWidgetNode.setObjAttribute(jKeyAt, dXExpressionVarExeExprDynamicProperty.getJavaObject());
                                                    }
                                                } catch (Exception e) {
                                                    dXWidgetNode.setObjAttribute(jKeyAt, dXWidgetNode.getDefaultValueForObjectAttr(jKeyAt));
                                                    DXExceptionUtil.printStackV4(e);
                                                }
                                            }
                                        } else if (dXExpressionVarExeExprDynamicProperty != null) {
                                            try {
                                                if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isMap()) {
                                                    dXWidgetNode.setMapAttribute(jKeyAt, dXWidgetNode.getDefaultValueForMapAttr(jKeyAt));
                                                } else {
                                                    JSONObject map = dXExpressionVarExeExprDynamicProperty.getMap();
                                                    if (map instanceof JSONObject) {
                                                        dXWidgetNode.setMapAttribute(jKeyAt, map);
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                dXWidgetNode.setMapAttribute(jKeyAt, dXWidgetNode.getDefaultValueForMapAttr(jKeyAt));
                                                DXExceptionUtil.printStackV4(e2);
                                            }
                                        }
                                    } else if (dXExpressionVarExeExprDynamicProperty != null) {
                                        try {
                                            if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isArray()) {
                                                dXWidgetNode.setListAttribute(jKeyAt, dXWidgetNode.getDefaultValueForListAttr(jKeyAt));
                                            } else {
                                                JSONArray array = dXExpressionVarExeExprDynamicProperty.getArray();
                                                if (array != null) {
                                                    dXWidgetNode.setListAttribute(jKeyAt, array);
                                                }
                                            }
                                        } catch (Exception e3) {
                                            dXWidgetNode.setListAttribute(jKeyAt, dXWidgetNode.getDefaultValueForListAttr(jKeyAt));
                                            DXExceptionUtil.printStackV4(e3);
                                        }
                                    }
                                } else if (dXExpressionVarExeExprDynamicProperty != null) {
                                    try {
                                        if (!dXExpressionVarExeExprDynamicProperty.isNullOrUndefined()) {
                                            float fConvertToDouble = (float) dXExpressionVarExeExprDynamicProperty.convertToDouble();
                                            if (DXHashConstant.DX_VIEW_WIDTH != jKeyAt && DXHashConstant.DX_VIEW_HEIGHT != jKeyAt) {
                                                dXWidgetNode.setIntAttribute(jKeyAt, DXScreenTool.ap2px(dXWidgetNode.getEngine(), dXWidgetNode.getDXRuntimeContext().getContext(), fConvertToDouble));
                                            } else if (fConvertToDouble < 0.0f) {
                                                dXWidgetNode.setIntAttribute(jKeyAt, (int) fConvertToDouble);
                                            } else {
                                                dXWidgetNode.setIntAttribute(jKeyAt, DXScreenTool.ap2px(dXWidgetNode.getEngine(), dXWidgetNode.getDXRuntimeContext().getContext(), fConvertToDouble));
                                            }
                                        }
                                    } catch (Exception e4) {
                                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                        DXExceptionUtil.printStackV4(e4);
                                    }
                                }
                            } else if (dXExpressionVarExeExprDynamicProperty != null) {
                                try {
                                    if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isString()) {
                                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                    } else if (dXExpressionVarExeExprDynamicProperty.getString() == null) {
                                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                    } else {
                                        String string = dXExpressionVarExeExprDynamicProperty.getString();
                                        if (!TextUtils.isEmpty(string)) {
                                            dXWidgetNode.setIntAttribute(jKeyAt, Color.parseColor(string));
                                        } else {
                                            dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                        }
                                    }
                                } catch (Throwable th) {
                                    DXExceptionUtil.printStackV4(th);
                                }
                            }
                        } else if (dXExpressionVarExeExprDynamicProperty != null) {
                            try {
                                if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isString()) {
                                    dXWidgetNode.setStringAttribute(jKeyAt, dXWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                } else if (dXExpressionVarExeExprDynamicProperty.getString() != null) {
                                    dXWidgetNode.setStringAttribute(jKeyAt, dXExpressionVarExeExprDynamicProperty.getString());
                                } else {
                                    dXWidgetNode.setStringAttribute(jKeyAt, dXWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                }
                            } catch (Exception e5) {
                                dXWidgetNode.setStringAttribute(jKeyAt, dXWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                DXExceptionUtil.printStackV4(e5);
                            }
                        }
                    } else if (dXExpressionVarExeExprDynamicProperty != null) {
                        try {
                            if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isDouble()) {
                                dXWidgetNode.setDoubleAttribute(jKeyAt, dXWidgetNode.getDefaultValueForDoubleAttr(jKeyAt));
                            } else {
                                dXWidgetNode.setDoubleAttribute(jKeyAt, dXExpressionVarExeExprDynamicProperty.getDouble());
                            }
                        } catch (Throwable th2) {
                            dXWidgetNode.setDoubleAttribute(jKeyAt, dXWidgetNode.getDefaultValueForDoubleAttr(jKeyAt));
                            DXExceptionUtil.printStackV4(th2);
                        }
                    }
                } else if (dXExpressionVarExeExprDynamicProperty != null) {
                    try {
                        if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isInt()) {
                            dXWidgetNode.setLongAttribute(jKeyAt, dXWidgetNode.getDefaultValueForLongAttr(jKeyAt));
                        } else {
                            dXWidgetNode.setLongAttribute(jKeyAt, dXExpressionVarExeExprDynamicProperty.getLong());
                        }
                    } catch (Throwable th3) {
                        dXWidgetNode.setLongAttribute(jKeyAt, dXWidgetNode.getDefaultValueForLongAttr(jKeyAt));
                        DXExceptionUtil.printStackV4(th3);
                    }
                }
            } else if (dXExpressionVarExeExprDynamicProperty != null) {
                try {
                    if (dXExpressionVarExeExprDynamicProperty.isNullOrUndefined() || !dXExpressionVarExeExprDynamicProperty.isInt()) {
                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                    } else {
                        dXWidgetNode.setIntAttribute(jKeyAt, dXExpressionVarExeExprDynamicProperty.getInt());
                    }
                } catch (Throwable th4) {
                    dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                    DXExceptionUtil.printStackV4(th4);
                }
            }
            processDynamicProperty(null, iDXDynamicPropertyValueAt, dXWidgetNode, jKeyAt);
        }
    }

    public void processDynamicProperty(DXWidgetNode dXWidgetNode, IDXDynamicProperty iDXDynamicProperty, DXWidgetNode dXWidgetNode2, long j) {
        Map<String, IDXStateProtocol> stateMap;
        if (iDXDynamicProperty.getRelationResponsiveName() == null || iDXDynamicProperty.getRelationResponsiveName().size() == 0 || (stateMap = dXWidgetNode2.getDxv4Properties().getStateMap()) == null) {
            return;
        }
        for (String str : iDXDynamicProperty.getRelationResponsiveName()) {
            IDXStateProtocol iDXStateProtocol = stateMap.get(str);
            if (iDXStateProtocol == null) {
                if (DinamicXEngine.isDebug()) {
                    throw new DXParserException(str + " stateProtocol == null ");
                }
            } else {
                iDXStateProtocol.addProperty(dXWidgetNode2, j);
            }
        }
    }

    public void processFlag(DXWidgetNode dXWidgetNode, boolean z) {
        if (z) {
            dXWidgetNode.setStatFlag(4);
        }
        dXWidgetNode.unsetStatFlag(1);
        dXWidgetNode.setStatFlag(2);
    }

    public boolean processConditionalNode(DXWidgetNode dXWidgetNode) {
        if (!(dXWidgetNode instanceof DXConditionalNodeWidgetNodeV4) || dXWidgetNode.getChildrenCount() != 2) {
            return false;
        }
        DXConditionalNodeWidgetNodeV4 dXConditionalNodeWidgetNodeV4 = (DXConditionalNodeWidgetNodeV4) dXWidgetNode;
        if (dXConditionalNodeWidgetNodeV4.isPropertyIf()) {
            dXConditionalNodeWidgetNodeV4.setFalseChildren(dXConditionalNodeWidgetNodeV4.removeChildAt(1));
        } else {
            dXConditionalNodeWidgetNodeV4.setTrueChildren(dXConditionalNodeWidgetNodeV4.removeChildAt(0));
        }
        return true;
    }

    public void processRemoteTemplate(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            if (DXConfigCenter.isDinamicNodeParserOnProcessRemoteTemplte()) {
                ((DXTemplateWidgetNode) dXWidgetNode).onProcessRemoteTemplate(1);
            } else {
                ((DXTemplateWidgetNode) dXWidgetNode).onProcessRemoteTemplate(0);
            }
        }
    }

    public void processOnBeforeChildData(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode.getDXRuntimeContext() == null || !dXWidgetNode.getDXRuntimeContext().isRefreshPart()) {
            dXWidgetNode.setStatFlag(4096);
            dXWidgetNode.beforeBindChildData();
            return;
        }
        if (z) {
            if (dXWidgetNode.getStatInPrivateFlags(524288)) {
                if ((dXWidgetNode instanceof DXLayout) && ((DXLayout) dXWidgetNode).isDataSizeChange()) {
                    dXWidgetNode.beforeBindChildData();
                }
                dXWidgetNode.setStatFlag(4096);
                dXWidgetNode.unsetStatFlag(524288);
                return;
            }
            if (dXWidgetNode.getStatInPrivateFlags(4096)) {
                return;
            }
            dXWidgetNode.setStatFlag(4096);
            dXWidgetNode.beforeBindChildData();
        }
    }

    public boolean needParse(DXWidgetNode dXWidgetNode) {
        DXRuntimeContext dXRuntimeContext = dXWidgetNode.getDXRuntimeContext();
        if (dXRuntimeContext != null && dXRuntimeContext.isRefreshPart()) {
            if (dXWidgetNode.getDxv4Properties() == null || dXWidgetNode.getDxv4Properties().getDynamicPropertyMap() == null || !dXWidgetNode.getStatInPrivateFlags(1) || dXWidgetNode.getStatInPrivateFlags(2)) {
                return false;
            }
        } else if (dXWidgetNode.getDxv4Properties() == null || dXWidgetNode.getDxv4Properties().getDynamicPropertyMap() == null) {
            return false;
        }
        return true;
    }

    public boolean isWidgetNodeGone(DXWidgetNode dXWidgetNode) {
        IDXDynamicProperty iDXDynamicProperty;
        DXExpressionVar dXExpressionVar;
        if (dXWidgetNode.getDxv4Properties() == null || dXWidgetNode.getDxv4Properties().getDynamicPropertyMap() == null || (iDXDynamicProperty = dXWidgetNode.getDxv4Properties().getDynamicPropertyMap().get(DXHashConstant.DX_VIEW_VISIBILITY)) == null) {
            return dXWidgetNode.getVisibility() == 2;
        }
        IDXExpressionEngine idxExpressionEngine = dXWidgetNode.getDXRuntimeContext().getEngineContext().getEngine().getIdxExpressionEngine();
        if (idxExpressionEngine != null) {
            IDXExpressionEngine.EngineResult engineResultRun = idxExpressionEngine.run(dXWidgetNode.getDXRuntimeContext(), iDXDynamicProperty.getExprIndex(), DXGlobalCenter.getIdxv4Protocol().getIdxVariableProvider(), null);
            if (engineResultRun.success && (dXExpressionVar = engineResultRun.result) != null) {
                dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXExpressionVar.getInt());
            }
        }
        DXExpressionVar dXExpressionVarExeExprDynamicProperty = exeExprDynamicProperty(dXWidgetNode, iDXDynamicProperty);
        if (dXExpressionVarExeExprDynamicProperty != null && dXExpressionVarExeExprDynamicProperty.isInt()) {
            dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXExpressionVarExeExprDynamicProperty.getInt());
        }
        return dXWidgetNode.getVisibility() == 2;
    }

    public DXExpressionVar exeExprDynamicProperty(DXWidgetNode dXWidgetNode, IDXDynamicProperty iDXDynamicProperty) {
        IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = exeExprWithIndex(dXWidgetNode, iDXDynamicProperty.getExprIndex());
        if (engineResultExeExprWithIndex == null || !engineResultExeExprWithIndex.success) {
            return null;
        }
        return engineResultExeExprWithIndex.result;
    }

    public IDXExpressionEngine.EngineResult exeExprWithIndex(DXWidgetNode dXWidgetNode, int i) {
        return DXNodeParserUtil.exeExprWithIndex(dXWidgetNode, i);
    }

    public void processVariable(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getDxv4Properties() == null) {
            return;
        }
        DXWidgetNode parentWidget = dXWidgetNode.getParentWidget();
        if ((parentWidget instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) parentWidget).get__StorageType() == 1) {
            dXWidgetNode.getDxv4Properties().setVariableNameMap(parentWidget.queryRootWidgetNode().getVariableNameMap());
            return;
        }
        Map<String, DXVariableInfo> variableNameMap = dXWidgetNode.getVariableNameMap();
        if (variableNameMap == null) {
            return;
        }
        for (Map.Entry<String, DXVariableInfo> entry : variableNameMap.entrySet()) {
            if (entry != null) {
                DXVariableInfo value = entry.getValue();
                boolean zProcessVariableAnnotation = processVariableAnnotation(dXWidgetNode, value);
                byte variableKind = value.getVariableKind();
                if (!zProcessVariableAnnotation && variableKind == 2) {
                    IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = exeExprWithIndex(dXWidgetNode, ((DXDynamicVariable) value).getValueExprIndex());
                    if (engineResultExeExprWithIndex != null && engineResultExeExprWithIndex.success) {
                        DXVariableResult dXVariableResultChangeExprResultToDXVariableResult = changeExprResultToDXVariableResult(value, engineResultExeExprWithIndex.result);
                        if (dXVariableResultChangeExprResultToDXVariableResult != null) {
                            value.setVariableResult(dXVariableResultChangeExprResultToDXVariableResult);
                        } else {
                            value.setVariableResult(new DXVariableObjectResult(null, value.getVariableValueType()));
                        }
                    } else {
                        value.setVariableResult(new DXVariableObjectResult(null, value.getVariableValueType()));
                    }
                }
            }
        }
        processVariableInitCommand(dXWidgetNode, dXWidgetNode.getDxv4Properties().getDxCommandInfoList());
    }

    public void processVariableInitCommand(DXWidgetNode dXWidgetNode, List<DXCommandInfo> list) {
        if (list == null) {
            return;
        }
        for (DXCommandInfo dXCommandInfo : list) {
            if (dXCommandInfo != null) {
                if (dXCommandInfo.getCommandType() == 1) {
                    exeExprWithIndex(dXWidgetNode, ((DXExeExprCommandInfo) dXCommandInfo).getExprIndex());
                } else {
                    throw new DXParserException("processVariableInitCommand 不认识的command类型： " + ((int) dXCommandInfo.getCommandType()));
                }
            }
        }
    }

    public DXVariableResult changeExprResultToDXVariableResult(DXVariableInfo dXVariableInfo, DXExpressionVar dXExpressionVar) {
        if (dXExpressionVar == null) {
            return null;
        }
        switch (dXVariableInfo.getVariableValueType()) {
            case 0:
                return new DXVariableObjectResult(dXExpressionVar.getValue(), (short) 0);
            case 1:
                return new DXVariableIntResult((int) dXExpressionVar.convertToInt());
            case 2:
                return new DXVariableLongResult(dXExpressionVar.convertToInt());
            case 3:
                return new DXVariableDoubleResult(dXExpressionVar.convertToDouble());
            case 4:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 4);
                }
                return new DXVariableObjectResult(dXExpressionVar.convertToString(), (short) 4);
            case 5:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 4);
                }
                return new DXVariableObjectResult(dXExpressionVar.convertToString(), (short) 4);
            case 6:
            case 7:
            case 14:
            default:
                throw new DXParserException("不认识的 类型" + ((int) dXVariableInfo.getVariableValueType()));
            case 8:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 8);
                }
                return new DXVariableObjectResult(dXExpressionVar.convertToList(), (short) 8);
            case 9:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 9);
                }
                return new DXVariableObjectResult(dXExpressionVar.convertToMap(), (short) 9);
            case 10:
                return new DXVariableObjectResult(dXExpressionVar.getValue(), (short) 10);
            case 11:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 11);
                }
                return new DXVariableIntResult((int) dXExpressionVar.convertToInt());
            case 12:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 12);
                }
                return new DXVariableLongResult(dXExpressionVar.convertToInt());
            case 13:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 13);
                }
                return new DXVariableDoubleResult(dXExpressionVar.convertToDouble());
            case 15:
                return new DXVariableBooleanResult(dXExpressionVar.convertToBool());
            case 16:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 16);
                }
                return new DXVariableBooleanResult(dXExpressionVar.convertToBool());
            case 17:
                return new DXVariableFloatResult(dXExpressionVar.convertToFloat());
            case 18:
                if (dXExpressionVar.isNull()) {
                    return new DXVariableObjectResult(null, (short) 18);
                }
                return new DXVariableFloatResult(dXExpressionVar.convertToFloat());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005f, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean processVariableAnnotation(DXWidgetNode dXWidgetNode, DXVariableInfo dXVariableInfo) {
        DXExpressionVar dXExpressionVar;
        DXVariableResult dXVariableResultChangeExprResultToDXVariableResult;
        List<DXAnnotationInfo> dxAnnotationInfoList = dXVariableInfo.getDxAnnotationInfoList();
        if (dxAnnotationInfoList == null) {
            return false;
        }
        Iterator<DXAnnotationInfo> it = dxAnnotationInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DXAnnotationInfo next = it.next();
            if (next != null) {
                short annotationType = next.getAnnotationType();
                if (annotationType == 1) {
                    IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = exeExprWithIndex(dXWidgetNode, next.getAnnotationValueIndex());
                    if (engineResultExeExprWithIndex != null && engineResultExeExprWithIndex.success && (dXExpressionVar = engineResultExeExprWithIndex.result) != null && dXExpressionVar.getType() > 1 && (dXVariableResultChangeExprResultToDXVariableResult = changeExprResultToDXVariableResult(dXVariableInfo, dXExpressionVar)) != null && (!(dXVariableResultChangeExprResultToDXVariableResult instanceof DXVariableObjectResult) || dXVariableResultChangeExprResultToDXVariableResult.getValue() != null)) {
                        dXVariableInfo.setVariableResult(dXVariableResultChangeExprResultToDXVariableResult);
                        return true;
                    }
                } else if (annotationType == 3) {
                    return getStorageResult(dXWidgetNode, next.getAnnotationKeyPath()) != null;
                }
            }
        }
    }

    public DXVariableInfo getStorageResult(DXWidgetNode dXWidgetNode, String str) {
        DinamicXEngine engine;
        if (dXWidgetNode == null || (engine = dXWidgetNode.getDXRuntimeContext().getEngineContext().getEngine()) == null) {
            return null;
        }
        return engine.getEngineStorage().getValue(str);
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXNodeParser
    public IDXNodeParser create() {
        return new DXNodeParser();
    }
}
