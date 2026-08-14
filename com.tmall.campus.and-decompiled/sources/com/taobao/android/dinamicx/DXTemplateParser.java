package com.taobao.android.dinamicx;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.LongSparseArray;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.parser.DXDataUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.preview.DXExprRecorder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateParser {
    @Deprecated
    public DXWidgetNode parseWT(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        try {
            processDataVariable(dXWidgetNode);
            recursiveParseWT(dXWidgetNode, dXRuntimeContext, dXRenderOptions);
            return dXWidgetNode;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXCEPTION, DXExceptionUtil.getStackTrace(e)));
            return null;
        }
    }

    private void processDataVariable(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null || dXWidgetNode.getDxv3VariableInfo() == null) {
            return;
        }
        dXWidgetNode.getDxv3VariableInfo().clearDataMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x0169, code lost:
    
        r25.getDxError().dxErrorInfoList.add(new com.taobao.android.dinamicx.DXError.DXErrorInfo(com.taobao.android.dinamicx.monitor.DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", com.taobao.android.dinamicx.DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
     */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0622 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void recursiveParseWT(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        Exception exc;
        Object objEvaluate;
        long j;
        char c;
        String str;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        int defaultValueForIntAttr;
        long j2;
        Exception exc2;
        Object objEvaluate2;
        try {
            try {
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.beginSection(dXWidgetNode.getClass().getName() + " parser id: " + dXWidgetNode.getUserId());
                }
                int visibility = dXWidgetNode.getVisibility();
                long j3 = DXHashConstant.DX_VIEW_VISIBILITY;
                if (visibility == 2 && dXWidgetNode.getDataParsersExprNode() != null && dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY) == null) {
                    if (DXTraceUtil.isParserTraceEnableSwicth()) {
                        DXTraceUtil.endSection();
                        return;
                    }
                    return;
                }
                boolean zNeedParseAP = dXWidgetNode.needParseAP();
                if (dXRuntimeContext == null || !dXRuntimeContext.isRefreshPart()) {
                    z = dXWidgetNode.getDataParsersExprNode() != null;
                } else if ((dXWidgetNode.getDataParsersExprNode() != null || zNeedParseAP) && dXWidgetNode.getStatInPrivateFlags(1) && !dXWidgetNode.getStatInPrivateFlags(2)) {
                }
                boolean z6 = z;
                dXWidgetNode.beginParser(z6);
                if (z6) {
                    if (dXWidgetNode.getDataParsersExprNode() != null) {
                        String str2 = "Pipeline_Stage_Load_Binary";
                        DXEvent dXEvent = null;
                        if (dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY) != null) {
                            DXExprNode dXExprNode = dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY);
                            try {
                                DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNode, null, dXRuntimeContext);
                                objEvaluate2 = dXExprNode.evaluate(null, dXWidgetNode.getDXRuntimeContext());
                                try {
                                    DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(dXExprNode, null, dXRuntimeContext);
                                } catch (Exception e) {
                                    exc2 = e;
                                    if (DinamicXEngine.isDebug()) {
                                        exc2.printStackTrace();
                                    }
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                                }
                            } catch (Exception e2) {
                                exc2 = e2;
                                objEvaluate2 = null;
                            }
                            try {
                                if (objEvaluate2 instanceof String) {
                                    String strValueOf = String.valueOf(objEvaluate2);
                                    if (dXWidgetNode.getEnumMap() == null || dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY) == null || dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(strValueOf) == null) {
                                        dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                                    } else {
                                        dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(strValueOf).intValue());
                                        if (dXWidgetNode.getVisibility() == 2) {
                                            if (DXTraceUtil.isParserTraceEnableSwicth()) {
                                                DXTraceUtil.endSection();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } else {
                                    dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                                }
                            } catch (Exception e3) {
                                if (DinamicXEngine.isDebug()) {
                                    e3.printStackTrace();
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                                } else {
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                                }
                            }
                        }
                        int i4 = 0;
                        while (i4 < dXWidgetNode.getDataParsersExprNode().size()) {
                            boolean z7 = z6;
                            long jKeyAt = dXWidgetNode.getDataParsersExprNode().keyAt(i4);
                            if (jKeyAt == j3) {
                                str = str2;
                                z4 = z7;
                                i3 = i4;
                                z5 = zNeedParseAP;
                            } else {
                                DXExprNode dXExprNodeValueAt = dXWidgetNode.getDataParsersExprNode().valueAt(i4);
                                try {
                                    DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNodeValueAt, dXEvent, dXRuntimeContext);
                                    objEvaluate = dXExprNodeValueAt.evaluate(dXEvent, dXWidgetNode.getDXRuntimeContext());
                                } catch (Exception e4) {
                                    exc = e4;
                                    objEvaluate = dXEvent;
                                }
                                try {
                                    DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(dXExprNodeValueAt, dXEvent, dXRuntimeContext);
                                    j = jKeyAt;
                                    c = 5466;
                                } catch (Exception e5) {
                                    exc = e5;
                                    if (DinamicXEngine.isDebug()) {
                                        exc.printStackTrace();
                                    }
                                    j = jKeyAt;
                                    c = 5466;
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, str2, DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                                }
                                short dataType = dXExprNodeValueAt.getDataType();
                                if (dataType == 96) {
                                    z3 = z7;
                                    str = str2;
                                    i3 = i4;
                                    parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, j, objEvaluate);
                                } else {
                                    str = str2;
                                    z3 = z7;
                                    i3 = i4;
                                    if (dataType == 608) {
                                        String strValueOf2 = String.valueOf(objEvaluate);
                                        if (dXWidgetNode.getEnumMap() != null) {
                                            j2 = j;
                                            if (dXWidgetNode.getEnumMap().get(j2) != null && dXWidgetNode.getEnumMap().get(j2).get(strValueOf2) != null) {
                                                dXWidgetNode.setIntAttribute(j2, dXWidgetNode.getEnumMap().get(j2).get(strValueOf2).intValue());
                                            }
                                        } else {
                                            j2 = j;
                                        }
                                        parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, j2, objEvaluate);
                                    } else {
                                        long j4 = j;
                                        boolean z8 = objEvaluate != null;
                                        z4 = z3;
                                        if (dataType != 1) {
                                            z5 = zNeedParseAP;
                                            if (dataType != 2) {
                                                if (dataType != 4) {
                                                    if (dataType != 8) {
                                                        if (dataType == 16) {
                                                            if (z8) {
                                                                try {
                                                                    defaultValueForIntAttr = Color.parseColor(String.valueOf(objEvaluate));
                                                                } catch (Exception unused) {
                                                                    if (objEvaluate != null && !TextUtils.isEmpty(String.valueOf(objEvaluate))) {
                                                                        String str3 = "DXTemplateParser [" + j4 + "=" + objEvaluate + "] parse Color failed, use default value.exprNode.toString()" + dXExprNodeValueAt.toString();
                                                                        DXLog.printE(str3);
                                                                        DXRemoteLog.remoteLoge(str3);
                                                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_COLOR_EXCEPTION, " color obj " + objEvaluate + "  log " + str3));
                                                                    }
                                                                    defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(j4);
                                                                }
                                                            } else {
                                                                defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(j4);
                                                            }
                                                            dXWidgetNode.setIntAttribute(j4, defaultValueForIntAttr);
                                                        } else if (dataType == 32 || dataType == 64) {
                                                            parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, j4, objEvaluate);
                                                        } else if (dataType != 128) {
                                                            if (dataType != 256) {
                                                                if (dataType != 512) {
                                                                    if (dataType == 1024) {
                                                                        if (objEvaluate != null) {
                                                                            dXWidgetNode.setObjAttribute(j4, objEvaluate);
                                                                        } else {
                                                                            dXWidgetNode.setObjAttribute(j4, dXWidgetNode.getDefaultValueForObjectAttr(j4));
                                                                        }
                                                                    }
                                                                } else if (objEvaluate instanceof String) {
                                                                    String strValueOf3 = String.valueOf(objEvaluate);
                                                                    if (dXWidgetNode.getEnumMap() == null || dXWidgetNode.getEnumMap().get(j4) == null || dXWidgetNode.getEnumMap().get(j4).get(strValueOf3) == null) {
                                                                        dXWidgetNode.setIntAttribute(j4, dXWidgetNode.getDefaultValueForIntAttr(j4));
                                                                    } else {
                                                                        dXWidgetNode.setIntAttribute(j4, dXWidgetNode.getEnumMap().get(j4).get(strValueOf3).intValue());
                                                                    }
                                                                } else {
                                                                    dXWidgetNode.setIntAttribute(j4, dXWidgetNode.getDefaultValueForIntAttr(j4));
                                                                }
                                                            } else if (z8 && DXDataUtil.isUserDefinedList(dXRuntimeContext, objEvaluate)) {
                                                                dXWidgetNode.setObjAttribute(j4, objEvaluate);
                                                            } else if (z8 && (objEvaluate instanceof JSONObject)) {
                                                                try {
                                                                    dXWidgetNode.setMapAttribute(j4, (JSONObject) objEvaluate);
                                                                } catch (Exception unused2) {
                                                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_MAP_EXCEPTION));
                                                                    Log.i("DXTemplateParser", "[" + j4 + "=" + objEvaluate + "] parse JsonObject&Map failed, use default value.");
                                                                    setMapAttrDefault(dXWidgetNode, j4);
                                                                }
                                                            } else {
                                                                setMapAttrDefault(dXWidgetNode, j4);
                                                            }
                                                        } else if (z8 && DXDataUtil.isUserDefinedList(dXRuntimeContext, objEvaluate)) {
                                                            dXWidgetNode.setUserDefinedListAttribute(j4, (List) objEvaluate);
                                                        } else if (z8 && (objEvaluate instanceof JSONArray)) {
                                                            try {
                                                                dXWidgetNode.setListAttribute(j4, (JSONArray) objEvaluate);
                                                            } catch (Exception unused3) {
                                                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LIST_EXCEPTION));
                                                                Log.i("DXTemplateParser", "[" + j4 + "=" + objEvaluate + "] parse JsonArray&List failed, use default value.");
                                                                setListAttrDefault(dXWidgetNode, j4);
                                                            }
                                                        } else {
                                                            setListAttrDefault(dXWidgetNode, j4);
                                                        }
                                                    } else if (z8 && (objEvaluate instanceof String)) {
                                                        dXWidgetNode.setStringAttribute(j4, (String) objEvaluate);
                                                    } else {
                                                        dXWidgetNode.setStringAttribute(j4, dXWidgetNode.getDefaultValueForStringAttr(j4));
                                                    }
                                                } else if (z8) {
                                                    try {
                                                        dXWidgetNode.setDoubleAttribute(j4, Double.parseDouble(String.valueOf(objEvaluate)));
                                                    } catch (Exception unused4) {
                                                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_DOUBLE_EXCEPTION));
                                                        Log.i("DXTemplateParser", "[" + j4 + "=" + objEvaluate + "] parse Double failed, use default value.");
                                                        setDoubleAttrDefault(dXWidgetNode, j4);
                                                    }
                                                } else {
                                                    setDoubleAttrDefault(dXWidgetNode, j4);
                                                }
                                            } else if (z8) {
                                                try {
                                                    dXWidgetNode.setLongAttribute(j4, Long.parseLong(String.valueOf(objEvaluate)));
                                                } catch (Exception unused5) {
                                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LONG_EXCEPTION));
                                                    Log.i("DXTemplateParser", "[" + j4 + "=" + objEvaluate + "] parse Long failed, use default value.");
                                                    setLongAttrDefault(dXWidgetNode, j4);
                                                }
                                            } else {
                                                setLongAttrDefault(dXWidgetNode, j4);
                                            }
                                        } else {
                                            z5 = zNeedParseAP;
                                            if (z8) {
                                                try {
                                                    dXWidgetNode.setIntAttribute(j4, Integer.parseInt(String.valueOf(objEvaluate)));
                                                } catch (Exception e6) {
                                                    String str4 = "DXTemplateParser [" + j4 + "=" + objEvaluate + "] parse Integer failed, use default value." + dXExprNodeValueAt.toString();
                                                    DXLog.printE(str4);
                                                    DXRemoteLog.remoteLoge(str4);
                                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_INT_EXCEPTION, "recursiveParseWT log:" + str4 + " stack: " + DXExceptionUtil.getStackTrace(e6)));
                                                    setIntegerAttrDefault(dXWidgetNode, j4);
                                                }
                                            } else {
                                                setIntegerAttrDefault(dXWidgetNode, j4);
                                            }
                                        }
                                    }
                                }
                                z5 = zNeedParseAP;
                                z4 = z3;
                            }
                            i4 = i3 + 1;
                            str2 = str;
                            z6 = z4;
                            zNeedParseAP = z5;
                            j3 = DXHashConstant.DX_VIEW_VISIBILITY;
                            dXEvent = null;
                        }
                    }
                    z2 = z6;
                    if (zNeedParseAP) {
                        dXWidgetNode.parseAp();
                    }
                    dXWidgetNode.setStatFlag(4);
                    i = 1;
                } else {
                    z2 = z6;
                    i = 1;
                }
                dXWidgetNode.unsetStatFlag(i);
                dXWidgetNode.setStatFlag(2);
                if (dXWidgetNode instanceof DXTemplateWidgetNode) {
                    i2 = 0;
                    ((DXTemplateWidgetNode) dXWidgetNode).onProcessRemoteTemplate(0);
                } else {
                    i2 = 0;
                }
                if (dXWidgetNode.getDXRuntimeContext() == null || !dXWidgetNode.getDXRuntimeContext().isRefreshPart()) {
                    dXWidgetNode.setStatFlag(4096);
                    dXWidgetNode.beforeBindChildData();
                } else if (z2) {
                    if (dXWidgetNode.getStatInPrivateFlags(524288)) {
                        if ((dXWidgetNode instanceof DXLayout) && ((DXLayout) dXWidgetNode).isDataSizeChange()) {
                            dXWidgetNode.beforeBindChildData();
                        }
                        dXWidgetNode.setStatFlag(4096);
                        dXWidgetNode.unsetStatFlag(524288);
                    } else if (!dXWidgetNode.getStatInPrivateFlags(4096)) {
                        dXWidgetNode.setStatFlag(4096);
                        dXWidgetNode.beforeBindChildData();
                    }
                }
                int direction = dXWidgetNode.getDirection();
                for (int i5 = i2; i5 < dXWidgetNode.getChildrenCount(); i5++) {
                    DXWidgetNode childAt = dXWidgetNode.getChildAt(i5);
                    childAt.getDXRuntimeContext().setParentDirectionSpec(direction);
                    if (!childAt.isV4Node() || !childAt.isRootNode()) {
                        recursiveParseWT(childAt, childAt.getDXRuntimeContext(), dXRenderOptions);
                    } else if (childAt.getDXRuntimeContext() != null && childAt.getDXRuntimeContext().getDxRenderPipeline() != null) {
                        childAt.getDXRuntimeContext().getDxRenderPipeline().parseWTOnlySync(childAt, childAt.getDXRuntimeContext(), dXRenderOptions);
                    }
                }
                dXWidgetNode.endParser(z2);
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.endSection();
                    return;
                }
                return;
            } catch (Exception e7) {
                throw e7;
            }
        } finally {
        }
    }

    public DXWidgetNode parseWTWithButter(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        try {
            processDataVariable(dXWidgetNode);
            recursiveParseWTWithButter(dXWidgetNode, dXRuntimeContext, dXRenderOptions);
            return dXWidgetNode;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXCEPTION, DXExceptionUtil.getStackTrace(e)));
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ef, code lost:
    
        r12.getDxError().dxErrorInfoList.add(new com.taobao.android.dinamicx.DXError.DXErrorInfo(r1, r0, com.taobao.android.dinamicx.DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
     */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void recursiveParseWTWithButter(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        Object objEvaluate;
        ?? visibility = "Pipeline_Stage_Load_Binary";
        ?? r1 = DXMonitorConstant.DX_MONITOR_PIPELINE;
        try {
            try {
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.beginSection(dXWidgetNode.getClass().getName() + " parser id: " + dXWidgetNode.getUserId());
                }
                boolean zNeedParseAP = dXWidgetNode.needParseAP();
                boolean z = dXWidgetNode.getDataParsersExprNode() != null;
                dXWidgetNode.beginParser(z);
                if (z) {
                    if (dXWidgetNode.isViewStub()) {
                        DXExprNode viewStubExprNode = dXWidgetNode.getViewStubExprNode();
                        Object obj = null;
                        try {
                            DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(viewStubExprNode, null, dXRuntimeContext);
                            objEvaluate = viewStubExprNode.evaluate(null, dXWidgetNode.getDXRuntimeContext());
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(viewStubExprNode, null, dXRuntimeContext);
                        } catch (Exception e2) {
                            e = e2;
                            obj = objEvaluate;
                            if (DinamicXEngine.isDebug()) {
                                e.printStackTrace();
                            }
                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                            objEvaluate = obj;
                        }
                        try {
                            if (objEvaluate instanceof String) {
                                Integer num = dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(String.valueOf(objEvaluate));
                                if (num == null) {
                                    dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                                } else {
                                    dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, num.intValue());
                                    visibility = dXWidgetNode.getVisibility();
                                    r1 = 2;
                                    if (visibility == 2) {
                                        if (DXTraceUtil.isParserTraceEnableSwicth()) {
                                            DXTraceUtil.endSection();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            } else {
                                dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY));
                            }
                        } catch (Exception e3) {
                            if (DinamicXEngine.isDebug()) {
                                e3.printStackTrace();
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(r1, visibility, DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                            } else {
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(r1, visibility, DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                            }
                        }
                    }
                    parseWidgetNode(dXWidgetNode, dXRuntimeContext);
                }
                if (zNeedParseAP) {
                    dXWidgetNode.parseAp();
                }
                dXWidgetNode.beforeBindChildData();
                int direction = dXWidgetNode.getDirection();
                for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
                    DXWidgetNode childAt = dXWidgetNode.getChildAt(i);
                    childAt.getDXRuntimeContext().setParentDirectionSpec(direction);
                    recursiveParseWTWithButter(childAt, childAt.getDXRuntimeContext(), dXRenderOptions);
                }
                dXWidgetNode.endParser(z);
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.endSection();
                }
            } catch (Throwable th) {
                if (DXTraceUtil.isParserTraceEnableSwicth()) {
                    DXTraceUtil.endSection();
                }
                throw th;
            }
        } catch (Exception e4) {
            throw e4;
        }
    }

    public void parseWidgetNode(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext) {
        Object obj;
        LongSparseArray<DXExprNode> longSparseArray;
        int i;
        int i2;
        int defaultValueForIntAttr;
        Object objEvaluate;
        LongSparseArray<DXExprNode> dataParsersExprNode = dXWidgetNode.getDataParsersExprNode();
        int size = dataParsersExprNode.size();
        int i3 = 0;
        while (i3 < size) {
            long jKeyAt = dataParsersExprNode.keyAt(i3);
            if (jKeyAt == DXHashConstant.DX_VIEW_VISIBILITY) {
                longSparseArray = dataParsersExprNode;
                i = size;
                i2 = i3;
            } else {
                DXExprNode dXExprNodeValueAt = dataParsersExprNode.valueAt(i3);
                Object obj2 = null;
                try {
                    DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNodeValueAt, null, dXRuntimeContext);
                    objEvaluate = dXExprNodeValueAt.evaluate(null, dXWidgetNode.getDXRuntimeContext());
                } catch (Exception e) {
                    e = e;
                }
                try {
                    DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(dXExprNodeValueAt, null, dXRuntimeContext);
                    obj = objEvaluate;
                } catch (Exception e2) {
                    e = e2;
                    obj2 = objEvaluate;
                    if (DinamicXEngine.isDebug()) {
                        e.printStackTrace();
                    }
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                    obj = obj2;
                }
                short dataType = dXExprNodeValueAt.getDataType();
                if (dataType == 96) {
                    parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, jKeyAt, obj);
                } else if (dataType == 608) {
                    String strValueOf = String.valueOf(obj);
                    if (dXWidgetNode.getEnumMap() != null && dXWidgetNode.getEnumMap().get(jKeyAt) != null && dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf) != null) {
                        dXWidgetNode.setIntAttribute(jKeyAt, dXWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf).intValue());
                    } else {
                        parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, jKeyAt, obj);
                    }
                } else {
                    boolean z = obj != null;
                    longSparseArray = dataParsersExprNode;
                    if (dataType != 1) {
                        i = size;
                        i2 = i3;
                        if (dataType != 2) {
                            if (dataType != 4) {
                                if (dataType != 8) {
                                    if (dataType == 16) {
                                        if (z) {
                                            try {
                                                defaultValueForIntAttr = Color.parseColor(String.valueOf(obj));
                                            } catch (Exception unused) {
                                                if (obj != null && !TextUtils.isEmpty(String.valueOf(obj))) {
                                                    String str = "DXTemplateParser [" + jKeyAt + "=" + obj + "] parse Color failed, use default value.exprNode.toString()" + dXExprNodeValueAt.toString();
                                                    DXLog.printE(str);
                                                    DXRemoteLog.remoteLoge(str);
                                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_COLOR_EXCEPTION, " color obj " + obj + "  log " + str));
                                                }
                                                defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                            }
                                        } else {
                                            defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                        }
                                        dXWidgetNode.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                    } else if (dataType == 32 || dataType == 64) {
                                        parseNumType(dXRuntimeContext.getContext(), dXWidgetNode, jKeyAt, obj);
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
                                        } else if (z && DXDataUtil.isUserDefinedList(dXRuntimeContext, obj)) {
                                            dXWidgetNode.setObjAttribute(jKeyAt, obj);
                                        } else if (!z || !(obj instanceof JSONObject)) {
                                            setMapAttrDefault(dXWidgetNode, jKeyAt);
                                        } else {
                                            try {
                                                dXWidgetNode.setMapAttribute(jKeyAt, (JSONObject) obj);
                                            } catch (Exception unused2) {
                                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_MAP_EXCEPTION));
                                                Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse JsonObject&Map failed, use default value.");
                                                setMapAttrDefault(dXWidgetNode, jKeyAt);
                                            }
                                        }
                                    } else if (z && DXDataUtil.isUserDefinedList(dXRuntimeContext, obj)) {
                                        dXWidgetNode.setUserDefinedListAttribute(jKeyAt, (List) obj);
                                    } else if (!z || !(obj instanceof JSONArray)) {
                                        setListAttrDefault(dXWidgetNode, jKeyAt);
                                    } else {
                                        try {
                                            dXWidgetNode.setListAttribute(jKeyAt, (JSONArray) obj);
                                        } catch (Exception unused3) {
                                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LIST_EXCEPTION));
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
                                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_DOUBLE_EXCEPTION));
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
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_LONG_EXCEPTION));
                                Log.i("DXTemplateParser", "[" + jKeyAt + "=" + obj + "] parse Long failed, use default value.");
                                setLongAttrDefault(dXWidgetNode, jKeyAt);
                            }
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        if (!z) {
                            setIntegerAttrDefault(dXWidgetNode, jKeyAt);
                        } else {
                            try {
                                dXWidgetNode.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj)));
                            } catch (Exception e3) {
                                String str2 = "DXTemplateParser [" + jKeyAt + "=" + obj + "] parse Integer failed, use default value." + dXExprNodeValueAt.toString();
                                DXLog.printE(str2);
                                DXRemoteLog.remoteLoge(str2);
                                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_PARSE_WT, DXError.DXERROR_PIPELINE_PARSE_WT_INT_EXCEPTION, "recursiveParseWT log:" + str2 + " stack: " + DXExceptionUtil.getStackTrace(e3)));
                                setIntegerAttrDefault(dXWidgetNode, jKeyAt);
                            }
                        }
                    }
                }
                longSparseArray = dataParsersExprNode;
                i = size;
                i2 = i3;
            }
            i3 = i2 + 1;
            dataParsersExprNode = longSparseArray;
            size = i;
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

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c2, code lost:
    
        r9 = r9.getDxError().dxErrorInfoList;
        r9.add(new com.taobao.android.dinamicx.DXError.DXErrorInfo(com.taobao.android.dinamicx.monitor.DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", com.taobao.android.dinamicx.DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List, java.util.List<com.taobao.android.dinamicx.DXError$DXErrorInfo>] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List, java.util.List<com.taobao.android.dinamicx.DXError$DXErrorInfo>] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getVisibility(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext) {
        Object objEvaluate;
        if (dXWidgetNode.getDataParsersExprNode() != null && dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY) != null) {
            DXExprNode dXExprNode = dXWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_VISIBILITY);
            Object obj = null;
            try {
                DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(dXExprNode, null, dXRuntimeContext);
                objEvaluate = dXExprNode.evaluate(null, dXRuntimeContext);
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
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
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
                    dXRuntimeContext = dXRuntimeContext.getDxError().dxErrorInfoList;
                    dXRuntimeContext.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                } else {
                    dXRuntimeContext = dXRuntimeContext.getDxError().dxErrorInfoList;
                    dXRuntimeContext.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
                }
            }
        }
        return dXWidgetNode.getVisibility();
    }
}
