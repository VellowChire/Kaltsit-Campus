package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxcommon.expression.DXExprStack;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionVarPool {
    private static final int POOL_SIZE = 10;
    private final DXExprStack<DXExpressionVar> objectPool = new DXExprStack<>(10);

    public DXExpressionVarPool() {
        for (int i = 0; i < 10; i++) {
            this.objectPool.push(new DXExpressionVar());
        }
    }

    public DXExpressionVar acquireObject() {
        if (this.objectPool.size() > 0) {
            return this.objectPool.pop();
        }
        return new DXExpressionVar();
    }

    public void releaseObject(DXExpressionVar dXExpressionVar) {
        if (dXExpressionVar == null || dXExpressionVar == DXExpressionVar.NULL_VAR || dXExpressionVar == DXExpressionVar.VOID_VAR || dXExpressionVar == DXExpressionVar.TRUE_VAR || dXExpressionVar == DXExpressionVar.FALSE_VAR || this.objectPool.size() == 10) {
            return;
        }
        dXExpressionVar.reset();
        this.objectPool.push(dXExpressionVar);
    }

    public boolean isEmpty() {
        return this.objectPool.size() == 0;
    }

    public DXExpressionVar ofString(String str) {
        if (str == null) {
            return DXExpressionVar.ofNull();
        }
        DXExpressionVar dXExpressionVarAcquireObject = acquireObject();
        dXExpressionVarAcquireObject.copyWithString(str);
        return dXExpressionVarAcquireObject;
    }

    public DXExpressionVar ofDouble(double d) {
        DXExpressionVar dXExpressionVarAcquireObject = acquireObject();
        dXExpressionVarAcquireObject.copyWithDouble(d);
        return dXExpressionVarAcquireObject;
    }

    public DXExpressionVar ofInt(long j) {
        DXExpressionVar dXExpressionVarAcquireObject = acquireObject();
        dXExpressionVarAcquireObject.copyWithInt(j);
        return dXExpressionVarAcquireObject;
    }

    public DXExpressionVar ofVar(DXExpressionVar dXExpressionVar) {
        DXExpressionVar dXExpressionVarAcquireObject = acquireObject();
        dXExpressionVarAcquireObject.type = dXExpressionVar.type;
        dXExpressionVarAcquireObject.fload = dXExpressionVar.fload;
        dXExpressionVarAcquireObject.load = dXExpressionVar.load;
        dXExpressionVarAcquireObject.oload = dXExpressionVar.oload;
        return dXExpressionVarAcquireObject;
    }
}
