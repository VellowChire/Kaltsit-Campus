package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$SupplierFunction<F, T> implements Function<F, T>, Serializable {
    private static final long serialVersionUID = 0;
    private final Supplier<T> supplier;

    private Functions$SupplierFunction(Supplier<T> supplier) {
        this.supplier = (Supplier) Preconditions.checkNotNull(supplier);
    }

    @Override // com.google.common.base.Function
    public T apply(F f) {
        return this.supplier.get();
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.supplier);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
        sb.append("Functions.forSupplier(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
