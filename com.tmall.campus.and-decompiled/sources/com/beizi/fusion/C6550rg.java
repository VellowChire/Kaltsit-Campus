package com.beizi.fusion;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.beizi.fusion.rg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6550rg implements Closeable, Flushable {

    /* JADX INFO: renamed from: l */
    private static final Pattern f26094l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: m */
    private static final String[] f26095m = new String[128];

    /* JADX INFO: renamed from: n */
    private static final String[] f26096n;

    /* JADX INFO: renamed from: a */
    private final Writer f26097a;

    /* JADX INFO: renamed from: b */
    private int[] f26098b = new int[32];

    /* JADX INFO: renamed from: c */
    private int f26099c = 0;

    /* JADX INFO: renamed from: d */
    private C6276i8 f26100d;

    /* JADX INFO: renamed from: e */
    private String f26101e;

    /* JADX INFO: renamed from: f */
    private String f26102f;

    /* JADX INFO: renamed from: g */
    private boolean f26103g;

    /* JADX INFO: renamed from: h */
    private EnumC6503po f26104h;

    /* JADX INFO: renamed from: i */
    private boolean f26105i;

    /* JADX INFO: renamed from: j */
    private String f26106j;

    /* JADX INFO: renamed from: k */
    private boolean f26107k;

    static {
        for (int i = 0; i <= 31; i++) {
            f26095m[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f26095m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f26096n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C6550rg(Writer writer) {
        m24147a(6);
        this.f26104h = EnumC6503po.LEGACY_STRICT;
        this.f26107k = true;
        Objects.requireNonNull(writer, "out == null");
        this.f26097a = writer;
        m24160a(C6276i8.f24568d);
    }

    /* JADX INFO: renamed from: j */
    private void m24152j() throws IOException {
        if (this.f26103g) {
            return;
        }
        this.f26097a.write(this.f26100d.m22089b());
        int i = this.f26099c;
        for (int i2 = 1; i2 < i; i2++) {
            this.f26097a.write(this.f26100d.m22088a());
        }
    }

    /* JADX INFO: renamed from: l */
    private int m24153l() {
        int i = this.f26099c;
        if (i != 0) {
            return this.f26098b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: m */
    private void m24154m() throws IOException {
        if (this.f26106j != null) {
            m24146a();
            m24151b(this.f26106j);
            this.f26106j = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24160a(C6276i8 c6276i8) {
        Objects.requireNonNull(c6276i8);
        this.f26100d = c6276i8;
        this.f26102f = SymbolExpUtil.SYMBOL_COMMA;
        if (c6276i8.m22090c()) {
            this.f26101e = ResponseProtocolType.COMMENT;
            if (this.f26100d.m22089b().isEmpty()) {
                this.f26102f = ", ";
            }
        } else {
            this.f26101e = SymbolExpUtil.SYMBOL_COLON;
        }
        this.f26103g = this.f26100d.m22089b().isEmpty() && this.f26100d.m22088a().isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public final void m24163b(boolean z) {
        this.f26107k = z;
    }

    /* JADX INFO: renamed from: c */
    public C6550rg m24164c() throws IOException {
        m24154m();
        return m24144a(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26097a.close();
        int i = this.f26099c;
        if (i > 1 || (i == 1 && this.f26098b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f26099c = 0;
    }

    /* JADX INFO: renamed from: d */
    public C6550rg m24167d() throws IOException {
        m24154m();
        return m24144a(3, DinamicTokenizer.TokenLBR);
    }

    /* JADX INFO: renamed from: e */
    public C6550rg m24168e() {
        return m24145a(1, 2, ']');
    }

    /* JADX INFO: renamed from: f */
    public C6550rg m24169f() {
        return m24145a(3, 5, DinamicTokenizer.TokenRBR);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f26099c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f26097a.flush();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m24170g() {
        return this.f26107k;
    }

    /* JADX INFO: renamed from: h */
    public final EnumC6503po m24171h() {
        return this.f26104h;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m24172i() {
        return this.f26105i;
    }

    /* JADX INFO: renamed from: k */
    public C6550rg m24173k() throws IOException {
        if (this.f26106j != null) {
            if (!this.f26107k) {
                this.f26106j = null;
                return this;
            }
            m24154m();
        }
        m24149b();
        this.f26097a.write("null");
        return this;
    }

    /* JADX INFO: renamed from: b */
    private void m24150b(int i) {
        this.f26098b[this.f26099c - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24151b(String str) throws IOException {
        String str2;
        String[] strArr = this.f26105i ? f26096n : f26095m;
        this.f26097a.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.f26097a.write(str, i, i2 - i);
                    }
                    this.f26097a.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                this.f26097a.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f26097a.write(str, i, length - i);
        }
        this.f26097a.write(34);
    }

    /* JADX INFO: renamed from: c */
    public C6550rg m24165c(String str) throws IOException {
        if (str == null) {
            return m24173k();
        }
        m24154m();
        m24149b();
        m24151b(str);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6550rg m24166c(boolean z) throws IOException {
        m24154m();
        m24149b();
        this.f26097a.write(z ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m24161a(EnumC6503po enumC6503po) {
        Objects.requireNonNull(enumC6503po);
        this.f26104h = enumC6503po;
    }

    /* JADX INFO: renamed from: a */
    public final void m24162a(boolean z) {
        this.f26105i = z;
    }

    /* JADX INFO: renamed from: a */
    private C6550rg m24144a(int i, char c) throws IOException {
        m24149b();
        m24147a(i);
        this.f26097a.write(c);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C6550rg m24145a(int i, int i2, char c) throws IOException {
        int iM24153l = m24153l();
        if (iM24153l != i2 && iM24153l != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f26106j == null) {
            this.f26099c--;
            if (iM24153l == i2) {
                m24152j();
            }
            this.f26097a.write(c);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f26106j);
    }

    /* JADX INFO: renamed from: b */
    private void m24149b() throws IOException {
        int iM24153l = m24153l();
        if (iM24153l == 1) {
            m24150b(2);
            m24152j();
            return;
        }
        if (iM24153l == 2) {
            this.f26097a.append((CharSequence) this.f26102f);
            m24152j();
        } else {
            if (iM24153l != 4) {
                if (iM24153l != 6) {
                    if (iM24153l != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (this.f26104h != EnumC6503po.LENIENT) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                m24150b(7);
                return;
            }
            this.f26097a.append((CharSequence) this.f26101e);
            m24150b(5);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24147a(int i) {
        int i2 = this.f26099c;
        int[] iArr = this.f26098b;
        if (i2 == iArr.length) {
            this.f26098b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f26098b;
        int i3 = this.f26099c;
        this.f26099c = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24159a(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f26106j == null) {
            int iM24153l = m24153l();
            if (iM24153l != 3 && iM24153l != 5) {
                throw new IllegalStateException("Please begin an object before writing a name.");
            }
            this.f26106j = str;
            return this;
        }
        throw new IllegalStateException("Already wrote a name, expecting a value.");
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24157a(Boolean bool) throws IOException {
        if (bool == null) {
            return m24173k();
        }
        m24154m();
        m24149b();
        this.f26097a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24155a(double d) throws IOException {
        m24154m();
        if (this.f26104h != EnumC6503po.LENIENT && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        m24149b();
        this.f26097a.append((CharSequence) Double.toString(d));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24156a(long j) throws IOException {
        m24154m();
        m24149b();
        this.f26097a.write(Long.toString(j));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6550rg m24158a(Number number) throws IOException {
        if (number == null) {
            return m24173k();
        }
        m24154m();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (!m24148a(cls)) {
            if (!string.equals("-Infinity") && !string.equals(AtomString.ATOM_EXT_Infinity) && !string.equals(AtomString.ATOM_EXT_NaN)) {
                if (cls != Float.class && cls != Double.class && !f26094l.matcher(string).matches()) {
                    throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
                }
            } else if (this.f26104h != EnumC6503po.LENIENT) {
                throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
            }
        }
        m24149b();
        this.f26097a.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m24148a(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* JADX INFO: renamed from: a */
    private void m24146a() throws IOException {
        int iM24153l = m24153l();
        if (iM24153l == 5) {
            this.f26097a.write(this.f26102f);
        } else if (iM24153l != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m24152j();
        m24150b(4);
    }
}
