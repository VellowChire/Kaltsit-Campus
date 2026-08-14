package com.taobao.android.dinamicx.expression;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;

/* JADX INFO: loaded from: classes6.dex */
public class DXBranchBlockNode extends DXExprNode {
    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public byte getType() {
        return (byte) 5;
    }

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public Object evaluate(@Nullable DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        int size = this.children.size();
        if (size <= 1) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            Object objEvaluate = this.children.get(i).evaluate(dXEvent, dXRuntimeContext);
            if (objEvaluate != null) {
                return objEvaluate;
            }
        }
        return null;
    }

    public DXBranchBlockNode() {
        this.type = (byte) 5;
        this.name = "branch";
    }
}
