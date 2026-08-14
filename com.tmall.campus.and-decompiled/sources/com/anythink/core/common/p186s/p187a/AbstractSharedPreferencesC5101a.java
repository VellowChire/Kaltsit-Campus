package com.anythink.core.common.p186s.p187a;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.anythink.china.p097a.C4422c;
import com.anythink.core.common.p186s.p187a.C5105b;
import com.anythink.core.common.p186s.p187a.C5108e;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5102a;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractSharedPreferencesC5101a implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    protected static final String f17013a = "both files error";

    /* JADX INFO: renamed from: b */
    protected static final String f17014b = "parse dara failed";

    /* JADX INFO: renamed from: c */
    protected static final String f17015c = "open file failed";

    /* JADX INFO: renamed from: d */
    protected static final String f17016d = "map failed";

    /* JADX INFO: renamed from: e */
    protected static final String f17017e = "miss cipher";

    /* JADX INFO: renamed from: f */
    protected static final String f17018f = "Encrypt failed";

    /* JADX INFO: renamed from: g */
    static final String f17019g = "truncate finish";

    /* JADX INFO: renamed from: h */
    static final String f17020h = "gc finish";

    /* JADX INFO: renamed from: i */
    protected static final String f17021i = ".kva";

    /* JADX INFO: renamed from: j */
    protected static final String f17022j = ".kvb";

    /* JADX INFO: renamed from: k */
    protected static final String f17023k = ".kvc";

    /* JADX INFO: renamed from: l */
    protected static final String f17024l = ".tmp";

    /* JADX INFO: renamed from: m */
    protected static final int f17025m = 268435456;

    /* JADX INFO: renamed from: n */
    protected static final int f17026n = 1073741824;

    /* JADX INFO: renamed from: p */
    protected static final int f17028p = 12;

    /* JADX INFO: renamed from: r */
    protected static final int f17029r;

    /* JADX INFO: renamed from: s */
    protected static final int f17030s;

    /* JADX INFO: renamed from: t */
    protected static final int f17031t = 8192;

    /* JADX INFO: renamed from: u */
    protected static final int f17032u = 80;

    /* JADX INFO: renamed from: A */
    protected int f17033A;

    /* JADX INFO: renamed from: B */
    protected long f17034B;

    /* JADX INFO: renamed from: E */
    protected C5109f f17037E;

    /* JADX INFO: renamed from: F */
    protected int f17038F;

    /* JADX INFO: renamed from: G */
    protected int f17039G;

    /* JADX INFO: renamed from: K */
    protected String f17043K;

    /* JADX INFO: renamed from: P */
    protected int f17048P;

    /* JADX INFO: renamed from: v */
    protected final String f17053v;

    /* JADX INFO: renamed from: w */
    protected final String f17054w;

    /* JADX INFO: renamed from: x */
    protected final Map<String, InterfaceC5103b> f17055x;

    /* JADX INFO: renamed from: z */
    protected final InterfaceC5102a f17057z;

    /* JADX INFO: renamed from: S */
    private static final byte[] f17012S = new byte[0];

    /* JADX INFO: renamed from: o */
    protected static final int[] f17027o = {0, 1, 4, 4, 8, 8};

    /* JADX INFO: renamed from: q */
    protected final int f17052q = C5111h.f17122c;

    /* JADX INFO: renamed from: y */
    protected final InterfaceC5104c f17056y = C5111h.f17120a;

    /* JADX INFO: renamed from: C */
    protected final HashMap<String, C5105b.b> f17035C = new HashMap<>();

    /* JADX INFO: renamed from: D */
    protected volatile boolean f17036D = false;

    /* JADX INFO: renamed from: H */
    protected final List<String> f17040H = new ArrayList();

    /* JADX INFO: renamed from: I */
    protected boolean f17041I = false;

    /* JADX INFO: renamed from: J */
    protected boolean f17042J = false;

    /* JADX INFO: renamed from: L */
    protected final C5116m f17044L = new C5116m();

    /* JADX INFO: renamed from: M */
    protected final C5116m f17045M = new C5116m();

    /* JADX INFO: renamed from: N */
    protected final C5108e f17046N = new C5108e();

    /* JADX INFO: renamed from: O */
    protected final Executor f17047O = new ExecutorC5112i();

    /* JADX INFO: renamed from: Q */
    protected final ArrayList<a> f17049Q = new ArrayList<>();

    /* JADX INFO: renamed from: R */
    protected final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> f17050R = new ArrayList<>();

    /* JADX INFO: renamed from: T */
    private final Handler f17051T = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static long m13615a(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13635b(int i) {
        return (i & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: e */
    private static int m13637e(int i) {
        return i & (-1073741825);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo13655a(byte b, int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo13657a(int i, int i2, int i3);

    /* JADX INFO: renamed from: a */
    public abstract void mo13658a(int i, long j, int i2);

    /* JADX INFO: renamed from: a */
    public abstract void mo13660a(long j, long j2, int i);

    /* JADX INFO: renamed from: a */
    public abstract void mo13661a(C5110g c5110g);

    /* JADX INFO: renamed from: d */
    public abstract void mo13677d(int i);

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo13681f(String str);

    /* JADX INFO: renamed from: g */
    public void mo13682g() {
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo13683g(String str);

    /* JADX INFO: renamed from: h */
    public abstract void mo13684h();

    /* JADX INFO: renamed from: i */
    public abstract void mo13685i();

    static {
        int iM13814b = C5115l.m13814b();
        f17029r = iM13814b;
        f17030s = Math.max(iM13814b, 32768);
    }

    public AbstractSharedPreferencesC5101a(String str, String str2, InterfaceC5103b[] interfaceC5103bArr, InterfaceC5102a interfaceC5102a) {
        this.f17053v = str;
        this.f17054w = str2;
        this.f17057z = interfaceC5102a;
        HashMap map = new HashMap();
        if (interfaceC5103bArr != null) {
            for (InterfaceC5103b interfaceC5103b : interfaceC5103bArr) {
                String strMo13695a = interfaceC5103b.mo13695a();
                if (map.containsKey(strMo13695a)) {
                    m13671b("duplicate encoder tag:".concat(String.valueOf(strMo13695a)));
                } else {
                    map.put(strMo13695a, interfaceC5103b);
                }
            }
        }
        map.put("StringSet", C5114k.f17159a);
        this.f17055x = map;
    }

    /* JADX INFO: renamed from: a */
    public final int m13651a(int i) {
        return this.f17057z == null ? i : i | 1073741824;
    }

    /* JADX INFO: renamed from: a */
    public static int m13612a(int i, int i2) {
        if (i2 >= 268435456) {
            throw new IllegalStateException("data size out of limit");
        }
        int i3 = f17029r;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            i <<= 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public final void m13654a() throws Throwable {
        InterfaceC5103b interfaceC5103b;
        InterfaceC5103b[] interfaceC5103bArr = (InterfaceC5103b[]) this.f17055x.values().toArray(new InterfaceC5103b[this.f17055x.size()]);
        String str = "temp_" + this.f17054w;
        C5110g c5110g = new C5110g(this.f17053v, str, interfaceC5103bArr, this.f17057z, 2);
        c5110g.f17106V = false;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C5105b.b> entry : this.f17035C.entrySet()) {
            String key = entry.getKey();
            C5105b.b value = entry.getValue();
            if (value instanceof C5105b.i) {
                C5105b.i iVar = (C5105b.i) value;
                if (iVar.f17079f) {
                    arrayList.add((String) iVar.f17076c);
                    String strM13617a = m13617a(iVar, (InterfaceC5102a) null);
                    if (strM13617a != null) {
                        c5110g.putString(key, strM13617a);
                    }
                } else {
                    c5110g.putString(key, (String) iVar.f17076c);
                }
            } else if (value instanceof C5105b.c) {
                c5110g.putBoolean(key, ((C5105b.c) value).f17070b);
            } else if (value instanceof C5105b.f) {
                c5110g.putInt(key, ((C5105b.f) value).f17073b);
            } else if (value instanceof C5105b.g) {
                c5110g.putLong(key, ((C5105b.g) value).f17074b);
            } else if (value instanceof C5105b.e) {
                c5110g.putFloat(key, ((C5105b.e) value).f17072b);
            } else if (value instanceof C5105b.d) {
                c5110g.m13668b(key, ((C5105b.d) value).f17071b);
            } else if (value instanceof C5105b.a) {
                C5105b.a aVar = (C5105b.a) value;
                if (aVar.f17079f) {
                    arrayList.add((String) aVar.f17076c);
                    byte[] bArrM13631a = m13631a(aVar, (InterfaceC5102a) null);
                    if (bArrM13631a != null) {
                        c5110g.m13653a(key, bArrM13631a);
                    }
                } else {
                    c5110g.m13653a(key, (byte[]) aVar.f17076c);
                }
            } else if (value instanceof C5105b.h) {
                C5105b.h hVar = (C5105b.h) value;
                if (hVar.f17079f) {
                    arrayList.add((String) hVar.f17076c);
                    Object objM13616a = m13616a(hVar, (InterfaceC5102a) null);
                    if (objM13616a != null && (interfaceC5103b = hVar.f17075b) != null) {
                        c5110g.m13652a(key, objM13616a, (InterfaceC5103b<Object>) interfaceC5103b);
                    }
                } else {
                    InterfaceC5103b interfaceC5103b2 = hVar.f17075b;
                    if (interfaceC5103b2 != null) {
                        c5110g.m13652a(key, hVar.f17076c, (InterfaceC5103b<Object>) interfaceC5103b2);
                    }
                }
            }
        }
        c5110g.contains("");
        this.f17037E = c5110g.f17037E;
        this.f17034B = c5110g.f17034B;
        this.f17033A = c5110g.f17033A;
        m13678e();
        this.f17035C.clear();
        this.f17035C.putAll(c5110g.f17035C);
        mo13661a(c5110g);
        while (c5110g.f17046N.m13705a()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
        File file = new File(this.f17053v, str);
        String str2 = this.f17053v + this.f17054w;
        C5115l.m13808a(file, str2);
        C5115l.m13817c(file);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C5115l.m13817c(new File(str2, (String) it.next()));
        }
        this.f17041I = false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13666a(File file) {
        long length = file.length();
        if (length != 0 && length < C4422c.f10184C) {
            int i = (int) length;
            int iM13612a = m13612a(f17029r, i);
            C5109f c5109f = this.f17037E;
            if (c5109f != null && c5109f.f17099a.length == iM13612a) {
                c5109f.f17100b = 0;
            } else {
                c5109f = new C5109f(new byte[iM13612a]);
                this.f17037E = c5109f;
            }
            C5115l.m13809a(file, c5109f.f17099a, i);
            int iM13734c = c5109f.m13734c();
            if (iM13734c < 0) {
                return false;
            }
            int i2 = (-1073741825) & iM13734c;
            boolean zM13635b = m13635b(iM13734c);
            long jM13736d = c5109f.m13736d();
            this.f17033A = i2 + 12;
            if (i2 >= 0 && i2 <= i - 12 && jM13736d == c5109f.m13730b(12, i2) && m13667a(zM13635b)) {
                this.f17034B = jM13736d;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m13664a(final String str) {
        C5111h.m13763a().execute(new Runnable() { // from class: com.anythink.core.common.s.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                if (AbstractSharedPreferencesC5101a.this.f17046N.m13706a(str)) {
                    return;
                }
                C5115l.m13817c(new File(AbstractSharedPreferencesC5101a.this.f17053v + AbstractSharedPreferencesC5101a.this.f17054w, str));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m13669b() {
        try {
            C5115l.m13817c(new File(this.f17053v, this.f17054w + f17023k));
            C5115l.m13817c(new File(this.f17053v, this.f17054w + ".tmp"));
        } catch (Exception e) {
            m13663a(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d7, code lost:
    
        throw new java.lang.Exception(com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a.f17014b);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13667a(boolean z) {
        int length;
        C5109f c5109f;
        Object objM13689b;
        boolean z2 = false;
        if (z && this.f17057z == null) {
            m13671b(f17017e);
            return false;
        }
        InterfaceC5102a interfaceC5102a = z ? this.f17057z : null;
        C5109f c5109f2 = this.f17037E;
        c5109f2.f17100b = 12;
        while (true) {
            try {
                int i = c5109f2.f17100b;
                int i2 = this.f17033A;
                boolean z3 = true;
                if (i >= i2) {
                    if (i != i2) {
                        m13663a(new Exception(f17014b));
                        return false;
                    }
                    if (!z && this.f17057z != null && i2 != 12) {
                        z2 = true;
                    }
                    this.f17041I = z2;
                    return true;
                }
                byte bM13718a = c5109f2.m13718a();
                byte b = (byte) (bM13718a & InterfaceC5106c.f17082c);
                if (b <= 0 || b > 8) {
                    break;
                }
                int iM13718a = c5109f2.m13718a() & 255;
                if (iM13718a == 0) {
                    throw new IllegalStateException("invalid key size");
                }
                if (bM13718a < 0) {
                    c5109f2.f17100b += iM13718a;
                    int iM13732b = c5109f2.f17100b + (b <= 5 ? f17027o[b] : c5109f2.m13732b() & 65535);
                    c5109f2.f17100b = iM13732b;
                    m13633b(i, iM13732b);
                } else {
                    String strM13721a = c5109f2.m13721a(interfaceC5102a, iM13718a);
                    int i3 = c5109f2.f17100b;
                    if (b > 5) {
                        int iM13732b2 = c5109f2.m13732b() & 65535;
                        boolean z4 = (bM13718a & InterfaceC5106c.f17081b) != 0;
                        if (z4 && iM13732b2 != 32) {
                            throw new IllegalStateException("name size not match");
                        }
                        if (b == 6) {
                            this.f17035C.put(strM13721a, new C5105b.i(i, i3 + 2, z4 ? c5109f2.m13737d(iM13732b2) : c5109f2.m13721a(interfaceC5102a, iM13732b2), iM13732b2, z4));
                        } else if (b == 7) {
                            if (z4) {
                                objM13689b = c5109f2.m13737d(iM13732b2);
                            } else {
                                objM13689b = new byte[iM13732b2];
                                System.arraycopy(c5109f2.f17099a, c5109f2.f17100b, objM13689b, 0, iM13732b2);
                                c5109f2.f17100b += iM13732b2;
                                if (interfaceC5102a != null) {
                                    objM13689b = interfaceC5102a.m13689b();
                                }
                            }
                            this.f17035C.put(strM13721a, new C5105b.a(i, i3 + 2, objM13689b, iM13732b2, z4));
                        } else if (z4) {
                            this.f17035C.put(strM13721a, new C5105b.h(i, i3 + 2, c5109f2.m13737d(iM13732b2), iM13732b2, true));
                        } else {
                            if (interfaceC5102a == null) {
                                c5109f = this.f17037E;
                                length = iM13732b2;
                            } else {
                                C5109f c5109f3 = this.f17037E;
                                System.arraycopy(c5109f3.f17099a, c5109f3.f17100b, new byte[iM13732b2], 0, iM13732b2);
                                byte[] bArrM13689b = interfaceC5102a.m13689b();
                                C5109f c5109f4 = new C5109f(bArrM13689b);
                                length = bArrM13689b.length;
                                c5109f = c5109f4;
                            }
                            int iM13718a2 = c5109f.m13718a() & 255;
                            String strM13737d = c5109f.m13737d(iM13718a2);
                            InterfaceC5103b interfaceC5103b = this.f17055x.get(strM13737d);
                            int i4 = length - (iM13718a2 + 1);
                            if (i4 >= 0) {
                                if (interfaceC5103b != null) {
                                    try {
                                        C5105b.h hVar = new C5105b.h(i, i3 + 2, interfaceC5103b.mo13694a(c5109f.f17099a, c5109f.f17100b, i4), iM13732b2, false);
                                        hVar.f17075b = interfaceC5103b;
                                        this.f17035C.put(strM13721a, hVar);
                                    } catch (Exception e) {
                                        m13663a(e);
                                    }
                                } else {
                                    m13671b("object with tag: " + strM13737d + " without encoder");
                                }
                                c5109f2.f17100b = i3 + 2 + iM13732b2;
                            } else {
                                throw new Exception(f17014b);
                            }
                        }
                    } else if (b == 1) {
                        HashMap<String, C5105b.b> map = this.f17035C;
                        if (c5109f2.m13718a() != 1) {
                            z3 = false;
                        }
                        map.put(strM13721a, new C5105b.c(i3, z3));
                    } else if (b == 2) {
                        this.f17035C.put(strM13721a, new C5105b.f(i3, c5109f2.m13720a(interfaceC5102a)));
                    } else if (b == 3) {
                        this.f17035C.put(strM13721a, new C5105b.e(i3, Float.intBitsToFloat(c5109f2.m13720a(interfaceC5102a))));
                    } else if (b == 4) {
                        this.f17035C.put(strM13721a, new C5105b.g(i3, c5109f2.m13731b(interfaceC5102a)));
                    } else {
                        this.f17035C.put(strM13721a, new C5105b.d(i3, Double.longBitsToDouble(c5109f2.m13731b(interfaceC5102a))));
                    }
                }
            } catch (Exception e2) {
                m13663a(e2);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13619a(int i, String str, int i2, int i3, InterfaceC5102a interfaceC5102a) throws Exception {
        int length;
        C5109f c5109f;
        if (interfaceC5102a == null) {
            c5109f = this.f17037E;
            length = i;
        } else {
            C5109f c5109f2 = this.f17037E;
            System.arraycopy(c5109f2.f17099a, c5109f2.f17100b, new byte[i], 0, i);
            byte[] bArrM13689b = interfaceC5102a.m13689b();
            C5109f c5109f3 = new C5109f(bArrM13689b);
            length = bArrM13689b.length;
            c5109f = c5109f3;
        }
        int iM13718a = c5109f.m13718a() & 255;
        String strM13737d = c5109f.m13737d(iM13718a);
        InterfaceC5103b interfaceC5103b = this.f17055x.get(strM13737d);
        int i4 = length - (iM13718a + 1);
        if (i4 < 0) {
            throw new Exception(f17014b);
        }
        if (interfaceC5103b != null) {
            try {
                C5105b.h hVar = new C5105b.h(i2, i3 + 2, interfaceC5103b.mo13694a(c5109f.f17099a, c5109f.f17100b, i4), i, false);
                hVar.f17075b = interfaceC5103b;
                this.f17035C.put(str, hVar);
                return;
            } catch (Exception e) {
                m13663a(e);
                return;
            }
        }
        m13671b("object with tag: " + strM13737d + " without encoder");
    }

    /* JADX INFO: renamed from: h */
    private static void m13639h(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m13638f(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.a$a */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a */
        int f17067a;

        /* JADX INFO: renamed from: b */
        int f17068b;

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
            return this.f17067a - aVar.f17067a;
        }

        public a(int i, int i2) {
            this.f17067a = i;
            this.f17068b = i2;
        }

        /* JADX INFO: renamed from: a */
        private int m13687a(a aVar) {
            return this.f17067a - aVar.f17067a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13627a(ArrayList<a> arrayList) {
        Collections.sort(arrayList);
        int i = 0;
        a aVar = arrayList.get(0);
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            a aVar2 = arrayList.get(i2);
            if (aVar2.f17067a == aVar.f17068b) {
                aVar.f17068b = aVar2.f17068b;
            } else {
                i++;
                if (i != i2) {
                    arrayList.set(i, aVar2);
                }
                aVar = aVar2;
            }
        }
        int i3 = i + 1;
        if (size > i3) {
            arrayList.subList(i3, size).clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13673c(int i) {
        ArrayList<a> arrayList = this.f17049Q;
        Collections.sort(arrayList);
        a aVar = arrayList.get(0);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 1; i3 < size; i3++) {
            a aVar2 = arrayList.get(i3);
            if (aVar2.f17067a == aVar.f17068b) {
                aVar.f17068b = aVar2.f17068b;
            } else {
                i2++;
                if (i2 != i3) {
                    arrayList.set(i2, aVar2);
                }
                aVar = aVar2;
            }
        }
        int i4 = i2 + 1;
        if (size > i4) {
            arrayList.subList(i4, size).clear();
        }
        a aVar3 = this.f17049Q.get(0);
        int i5 = aVar3.f17067a;
        int i6 = this.f17033A;
        int i7 = i6 - this.f17048P;
        int i8 = i7 - 12;
        int i9 = i7 - i5;
        int i10 = i6 - i5;
        boolean z = i8 < i10 + i9;
        if (!z) {
            this.f17034B ^= this.f17037E.m13730b(i5, i10);
        }
        int size2 = this.f17049Q.size();
        int i11 = size2 - 1;
        int i12 = this.f17033A - this.f17049Q.get(i11).f17068b;
        int i13 = i12 > 0 ? size2 : i11;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        int i14 = aVar3.f17067a;
        int i15 = aVar3.f17068b;
        int i16 = 1;
        while (i16 < size2) {
            a aVar4 = this.f17049Q.get(i16);
            int i17 = size2;
            int i18 = aVar4.f17067a - i15;
            int i19 = i13;
            byte[] bArr = this.f17037E.f17099a;
            System.arraycopy(bArr, i15, bArr, i14, i18);
            int i20 = i16 - 1;
            iArr[i20] = i15;
            iArr2[i20] = i15 - i14;
            i14 += i18;
            i15 = aVar4.f17068b;
            i16++;
            size2 = i17;
            i13 = i19;
        }
        int i21 = i13;
        if (i12 > 0) {
            byte[] bArr2 = this.f17037E.f17099a;
            System.arraycopy(bArr2, i15, bArr2, i14, i12);
            iArr[i11] = i15;
            iArr2[i11] = i15 - i14;
        }
        m13678e();
        if (z) {
            this.f17034B = this.f17037E.m13730b(12, i8);
        } else {
            this.f17034B ^= this.f17037E.m13730b(i5, i9);
        }
        this.f17033A = i7;
        mo13657a(i5, i, i9);
        for (C5105b.b bVar : this.f17035C.values()) {
            int i22 = bVar.f17069a;
            if (i22 > i5) {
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
                bVar.f17069a -= i27;
                if (bVar.mo13700a() >= 6) {
                    ((C5105b.j) bVar).f17077d -= i27;
                }
            }
        }
        m13674c(f17020h);
    }

    /* JADX INFO: renamed from: a */
    private void m13620a(int i, int[] iArr, int[] iArr2) {
        for (C5105b.b bVar : this.f17035C.values()) {
            int i2 = bVar.f17069a;
            if (i2 > i) {
                int length = iArr.length - 1;
                int i3 = 0;
                while (true) {
                    if (i3 > length) {
                        break;
                    }
                    int i4 = (i3 + length) >>> 1;
                    int i5 = iArr[i4];
                    if (i5 >= i2) {
                        if (i5 <= i2) {
                            length = i4;
                            break;
                        }
                        length = i4 - 1;
                    } else {
                        i3 = i4 + 1;
                    }
                }
                int i6 = iArr2[length];
                bVar.f17069a -= i6;
                if (bVar.mo13700a() >= 6) {
                    ((C5105b.j) bVar).f17077d -= i6;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13662a(File file, File file2) {
        try {
            if (m13666a(file)) {
                return;
            }
        } catch (IOException e) {
            m13670b(e);
        }
        m13672c();
        try {
            if (m13666a(file2)) {
                return;
            }
        } catch (IOException e2) {
            m13670b(e2);
        }
        m13672c();
    }

    /* JADX INFO: renamed from: c */
    public final void m13672c() {
        mo13676d();
        m13642j();
    }

    /* JADX INFO: renamed from: d */
    public void mo13676d() {
        this.f17033A = 12;
        this.f17034B = 0L;
        this.f17035C.clear();
        this.f17045M.m13821a();
        this.f17044L.m13821a();
        m13678e();
    }

    /* JADX INFO: renamed from: j */
    private void m13642j() {
        C5109f c5109f = this.f17037E;
        if (c5109f == null || c5109f.f17099a.length != f17029r) {
            this.f17037E = new C5109f(f17029r);
        } else {
            c5109f.m13725a(4, 0L);
        }
        this.f17037E.m13724a(0, m13651a(0));
    }

    /* JADX INFO: renamed from: b */
    private void m13633b(int i, int i2) {
        this.f17048P += i2 - i;
        this.f17049Q.add(new a(i, i2));
    }

    /* JADX INFO: renamed from: e */
    public final void m13678e() {
        this.f17048P = 0;
        this.f17049Q.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m13671b(String str) {
        InterfaceC5104c interfaceC5104c = this.f17056y;
        if (interfaceC5104c != null) {
            interfaceC5104c.mo13699b(this.f17054w, new Exception(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13663a(Exception exc) {
        InterfaceC5104c interfaceC5104c = this.f17056y;
        if (interfaceC5104c != null) {
            interfaceC5104c.mo13699b(this.f17054w, exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13670b(Exception exc) {
        InterfaceC5104c interfaceC5104c = this.f17056y;
        if (interfaceC5104c != null) {
            interfaceC5104c.mo13697a(this.f17054w, exc);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13674c(String str) {
        InterfaceC5104c interfaceC5104c = this.f17056y;
        if (interfaceC5104c != null) {
            interfaceC5104c.mo13698a(this.f17054w, str);
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m13680f() {
        return this.f17033A <= 16384 ? 8192 : 16384;
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean contains(String str) {
        return this.f17035C.containsKey(str);
    }

    /* JADX INFO: renamed from: i */
    private synchronized boolean m13640i(String str) {
        return getBoolean(str, false);
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean getBoolean(String str, boolean z) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 1) {
            return ((C5105b.c) bVar).f17070b;
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    private int m13641j(String str) {
        return getInt(str, 0);
    }

    @Override // android.content.SharedPreferences
    public synchronized int getInt(String str, int i) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 2) {
            return ((C5105b.f) bVar).f17073b;
        }
        return i;
    }

    /* JADX INFO: renamed from: k */
    private float m13643k(String str) {
        return getFloat(str, 0.0f);
    }

    @Override // android.content.SharedPreferences
    public synchronized float getFloat(String str, float f) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 3) {
            return ((C5105b.e) bVar).f17072b;
        }
        return f;
    }

    /* JADX INFO: renamed from: l */
    private long m13645l(String str) {
        return getLong(str, 0L);
    }

    @Override // android.content.SharedPreferences
    public synchronized long getLong(String str, long j) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 4) {
            return ((C5105b.g) bVar).f17074b;
        }
        return j;
    }

    /* JADX INFO: renamed from: m */
    private double m13646m(String str) {
        return m13650a(str, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized double m13650a(String str, double d) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 5) {
            return ((C5105b.d) bVar).f17071b;
        }
        return d;
    }

    /* JADX INFO: renamed from: n */
    private String m13647n(String str) {
        return getString(str, "");
    }

    @Override // android.content.SharedPreferences
    public synchronized String getString(String str, String str2) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 6) {
            C5105b.i iVar = (C5105b.i) bVar;
            if (iVar.f17079f) {
                Object objM13820a = this.f17045M.m13820a(str);
                if (objM13820a instanceof String) {
                    return (String) objM13820a;
                }
                String strM13617a = m13617a(iVar, this.f17057z);
                if (strM13617a != null && !strM13617a.isEmpty()) {
                    this.f17045M.m13822a(str, strM13617a);
                    return strM13617a;
                }
                remove(str);
                return str2;
            }
            return (String) iVar.f17076c;
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    private String m13617a(C5105b.i iVar, InterfaceC5102a interfaceC5102a) {
        String str = (String) iVar.f17076c;
        byte[] bArrM13816b = (byte[]) this.f17044L.m13820a(str);
        if (bArrM13816b == null) {
            try {
                bArrM13816b = C5115l.m13816b(new File(this.f17053v + this.f17054w, str));
            } catch (Exception e) {
                m13663a(e);
            }
        }
        if (bArrM13816b != null) {
            if (interfaceC5102a != null) {
                bArrM13816b = interfaceC5102a.m13689b();
            }
            if (bArrM13816b != null) {
                return new String(bArrM13816b, StandardCharsets.UTF_8);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private byte[] m13648o(String str) {
        return m13636b(str, f17012S);
    }

    /* JADX INFO: renamed from: b */
    private synchronized byte[] m13636b(String str, byte[] bArr) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 7) {
            C5105b.a aVar = (C5105b.a) bVar;
            if (aVar.f17079f) {
                Object objM13820a = this.f17045M.m13820a(str);
                if (objM13820a instanceof byte[]) {
                    return (byte[]) objM13820a;
                }
                byte[] bArrM13631a = m13631a(aVar, this.f17057z);
                if (bArrM13631a != null && bArrM13631a.length != 0) {
                    this.f17045M.m13822a(str, bArrM13631a);
                    return bArrM13631a;
                }
                remove(str);
                return bArr;
            }
            return (byte[]) aVar.f17076c;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m13631a(C5105b.a aVar, InterfaceC5102a interfaceC5102a) {
        String str = (String) aVar.f17076c;
        byte[] bArrM13816b = (byte[]) this.f17044L.m13820a(str);
        if (bArrM13816b == null) {
            try {
                bArrM13816b = C5115l.m13816b(new File(this.f17053v + this.f17054w, str));
            } catch (Exception e) {
                m13663a(e);
                return null;
            }
        }
        if (bArrM13816b != null) {
            return interfaceC5102a != null ? interfaceC5102a.m13689b() : bArrM13816b;
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public final synchronized <T> T m13675d(String str) {
        C5105b.b bVar = this.f17035C.get(str);
        if (bVar != null && bVar.mo13700a() == 8) {
            C5105b.h hVar = (C5105b.h) bVar;
            if (hVar.f17079f) {
                T t = (T) this.f17045M.m13820a(str);
                if (t != null) {
                    return t;
                }
                T t2 = (T) m13616a(hVar, this.f17057z);
                if (t2 == null) {
                    remove(str);
                    return null;
                }
                this.f17045M.m13822a(str, t2);
                return t2;
            }
            return (T) hVar.f17076c;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private Object m13616a(C5105b.h hVar, InterfaceC5102a interfaceC5102a) {
        String str = (String) hVar.f17076c;
        byte[] bArrM13816b = (byte[]) this.f17044L.m13820a(str);
        if (bArrM13816b == null) {
            try {
                bArrM13816b = C5115l.m13816b(new File(this.f17053v + this.f17054w, str));
            } catch (Exception e) {
                m13663a(e);
                return null;
            }
        }
        if (bArrM13816b != null) {
            if (interfaceC5102a != null) {
                bArrM13816b = interfaceC5102a.m13689b();
            }
            int i = bArrM13816b[0] & 255;
            String strM13722a = this.f17037E.m13722a(bArrM13816b, 1, i);
            InterfaceC5103b interfaceC5103b = this.f17055x.get(strM13722a);
            if (interfaceC5103b != null) {
                hVar.f17075b = interfaceC5103b;
                int i2 = i + 1;
                return interfaceC5103b.mo13694a(bArrM13816b, i2, bArrM13816b.length - i2);
            }
            m13670b(new Exception("No encoder for tag:".concat(String.valueOf(strM13722a))));
            return null;
        }
        m13670b(new Exception("Read object data failed"));
        return null;
    }

    /* JADX INFO: renamed from: p */
    private synchronized Set<String> m13649p(String str) {
        return (Set) m13675d(str);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setM13649p = m13649p(str);
        return setM13649p != null ? setM13649p : set;
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putBoolean(String str, boolean z) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            mo13682g();
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null && bVar.mo13700a() != 1) {
                remove(str);
                bVar = null;
            }
            C5105b.c cVar = (C5105b.c) bVar;
            if (cVar == null) {
                if (!m13629a(str, (byte) 1)) {
                    return this;
                }
                C5109f c5109f = this.f17037E;
                int i = c5109f.f17100b;
                c5109f.m13723a(z ? (byte) 1 : (byte) 0);
                mo13685i();
                this.f17035C.put(str, new C5105b.c(i, z));
                mo13681f(str);
            } else if (cVar.f17070b != z) {
                cVar.f17070b = z;
                mo13655a(z ? (byte) 1 : (byte) 0, cVar.f17069a);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putInt(String str, int i) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            mo13682g();
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null && bVar.mo13700a() != 2) {
                remove(str);
                bVar = null;
            }
            C5105b.f fVar = (C5105b.f) bVar;
            if (fVar == null) {
                if (!m13629a(str, (byte) 2)) {
                    return this;
                }
                C5109f c5109f = this.f17037E;
                int i2 = c5109f.f17100b;
                InterfaceC5102a interfaceC5102a = this.f17057z;
                c5109f.m13733b(interfaceC5102a != null ? interfaceC5102a.m13690c() : i);
                mo13685i();
                this.f17035C.put(str, new C5105b.f(i2, i));
                mo13681f(str);
            } else if (fVar.f17073b != i) {
                InterfaceC5102a interfaceC5102a2 = this.f17057z;
                int iM13690c = interfaceC5102a2 != null ? interfaceC5102a2.m13690c() : i;
                int iM13719a = this.f17057z != null ? this.f17037E.m13719a(fVar.f17069a) : fVar.f17073b;
                fVar.f17073b = i;
                mo13658a(iM13690c, ((long) (iM13719a ^ iM13690c)) & 4294967295L, fVar.f17069a);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putFloat(String str, float f) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            mo13682g();
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null && bVar.mo13700a() != 3) {
                remove(str);
                bVar = null;
            }
            C5105b.e eVar = (C5105b.e) bVar;
            if (eVar == null) {
                if (!m13629a(str, (byte) 3)) {
                    return this;
                }
                C5109f c5109f = this.f17037E;
                int i = c5109f.f17100b;
                c5109f.m13733b(m13611a(f));
                mo13685i();
                this.f17035C.put(str, new C5105b.e(i, f));
                mo13681f(str);
            } else if (eVar.f17072b != f) {
                int iM13611a = m13611a(f);
                long jM13719a = ((long) (this.f17037E.m13719a(eVar.f17069a) ^ iM13611a)) & 4294967295L;
                eVar.f17072b = f;
                mo13658a(iM13611a, jM13719a, eVar.f17069a);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putLong(String str, long j) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            mo13682g();
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null && bVar.mo13700a() != 4) {
                remove(str);
                bVar = null;
            }
            C5105b.g gVar = (C5105b.g) bVar;
            if (gVar == null) {
                if (!m13629a(str, (byte) 4)) {
                    return this;
                }
                C5109f c5109f = this.f17037E;
                int i = c5109f.f17100b;
                InterfaceC5102a interfaceC5102a = this.f17057z;
                c5109f.m13726a(interfaceC5102a != null ? interfaceC5102a.m13692e() : j);
                mo13685i();
                this.f17035C.put(str, new C5105b.g(i, j));
                mo13681f(str);
            } else if (gVar.f17074b != j) {
                InterfaceC5102a interfaceC5102a2 = this.f17057z;
                long jM13692e = interfaceC5102a2 != null ? interfaceC5102a2.m13692e() : j;
                long jM13735c = this.f17057z != null ? this.f17037E.m13735c(gVar.f17069a) : gVar.f17074b;
                gVar.f17074b = j;
                mo13660a(jM13692e, jM13735c ^ jM13692e, gVar.f17069a);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized SharedPreferences.Editor m13668b(String str, double d) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            mo13682g();
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null && bVar.mo13700a() != 5) {
                remove(str);
                bVar = null;
            }
            C5105b.d dVar = (C5105b.d) bVar;
            if (dVar == null) {
                if (!m13629a(str, (byte) 5)) {
                    return this;
                }
                C5109f c5109f = this.f17037E;
                int i = c5109f.f17100b;
                c5109f.m13726a(m13614a(d));
                mo13685i();
                this.f17035C.put(str, new C5105b.d(i, d));
                mo13681f(str);
            } else if (dVar.f17071b != d) {
                long jM13614a = m13614a(d);
                long jM13735c = jM13614a ^ this.f17037E.m13735c(dVar.f17069a);
                dVar.f17071b = d;
                mo13660a(jM13614a, jM13735c, dVar.f17069a);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            if (str2 == null) {
                remove(str);
            } else {
                C5105b.b bVar = this.f17035C.get(str);
                if (bVar != null && bVar.mo13700a() != 6) {
                    remove(str);
                    bVar = null;
                }
                C5105b.i iVar = (C5105b.i) bVar;
                if (iVar != null && !iVar.f17079f && str2.equals(iVar.f17076c)) {
                    return this;
                }
                mo13682g();
                if (this.f17057z != null || str2.length() * 3 >= this.f17052q) {
                    byte[] bytes = str2.isEmpty() ? f17012S : str2.getBytes(StandardCharsets.UTF_8);
                    InterfaceC5102a interfaceC5102a = this.f17057z;
                    if (interfaceC5102a != null) {
                        bytes = interfaceC5102a.m13688a();
                    }
                    byte[] bArr = bytes;
                    if (bArr == null) {
                        m13663a(new Exception(f17018f));
                        return this;
                    }
                    m13625a(str, str2, bArr, iVar, (byte) 6);
                } else {
                    int iM13707b = C5109f.m13707b(str2);
                    if (iVar == null) {
                        int iM13707b2 = C5109f.m13707b(str);
                        m13638f(iM13707b2);
                        int i = iM13707b2 + 4;
                        this.f17039G = i + iM13707b;
                        m13644k();
                        this.f17037E.m13723a((byte) 6);
                        m13621a(str, iM13707b2);
                        m13634b(str2, iM13707b);
                        HashMap<String, C5105b.b> map = this.f17035C;
                        int i2 = this.f17038F;
                        map.put(str, new C5105b.i(i2, i2 + i, str2, iM13707b, false));
                        mo13685i();
                    } else {
                        int i3 = iVar.f17069a;
                        int i4 = i3 - iVar.f17077d;
                        int i5 = iVar.f17078e;
                        boolean z = false;
                        if (i5 == iM13707b) {
                            this.f17034B = this.f17037E.m13730b(i3, i5) ^ this.f17034B;
                            if (iM13707b == str2.length()) {
                                str2.getBytes(0, iM13707b, this.f17037E.f17099a, iVar.f17069a);
                            } else {
                                C5109f c5109f = this.f17037E;
                                c5109f.f17100b = iVar.f17069a;
                                c5109f.m13727a(str2);
                            }
                            this.f17038F = iVar.f17069a;
                            this.f17039G = iM13707b;
                        } else {
                            this.f17039G = i4 + iM13707b;
                            m13644k();
                            this.f17037E.m13723a((byte) 6);
                            int i6 = i4 - 3;
                            C5109f c5109f2 = this.f17037E;
                            byte[] bArr2 = c5109f2.f17099a;
                            System.arraycopy(bArr2, iVar.f17077d + 1, bArr2, c5109f2.f17100b, i6);
                            this.f17037E.f17100b += i6;
                            m13634b(str2, iM13707b);
                            mo13656a((byte) 6, iVar.f17077d, iVar.f17069a + iVar.f17078e);
                            str = iVar.f17079f ? (String) iVar.f17076c : null;
                            iVar.f17079f = false;
                            int i7 = this.f17038F;
                            iVar.f17077d = i7;
                            iVar.f17069a = i7 + i4;
                            iVar.f17078e = iM13707b;
                            z = true;
                        }
                        iVar.f17076c = str2;
                        mo13685i();
                        if (z) {
                            mo13684h();
                        }
                        if (str != null) {
                            mo13683g(str);
                        }
                    }
                }
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13626a(String str, String str2, C5105b.i iVar) {
        int iM13707b = C5109f.m13707b(str2);
        if (iVar == null) {
            int iM13707b2 = C5109f.m13707b(str);
            m13638f(iM13707b2);
            int i = iM13707b2 + 4;
            this.f17039G = i + iM13707b;
            m13644k();
            this.f17037E.m13723a((byte) 6);
            m13621a(str, iM13707b2);
            m13634b(str2, iM13707b);
            HashMap<String, C5105b.b> map = this.f17035C;
            int i2 = this.f17038F;
            map.put(str, new C5105b.i(i2, i2 + i, str2, iM13707b, false));
            mo13685i();
            return;
        }
        int i3 = iVar.f17069a;
        int i4 = i3 - iVar.f17077d;
        int i5 = iVar.f17078e;
        boolean z = false;
        if (i5 == iM13707b) {
            this.f17034B ^= this.f17037E.m13730b(i3, i5);
            if (iM13707b == str2.length()) {
                str2.getBytes(0, iM13707b, this.f17037E.f17099a, iVar.f17069a);
            } else {
                C5109f c5109f = this.f17037E;
                c5109f.f17100b = iVar.f17069a;
                c5109f.m13727a(str2);
            }
            this.f17038F = iVar.f17069a;
            this.f17039G = iM13707b;
        } else {
            this.f17039G = i4 + iM13707b;
            m13644k();
            this.f17037E.m13723a((byte) 6);
            int i6 = i4 - 3;
            C5109f c5109f2 = this.f17037E;
            byte[] bArr = c5109f2.f17099a;
            System.arraycopy(bArr, iVar.f17077d + 1, bArr, c5109f2.f17100b, i6);
            this.f17037E.f17100b += i6;
            m13634b(str2, iM13707b);
            mo13656a((byte) 6, iVar.f17077d, iVar.f17069a + iVar.f17078e);
            str = iVar.f17079f ? (String) iVar.f17076c : null;
            iVar.f17079f = false;
            int i7 = this.f17038F;
            iVar.f17077d = i7;
            iVar.f17069a = i7 + i4;
            iVar.f17078e = iM13707b;
            z = true;
        }
        iVar.f17076c = str2;
        mo13685i();
        if (z) {
            mo13684h();
        }
        if (str != null) {
            mo13683g(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized SharedPreferences.Editor m13653a(String str, byte[] bArr) {
        try {
            if (this.f17042J) {
                return this;
            }
            m13639h(str);
            if (bArr == null) {
                remove(str);
            } else {
                mo13682g();
                C5105b.b bVar = this.f17035C.get(str);
                if (bVar != null && bVar.mo13700a() != 7) {
                    remove(str);
                    bVar = null;
                }
                C5105b.a aVar = (C5105b.a) bVar;
                InterfaceC5102a interfaceC5102a = this.f17057z;
                byte[] bArrM13688a = interfaceC5102a != null ? interfaceC5102a.m13688a() : bArr;
                if (bArrM13688a == null) {
                    m13663a(new Exception(f17018f));
                    return this;
                }
                m13625a(str, bArr, bArrM13688a, aVar, (byte) 7);
                mo13681f(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized <T> SharedPreferences.Editor m13652a(String str, T t, InterfaceC5103b<T> interfaceC5103b) {
        byte[] bArrMo13696a;
        if (this.f17042J) {
            return this;
        }
        m13639h(str);
        if (interfaceC5103b == null) {
            throw new IllegalArgumentException("Encoder is null");
        }
        String strMo13695a = interfaceC5103b.mo13695a();
        if (strMo13695a.isEmpty() || strMo13695a.length() > 50) {
            throw new IllegalArgumentException("Invalid encoder tag:".concat(strMo13695a));
        }
        if (!this.f17055x.containsKey(strMo13695a)) {
            throw new IllegalArgumentException("Encoder hasn't been registered");
        }
        if (t == null) {
            remove(str);
            return this;
        }
        C5105b.b bVar = null;
        try {
            bArrMo13696a = interfaceC5103b.mo13696a(t);
        } catch (Exception e) {
            m13663a(e);
            bArrMo13696a = null;
        }
        if (bArrMo13696a == null) {
            remove(str);
            return this;
        }
        mo13682g();
        C5105b.b bVar2 = this.f17035C.get(str);
        if (bVar2 == null || bVar2.mo13700a() == 8) {
            bVar = bVar2;
        } else {
            remove(str);
        }
        C5105b.h hVar = (C5105b.h) bVar;
        int iM13707b = C5109f.m13707b(strMo13695a);
        C5109f c5109f = new C5109f(iM13707b + 1 + bArrMo13696a.length);
        c5109f.m13723a((byte) iM13707b);
        c5109f.m13727a(strMo13695a);
        c5109f.m13729a(bArrMo13696a);
        byte[] bArrM13688a = c5109f.f17099a;
        InterfaceC5102a interfaceC5102a = this.f17057z;
        if (interfaceC5102a != null) {
            bArrM13688a = interfaceC5102a.m13688a();
        }
        byte[] bArr = bArrM13688a;
        if (bArr == null) {
            return this;
        }
        m13625a(str, t, bArr, hVar, (byte) 8);
        mo13681f(str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        try {
            if (this.f17042J) {
                return this;
            }
            if (set == null) {
                remove(str);
            } else {
                m13652a(str, set, C5114k.f17159a);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m13679e(final String str) {
        if (this.f17050R.isEmpty()) {
            return;
        }
        for (final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.f17050R) {
            this.f17051T.post(new Runnable() { // from class: com.anythink.core.common.s.a.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(AbstractSharedPreferencesC5101a.this, str);
                }
            });
        }
    }

    @Override // android.content.SharedPreferences
    public synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener == null) {
            return;
        }
        if (!this.f17050R.contains(onSharedPreferenceChangeListener)) {
            this.f17050R.add(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f17050R.remove(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.f17035C.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, C5105b.b> entry : this.f17035C.entrySet()) {
            String key = entry.getKey();
            C5105b.b value = entry.getValue();
            switch (value.mo13700a()) {
                case 1:
                    objValueOf = Boolean.valueOf(((C5105b.c) value).f17070b);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((C5105b.f) value).f17073b);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((C5105b.e) value).f17072b);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((C5105b.g) value).f17074b);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((C5105b.d) value).f17071b);
                    break;
                case 6:
                    C5105b.i iVar = (C5105b.i) value;
                    objValueOf = iVar.f17079f ? m13617a(iVar, this.f17057z) : iVar.f17076c;
                    break;
                case 7:
                    C5105b.a aVar = (C5105b.a) value;
                    objValueOf = aVar.f17079f ? m13631a(aVar, this.f17057z) : aVar.f17076c;
                    break;
                case 8:
                    C5105b.h hVar = (C5105b.h) value;
                    objValueOf = hVar.f17079f ? m13616a(hVar, this.f17057z) : ((C5105b.h) value).f17076c;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            if (objValueOf != null) {
                map.put(key, objValueOf);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void mo13665a(Map<String, Object> map, Map<Class, InterfaceC5103b> map2) {
        try {
            if (this.f17042J) {
                return;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        m13668b(key, ((Double) value).doubleValue());
                    } else if (value instanceof byte[]) {
                        m13653a(key, (byte[]) value);
                    } else {
                        if (value instanceof Set) {
                            Set<String> set = (Set) value;
                            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                                putStringSet(key, set);
                            }
                        }
                        if (map2 != null) {
                            InterfaceC5103b interfaceC5103b = map2.get(value.getClass());
                            if (interfaceC5103b != null) {
                                m13652a(key, value, (InterfaceC5103b<Object>) interfaceC5103b);
                            } else {
                                m13670b(new Exception("missing encoder for type:" + value.getClass()));
                            }
                        } else {
                            m13670b(new Exception("missing encoders"));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13628a(Map<String, Object> map) {
        mo13665a(map, (Map<Class, InterfaceC5103b>) null);
    }

    /* JADX INFO: renamed from: a */
    private void m13622a(String str, Object obj, Map<Class, InterfaceC5103b> map) {
        if (obj instanceof Set) {
            Set<String> set = (Set) obj;
            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                putStringSet(str, set);
                return;
            }
        }
        if (map != null) {
            InterfaceC5103b interfaceC5103b = map.get(obj.getClass());
            if (interfaceC5103b != null) {
                m13652a(str, obj, (InterfaceC5103b<Object>) interfaceC5103b);
                return;
            }
            m13670b(new Exception("missing encoder for type:" + obj.getClass()));
            return;
        }
        m13670b(new Exception("missing encoders"));
    }

    /* JADX INFO: renamed from: k */
    private void m13644k() {
        mo13677d(this.f17039G);
        int i = this.f17033A;
        this.f17038F = i;
        this.f17033A = this.f17039G + i;
        this.f17037E.f17100b = i;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13629a(String str, byte b) {
        return m13630a(str, b, f17027o[b]);
    }

    /* JADX INFO: renamed from: a */
    private boolean m13630a(String str, byte b, int i) {
        InterfaceC5102a interfaceC5102a = this.f17057z;
        if (interfaceC5102a != null) {
            str.getBytes(StandardCharsets.UTF_8);
            byte[] bArrM13688a = interfaceC5102a.m13688a();
            if (bArrM13688a == null) {
                m13663a(new Exception(f17018f));
                return false;
            }
            int length = bArrM13688a.length;
            m13618a(length, i, b);
            this.f17037E.m13723a((byte) length);
            C5109f c5109f = this.f17037E;
            System.arraycopy(bArrM13688a, 0, c5109f.f17099a, c5109f.f17100b, length);
            this.f17037E.f17100b += length;
            return true;
        }
        int iM13707b = C5109f.m13707b(str);
        m13618a(iM13707b, i, b);
        m13621a(str, iM13707b);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m13618a(int i, int i2, byte b) {
        m13638f(i);
        this.f17039G = i + 2 + i2;
        m13644k();
        this.f17037E.m13723a(b);
    }

    /* JADX INFO: renamed from: a */
    private void m13621a(String str, int i) {
        this.f17037E.m13723a((byte) i);
        if (i == str.length()) {
            C5109f c5109f = this.f17037E;
            str.getBytes(0, i, c5109f.f17099a, c5109f.f17100b);
            this.f17037E.f17100b += i;
            return;
        }
        this.f17037E.m13727a(str);
    }

    /* JADX INFO: renamed from: a */
    public void mo13656a(byte b, int i, int i2) {
        m13633b(i, i2);
        byte b2 = (byte) (b | (-128));
        byte[] bArr = this.f17037E.f17099a;
        this.f17034B = ((((long) (bArr[i] ^ b2)) & 255) << ((i & 7) << 3)) ^ this.f17034B;
        bArr[i] = b2;
    }

    /* JADX INFO: renamed from: a */
    public void mo13659a(int i, byte[] bArr) {
        int length = bArr.length;
        this.f17034B ^= this.f17037E.m13730b(i, length);
        C5109f c5109f = this.f17037E;
        c5109f.f17100b = i;
        c5109f.m13729a(bArr);
        this.f17034B = this.f17037E.m13730b(i, length) ^ this.f17034B;
    }

    /* JADX INFO: renamed from: a */
    private int m13611a(float f) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        InterfaceC5102a interfaceC5102a = this.f17057z;
        return interfaceC5102a != null ? interfaceC5102a.m13690c() : iFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: a */
    private long m13614a(double d) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        InterfaceC5102a interfaceC5102a = this.f17057z;
        return interfaceC5102a != null ? interfaceC5102a.m13692e() : jDoubleToRawLongBits;
    }

    /* JADX INFO: renamed from: b */
    private void m13634b(String str, int i) {
        this.f17037E.m13728a((short) i);
        if (i == str.length()) {
            C5109f c5109f = this.f17037E;
            str.getBytes(0, i, c5109f.f17099a, c5109f.f17100b);
        } else {
            this.f17037E.m13727a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13625a(String str, Object obj, byte[] bArr, C5105b.j jVar, byte b) {
        if (jVar == null) {
            m13623a(str, obj, bArr, b);
        } else if (!jVar.f17079f && jVar.f17078e == bArr.length) {
            mo13659a(jVar.f17069a, bArr);
            jVar.f17076c = obj;
        } else {
            m13624a(str, obj, bArr, jVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13623a(String str, Object obj, byte[] bArr, byte b) {
        int length;
        C5105b.b hVar;
        int iM13613a = m13613a(str, bArr, b);
        if (iM13613a > 0) {
            boolean z = this.f17043K != null;
            if (z) {
                this.f17045M.m13822a(str, obj);
                obj = this.f17043K;
                this.f17043K = null;
                length = 32;
            } else {
                length = bArr.length;
            }
            Object obj2 = obj;
            int i = length;
            if (b == 6) {
                hVar = new C5105b.i(this.f17038F, iM13613a, (String) obj2, i, z);
            } else if (b == 7) {
                hVar = new C5105b.a(this.f17038F, iM13613a, obj2, i, z);
            } else {
                hVar = new C5105b.h(this.f17038F, iM13613a, obj2, i, z);
            }
            this.f17035C.put(str, hVar);
            mo13685i();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13624a(String str, Object obj, byte[] bArr, C5105b.j jVar) {
        int iM13613a = m13613a(str, bArr, jVar.mo13700a());
        if (iM13613a > 0) {
            String str2 = jVar.f17079f ? (String) jVar.f17076c : null;
            mo13656a(jVar.mo13700a(), jVar.f17077d, jVar.f17069a + jVar.f17078e);
            boolean z = this.f17043K != null;
            jVar.f17077d = this.f17038F;
            jVar.f17069a = iM13613a;
            jVar.f17079f = z;
            if (z) {
                this.f17045M.m13822a(str, obj);
                jVar.f17076c = this.f17043K;
                jVar.f17078e = 32;
                this.f17043K = null;
            } else {
                jVar.f17076c = obj;
                jVar.f17078e = bArr.length;
            }
            mo13685i();
            mo13684h();
            if (str2 != null) {
                mo13683g(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m13613a(final String str, final byte[] bArr, byte b) {
        this.f17043K = null;
        if (bArr.length < this.f17052q) {
            return m13632b(str, bArr, b);
        }
        m13674c("Large value, key: " + str + ", size: " + bArr.length);
        final String strM13806a = C5115l.m13806a();
        byte[] bArr2 = new byte[32];
        strM13806a.getBytes(0, 32, bArr2, 0);
        int iM13632b = m13632b(str, bArr2, (byte) (b | InterfaceC5106c.f17081b));
        if (iM13632b > 0) {
            this.f17044L.m13822a(strM13806a, bArr);
            this.f17046N.m13704a(strM13806a, new C5108e.a() { // from class: com.anythink.core.common.s.a.a.3
                @Override // com.anythink.core.common.p186s.p187a.C5108e.a
                /* JADX INFO: renamed from: a */
                public final void mo13686a(AtomicBoolean atomicBoolean) {
                    if (atomicBoolean == null || atomicBoolean.get()) {
                        return;
                    }
                    if (C5115l.m13813a(new File(AbstractSharedPreferencesC5101a.this.f17053v + AbstractSharedPreferencesC5101a.this.f17054w, strM13806a), bArr, atomicBoolean)) {
                        return;
                    }
                    AbstractSharedPreferencesC5101a.this.m13674c("Write large value with key:" + str + " failed");
                }
            });
            this.f17043K = strM13806a;
        }
        return iM13632b;
    }

    /* JADX INFO: renamed from: b */
    private int m13632b(String str, byte[] bArr, byte b) {
        if (!m13630a(str, b, bArr.length + 2)) {
            return 0;
        }
        this.f17037E.m13728a((short) bArr.length);
        C5109f c5109f = this.f17037E;
        int i = c5109f.f17100b;
        c5109f.m13729a(bArr);
        return i;
    }
}
