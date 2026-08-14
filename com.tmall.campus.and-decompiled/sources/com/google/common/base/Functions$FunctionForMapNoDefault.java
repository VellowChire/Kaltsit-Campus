package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map) {
        this.map = (Map) Preconditions.checkNotNull(map);
    }

    @Override // com.google.common.base.Function
    public V apply(K k) {
        V v = this.map.get(k);
        Preconditions.checkArgument(v != null || this.map.containsKey(k), "Key '%s' not present in map", k);
        return (V) NullnessCasts.uncheckedCastNullableTToT(v);
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
        sb.append("Functions.forMap(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
