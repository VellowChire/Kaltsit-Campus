package com.taobao.opentracing.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Reference {
    public final String referenceType;
    public final OTSpanContext spanContext;

    public Reference(OTSpanContext oTSpanContext, String str) {
        this.spanContext = oTSpanContext;
        this.referenceType = str;
    }

    public OTSpanContext getSpanContext() {
        return this.spanContext;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Reference reference = (Reference) obj;
        return this.spanContext.equals(reference.spanContext) && this.referenceType.equals(reference.referenceType);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.spanContext, this.referenceType});
    }
}
