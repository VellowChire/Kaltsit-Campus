package com.beizi.fusion;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.og */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6467og extends AbstractC6283ig {

    /* JADX INFO: renamed from: a */
    private final Object f25562a;

    public C6467og(Number number) {
        Objects.requireNonNull(number);
        this.f25562a = number;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m23502a(C6467og c6467og) {
        Object obj = c6467og.f25562a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6467og.class != obj.getClass()) {
            return false;
        }
        C6467og c6467og = (C6467og) obj;
        if (this.f25562a == null) {
            return c6467og.f25562a == null;
        }
        if (m23502a(this) && m23502a(c6467og)) {
            return ((this.f25562a instanceof BigInteger) || (c6467og.f25562a instanceof BigInteger)) ? m23504i().equals(c6467og.m23504i()) : m23507l().longValue() == c6467og.m23507l().longValue();
        }
        Object obj2 = this.f25562a;
        if (obj2 instanceof Number) {
            Object obj3 = c6467og.f25562a;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m23503h().compareTo(c6467og.m23503h()) == 0;
                }
                double dM23506k = m23506k();
                double dM23506k2 = c6467og.m23506k();
                return dM23506k == dM23506k2 || (Double.isNaN(dM23506k) && Double.isNaN(dM23506k2));
            }
        }
        return obj2.equals(c6467og.f25562a);
    }

    /* JADX INFO: renamed from: h */
    public BigDecimal m23503h() {
        Object obj = this.f25562a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : AbstractC6609tj.m24665b(m23508m());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f25562a == null) {
            return 31;
        }
        if (m23502a(this)) {
            jDoubleToLongBits = m23507l().longValue();
        } else {
            Object obj = this.f25562a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m23507l().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    /* JADX INFO: renamed from: i */
    public BigInteger m23504i() {
        Object obj = this.f25562a;
        return obj instanceof BigInteger ? (BigInteger) obj : m23502a(this) ? BigInteger.valueOf(m23507l().longValue()) : AbstractC6609tj.m24666c(m23508m());
    }

    /* JADX INFO: renamed from: j */
    public boolean m23505j() {
        return m23509n() ? ((Boolean) this.f25562a).booleanValue() : Boolean.parseBoolean(m23508m());
    }

    /* JADX INFO: renamed from: k */
    public double m23506k() {
        return m23510o() ? m23507l().doubleValue() : Double.parseDouble(m23508m());
    }

    /* JADX INFO: renamed from: l */
    public Number m23507l() {
        Object obj = this.f25562a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C6690wg((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* JADX INFO: renamed from: m */
    public String m23508m() {
        Object obj = this.f25562a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m23510o()) {
            return m23507l().toString();
        }
        if (m23509n()) {
            return ((Boolean) this.f25562a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f25562a.getClass());
    }

    /* JADX INFO: renamed from: n */
    public boolean m23509n() {
        return this.f25562a instanceof Boolean;
    }

    /* JADX INFO: renamed from: o */
    public boolean m23510o() {
        return this.f25562a instanceof Number;
    }

    public C6467og(String str) {
        Objects.requireNonNull(str);
        this.f25562a = str;
    }
}
