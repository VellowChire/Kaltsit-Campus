package com.beizi.fusion;

import java.math.BigDecimal;

/* JADX INFO: renamed from: com.beizi.fusion.wg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6690wg extends Number {

    /* JADX INFO: renamed from: a */
    private final String f27091a;

    public C6690wg(String str) {
        this.f27091a = str;
    }

    /* JADX INFO: renamed from: a */
    private BigDecimal m25329a() {
        return AbstractC6609tj.m24665b(this.f27091a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f27091a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6690wg) {
            return this.f27091a.equals(((C6690wg) obj).f27091a);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f27091a);
    }

    public int hashCode() {
        return this.f27091a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f27091a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f27091a);
            }
        } catch (NumberFormatException unused2) {
            return m25329a().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f27091a);
        } catch (NumberFormatException unused) {
            return m25329a().longValue();
        }
    }

    public String toString() {
        return this.f27091a;
    }
}
