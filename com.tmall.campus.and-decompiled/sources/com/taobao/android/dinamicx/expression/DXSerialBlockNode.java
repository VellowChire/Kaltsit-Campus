package com.taobao.android.dinamicx.expression;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXSerialBlockNode extends DXExprNode {
    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public byte getType() {
        return (byte) 4;
    }

    @Override // com.taobao.android.dinamicx.expression.DXExprNode
    public Object evaluate(@Nullable DXEvent dXEvent, DXRuntimeContext dXRuntimeContext) {
        List<DXExprNode> list = this.children;
        if (list == null) {
            return null;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            Object objEvaluate = this.children.get(i).evaluate(dXEvent, dXRuntimeContext);
            if (objEvaluate != null) {
                arrayList.add(objEvaluate.toString());
            }
        }
        return arrayList;
    }

    public DXSerialBlockNode() {
        this.type = (byte) 4;
        this.name = "branch";
    }
}
