package org.aspectj.runtime.reflect;

import mtopsdk.common.util.SymbolExpUtil;
import org.aspectj.lang.reflect.SourceLocation;

/* JADX INFO: loaded from: classes8.dex */
public class SourceLocationImpl implements SourceLocation {
    public String fileName;
    public int line;
    public Class withinType;

    public SourceLocationImpl(Class cls, String str, int i) {
        this.withinType = cls;
        this.fileName = str;
        this.line = i;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getLine() {
        return this.line;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getFileName());
        stringBuffer.append(SymbolExpUtil.SYMBOL_COLON);
        stringBuffer.append(getLine());
        return stringBuffer.toString();
    }
}
