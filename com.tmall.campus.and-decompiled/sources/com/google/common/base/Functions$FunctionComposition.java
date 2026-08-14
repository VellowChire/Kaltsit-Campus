package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$FunctionComposition<A, B, C> implements Function<A, C>, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f */
    private final Function<A, ? extends B> f52543f;

    /* JADX INFO: renamed from: g */
    private final Function<B, C> f52544g;

    public Functions$FunctionComposition(Function<B, C> function, Function<A, ? extends B> function2) {
        this.f52544g = (Function) Preconditions.checkNotNull(function);
        this.f52543f = (Function) Preconditions.checkNotNull(function2);
    }

    @Override // com.google.common.base.Function
    public C apply(A a) {
        return (C) this.f52544g.apply(this.f52543f.apply(a));
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Functions$FunctionComposition)) {
            return false;
        }
        Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
        return this.f52543f.equals(functions$FunctionComposition.f52543f) && this.f52544g.equals(functions$FunctionComposition.f52544g);
    }

    public int hashCode() {
        return this.f52543f.hashCode() ^ this.f52544g.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f52544g);
        String strValueOf2 = String.valueOf(this.f52543f);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
