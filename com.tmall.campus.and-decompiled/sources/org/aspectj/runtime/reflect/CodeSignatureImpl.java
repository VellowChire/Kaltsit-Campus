package org.aspectj.runtime.reflect;

import org.aspectj.lang.Signature;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CodeSignatureImpl extends MemberSignatureImpl implements Signature {
    public Class[] exceptionTypes;
    public String[] parameterNames;
    public Class[] parameterTypes;

    public CodeSignatureImpl(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        super(i, str, cls);
        this.parameterTypes = clsArr;
        this.parameterNames = strArr;
        this.exceptionTypes = clsArr2;
    }

    public Class[] getParameterTypes() {
        if (this.parameterTypes == null) {
            this.parameterTypes = extractTypes(3);
        }
        return this.parameterTypes;
    }

    public Class[] getExceptionTypes() {
        if (this.exceptionTypes == null) {
            this.exceptionTypes = extractTypes(5);
        }
        return this.exceptionTypes;
    }
}
