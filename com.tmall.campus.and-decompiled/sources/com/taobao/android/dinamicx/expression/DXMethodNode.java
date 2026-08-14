package com.taobao.android.dinamicx.expression;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxEventProp;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.parser.DXAbsFastReturnDinamicDataParser;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.preview.DXExprRecorder;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXMethodNode extends DXExprNode {
    private List middle;

    public static class DXBoolean {
        public int skipIndex = 0;
        public boolean value;
    }

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public byte getType() {
        return (byte) 1;
    }

    public List getMiddle() {
        return this.middle;
    }

    public void setMiddle(List list) {
        this.middle = list;
    }

    public DXMethodNode() {
        this.type = (byte) 1;
    }

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public Object evaluate(@Nullable DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        IDXDataParser iDXDataParser;
        DXAbsFastReturnDinamicDataParser dXAbsFastReturnDinamicDataParser;
        boolean z;
        Object objEvalWithArgs;
        Object objEvalWithArgs2 = null;
        try {
            iDXDataParser = this.exprId != 0 ? dXRuntimeContext.getParserMap().get(this.exprId) : null;
        } catch (Throwable th) {
            if (dXRuntimeContext != null) {
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_AST_NODE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_AST_METHOD_NODE, DXError.DX_ERROR_CODE_METHOD_NODE_EXECUTE_EXCEPTION);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
            }
            DXExceptionUtil.printStack(th);
        }
        if (iDXDataParser == null) {
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_AST_NODE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_AST_METHOD_NODE, 100001);
            dXErrorInfo2.reason = "exprId:" + this.exprId;
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo2);
            return null;
        }
        if (iDXDataParser instanceof DXAbsFastReturnDinamicDataParser) {
            dXAbsFastReturnDinamicDataParser = (DXAbsFastReturnDinamicDataParser) iDXDataParser;
            z = true;
        } else {
            dXAbsFastReturnDinamicDataParser = null;
            z = false;
        }
        List<DXExprNode> list = this.children;
        int size = list != null ? list.size() : 0;
        DXBoolean dXBoolean = new DXBoolean();
        Object[] objArr = new Object[size];
        int i = 0;
        while (i < size) {
            objArr[i] = this.children.get(i).evaluate(dXEvent, dXRuntimeContext);
            if (z) {
                DXExprRecorder.getInstance().doBeforeEvaluateMethodWithDataOarserAndArgsAndContext(this, dXAbsFastReturnDinamicDataParser, Arrays.copyOfRange(objArr, 0, i + 1), dXRuntimeContext);
                objEvalWithArgs2 = dXAbsFastReturnDinamicDataParser.evalWithArgs(objArr, dXRuntimeContext, dXBoolean, i);
                DXExprRecorder.getInstance().doAfterEvaluateMethodWithResult(this, objEvalWithArgs2, dXRuntimeContext);
                if (dXBoolean.value) {
                    break;
                }
                int i2 = dXBoolean.skipIndex;
                if (i2 > 0) {
                    i += i2;
                    dXBoolean.skipIndex = 0;
                }
            }
            i++;
        }
        if (!z) {
            DXExprRecorder.getInstance().doBeforeEvaluateMethodWithDataOarserAndArgsAndContext(this, dXAbsFastReturnDinamicDataParser, objArr, dXRuntimeContext);
            if (iDXDataParser instanceof DXDataParserDxEventProp) {
                objEvalWithArgs = ((DXDataParserDxEventProp) iDXDataParser).evalWithEvent(dXEvent, objArr, dXRuntimeContext);
            } else {
                objEvalWithArgs = iDXDataParser.evalWithArgs(objArr, dXRuntimeContext);
            }
            objEvalWithArgs2 = objEvalWithArgs;
            DXExprRecorder.getInstance().doAfterEvaluateMethodWithResult(this, objEvalWithArgs2, dXRuntimeContext);
        }
        return objEvalWithArgs2;
    }

    public IDXDataParser getDataParser(DXRuntimeContext dXRuntimeContext, long j) {
        if (dXRuntimeContext == null || dXRuntimeContext.getParserMap() == null) {
            return null;
        }
        return dXRuntimeContext.getParserMap().get(j);
    }
}
