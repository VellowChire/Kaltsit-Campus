package com.smartdigimkt.p1405s4;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.anythink.china.p097a.C4422c;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.smartdigimkt.p1412t4.InterfaceC18970a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.s4.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractSharedPreferencesC18870b implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: u */
    public static final byte[] f68896u = new byte[0];

    /* JADX INFO: renamed from: v */
    public static final int[] f68897v = {0, 1, 4, 4, 8, 8};

    /* JADX INFO: renamed from: w */
    public static final int f68898w;

    /* JADX INFO: renamed from: x */
    public static final int f68899x;

    /* JADX INFO: renamed from: a */
    public final String f68900a;

    /* JADX INFO: renamed from: b */
    public final String f68901b;

    /* JADX INFO: renamed from: c */
    public final HashMap f68902c;

    /* JADX INFO: renamed from: e */
    public int f68904e;

    /* JADX INFO: renamed from: f */
    public long f68905f;

    /* JADX INFO: renamed from: h */
    public C18889q f68907h;

    /* JADX INFO: renamed from: i */
    public int f68908i;

    /* JADX INFO: renamed from: j */
    public int f68909j;

    /* JADX INFO: renamed from: l */
    public String f68911l;

    /* JADX INFO: renamed from: q */
    public int f68916q;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18970a f68903d = AbstractC18891s.f68943a;

    /* JADX INFO: renamed from: g */
    public final HashMap f68906g = new HashMap();

    /* JADX INFO: renamed from: k */
    public final ArrayList f68910k = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final C18877e0 f68912m = new C18877e0();

    /* JADX INFO: renamed from: n */
    public final C18877e0 f68913n = new C18877e0();

    /* JADX INFO: renamed from: o */
    public final C18888p f68914o = new C18888p();

    /* JADX INFO: renamed from: p */
    public final ExecutorC18892t f68915p = new ExecutorC18892t();

    /* JADX INFO: renamed from: r */
    public final ArrayList f68917r = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final ArrayList f68918s = new ArrayList();

    /* JADX INFO: renamed from: t */
    public final Handler f68919t = new Handler(Looper.getMainLooper());

    static {
        int iM77661a = AbstractC18873c0.m77661a();
        f68898w = iM77661a;
        f68899x = Math.max(iM77661a, 32768);
    }

    public AbstractSharedPreferencesC18870b(String str, String str2, C18869a0[] c18869a0Arr) {
        this.f68900a = str;
        this.f68901b = str2;
        HashMap map = new HashMap();
        if (c18869a0Arr != null) {
            for (C18869a0 c18869a0 : c18869a0Arr) {
                c18869a0.getClass();
                if (map.containsKey("StringSet")) {
                    m77648c("duplicate encoder tag:StringSet");
                } else {
                    map.put("StringSet", c18869a0);
                }
            }
        }
        map.put("StringSet", C18869a0.f68895a);
        this.f68902c = map;
    }

    /* JADX INFO: renamed from: a */
    public static int m77614a(int i, int i2) {
        if (i2 >= 268435456) {
            throw new IllegalStateException("data size out of limit");
        }
        int i3 = f68898w;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            i <<= 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static long m77615a(int i, long j) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m77617c(int i) {
        return (i & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77621a();

    /* JADX INFO: renamed from: a */
    public abstract void mo77622a(byte b, int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo77624a(int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo77625a(int i, int i2, int i3);

    /* JADX INFO: renamed from: a */
    public abstract void mo77626a(int i, int i2, long j);

    /* JADX INFO: renamed from: a */
    public abstract void mo77627a(int i, long j, long j2);

    /* JADX INFO: renamed from: a */
    public abstract void mo77629a(int i, byte[] bArr);

    /* JADX INFO: renamed from: b */
    public final void m77646b(final String str) {
        AbstractC18891s.m77687a().execute(new Runnable() { // from class: com.smartdigimkt.s4.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m77655g(str);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo77647c();

    @Override // android.content.SharedPreferences
    public final synchronized boolean contains(String str) {
        return this.f68906g.containsKey(str);
    }

    /* JADX INFO: renamed from: d */
    public void mo77650d() {
        this.f68904e = 12;
        this.f68905f = 0L;
        this.f68906g.clear();
        C18877e0 c18877e0 = this.f68913n;
        synchronized (c18877e0) {
            c18877e0.f68925a.clear();
            c18877e0.m77669a();
        }
        this.f68912m.m77671b();
        this.f68916q = 0;
        this.f68917r.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m77651e() {
        mo77650d();
        C18889q c18889q = this.f68907h;
        if (c18889q == null || c18889q.f68941b.length != f68898w) {
            this.f68907h = new C18889q(0, new byte[f68898w]);
        } else {
            c18889q.m77682a(4, 0L);
        }
        this.f68907h.m77684b(0, 0);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo77652e(String str);

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo77653f();

    /* JADX INFO: renamed from: f */
    public final void m77654f(String str) {
        InterfaceC18970a interfaceC18970a = this.f68903d;
        if (interfaceC18970a != null) {
            interfaceC18970a.mo77674a(this.f68901b, str);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m77655g(String str) {
        RunnableC18886n runnableC18886n = (RunnableC18886n) this.f68914o.f68939a.get(str);
        if (runnableC18886n != null) {
            runnableC18886n.f68937c.set(true);
            return;
        }
        AbstractC18873c0.m77663a(new File(this.f68900a + this.f68901b, str));
    }

    @Override // android.content.SharedPreferences
    public final synchronized Map getAll() {
        Object objValueOf;
        int size = this.f68906g.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry entry : this.f68906g.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC18874d abstractC18874d = (AbstractC18874d) entry.getValue();
            switch (abstractC18874d.mo77659a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((C18876e) abstractC18874d).f68924b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((C18880h) abstractC18874d).f68929b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((C18879g) abstractC18874d).f68928b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((C18881i) abstractC18874d).f68930b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((C18878f) abstractC18874d).f68927b);
                    break;
                case 6:
                    C18883k c18883k = (C18883k) abstractC18874d;
                    objValueOf = c18883k.f68934e ? m77619a(c18883k) : c18883k.f68931b;
                    break;
                case 7:
                    C18872c c18872c = (C18872c) abstractC18874d;
                    objValueOf = c18872c.f68934e ? m77642a(c18872c) : c18872c.f68931b;
                    break;
                case 8:
                    C18882j c18882j = (C18882j) abstractC18874d;
                    objValueOf = c18882j.f68934e ? m77620a(c18882j) : c18882j.f68931b;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            if (objValueOf != null) {
                map.put(str, objValueOf);
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final synchronized boolean getBoolean(String str, boolean z) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 1) {
            z = ((C18876e) abstractC18874d).f68924b;
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public final synchronized float getFloat(String str, float f) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 3) {
            f = ((C18879g) abstractC18874d).f68928b;
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public final synchronized int getInt(String str, int i) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 2) {
            i = ((C18880h) abstractC18874d).f68929b;
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public final synchronized long getLong(String str, long j) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 4) {
            j = ((C18881i) abstractC18874d).f68930b;
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public final synchronized String getString(String str, String str2) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 6) {
            C18883k c18883k = (C18883k) abstractC18874d;
            if (!c18883k.f68934e) {
                return (String) c18883k.f68931b;
            }
            Object objM77668a = this.f68913n.m77668a(str);
            if (objM77668a instanceof String) {
                return (String) objM77668a;
            }
            String strM77619a = m77619a(c18883k);
            if (strM77619a != null && !strM77619a.isEmpty()) {
                this.f68913n.m77670a(strM77619a, str);
                return strM77619a;
            }
            remove(str);
            return str2;
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Set set2;
        synchronized (this) {
            set2 = (Set) m77649d(str);
        }
        return set2 != null ? set2 : set;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m77656h(final String str) {
        if (this.f68918s.isEmpty()) {
            return;
        }
        for (final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.f68918s) {
            this.f68919t.post(new Runnable() { // from class: com.smartdigimkt.s4.b$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m77630a(onSharedPreferenceChangeListener, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo77657i(String str);

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putBoolean(String str, boolean z) {
        try {
            m77616a(str);
            mo77647c();
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null && abstractC18874d.mo77659a() != 1) {
                remove(str);
                abstractC18874d = null;
            }
            C18876e c18876e = (C18876e) abstractC18874d;
            if (c18876e == null) {
                m77633a(str, (byte) 1, f68897v[1]);
                C18889q c18889q = this.f68907h;
                int i = c18889q.f68942c;
                c18889q.m77681a(z ? (byte) 1 : (byte) 0);
                mo77653f();
                this.f68906g.put(str, new C18876e(i, z));
                mo77652e(str);
            } else if (c18876e.f68924b != z) {
                c18876e.f68924b = z;
                mo77622a(z ? (byte) 1 : (byte) 0, c18876e.f68922a);
                mo77652e(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putFloat(String str, float f) {
        try {
            m77616a(str);
            mo77647c();
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null && abstractC18874d.mo77659a() != 3) {
                remove(str);
                abstractC18874d = null;
            }
            C18879g c18879g = (C18879g) abstractC18874d;
            if (c18879g == null) {
                m77633a(str, (byte) 3, f68897v[3]);
                C18889q c18889q = this.f68907h;
                int i = c18889q.f68942c;
                int iFloatToRawIntBits = Float.floatToRawIntBits(f);
                byte[] bArr = c18889q.f68941b;
                int i2 = c18889q.f68942c;
                bArr[i2] = (byte) iFloatToRawIntBits;
                bArr[i2 + 1] = (byte) (iFloatToRawIntBits >> 8);
                bArr[i2 + 2] = (byte) (iFloatToRawIntBits >> 16);
                c18889q.f68942c = i2 + 4;
                bArr[i2 + 3] = (byte) (iFloatToRawIntBits >> 24);
                mo77653f();
                this.f68906g.put(str, new C18879g(i, f));
                mo77652e(str);
            } else if (c18879g.f68928b != f) {
                int iFloatToRawIntBits2 = Float.floatToRawIntBits(f);
                C18889q c18889q2 = this.f68907h;
                int i3 = c18879g.f68922a;
                byte[] bArr2 = c18889q2.f68941b;
                long j = ((long) (((bArr2[i3 + 3] << 24) | ((((bArr2[i3 + 1] & 255) << 8) | (bArr2[i3] & 255)) | ((bArr2[i3 + 2] & 255) << 16))) ^ iFloatToRawIntBits2)) & 4294967295L;
                c18879g.f68928b = f;
                mo77626a(iFloatToRawIntBits2, i3, j);
                mo77652e(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putInt(String str, int i) {
        try {
            m77616a(str);
            mo77647c();
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null && abstractC18874d.mo77659a() != 2) {
                remove(str);
                abstractC18874d = null;
            }
            C18880h c18880h = (C18880h) abstractC18874d;
            if (c18880h == null) {
                m77633a(str, (byte) 2, f68897v[2]);
                C18889q c18889q = this.f68907h;
                int i2 = c18889q.f68942c;
                byte[] bArr = c18889q.f68941b;
                bArr[i2] = (byte) i;
                bArr[i2 + 1] = (byte) (i >> 8);
                bArr[i2 + 2] = (byte) (i >> 16);
                c18889q.f68942c = i2 + 4;
                bArr[i2 + 3] = (byte) (i >> 24);
                mo77653f();
                this.f68906g.put(str, new C18880h(i2, i));
                mo77652e(str);
            } else {
                int i3 = c18880h.f68929b;
                if (i3 != i) {
                    c18880h.f68929b = i;
                    mo77626a(i, c18880h.f68922a, ((long) (i3 ^ i)) & 4294967295L);
                    mo77652e(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putLong(String str, long j) {
        try {
            m77616a(str);
            mo77647c();
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null && abstractC18874d.mo77659a() != 4) {
                remove(str);
                abstractC18874d = null;
            }
            C18881i c18881i = (C18881i) abstractC18874d;
            if (c18881i == null) {
                m77633a(str, (byte) 4, f68897v[4]);
                C18889q c18889q = this.f68907h;
                int i = c18889q.f68942c;
                c18889q.m77682a(i, j);
                c18889q.f68942c += 8;
                mo77653f();
                this.f68906g.put(str, new C18881i(i, j));
                mo77652e(str);
            } else {
                long j2 = c18881i.f68930b;
                if (j2 != j) {
                    c18881i.f68930b = j;
                    mo77627a(c18881i.f68922a, j, j ^ j2);
                    mo77652e(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putString(String str, String str2) {
        try {
            m77616a(str);
            if (str2 == null) {
                remove(str);
            } else {
                AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
                if (abstractC18874d != null && abstractC18874d.mo77659a() != 6) {
                    remove(str);
                    abstractC18874d = null;
                }
                C18883k c18883k = (C18883k) abstractC18874d;
                if (c18883k != null && !c18883k.f68934e && str2.equals(c18883k.f68931b)) {
                    return this;
                }
                mo77647c();
                if (str2.length() * 3 < 4096) {
                    int iM77676a = C18889q.m77676a(str2);
                    boolean z = false;
                    if (c18883k == null) {
                        int iM77676a2 = C18889q.m77676a(str);
                        if (iM77676a2 > 255) {
                            throw new IllegalArgumentException("key's length must less than 256");
                        }
                        int i = iM77676a2 + 4;
                        int i2 = i + iM77676a;
                        this.f68909j = i2;
                        mo77624a(i2);
                        int i3 = this.f68904e;
                        this.f68908i = i3;
                        this.f68904e = this.f68909j + i3;
                        C18889q c18889q = this.f68907h;
                        c18889q.f68942c = i3;
                        c18889q.m77681a((byte) 6);
                        this.f68907h.m77681a((byte) iM77676a2);
                        if (iM77676a2 == str.length()) {
                            C18889q c18889q2 = this.f68907h;
                            str.getBytes(0, iM77676a2, c18889q2.f68941b, c18889q2.f68942c);
                            this.f68907h.f68942c += iM77676a2;
                        } else {
                            this.f68907h.m77685b(str);
                        }
                        C18889q c18889q3 = this.f68907h;
                        short s = (short) iM77676a;
                        byte[] bArr = c18889q3.f68941b;
                        int i4 = c18889q3.f68942c;
                        bArr[i4] = (byte) s;
                        c18889q3.f68942c = i4 + 2;
                        bArr[i4 + 1] = (byte) (s >> 8);
                        if (iM77676a == str2.length()) {
                            C18889q c18889q4 = this.f68907h;
                            str2.getBytes(0, iM77676a, c18889q4.f68941b, c18889q4.f68942c);
                        } else {
                            this.f68907h.m77685b(str2);
                        }
                        HashMap map = this.f68906g;
                        int i5 = this.f68908i;
                        map.put(str, new C18883k(i5, i5 + i, str2, iM77676a, false));
                        mo77653f();
                    } else {
                        int i6 = c18883k.f68922a;
                        int i7 = i6 - c18883k.f68932c;
                        int i8 = c18883k.f68933d;
                        if (i8 == iM77676a) {
                            this.f68905f = this.f68907h.m77679a(i6, i8) ^ this.f68905f;
                            if (iM77676a == str2.length()) {
                                str2.getBytes(0, iM77676a, this.f68907h.f68941b, c18883k.f68922a);
                            } else {
                                C18889q c18889q5 = this.f68907h;
                                c18889q5.f68942c = c18883k.f68922a;
                                c18889q5.m77685b(str2);
                            }
                            this.f68908i = c18883k.f68922a;
                            this.f68909j = iM77676a;
                        } else {
                            int i9 = i7 + iM77676a;
                            this.f68909j = i9;
                            mo77624a(i9);
                            int i10 = this.f68904e;
                            this.f68908i = i10;
                            this.f68904e = this.f68909j + i10;
                            C18889q c18889q6 = this.f68907h;
                            c18889q6.f68942c = i10;
                            c18889q6.m77681a((byte) 6);
                            int i11 = i7 - 3;
                            C18889q c18889q7 = this.f68907h;
                            byte[] bArr2 = c18889q7.f68941b;
                            System.arraycopy(bArr2, c18883k.f68932c + 1, bArr2, c18889q7.f68942c, i11);
                            C18889q c18889q8 = this.f68907h;
                            int i12 = c18889q8.f68942c + i11;
                            short s2 = (short) iM77676a;
                            byte[] bArr3 = c18889q8.f68941b;
                            bArr3[i12] = (byte) s2;
                            c18889q8.f68942c = i12 + 2;
                            bArr3[i12 + 1] = (byte) (s2 >> 8);
                            if (iM77676a == str2.length()) {
                                C18889q c18889q9 = this.f68907h;
                                str2.getBytes(0, iM77676a, c18889q9.f68941b, c18889q9.f68942c);
                            } else {
                                this.f68907h.m77685b(str2);
                            }
                            mo77623a((byte) 6, c18883k.f68932c, c18883k.f68922a + c18883k.f68933d);
                            str = c18883k.f68934e ? (String) c18883k.f68931b : null;
                            c18883k.f68934e = false;
                            int i13 = this.f68908i;
                            c18883k.f68932c = i13;
                            c18883k.f68922a = i13 + i7;
                            c18883k.f68933d = iM77676a;
                            z = true;
                        }
                        c18883k.f68931b = str2;
                        mo77653f();
                        if (z) {
                            mo77621a();
                        }
                        if (str != null) {
                            mo77657i(str);
                        }
                    }
                } else {
                    byte[] bytes = str2.isEmpty() ? f68896u : str2.getBytes(StandardCharsets.UTF_8);
                    if (bytes == null) {
                        m77632a(new Exception("Encrypt failed"));
                        return this;
                    }
                    m77636a(str, str2, bytes, c18883k, (byte) 6);
                }
                mo77652e(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor putStringSet(String str, Set set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                m77635a(str, set, C18869a0.f68895a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // android.content.SharedPreferences
    public final synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener == null) {
            return;
        }
        if (!this.f68918s.contains(onSharedPreferenceChangeListener)) {
            this.f68918s.add(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public final synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f68918s.remove(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m77643b() {
        try {
            AbstractC18873c0.m77663a(new File(this.f68900a, this.f68901b + ".kvc"));
            AbstractC18873c0.m77663a(new File(this.f68900a, this.f68901b + ".tmp"));
        } catch (Exception e) {
            m77632a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77648c(String str) {
        InterfaceC18970a interfaceC18970a = this.f68903d;
        if (interfaceC18970a != null) {
            interfaceC18970a.mo77675b(this.f68901b, new Exception(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77640a(File file) {
        long length = file.length();
        if (length != 0 && length < C4422c.f10184C) {
            int i = (int) length;
            int iM77614a = m77614a(f68898w, i);
            C18889q c18889q = this.f68907h;
            if (c18889q != null && c18889q.f68941b.length == iM77614a) {
                c18889q.f68942c = 0;
            } else {
                c18889q = new C18889q(0, new byte[iM77614a]);
                this.f68907h = c18889q;
            }
            byte[] bArr = c18889q.f68941b;
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            int i2 = 0;
            while (i2 < i) {
                try {
                    int i3 = randomAccessFile.read(bArr, i2, i - i2);
                    if (i3 < 0) {
                        break;
                    }
                    i2 += i3;
                } catch (Throwable th) {
                    AbstractC18873c0.m77662a(randomAccessFile);
                    throw th;
                }
            }
            AbstractC18873c0.m77662a(randomAccessFile);
            int iM77677a = c18889q.m77677a();
            if (iM77677a < 0) {
                return false;
            }
            int i4 = (-1073741825) & iM77677a;
            boolean zM77617c = m77617c(iM77677a);
            long jM77678a = c18889q.m77678a(c18889q.f68942c);
            c18889q.f68942c += 8;
            this.f68904e = i4 + 12;
            if (i4 >= 0 && i4 <= i - 12 && jM77678a == c18889q.m77679a(12, i4) && m77641a(zM77617c)) {
                this.f68905f = jM77678a;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m77644b(int i) {
        ArrayList arrayList = this.f68917r;
        Collections.sort(arrayList);
        C18868a c18868a = (C18868a) arrayList.get(0);
        int size = arrayList.size();
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 1; i4 < size; i4++) {
            C18868a c18868a2 = (C18868a) arrayList.get(i4);
            if (c18868a2.f68893a == c18868a.f68894b) {
                c18868a.f68894b = c18868a2.f68894b;
            } else {
                i3++;
                if (i3 != i4) {
                    arrayList.set(i3, c18868a2);
                }
                c18868a = c18868a2;
            }
        }
        int i5 = i3 + 1;
        if (size > i5) {
            arrayList.subList(i5, size).clear();
        }
        C18868a c18868a3 = (C18868a) this.f68917r.get(0);
        int i6 = c18868a3.f68893a;
        int i7 = this.f68904e;
        int i8 = i7 - this.f68916q;
        int i9 = i8 - 12;
        int i10 = i8 - i6;
        int i11 = i7 - i6;
        boolean z = i9 < i11 + i10;
        if (!z) {
            this.f68905f ^= this.f68907h.m77679a(i6, i11);
        }
        int size2 = this.f68917r.size();
        int i12 = size2 - 1;
        int i13 = this.f68904e - ((C18868a) this.f68917r.get(i12)).f68894b;
        int i14 = i13 > 0 ? size2 : i12;
        int[] iArr = new int[i14];
        int[] iArr2 = new int[i14];
        int i15 = c18868a3.f68893a;
        int i16 = c18868a3.f68894b;
        while (i2 < size2) {
            C18868a c18868a4 = (C18868a) this.f68917r.get(i2);
            int i17 = size2;
            int i18 = c18868a4.f68893a - i16;
            int i19 = i14;
            byte[] bArr = this.f68907h.f68941b;
            System.arraycopy(bArr, i16, bArr, i15, i18);
            int i20 = i2 - 1;
            iArr[i20] = i16;
            iArr2[i20] = i16 - i15;
            i15 += i18;
            i16 = c18868a4.f68894b;
            i2++;
            size2 = i17;
            i14 = i19;
        }
        int i21 = i14;
        if (i13 > 0) {
            byte[] bArr2 = this.f68907h.f68941b;
            System.arraycopy(bArr2, i16, bArr2, i15, i13);
            iArr[i12] = i16;
            iArr2[i12] = i16 - i15;
        }
        this.f68916q = 0;
        this.f68917r.clear();
        if (z) {
            this.f68905f = this.f68907h.m77679a(12, i9);
        } else {
            this.f68905f ^= this.f68907h.m77679a(i6, i10);
        }
        this.f68904e = i8;
        mo77625a(i6, i, i10);
        for (AbstractC18874d abstractC18874d : this.f68906g.values()) {
            int i22 = abstractC18874d.f68922a;
            if (i22 > i6) {
                int i23 = i21 - 1;
                int i24 = 0;
                while (true) {
                    if (i24 > i23) {
                        break;
                    }
                    int i25 = (i24 + i23) >>> 1;
                    int i26 = iArr[i25];
                    if (i26 >= i22) {
                        if (i26 <= i22) {
                            i23 = i25;
                            break;
                        }
                        i23 = i25 - 1;
                    } else {
                        i24 = i25 + 1;
                    }
                }
                int i27 = iArr2[i23];
                abstractC18874d.f68922a -= i27;
                if (abstractC18874d.mo77659a() >= 6) {
                    ((AbstractC18884l) abstractC18874d).f68932c -= i27;
                }
            }
        }
        m77654f("gc finish");
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Object m77649d(String str) {
        AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
        if (abstractC18874d != null && abstractC18874d.mo77659a() == 8) {
            C18882j c18882j = (C18882j) abstractC18874d;
            if (c18882j.f68934e) {
                Object objM77668a = this.f68913n.m77668a(str);
                if (objM77668a != null) {
                    return objM77668a;
                }
                LinkedHashSet linkedHashSetM77620a = m77620a(c18882j);
                if (linkedHashSetM77620a == null) {
                    remove(str);
                    return null;
                }
                this.f68913n.m77670a(linkedHashSetM77620a, str);
                return linkedHashSetM77620a;
            }
            return c18882j.f68931b;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0187, code lost:
    
        throw new java.lang.Exception("parse dara failed");
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m77641a(boolean z) {
        int i;
        Object objM77686c;
        if (z) {
            m77648c("miss cipher");
            return false;
        }
        C18889q c18889q = this.f68907h;
        c18889q.f68942c = 12;
        while (true) {
            try {
                int i2 = c18889q.f68942c;
                int i3 = this.f68904e;
                boolean z2 = true;
                if (i2 >= i3) {
                    if (i2 == i3) {
                        return true;
                    }
                    m77632a(new Exception("parse dara failed"));
                    return false;
                }
                byte[] bArr = c18889q.f68941b;
                int i4 = i2 + 1;
                c18889q.f68942c = i4;
                byte b = bArr[i2];
                byte b2 = (byte) (b & InterfaceC5106c.f17082c);
                if (b2 < 1 || b2 > 8) {
                    break;
                }
                int i5 = i2 + 2;
                c18889q.f68942c = i5;
                int i6 = bArr[i4] & 255;
                if (i6 == 0) {
                    throw new IllegalStateException("invalid key size");
                }
                if (b < 0) {
                    int i7 = i5 + i6;
                    c18889q.f68942c = i7;
                    if (b2 <= 5) {
                        i = f68897v[b2];
                    } else {
                        int i8 = bArr[i7] & 255;
                        c18889q.f68942c = i7 + 2;
                        i = ((short) ((bArr[i7 + 1] << 8) | i8)) & 65535;
                    }
                    int i9 = c18889q.f68942c + i;
                    c18889q.f68942c = i9;
                    this.f68916q = (i9 - i2) + this.f68916q;
                    this.f68917r.add(new C18868a(i2, i9));
                } else {
                    String strM77683b = c18889q.m77683b(i6);
                    int i10 = c18889q.f68942c;
                    if (b2 > 5) {
                        byte[] bArr2 = c18889q.f68941b;
                        int i11 = bArr2[i10] & 255;
                        int i12 = i10 + 2;
                        c18889q.f68942c = i12;
                        int i13 = ((short) ((bArr2[i10 + 1] << 8) | i11)) & 65535;
                        boolean z3 = (b & InterfaceC5106c.f17081b) != 0;
                        if (z3 && i13 != 32) {
                            throw new IllegalStateException("name size not match");
                        }
                        if (b2 == 6) {
                            this.f68906g.put(strM77683b, new C18883k(i2, i12, z3 ? c18889q.m77686c(i13) : c18889q.m77683b(i13), i13, z3));
                        } else if (b2 == 7) {
                            if (z3) {
                                objM77686c = c18889q.m77686c(i13);
                            } else {
                                objM77686c = new byte[i13];
                                System.arraycopy(bArr2, i12, objM77686c, 0, i13);
                                c18889q.f68942c += i13;
                            }
                            this.f68906g.put(strM77683b, new C18872c(i2, i12, objM77686c, i13, z3));
                        } else if (z3) {
                            this.f68906g.put(strM77683b, new C18882j(i2, i12, c18889q.m77686c(i13), i13, true));
                        } else {
                            m77628a(i13, strM77683b, i2, i10);
                            c18889q.f68942c = i12 + i13;
                        }
                    } else if (b2 == 1) {
                        HashMap map = this.f68906g;
                        byte[] bArr3 = c18889q.f68941b;
                        c18889q.f68942c = i10 + 1;
                        if (bArr3[i10] != 1) {
                            z2 = false;
                        }
                        map.put(strM77683b, new C18876e(i10, z2));
                    } else if (b2 == 2) {
                        this.f68906g.put(strM77683b, new C18880h(i10, c18889q.m77677a()));
                    } else if (b2 == 3) {
                        this.f68906g.put(strM77683b, new C18879g(i10, Float.intBitsToFloat(c18889q.m77677a())));
                    } else if (b2 != 4) {
                        HashMap map2 = this.f68906g;
                        long jM77678a = c18889q.m77678a(i10);
                        c18889q.f68942c += 8;
                        map2.put(strM77683b, new C18878f(i10, Double.longBitsToDouble(jM77678a)));
                    } else {
                        HashMap map3 = this.f68906g;
                        long jM77678a2 = c18889q.m77678a(i10);
                        c18889q.f68942c += 8;
                        map3.put(strM77683b, new C18881i(i10, jM77678a2));
                    }
                }
            } catch (Exception e) {
                m77632a(e);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77645b(Exception exc) {
        InterfaceC18970a interfaceC18970a = this.f68903d;
        if (interfaceC18970a != null) {
            interfaceC18970a.mo77673a(this.f68901b, exc);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77628a(int i, String str, int i2, int i3) throws Exception {
        C18889q c18889q = this.f68907h;
        byte[] bArr = c18889q.f68941b;
        int i4 = c18889q.f68942c;
        c18889q.f68942c = i4 + 1;
        int i5 = bArr[i4] & 255;
        String strM77686c = c18889q.m77686c(i5);
        C18869a0 c18869a0 = (C18869a0) this.f68902c.get(strM77686c);
        int i6 = i - (i5 + 1);
        if (i6 < 0) {
            throw new Exception("parse dara failed");
        }
        if (c18869a0 != null) {
            try {
                this.f68906g.put(str, new C18882j(i2, i3 + 2, c18869a0.m77612a(c18889q.f68941b, c18889q.f68942c, i6), i, false));
                return;
            } catch (Exception e) {
                m77632a(e);
                return;
            }
        }
        m77648c("object with tag: " + strM77686c + " without encoder");
    }

    /* JADX INFO: renamed from: a */
    public static void m77616a(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77631a(File file, File file2) {
        try {
            if (m77640a(file)) {
                return;
            }
        } catch (IOException e) {
            m77645b(e);
        }
        m77651e();
        try {
            if (m77640a(file2)) {
                return;
            }
        } catch (IOException e2) {
            m77645b(e2);
        }
        m77651e();
    }

    /* JADX INFO: renamed from: a */
    public void mo77623a(byte b, int i, int i2) {
        this.f68916q = (i2 - i) + this.f68916q;
        this.f68917r.add(new C18868a(i, i2));
        byte b2 = (byte) (b | (-128));
        byte[] bArr = this.f68907h.f68941b;
        this.f68905f = ((((long) (bArr[i] ^ b2)) & 255) << ((i & 7) << 3)) ^ this.f68905f;
        bArr[i] = b2;
    }

    /* JADX INFO: renamed from: a */
    public final void m77632a(Exception exc) {
        InterfaceC18970a interfaceC18970a = this.f68903d;
        if (interfaceC18970a != null) {
            interfaceC18970a.mo77675b(this.f68901b, exc);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m77619a(C18883k c18883k) {
        String str = (String) c18883k.f68931b;
        byte[] bArrM77666c = (byte[]) this.f68912m.m77668a(str);
        if (bArrM77666c == null) {
            try {
                bArrM77666c = AbstractC18873c0.m77666c(new File(this.f68900a + this.f68901b, str));
            } catch (Exception e) {
                m77632a(e);
                return null;
            }
        }
        if (bArrM77666c != null) {
            return new String(bArrM77666c, StandardCharsets.UTF_8);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m77642a(C18872c c18872c) {
        String str = (String) c18872c.f68931b;
        byte[] bArrM77666c = (byte[]) this.f68912m.m77668a(str);
        if (bArrM77666c == null) {
            try {
                bArrM77666c = AbstractC18873c0.m77666c(new File(this.f68900a + this.f68901b, str));
            } catch (Exception e) {
                m77632a(e);
                return null;
            }
        }
        if (bArrM77666c != null) {
            return bArrM77666c;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet m77620a(C18882j c18882j) {
        String str = (String) c18882j.f68931b;
        byte[] bArrM77666c = (byte[]) this.f68912m.m77668a(str);
        if (bArrM77666c == null) {
            try {
                bArrM77666c = AbstractC18873c0.m77666c(new File(this.f68900a + this.f68901b, str));
            } catch (Exception e) {
                m77632a(e);
                return null;
            }
        }
        if (bArrM77666c != null) {
            int i = bArrM77666c[0] & 255;
            String strM77680a = this.f68907h.m77680a(bArrM77666c, 1, i);
            C18869a0 c18869a0 = (C18869a0) this.f68902c.get(strM77680a);
            if (c18869a0 != null) {
                int i2 = i + 1;
                return c18869a0.m77612a(bArrM77666c, i2, bArrM77666c.length - i2);
            }
            m77645b(new Exception("No encoder for tag:".concat(strM77680a)));
            return null;
        }
        m77645b(new Exception("Read object data failed"));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77634a(String str, double d) {
        try {
            m77616a(str);
            mo77647c();
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null && abstractC18874d.mo77659a() != 5) {
                remove(str);
                abstractC18874d = null;
            }
            C18878f c18878f = (C18878f) abstractC18874d;
            if (c18878f == null) {
                m77633a(str, (byte) 5, f68897v[5]);
                C18889q c18889q = this.f68907h;
                int i = c18889q.f68942c;
                c18889q.m77682a(c18889q.f68942c, Double.doubleToRawLongBits(d));
                c18889q.f68942c += 8;
                mo77653f();
                this.f68906g.put(str, new C18878f(i, d));
                mo77652e(str);
            } else if (c18878f.f68927b != d) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
                long jM77678a = jDoubleToRawLongBits ^ this.f68907h.m77678a(c18878f.f68922a);
                c18878f.f68927b = d;
                mo77627a(c18878f.f68922a, jDoubleToRawLongBits, jM77678a);
                mo77652e(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77637a(String str, byte[] bArr) {
        try {
            m77616a(str);
            if (bArr == null) {
                remove(str);
            } else {
                mo77647c();
                AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
                if (abstractC18874d != null && abstractC18874d.mo77659a() != 7) {
                    remove(str);
                    abstractC18874d = null;
                }
                m77636a(str, bArr, bArr, (C18872c) abstractC18874d, (byte) 7);
                mo77652e(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77635a(String str, Object obj, C18869a0 c18869a0) {
        byte[] bArrM77613a;
        m77616a(str);
        if (c18869a0 != null) {
            if (!this.f68902c.containsKey("StringSet")) {
                throw new IllegalArgumentException("Encoder hasn't been registered");
            }
            if (obj == null) {
                remove(str);
                return;
            }
            AbstractC18874d abstractC18874d = null;
            try {
                bArrM77613a = c18869a0.m77613a(obj);
            } catch (Exception e) {
                m77632a(e);
                bArrM77613a = null;
            }
            if (bArrM77613a == null) {
                remove(str);
                return;
            }
            mo77647c();
            AbstractC18874d abstractC18874d2 = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d2 == null || abstractC18874d2.mo77659a() == 8) {
                abstractC18874d = abstractC18874d2;
            } else {
                remove(str);
            }
            C18882j c18882j = (C18882j) abstractC18874d;
            int iM77676a = C18889q.m77676a("StringSet");
            C18889q c18889q = new C18889q(0, new byte[iM77676a + 1 + bArrM77613a.length]);
            c18889q.m77681a((byte) iM77676a);
            c18889q.m77685b("StringSet");
            int length = bArrM77613a.length;
            if (length > 0) {
                System.arraycopy(bArrM77613a, 0, c18889q.f68941b, c18889q.f68942c, length);
                c18889q.f68942c += length;
            }
            byte[] bArr = c18889q.f68941b;
            if (bArr == null) {
                return;
            }
            m77636a(str, obj, bArr, c18882j, (byte) 8);
            mo77652e(str);
            return;
        }
        throw new IllegalArgumentException("Encoder is null");
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m77630a(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener, String str) {
        onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m77639a(Map map) {
        try {
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (str != null && !str.isEmpty()) {
                    if (value instanceof String) {
                        putString(str, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(str, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(str, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(str, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(str, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        m77634a(str, ((Double) value).doubleValue());
                    } else if (value instanceof byte[]) {
                        m77637a(str, (byte[]) value);
                    } else {
                        if (value instanceof Set) {
                            Set set = (Set) value;
                            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                                putStringSet(str, set);
                            }
                        }
                        m77645b(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77633a(String str, byte b, int i) {
        int iM77676a = C18889q.m77676a(str);
        if (iM77676a <= 255) {
            int i2 = iM77676a + 2 + i;
            this.f68909j = i2;
            mo77624a(i2);
            int i3 = this.f68904e;
            this.f68908i = i3;
            this.f68904e = this.f68909j + i3;
            C18889q c18889q = this.f68907h;
            c18889q.f68942c = i3;
            c18889q.m77681a(b);
            this.f68907h.m77681a((byte) iM77676a);
            if (iM77676a == str.length()) {
                C18889q c18889q2 = this.f68907h;
                str.getBytes(0, iM77676a, c18889q2.f68941b, c18889q2.f68942c);
                this.f68907h.f68942c += iM77676a;
                return;
            }
            this.f68907h.m77685b(str);
            return;
        }
        throw new IllegalArgumentException("key's length must less than 256");
    }

    /* JADX INFO: renamed from: a */
    public final void m77636a(String str, Object obj, byte[] bArr, AbstractC18884l abstractC18884l, byte b) {
        AbstractC18884l c18882j;
        int length = 32;
        if (abstractC18884l == null) {
            int iM77618a = m77618a(str, bArr, b);
            if (iM77618a > 0) {
                boolean z = this.f68911l != null;
                if (z) {
                    this.f68913n.m77670a(obj, str);
                    obj = this.f68911l;
                    this.f68911l = null;
                } else {
                    length = bArr.length;
                }
                Object obj2 = obj;
                int i = length;
                if (b == 6) {
                    c18882j = new C18883k(this.f68908i, iM77618a, (String) obj2, i, z);
                } else if (b == 7) {
                    c18882j = new C18872c(this.f68908i, iM77618a, obj2, i, z);
                } else {
                    c18882j = new C18882j(this.f68908i, iM77618a, obj2, i, z);
                }
                this.f68906g.put(str, c18882j);
                mo77653f();
                return;
            }
            return;
        }
        if (!abstractC18884l.f68934e && abstractC18884l.f68933d == bArr.length) {
            mo77629a(abstractC18884l.f68922a, bArr);
            abstractC18884l.f68931b = obj;
            return;
        }
        int iM77618a2 = m77618a(str, bArr, abstractC18884l.mo77659a());
        if (iM77618a2 > 0) {
            String str2 = abstractC18884l.f68934e ? (String) abstractC18884l.f68931b : null;
            mo77623a(abstractC18884l.mo77659a(), abstractC18884l.f68932c, abstractC18884l.f68922a + abstractC18884l.f68933d);
            boolean z2 = this.f68911l != null;
            abstractC18884l.f68932c = this.f68908i;
            abstractC18884l.f68922a = iM77618a2;
            abstractC18884l.f68934e = z2;
            if (z2) {
                this.f68913n.m77670a(obj, str);
                abstractC18884l.f68931b = this.f68911l;
                abstractC18884l.f68933d = 32;
                this.f68911l = null;
            } else {
                abstractC18884l.f68931b = obj;
                abstractC18884l.f68933d = bArr.length;
            }
            mo77653f();
            mo77621a();
            if (str2 != null) {
                mo77657i(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m77618a(final String str, final byte[] bArr, byte b) {
        this.f68911l = null;
        if (bArr.length < 4096) {
            m77633a(str, b, bArr.length + 2);
            C18889q c18889q = this.f68907h;
            short length = (short) bArr.length;
            byte[] bArr2 = c18889q.f68941b;
            int i = c18889q.f68942c;
            int i2 = i + 1;
            bArr2[i] = (byte) length;
            int i3 = i + 2;
            c18889q.f68942c = i3;
            bArr2[i2] = (byte) (length >> 8);
            int length2 = bArr.length;
            if (length2 > 0) {
                System.arraycopy(bArr, 0, bArr2, i3, length2);
                c18889q.f68942c += length2;
            }
            return i3;
        }
        m77654f("Large value, key: " + str + ", size: " + bArr.length);
        byte[] bArr3 = new byte[16];
        AbstractC18871b0.f68920a.nextBytes(bArr3);
        char[] cArr = new char[32];
        for (int i4 = 0; i4 < 16; i4++) {
            byte b2 = bArr3[i4];
            int i5 = i4 << 1;
            char[] cArr2 = AbstractC18871b0.f68921b;
            cArr[i5] = cArr2[(b2 >> 4) & 15];
            cArr[i5 + 1] = cArr2[b2 & 15];
        }
        final String str2 = new String(cArr);
        byte[] bArr4 = new byte[32];
        str2.getBytes(0, 32, bArr4, 0);
        m77633a(str, (byte) (b | InterfaceC5106c.f17081b), 34);
        C18889q c18889q2 = this.f68907h;
        short s = (short) 32;
        byte[] bArr5 = c18889q2.f68941b;
        int i6 = c18889q2.f68942c;
        int i7 = i6 + 1;
        bArr5[i6] = (byte) s;
        int i8 = i6 + 2;
        c18889q2.f68942c = i8;
        bArr5[i7] = (byte) (s >> 8);
        System.arraycopy(bArr4, 0, bArr5, i8, 32);
        c18889q2.f68942c += 32;
        if (i8 > 0) {
            this.f68912m.m77670a(bArr, str2);
            C18888p c18888p = this.f68914o;
            InterfaceC18887o interfaceC18887o = new InterfaceC18887o() { // from class: com.smartdigimkt.s4.b$$ExternalSyntheticLambda0
                @Override // com.smartdigimkt.p1405s4.InterfaceC18887o
                /* JADX INFO: renamed from: a */
                public final void mo77658a(AtomicBoolean atomicBoolean) {
                    this.f$0.m77638a(str2, bArr, str, atomicBoolean);
                }
            };
            c18888p.getClass();
            RunnableC18886n runnableC18886n = new RunnableC18886n(c18888p, str2, interfaceC18887o);
            c18888p.f68939a.put(str2, runnableC18886n);
            AbstractC18891s.m77687a().execute(runnableC18886n);
            this.f68911l = str2;
        }
        return i8;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m77638a(String str, byte[] bArr, String str2, AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            return;
        }
        if (AbstractC18873c0.m77664a(new File(this.f68900a + this.f68901b, str), bArr, atomicBoolean)) {
            return;
        }
        m77654f("Write large value with key:" + str2 + " failed");
    }
}
