package com.taobao.android.dinamicx_smooth_butter.load;

import android.content.Context;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.DXBinaryLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx_smooth_butter.DXConstAttribute;
import com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterBinaryLoader extends DXBinaryLoader {
    private static final String TAG = "DXButterBinaryLoader_TMTEST";

    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0204  */
    @Override // com.taobao.android.dinamicx.template.loader.DXBinaryLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXWidgetNode createWidgetTree(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext, Context context) {
        byte b;
        char c;
        DXWidgetNode dXWidgetNode;
        char c2;
        DXWidgetNode dXWidgetNodeBuild;
        short s;
        byte b2;
        short s2;
        long j;
        byte b3;
        char c3;
        DXWidgetNode dXWidgetNode2;
        DXWidgetNode dXWidgetNode3 = null;
        if (dXCodeReader == null) {
            DXRemoteLog.remoteLoge(" createWidgetTree null == codeReader");
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70041, " null == codeReader"));
            return null;
        }
        try {
            this.nodeStack.clear();
            this.autoId = 1000;
            b = dXCodeReader.readByte();
            c = 0;
            dXWidgetNode = null;
            c2 = 0;
        } catch (Exception e) {
            e = e;
        }
        while (true) {
            if (b == 0) {
                long j2 = dXCodeReader.readLong();
                if (dXRuntimeContext.getWidgetNodeMap() == null) {
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70042, " runtimeContext.getWidgetNodeMap() == null"));
                    DXRemoteLog.remoteLoge(" createWidgetTree runtimeContext.getWidgetNodeMap()");
                    return dXWidgetNode3;
                }
                IDXBuilderWidgetNode iDXBuilderWidgetNode = dXRuntimeContext.getWidgetNodeMap().get(j2);
                if (iDXBuilderWidgetNode != null) {
                    try {
                        dXWidgetNodeBuild = iDXBuilderWidgetNode.build(context);
                        try {
                            int i = this.autoId;
                            this.autoId = i + 1;
                            dXWidgetNodeBuild.setAutoId(i);
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        dXWidgetNodeBuild = dXWidgetNode3;
                    }
                    try {
                        dXWidgetNodeBuild.setDXRuntimeContext(dXRuntimeContext);
                        dXWidgetNodeBuild.initOriginInfo(dXWidgetNodeBuild);
                        c = 1;
                    } catch (Exception e4) {
                        e = e4;
                        if (DinamicXEngine.isDebug()) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BUTTER_CREATE_WT_CREATE_NODE_WIDGET_NOT_FOUND, "创建原型树找不到注册的widgetNode nodeId" + j2));
                    DXRemoteLog.remoteLoge("创建原型树找不到注册的widgetNode nodeId" + j2);
                    dXWidgetNodeBuild = dXWidgetNode3;
                    c = 0;
                }
                if (dXWidgetNode != null) {
                    this.nodeStack.push(dXWidgetNode);
                }
                if (c == 0) {
                    if (this.nodeStack.size() == 0) {
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_ROOT_ERROR, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + j2);
                        DXRemoteLog.remoteLoge("70016 创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + j2);
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
                        return dXWidgetNode3;
                    }
                    DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_ERROR, "创建节点失败 !getNodeResult nodeId" + j2);
                    DXRemoteLog.remoteLoge("70017 创建节点失败 !getNodeResult nodeId" + j2);
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo2);
                }
                byte b4 = dXCodeReader.readByte();
                if (b4 > 0 && dXWidgetNodeBuild != null) {
                    dXWidgetNodeBuild.newConstAttributeMap(b4);
                }
                int i2 = 0;
                while (i2 < b4) {
                    DXConstAttribute dXConstAttribute = new DXConstAttribute();
                    dXConstAttribute.type = dXCodeReader.readShort();
                    dXConstAttribute.key = dXCodeReader.readLong();
                    char c4 = c2;
                    dXWidgetNodeBuild.getConstAttributeMap().put(dXConstAttribute.key, dXConstAttribute);
                    short s3 = dXConstAttribute.type;
                    if (s3 == 1) {
                        c3 = c4;
                        dXConstAttribute.intValue = dXCodeReader.readInt();
                    } else if (s3 == 2 || s3 == 4) {
                        c3 = c4;
                        dXConstAttribute.longValue = dXCodeReader.readLong();
                    } else if (s3 == 8) {
                        c3 = c4;
                        dXConstAttribute.stringValue = this.varStringLoader.getString(dXCodeReader.readLong());
                    } else if (s3 != 16) {
                        if (s3 != 32 && s3 != 64) {
                            if (s3 != 128 && s3 != 256) {
                                if (s3 != 512) {
                                    if (s3 != 2048) {
                                        c3 = c4;
                                    } else {
                                        c3 = c4;
                                        dXConstAttribute.stringValue = this.bigStringLoader.getString(dXCodeReader.readLong());
                                    }
                                }
                            }
                        }
                    }
                    i2++;
                    c2 = c3;
                }
                char c5 = c2;
                byte b5 = dXCodeReader.readByte();
                if (b5 > 0 && dXWidgetNodeBuild != null && dXWidgetNodeBuild.getDataParsersExprNode() == null) {
                    dXWidgetNodeBuild.newDataParsersExprNode(b5);
                    dXWidgetNodeBuild.setStatFlag(1);
                }
                int i3 = 0;
                while (i3 < b5) {
                    short s4 = dXCodeReader.readShort();
                    if (this.minorVersion >= 1) {
                        j = dXCodeReader.readLong();
                        s2 = s4;
                    } else {
                        s2 = s4;
                        j = 0;
                    }
                    long j3 = dXCodeReader.readLong();
                    long j4 = j == 0 ? j3 : j;
                    long j5 = dXCodeReader.readLong();
                    if (dXWidgetNodeBuild != null) {
                        b3 = b5;
                        DXExprNode dXExprNode = this.exprCodeLoader.get(j5);
                        if (dXExprNode == null) {
                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70022, "nodeId" + j2 + " 创建原型树expr失败 value" + j5));
                            DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70022");
                            return null;
                        }
                        short s5 = s2;
                        dXExprNode.setDataType(s5);
                        if (j3 == DXHashConstant.DX_VIEW_VISIBILITY) {
                            dXWidgetNodeBuild.handleViewStub();
                            dXWidgetNodeBuild.setViewStubExprNode(dXExprNode);
                        }
                        dXWidgetNodeBuild.getDataParsersExprNode().put(j3, dXExprNode);
                        if ((s5 & 512) == 512 && this.enumLoader.getEnumMap() != null) {
                            long j6 = j4;
                            if (this.enumLoader.getEnumMap().get(j6) != null) {
                                if (dXWidgetNodeBuild.getEnumMap() == null) {
                                    dXWidgetNodeBuild.newEnumMap();
                                }
                                dXWidgetNodeBuild.getEnumMap().put(j3, this.enumLoader.getEnumMap().get(j6));
                            }
                        }
                    } else {
                        b3 = b5;
                    }
                    i3++;
                    b5 = b3;
                }
                byte b6 = dXCodeReader.readByte();
                if (b6 > 0 && dXWidgetNodeBuild != null && dXWidgetNodeBuild.getEventHandlersExprNode() == null) {
                    dXWidgetNodeBuild.newEventHandlersExprNode(b6);
                }
                int i4 = 0;
                while (i4 < b6) {
                    long j7 = dXCodeReader.readLong();
                    long j8 = dXCodeReader.readLong();
                    if (dXWidgetNodeBuild != null) {
                        b2 = b6;
                        DXExprNode dXExprNode2 = this.exprCodeLoader.get(j8);
                        if (dXExprNode2 == null) {
                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70023, "nodeId" + j2 + " 创建原型树event失败  key " + j7 + " value " + j8));
                            DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70023");
                            return null;
                        }
                        dXWidgetNodeBuild.getEventHandlersExprNode().put(j7, dXExprNode2);
                    } else {
                        b2 = b6;
                    }
                    i4++;
                    b6 = b2;
                }
                if (this.minorVersion >= 12 && (s = dXCodeReader.readShort()) > 0) {
                    dXWidgetNodeBuild.newVariableInfo();
                    for (int i5 = 0; i5 < s; i5++) {
                        dXWidgetNodeBuild.getDxv3VariableInfo().setVariableType(dXCodeReader.readByte());
                        dXWidgetNodeBuild.getDxv3VariableInfo().putVariableMap(this.varStringLoader.getString(dXCodeReader.readLong()), this.exprCodeLoader.get(dXCodeReader.readLong()));
                        dXWidgetNodeBuild.getDxv3VariableInfo().setScope(dXCodeReader.readByte());
                    }
                }
                dXWidgetNode = dXWidgetNodeBuild;
                c2 = c5;
                DXExceptionUtil.printStack(e);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70021, DXExceptionUtil.getStackTrace(e)));
                DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70021");
                return null;
            }
            if (b == 1) {
                if (this.nodeStack.size() > 0) {
                    DXWidgetNode dXWidgetNodePop = this.nodeStack.pop();
                    dXWidgetNodePop.addChild(dXWidgetNode);
                    dXWidgetNode = dXWidgetNodePop;
                } else {
                    c2 = 1;
                }
            } else {
                String[] strArr = new String[1];
                strArr[c] = "invalidate tag type:" + ((int) b);
                DXLog.m78477e(TAG, strArr);
                c2 = 2;
            }
            if (c2 == 0) {
                try {
                    b = dXCodeReader.readByte();
                    dXWidgetNode3 = null;
                    c = 0;
                } catch (Exception e5) {
                    e = e5;
                }
            } else {
                DXWidgetNode dXWidgetNode4 = 1 == c2 ? dXWidgetNode : null;
                if (dXCodeReader.getPos() == this.uiCodeLoader.getEndPos() && c2 != 2) {
                    dXWidgetNode2 = dXWidgetNode4;
                } else {
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_READ_ERROR));
                    DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70015");
                    dXWidgetNode2 = null;
                }
                if (dXWidgetNode2 != null && dXWidgetNode2.getDXRuntimeContext() != null) {
                    dXWidgetNode2.getDXRuntimeContext().setWidgetNode(dXWidgetNode2);
                    dXWidgetNode2.setLastAutoId(this.autoId);
                    dXWidgetNode2.initOriginInfo(dXWidgetNode2);
                }
                return dXWidgetNode2;
            }
        }
    }

    @Override // com.taobao.android.dinamicx.template.loader.DXBinaryLoader, com.taobao.android.dxv4common.v4protocol.IDXV4BaseProtocol
    public IDXBinaryLoader<IDXBinaryLoader> create() {
        return new DXButterBinaryLoader();
    }
}
