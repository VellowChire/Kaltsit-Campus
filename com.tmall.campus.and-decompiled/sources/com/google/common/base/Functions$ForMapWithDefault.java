package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class Functions$ForMapWithDefault<K, V> implements Function<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map, V v) {
        this.map = (Map) Preconditions.checkNotNull(map);
        this.defaultValue = v;
    }

    @Override // com.google.common.base.Function
    public V apply(K k) {
        V v = this.map.get(k);
        if (v != null || this.map.containsKey(k)) {
            return (V) NullnessCasts.uncheckedCastNullableTToT(v);
        }
        return this.defaultValue;
    }

    @Override // com.google.common.base.Function
    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Functions$ForMapWithDefault)) {
            return false;
        }
        Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
        return this.map.equals(functions$ForMapWithDefault.map) && Objects.equal(this.defaultValue, functions$ForMapWithDefault.defaultValue);
    }

    public int hashCode() {
        return Objects.hashCode(this.map, this.defaultValue);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        String strValueOf2 = String.valueOf(this.defaultValue);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb.append("Functions.forMap(");
        sb.append(strValueOf);
        sb.append(", defaultValue=");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
