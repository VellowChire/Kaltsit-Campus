package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$ConstantFunction<E> implements Function<Object, E>, Serializable {
    private static final long serialVersionUID = 0;
    private final E value;

    public Functions$ConstantFunction(E e) {
        this.value = e;
    }

    @Override // com.google.common.base.Function
    public E apply(@CheckForNull Object obj) {
        return this.value;
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return Objects.equal(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e = this.value;
        if (e == null) {
            return 0;
        }
        return e.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.value);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
        sb.append("Functions.constant(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
