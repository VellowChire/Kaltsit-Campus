package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$PredicateFunction<T> implements Function<T, Boolean>, Serializable {
    private static final long serialVersionUID = 0;
    private final Predicate<T> predicate;

    private Functions$PredicateFunction(Predicate<T> predicate) {
        this.predicate = (Predicate) Preconditions.checkNotNull(predicate);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.common.base.Function
    public Boolean apply(T t) {
        return Boolean.valueOf(this.predicate.apply(t));
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.predicate);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
        sb.append("Functions.forPredicate(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
