package com.taobao.android.dinamicx;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.parser.DXDataUtil;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dxv4common.v4protocol.IDXNodeParser;
import com.taobao.android.preview.DXExprRecorder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXWidgetNodeParser {
    IDXNodeParser v4NodeParser;

    public DXWidgetNodeParser() {
        this.v4NodeParser = null;
        if (DXGlobalCenter.getIdxv4Protocol() == null || DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser() == null) {
            return;
        }
        this.v4NodeParser = DXGlobalCenter.getIdxv4Protocol().getIdxNodeParser().create();
    }

    public void parseInMeasure(DXWidgetNode dXWidgetNode) {
        dXWidgetNode.setStatFlag(1024);
        if (!isWidgetNodeGone(dXWidgetNode) && parseWidgetNode(dXWidgetNode)) {
            int direction = dXWidgetNode.getDirection();
            for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
                DXWidgetNode childAt = dXWidgetNode.getChildAt(i);
                childAt.getDXRuntimeContext().setParentDirectionSpec(direction);
                parseInMeasure(childAt);
            }
        }
    }

    public DXWidgetNode parseWT(DXWidgetNode dXWidgetNode, DXRenderOptions dXRenderOptions) {
        try {
            recursiveParseWT(dXWidgetNode, dXRenderOptions);
            return dXWidgetNode;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            if (dXWidgetNode == null || dXWidgetNode.getDXRuntimeContext() == null) {
                return null;
            }
            dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_WIDGETNODE_PARSE_WT_EXCEPTION));
            return null;
        }
    }

    public void parseWidgetNodeAttrOnly(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || isWidgetNodeGone(dXWidgetNode)) {
            return;
        }
        dXWidgetNode.beginParser(true);
        parseAttrsInWidgetNodeIfNecessary(dXWidgetNode);
        if (z) {
            setParsedFlag(dXWidgetNode, true);
        }
        dXWidgetNode.onEndParser(true);
    }

    private void recursiveParseWT(DXWidgetNode dXWidgetNode, DXRenderOptions dXRenderOptions) {
        try {
            try {
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.beginSection(dXWidgetNode.getClass().getSimpleName() + " simpleparser id: " + dXWidgetNode.getUserId());
                }
                dXWidgetNode.beginParser(true);
                dXWidgetNode.unsetStatFlag(1024);
                if (!isWidgetNodeGone(dXWidgetNode)) {
                    if (dXWidgetNode.getDXRuntimeContext().isRefreshPart() && dXWidgetNode.needParseAP()) {
                        dXWidgetNode.setStatFlag(4);
                    }
                    boolean widgetNode = parseWidgetNode(dXWidgetNode);
                    int direction = dXWidgetNode.getDirection();
                    for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
                        DXWidgetNode childAt = dXWidgetNode.getChildAt(i);
                        childAt.getDXRuntimeContext().setParentDirectionSpec(direction);
                        if (childAt.isV4Node() && childAt.isRootNode()) {
                            this.v4NodeParser.parseWT(childAt, 2, dXRenderOptions);
                        } else {
                            recursiveParseWT(childAt, dXRenderOptions);
                        }
                    }
                    setParsedFlag(dXWidgetNode, widgetNode);
                    dXWidgetNode.endParser(true);
                    if (DXTraceUtil.isParserTraceEnableSwicth()) {
                        DXTraceUtil.endSection();
                        return;
                    }
                    return;
                }
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.endSection();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            if (DXTraceUtil.isParserTraceEnableSwicth()) {
                DXTraceUtil.endSection();
            }
            throw th;
        }
    }

    private void setParsedFlag(DXWidgetNode dXWidgetNode, boolean z) {
        dXWidgetNode.unsetStatFlag(1);
        dXWidgetNode.setStatFlag(32768);
        if (z) {
            dXWidgetNode.setStatFlag(4);
        }
    }

    private boolean parseWidgetNode(DXWidgetNode dXWidgetNode) {
        boolean attrsInWidgetNodeIfNecessary = false;
        if (dXWidgetNode.getStatInPrivateFlags(1024)) {
            if (dXWidgetNode.getLayoutWidth() == 0 || dXWidgetNode.getLayoutHeight() == 0) {
                parseAttrsInWidgetNode(dXWidgetNode);
                dXWidgetNode.setStatFlag(2);
            }
            if (dXWidgetNode.getLayoutWidth() != -2 && dXWidgetNode.getLayoutHeight() != -2) {
                return false;
            }
        }
        if (DXConfigCenter.fixSimpleParseBug()) {
            if (dXWidgetNode.getDXRuntimeContext() == null || !dXWidgetNode.getDXRuntimeContext().isRefreshPart() || dXWidgetNode.getStatInPrivateFlags(4) || dXWidgetNode.getStatInPrivateFlags(1) || dXWidgetNode.getStatInPrivateFlags(16384)) {
                attrsInWidgetNodeIfNecessary = parseAttrsInWidgetNodeIfNecessary(dXWidgetNode);
            }
        } else {
            if (dXWidgetNode.getDXRuntimeContext() != null && DXConfigCenter.enableFixPartRefresh(dXWidgetNode.getDXRuntimeContext().getRuntimeContextBase().bizType) && dXWidgetNode.getDXRuntimeContext().isRefreshPart() && !dXWidgetNode.getStatInPrivateFlags(4) && !dXWidgetNode.getStatInPrivateFlags(1) && !dXWidgetNode.getStatInPrivateFlags(16384)) {
                return false;
            }
            parseAttrsInWidgetNodeIfNecessary(dXWidgetNode);
            attrsInWidgetNodeIfNecessary = true;
        }
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            ((DXTemplateWidgetNode) dXWidgetNode).onProcessRemoteTemplate(1);
        }
        if (dXWidgetNode.getStatInPrivateFlags(524288)) {
            if ((dXWidgetNode instanceof DXLayout) && ((DXLayout) dXWidgetNode).isDataSizeChange()) {
                dXWidgetNode.beforeBindChildData();
            }
            dXWidgetNode.setStatFlag(4096);
            dXWidgetNode.unsetStatFlag(524288);
        } else if (!dXWidgetNode.getStatInPrivateFlags(4096)) {
            dXWidgetNode.setStatFlag(4096);
            if (DXConfigCenter.getFixVPRefreshBug() || dXWidgetNode.getChildrenCount() > 0) {
                dXWidgetNode.beforeBindChildData();
            }
        }
        return attrsInWidgetNodeIfNecessary;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f5, code lost:
    
        r13.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new com.taobao.android.dinamicx.DXError.DXErrorInfo(com.taobao.android.dinamicx.monitor.DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", com.taobao.android.dinamicx.DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isWidgetNodeGone(DXWidgetNode dXWidgetNode) {
        Object objEvaluate;
        DXRuntimeContext dXRuntimeContext;
        if (dXWidgetNode.getVisibility() == 2 && dXWidgetNode.getDataParsersExprNode() != null && dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY) == null) {
            return true;
        }
        if (dXWidgetNode.getDataParsersExprNode() == null) {
            return false;
        }
        if (!dXWidgetNode.getStatInPrivateFlags(2048)) {
            if (dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY) != null) {
                DXExprNode dXExprNode = dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY);
                Object obj = null;
                try {
                    dXRuntimeContext = dXWidgetNode.getDXRuntimeContext();
                    DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNode, null, dXRuntimeContext);
                    objEvaluate = dXExprNode.evaluate(null, dXWidgetNode.getDXRuntimeContext());
                } catch (Exception e) {
                    e = e;
                }
                try {
                    DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(dXExprNode, null, dXRuntimeContext);
                } catch (Exception e2) {
                    e = e2;
                    obj = objEvaluate;
                    if (DinamicXEngine.isDebug()) {
                        e.printStackTrace();
                    }
                    dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                    objEvaluate = obj;
                }
                try {
                    if (objEvaluate instanceof String) {
                        String strValueOf = String.valueOf(objEvaluate);
                        if (dXWidgetNode.getEnumMap() != null && dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY) != null && dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(strValueOf) != null) {
                            dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(strValueOf).intValue());
                        } else {
                            dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                        }
                    } else {
                        dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                    }
                } catch (Exception e3) {
                    if (DinamicXEngine.isDebug()) {
                        e3.printStackTrace();
                        dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                    } else {
                        dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                    }
                }
            }
            dXWidgetNode.setStatFlag(2048);
        }
        return dXWidgetNode.getVisibility() == 2;
    }

    private boolean parseAttrsInWidgetNodeIfNecessary(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getDXRuntimeContext().isRefreshPart() && dXWidgetNode.needParseAP()) {
            dXWidgetNode.parseAp();
        }
        if (dXWidgetNode.getStatInPrivateFlags(2) && !dXWidgetNode.getStatInPrivateFlags(1)) {
            return false;
        }
        parseAttrsInWidgetNode(dXWidgetNode);
        dXWidgetNode.setStatFlag(2);
        return true;
    }

    private void parseAttrsInWidgetNode(DXWidgetNode dXWidgetNode) {
        Object obj;
        DXRuntimeContext dXRuntimeContext;
        int defaultValueForIntAttr;
        Object objEvaluate;
        if (dXWidgetNode.getDataParsersExprNode() == null) {
            return;
        }
        DXRuntimeContext dXRuntimeContext2 = dXWidgetNode.getDXRuntimeContext();
        int i = 0;
        while (i < dXWidgetNode.getDataParsersExprNode().size()) {
            long jKeyAt = dXWidgetNode.getDataParsersExprNode().keyAt(i);
            if (jKeyAt == DXHashConstant.DX_VIEW_VISIBILITY) {
                dXRuntimeContext = dXRuntimeContext2;
            } else {
                DXExprNode dXExprNodeValueAt = dXWidgetNode.getDataParsersExprNode().valueAt(i);
                Object obj2 = null;
                try {
                    DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNodeValueAt, null, dXRuntimeContext2);
                    objEvaluate = dXExprNodeValueAt.evaluate(null, dXWidgetNode.getDXRuntimeContext());
                } catch (Exception e) {
                    e = e;
                }
                try {
                    DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(dXExprNodeValueAt, null, dXRuntimeContext2);
                    obj = objEvaluate;
                } catch (Exception e2) {
                    e = e2;
                    obj2 = objEvaluate;
                    if (DinamicXEngine.isDebug()) {
                        e.printStackTrace();
                    }
                    dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                    obj = obj2;
                }
                short dataType = dXExprNodeValueAt.getDataType();
                if (dataType == 96) {
                    parseNumType(dXRuntimeContext2.getContext(), dXWidgetNode, jKeyAt, obj);
                } else if (dataType == 608) {
                    String strValueOf = String.valueOf(obj);
                    if (dXWidgetNode.getEnumMap() != null && dXWidgetNode.getEnumMap().get(jKeyAt) != null && dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf) != null) {
                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf).intValue());
                    } else {
                        parseNumType(dXRuntimeContext2.getContext(), dXWidgetNode, jKeyAt, obj);
                    }
                } else {
                    boolean z = obj != null;
                    if (dataType != 1) {
                        if (dataType != 2) {
                            if (dataType != 4) {
                                if (dataType != 8) {
                                    if (dataType == 16) {
                                        if (z) {
                                            try {
                                                defaultValueForIntAttr = Color.parseColor(String.valueOf(obj));
                                            } catch (Exception unused) {
                                                dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_COLOR_EXCEPTION));
                                                Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse Color failed, use default value.");
                                                defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                            }
                                        } else {
                                            defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                        }
                                        dXWidgetNode.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                    } else if (dataType == 32 || dataType == 64) {
                                        parseNumType(dXRuntimeContext2.getContext(), dXWidgetNode, jKeyAt, obj);
                                    } else if (dataType != 128) {
                                        if (dataType != 256) {
                                            if (dataType != 512) {
                                                if (dataType == 1024) {
                                                    if (obj != null) {
                                                        dXWidgetNode.setObjAttribute(jKeyAt, obj);
                                                    } else {
                                                        dXWidgetNode.setObjAttribute(jKeyAt, dXWidgetNode.getDefaultValueForObjectAttr(jKeyAt));
                                                    }
                                                }
                                            } else if (obj instanceof String) {
                                                String strValueOf2 = String.valueOf(obj);
                                                if (dXWidgetNode.getEnumMap() != null && dXWidgetNode.getEnumMap().get(jKeyAt) != null && dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf2) != null) {
                                                    dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf2).intValue());
                                                } else {
                                                    dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                                }
                                            } else {
                                                dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                            }
                                        } else if (!z || !(obj instanceof JSONObject)) {
                                            setMapAttrDefault(dXWidgetNode, jKeyAt);
                                        } else {
                                            try {
                                                dXWidgetNode.setMapAttribute(jKeyAt, (JSONObject) obj);
                                            } catch (Exception unused2) {
                                                dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_MAP_EXCEPTION));
                                                Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse JsonObject&Map failed, use default value.");
                                                setMapAttrDefault(dXWidgetNode, jKeyAt);
                                            }
                                        }
                                    } else if (z && DXDataUtil.isUserDefinedList(dXRuntimeContext2, obj)) {
                                        dXWidgetNode.setUserDefinedListAttribute(jKeyAt, (List) obj);
                                    } else if (!z || !(obj instanceof JSONArray)) {
                                        setListAttrDefault(dXWidgetNode, jKeyAt);
                                    } else {
                                        try {
                                            dXWidgetNode.setListAttribute(jKeyAt, (JSONArray) obj);
                                        } catch (Exception unused3) {
                                            dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LIST_EXCEPTION));
                                            Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse JsonArray&List failed, use default value.");
                                            setListAttrDefault(dXWidgetNode, jKeyAt);
                                        }
                                    }
                                } else if (z && (obj instanceof String)) {
                                    dXWidgetNode.setStringAttribute(jKeyAt, (String) obj);
                                } else {
                                    dXWidgetNode.setStringAttribute(jKeyAt, dXWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                }
                            } else if (!z) {
                                setDoubleAttrDefault(dXWidgetNode, jKeyAt);
                            } else {
                                try {
                                    dXWidgetNode.setDoubleAttribute(jKeyAt, Double.parseDouble(String.valueOf(obj)));
                                } catch (Exception unused4) {
                                    dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_DOUBLE_EXCEPTION));
                                    Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse Double failed, use default value.");
                                    setDoubleAttrDefault(dXWidgetNode, jKeyAt);
                                }
                            }
                        } else if (!z) {
                            setLongAttrDefault(dXWidgetNode, jKeyAt);
                        } else {
                            try {
                                dXWidgetNode.setLongAttribute(jKeyAt, Long.parseLong(String.valueOf(obj)));
                            } catch (Exception unused5) {
                                dXRuntimeContext2.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LONG_EXCEPTION));
                                Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse Long failed, use default value.");
                                setLongAttrDefault(dXWidgetNode, jKeyAt);
                            }
                        }
                    } else if (!z) {
                        setIntegerAttrDefault(dXWidgetNode, jKeyAt);
                    } else {
                        try {
                            dXWidgetNode.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj)));
                        } catch (Exception e3) {
                            List<DXError.DXErrorInfo> list = dXRuntimeContext2.getDxError().dxErrorInfoList;
                            StringBuilder sb = new StringBuilder();
                            dXRuntimeContext = dXRuntimeContext2;
                            sb.append("parseAttrsInWidgetNode");
                            sb.append(DXExceptionUtil.getStackTrace(e3));
                            list.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_INT_EXCEPTION, sb.toString()));
                            Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse Integer failed, use default value.");
                            setIntegerAttrDefault(dXWidgetNode, jKeyAt);
                        }
                    }
                }
                dXRuntimeContext = dXRuntimeContext2;
            }
            i++;
            dXRuntimeContext2 = dXRuntimeContext;
        }
    }

    private void setIntegerAttrDefault(DXWidgetNode dXWidgetNode, long j) {
        dXWidgetNode.setIntAttribute(j, dXWidgetNode.getDefaultValueForIntAttr(j));
    }

    private void setLongAttrDefault(DXWidgetNode dXWidgetNode, long j) {
        dXWidgetNode.setLongAttribute(j, dXWidgetNode.getDefaultValueForLongAttr(j));
    }

    private void setDoubleAttrDefault(DXWidgetNode dXWidgetNode, long j) {
        dXWidgetNode.setDoubleAttribute(j, dXWidgetNode.getDefaultValueForDoubleAttr(j));
    }

    private void setListAttrDefault(DXWidgetNode dXWidgetNode, long j) {
        dXWidgetNode.setListAttribute(j, dXWidgetNode.getDefaultValueForListAttr(j));
    }

    private void setMapAttrDefault(DXWidgetNode dXWidgetNode, long j) {
        dXWidgetNode.setMapAttribute(j, dXWidgetNode.getDefaultValueForMapAttr(j));
    }

    private void parseNumType(Context context, DXWidgetNode dXWidgetNode, long j, Object obj) {
        dXWidgetNode.setIntAttribute(j, DXScreenTool.getPx(dXWidgetNode.getEngine(), context, String.valueOf(obj), dXWidgetNode.getDefaultValueForIntAttr(j)));
    }
}
