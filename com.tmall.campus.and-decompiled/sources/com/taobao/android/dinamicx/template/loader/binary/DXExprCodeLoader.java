package com.taobao.android.dinamicx.template.loader.binary;

import android.util.Log;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXBranchBlockNode;
import com.taobao.android.dinamicx.expression.DXConstNode;
import com.taobao.android.dinamicx.expression.DXEventNode;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.DXMethodNode;
import com.taobao.android.dinamicx.expression.DXScriptNode;
import com.taobao.android.dinamicx.expression.DXSerialBlockNode;
import com.taobao.android.dinamicx.expression.DXVarNode;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprCodeLoader {
    protected static final String DELIMITER = " .[]";
    private static final String TAG = "CodeManager_TMTEST";
    private DXLongSparseArray<DXExprNode> mCodeMap;
    private Stack<DXExprNode> nodeStack = new Stack<>();
    private DXStringLoader varStringLoader;

    public DXExprCodeLoader(DXStringLoader dXStringLoader) {
        this.varStringLoader = dXStringLoader;
    }

    public DXExprNode get(long j) {
        DXLongSparseArray<DXExprNode> dXLongSparseArray = this.mCodeMap;
        if (dXLongSparseArray != null) {
            return dXLongSparseArray.get(j);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x012c, code lost:
    
        r17.mCodeMap.put(r8, r11);
        r6 = r6 + 1;
        r2 = r16;
        r5 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean loadFromBuffer(int i, DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        DXExprNode dXScriptNode;
        short s;
        byte b = 1;
        if (i == 0) {
            return true;
        }
        dXCodeReader.getMaxSize();
        short s2 = dXCodeReader.readShort();
        byte b2 = 0;
        if (s2 < 0) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_COUNT_ERROR, "count < 0"));
            return false;
        }
        this.mCodeMap = new DXLongSparseArray<>(s2);
        boolean z = true;
        int i2 = 0;
        while (i2 < s2) {
            long j = dXCodeReader.readLong();
            dXCodeReader.readShort();
            this.nodeStack.clear();
            byte b3 = dXCodeReader.readByte();
            DXExprNode dXExprNode = null;
            byte b4 = b2;
            while (true) {
                if (b3 == 0) {
                    if (dXExprNode != null) {
                        this.nodeStack.push(dXExprNode);
                    }
                    byte b5 = dXCodeReader.readByte();
                    if (b5 == b) {
                        dXScriptNode = new DXMethodNode();
                    } else if (b5 == 3) {
                        dXScriptNode = new DXConstNode();
                    } else if (b5 == 5) {
                        dXScriptNode = new DXBranchBlockNode();
                    } else if (b5 == 4) {
                        dXScriptNode = new DXSerialBlockNode();
                    } else if (b5 == 2) {
                        dXScriptNode = new DXVarNode();
                    } else if (b5 == 6) {
                        dXScriptNode = new DXEventNode();
                    } else {
                        if (b5 != 7) {
                            return false;
                        }
                        dXScriptNode = new DXScriptNode();
                    }
                    dXScriptNode.type = b5;
                    s = s2;
                    long j2 = dXCodeReader.readLong();
                    dXScriptNode.exprId = j2;
                    String string = this.varStringLoader.getString(j2);
                    dXScriptNode.name = string;
                    if (string != null || b5 == 6) {
                        b = 1;
                    } else {
                        b = 1;
                        if (b5 != 1 && b5 != 7) {
                            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_COMMON_ERROR, "exprNode.name == null && type != DXExprNode.Event && type != DXExprNode.Method exprid" + dXScriptNode.exprId));
                            return false;
                        }
                    }
                    dXExprNode = dXScriptNode;
                } else if (b3 == b) {
                    if (this.nodeStack.size() > 0) {
                        DXExprNode dXExprNodePop = this.nodeStack.pop();
                        dXExprNodePop.addChildNode(dXExprNode);
                        s = s2;
                        dXExprNode = dXExprNodePop;
                    } else {
                        b4 = b;
                        s = s2;
                    }
                } else {
                    Log.e(TAG, "load expr invalidate tag type:" + ((int) b3));
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_EXPR_LOADER_COMMON_ERROR, "load expr invalidate tag type:" + ((int) b3)));
                    s = s2;
                    b4 = (byte) 2;
                    z = false;
                }
                if (b4 != 0) {
                    break;
                }
                b3 = dXCodeReader.readByte();
                s2 = s;
            }
        }
        if (!z) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70008));
        }
        return z;
    }

    public DXLongSparseArray<DXExprNode> getCodeMap() {
        return this.mCodeMap;
    }
}
