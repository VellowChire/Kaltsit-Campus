package com.alibaba.wireless.security.open.litevm;

import com.alibaba.wireless.security.open.litevm.LiteVMParamType;

/* JADX INFO: loaded from: classes2.dex */
public class LiteVMParameterWrapper {

    /* JADX INFO: renamed from: a */
    private LiteVMParamType.PARAM_TYPE f4584a;

    /* JADX INFO: renamed from: b */
    private Object f4585b;

    public LiteVMParameterWrapper(LiteVMParamType.PARAM_TYPE param_type, Object obj) {
        this.f4584a = param_type;
        this.f4585b = obj;
    }

    public int getType() {
        return this.f4584a.getValue();
    }

    public Object getValue() {
        return this.f4585b;
    }
}
