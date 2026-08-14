package com.meizu.cloud.pushsdk.p1186c.p1187a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16584b;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16590b;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16591c;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16594f;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16595g;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16596h;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1189c.InterfaceC16589a;
import com.meizu.cloud.pushsdk.p1186c.p1190d.InterfaceC16602a;
import com.meizu.cloud.pushsdk.p1186c.p1191e.C16605c;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16614g;
import com.meizu.cloud.pushsdk.p1186c.p1194h.C16624b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16584b<T extends C16584b> {

    /* JADX INFO: renamed from: w */
    public static final C16595g f61612w = C16595g.m72628a("application/json; charset=utf-8");

    /* JADX INFO: renamed from: x */
    public static final C16595g f61613x = C16595g.m72628a("text/x-markdown; charset=utf-8");

    /* JADX INFO: renamed from: z */
    public static final Object f61614z = new Object();

    /* JADX INFO: renamed from: A */
    public InterfaceC16589a f61615A;

    /* JADX INFO: renamed from: B */
    public int f61616B;

    /* JADX INFO: renamed from: C */
    public boolean f61617C;

    /* JADX INFO: renamed from: D */
    public int f61618D;

    /* JADX INFO: renamed from: E */
    public InterfaceC16602a f61619E;

    /* JADX INFO: renamed from: F */
    public Bitmap.Config f61620F;

    /* JADX INFO: renamed from: G */
    public int f61621G;

    /* JADX INFO: renamed from: H */
    public int f61622H;

    /* JADX INFO: renamed from: I */
    public ImageView.ScaleType f61623I;

    /* JADX INFO: renamed from: J */
    public final Executor f61624J;

    /* JADX INFO: renamed from: K */
    public String f61625K;

    /* JADX INFO: renamed from: L */
    public Type f61626L;

    /* JADX INFO: renamed from: b */
    public final int f61627b;

    /* JADX INFO: renamed from: c */
    public final EnumC16586d f61628c;

    /* JADX INFO: renamed from: d */
    public final int f61629d;

    /* JADX INFO: renamed from: e */
    public final String f61630e;

    /* JADX INFO: renamed from: f */
    public int f61631f;

    /* JADX INFO: renamed from: g */
    public final Object f61632g;

    /* JADX INFO: renamed from: h */
    public EnumC16587e f61633h;

    /* JADX INFO: renamed from: i */
    public final HashMap<String, String> f61634i;

    /* JADX INFO: renamed from: j */
    public HashMap<String, String> f61635j;

    /* JADX INFO: renamed from: k */
    public HashMap<String, String> f61636k;

    /* JADX INFO: renamed from: l */
    public HashMap<String, String> f61637l;

    /* JADX INFO: renamed from: m */
    public final HashMap<String, String> f61638m;

    /* JADX INFO: renamed from: n */
    public final HashMap<String, String> f61639n;

    /* JADX INFO: renamed from: o */
    public HashMap<String, File> f61640o;

    /* JADX INFO: renamed from: p */
    public String f61641p;

    /* JADX INFO: renamed from: q */
    public String f61642q;

    /* JADX INFO: renamed from: r */
    public JSONObject f61643r;

    /* JADX INFO: renamed from: s */
    public JSONArray f61644s;

    /* JADX INFO: renamed from: t */
    public String f61645t;

    /* JADX INFO: renamed from: u */
    public byte[] f61646u;

    /* JADX INFO: renamed from: v */
    public File f61647v;

    /* JADX INFO: renamed from: y */
    public C16595g f61648y;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61650a;

        static {
            int[] iArr = new int[EnumC16587e.values().length];
            f61650a = iArr;
            try {
                iArr[EnumC16587e.JSON_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61650a[EnumC16587e.JSON_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61650a[EnumC16587e.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61650a[EnumC16587e.BITMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61650a[EnumC16587e.PREFETCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b$a */
    public static class a<T extends a> {

        /* JADX INFO: renamed from: b */
        public final String f61652b;

        /* JADX INFO: renamed from: c */
        public Object f61653c;

        /* JADX INFO: renamed from: g */
        public final String f61657g;

        /* JADX INFO: renamed from: h */
        public final String f61658h;

        /* JADX INFO: renamed from: j */
        public Executor f61660j;

        /* JADX INFO: renamed from: k */
        public String f61661k;

        /* JADX INFO: renamed from: a */
        public EnumC16586d f61651a = EnumC16586d.MEDIUM;

        /* JADX INFO: renamed from: d */
        public final HashMap<String, String> f61654d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final HashMap<String, String> f61655e = new HashMap<>();

        /* JADX INFO: renamed from: f */
        public final HashMap<String, String> f61656f = new HashMap<>();

        /* JADX INFO: renamed from: i */
        public int f61659i = 0;

        public a(String str, String str2, String str3) {
            this.f61652b = str;
            this.f61657g = str2;
            this.f61658h = str3;
        }

        /* JADX INFO: renamed from: a */
        public C16584b m72491a() {
            return new C16584b(this);
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b$b */
    public static class b<T extends b> {

        /* JADX INFO: renamed from: c */
        public final String f61664c;

        /* JADX INFO: renamed from: d */
        public Object f61665d;

        /* JADX INFO: renamed from: e */
        public Bitmap.Config f61666e;

        /* JADX INFO: renamed from: f */
        public int f61667f;

        /* JADX INFO: renamed from: g */
        public int f61668g;

        /* JADX INFO: renamed from: h */
        public ImageView.ScaleType f61669h;

        /* JADX INFO: renamed from: l */
        public Executor f61673l;

        /* JADX INFO: renamed from: m */
        public String f61674m;

        /* JADX INFO: renamed from: a */
        public EnumC16586d f61662a = EnumC16586d.MEDIUM;

        /* JADX INFO: renamed from: i */
        public final HashMap<String, String> f61670i = new HashMap<>();

        /* JADX INFO: renamed from: j */
        public final HashMap<String, String> f61671j = new HashMap<>();

        /* JADX INFO: renamed from: k */
        public final HashMap<String, String> f61672k = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public final int f61663b = 0;

        public b(String str) {
            this.f61664c = str;
        }

        /* JADX INFO: renamed from: a */
        public T m72505a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f61671j.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16584b m72506a() {
            return new C16584b(this);
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b$c */
    public static class c<T extends c> {

        /* JADX INFO: renamed from: b */
        public final String f61676b;

        /* JADX INFO: renamed from: c */
        public Object f61677c;

        /* JADX INFO: renamed from: j */
        public Executor f61684j;

        /* JADX INFO: renamed from: k */
        public String f61685k;

        /* JADX INFO: renamed from: l */
        public String f61686l;

        /* JADX INFO: renamed from: a */
        public EnumC16586d f61675a = EnumC16586d.MEDIUM;

        /* JADX INFO: renamed from: d */
        public final HashMap<String, String> f61678d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final HashMap<String, String> f61679e = new HashMap<>();

        /* JADX INFO: renamed from: f */
        public final HashMap<String, String> f61680f = new HashMap<>();

        /* JADX INFO: renamed from: g */
        public final HashMap<String, String> f61681g = new HashMap<>();

        /* JADX INFO: renamed from: h */
        public final HashMap<String, File> f61682h = new HashMap<>();

        /* JADX INFO: renamed from: i */
        public int f61683i = 0;

        public c(String str) {
            this.f61676b = str;
        }

        /* JADX INFO: renamed from: a */
        public T m72519a(String str, File file) {
            this.f61682h.put(str, file);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public T m72520a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f61679e.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16584b m72521a() {
            return new C16584b(this);
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.b$d */
    public static class d<T extends d> {

        /* JADX INFO: renamed from: c */
        public final String f61689c;

        /* JADX INFO: renamed from: d */
        public Object f61690d;

        /* JADX INFO: renamed from: o */
        public Executor f61701o;

        /* JADX INFO: renamed from: p */
        public String f61702p;

        /* JADX INFO: renamed from: q */
        public String f61703q;

        /* JADX INFO: renamed from: a */
        public EnumC16586d f61687a = EnumC16586d.MEDIUM;

        /* JADX INFO: renamed from: e */
        public JSONObject f61691e = null;

        /* JADX INFO: renamed from: f */
        public JSONArray f61692f = null;

        /* JADX INFO: renamed from: g */
        public String f61693g = null;

        /* JADX INFO: renamed from: h */
        public byte[] f61694h = null;

        /* JADX INFO: renamed from: i */
        public File f61695i = null;

        /* JADX INFO: renamed from: j */
        public final HashMap<String, String> f61696j = new HashMap<>();

        /* JADX INFO: renamed from: k */
        public final HashMap<String, String> f61697k = new HashMap<>();

        /* JADX INFO: renamed from: l */
        public final HashMap<String, String> f61698l = new HashMap<>();

        /* JADX INFO: renamed from: m */
        public final HashMap<String, String> f61699m = new HashMap<>();

        /* JADX INFO: renamed from: n */
        public final HashMap<String, String> f61700n = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public final int f61688b = 1;

        public d(String str) {
            this.f61689c = str;
        }

        /* JADX INFO: renamed from: a */
        public T m72539a(HashMap<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f61697k.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16584b m72540a() {
            return new C16584b(this);
        }
    }

    public C16584b(a aVar) {
        this.f61635j = new HashMap<>();
        this.f61636k = new HashMap<>();
        this.f61637l = new HashMap<>();
        this.f61640o = new HashMap<>();
        this.f61643r = null;
        this.f61644s = null;
        this.f61645t = null;
        this.f61646u = null;
        this.f61647v = null;
        this.f61648y = null;
        this.f61618D = 0;
        this.f61626L = null;
        this.f61629d = 1;
        this.f61627b = 0;
        this.f61628c = aVar.f61651a;
        this.f61630e = aVar.f61652b;
        this.f61632g = aVar.f61653c;
        this.f61641p = aVar.f61657g;
        this.f61642q = aVar.f61658h;
        this.f61634i = aVar.f61654d;
        this.f61638m = aVar.f61655e;
        this.f61639n = aVar.f61656f;
        this.f61618D = aVar.f61659i;
        this.f61624J = aVar.f61660j;
        this.f61625K = aVar.f61661k;
    }

    public C16584b(b bVar) {
        this.f61635j = new HashMap<>();
        this.f61636k = new HashMap<>();
        this.f61637l = new HashMap<>();
        this.f61640o = new HashMap<>();
        this.f61643r = null;
        this.f61644s = null;
        this.f61645t = null;
        this.f61646u = null;
        this.f61647v = null;
        this.f61648y = null;
        this.f61618D = 0;
        this.f61626L = null;
        this.f61629d = 0;
        this.f61627b = bVar.f61663b;
        this.f61628c = bVar.f61662a;
        this.f61630e = bVar.f61664c;
        this.f61632g = bVar.f61665d;
        this.f61634i = bVar.f61670i;
        this.f61620F = bVar.f61666e;
        this.f61622H = bVar.f61668g;
        this.f61621G = bVar.f61667f;
        this.f61623I = bVar.f61669h;
        this.f61638m = bVar.f61671j;
        this.f61639n = bVar.f61672k;
        this.f61624J = bVar.f61673l;
        this.f61625K = bVar.f61674m;
    }

    public C16584b(c cVar) {
        this.f61635j = new HashMap<>();
        this.f61636k = new HashMap<>();
        this.f61637l = new HashMap<>();
        this.f61640o = new HashMap<>();
        this.f61643r = null;
        this.f61644s = null;
        this.f61645t = null;
        this.f61646u = null;
        this.f61647v = null;
        this.f61648y = null;
        this.f61618D = 0;
        this.f61626L = null;
        this.f61629d = 2;
        this.f61627b = 1;
        this.f61628c = cVar.f61675a;
        this.f61630e = cVar.f61676b;
        this.f61632g = cVar.f61677c;
        this.f61634i = cVar.f61678d;
        this.f61638m = cVar.f61680f;
        this.f61639n = cVar.f61681g;
        this.f61637l = cVar.f61679e;
        this.f61640o = cVar.f61682h;
        this.f61618D = cVar.f61683i;
        this.f61624J = cVar.f61684j;
        this.f61625K = cVar.f61685k;
        if (cVar.f61686l != null) {
            this.f61648y = C16595g.m72628a(cVar.f61686l);
        }
    }

    public C16584b(d dVar) {
        this.f61635j = new HashMap<>();
        this.f61636k = new HashMap<>();
        this.f61637l = new HashMap<>();
        this.f61640o = new HashMap<>();
        this.f61643r = null;
        this.f61644s = null;
        this.f61645t = null;
        this.f61646u = null;
        this.f61647v = null;
        this.f61648y = null;
        this.f61618D = 0;
        this.f61626L = null;
        this.f61629d = 0;
        this.f61627b = dVar.f61688b;
        this.f61628c = dVar.f61687a;
        this.f61630e = dVar.f61689c;
        this.f61632g = dVar.f61690d;
        this.f61634i = dVar.f61696j;
        this.f61635j = dVar.f61697k;
        this.f61636k = dVar.f61698l;
        this.f61638m = dVar.f61699m;
        this.f61639n = dVar.f61700n;
        this.f61643r = dVar.f61691e;
        this.f61644s = dVar.f61692f;
        this.f61645t = dVar.f61693g;
        this.f61647v = dVar.f61695i;
        this.f61646u = dVar.f61694h;
        this.f61624J = dVar.f61701o;
        this.f61625K = dVar.f61702p;
        if (dVar.f61703q != null) {
            this.f61648y = C16595g.m72628a(dVar.f61703q);
        }
    }

    /* JADX INFO: renamed from: a */
    public C16585c m72460a() {
        this.f61633h = EnumC16587e.STRING;
        return C16605c.m72699a(this);
    }

    /* JADX INFO: renamed from: a */
    public C16585c m72461a(C16599k c16599k) {
        C16585c<Bitmap> c16585cM72775a;
        int i = AnonymousClass2.f61650a[this.f61633h.ordinal()];
        if (i == 1) {
            try {
                return C16585c.m72542a(new JSONArray(C16614g.m72750a(c16599k.m72667b().mo72582a()).mo72733h()));
            } catch (Exception e) {
                return C16585c.m72541a(C16624b.m72782b(new C16588a(e)));
            }
        }
        if (i == 2) {
            try {
                return C16585c.m72542a(new JSONObject(C16614g.m72750a(c16599k.m72667b().mo72582a()).mo72733h()));
            } catch (Exception e2) {
                return C16585c.m72541a(C16624b.m72782b(new C16588a(e2)));
            }
        }
        if (i == 3) {
            try {
                return C16585c.m72542a(C16614g.m72750a(c16599k.m72667b().mo72582a()).mo72733h());
            } catch (Exception e3) {
                return C16585c.m72541a(C16624b.m72782b(new C16588a(e3)));
            }
        }
        if (i != 4) {
            if (i != 5) {
                return null;
            }
            return C16585c.m72542a("prefetch");
        }
        synchronized (f61614z) {
            try {
                try {
                    c16585cM72775a = C16624b.m72775a(c16599k, this.f61621G, this.f61622H, this.f61620F, this.f61623I);
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Exception e4) {
                return C16585c.m72541a(C16624b.m72782b(new C16588a(e4)));
            }
        }
        return c16585cM72775a;
    }

    /* JADX INFO: renamed from: a */
    public C16588a m72462a(C16588a c16588a) {
        try {
            if (c16588a.m72547a() != null && c16588a.m72547a().m72667b() != null && c16588a.m72547a().m72667b().mo72582a() != null) {
                c16588a.m72551b(C16614g.m72750a(c16588a.m72547a().m72667b().mo72582a()).mo72733h());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c16588a;
    }

    /* JADX INFO: renamed from: a */
    public void m72463a(InterfaceC16589a interfaceC16589a) {
        this.f61615A = interfaceC16589a;
    }

    /* JADX INFO: renamed from: a */
    public void m72464a(String str) {
        this.f61625K = str;
    }

    /* JADX INFO: renamed from: b */
    public C16585c m72465b() {
        this.f61633h = EnumC16587e.BITMAP;
        return C16605c.m72699a(this);
    }

    /* JADX INFO: renamed from: c */
    public C16585c m72466c() {
        return C16605c.m72699a(this);
    }

    /* JADX INFO: renamed from: d */
    public int m72467d() {
        return this.f61627b;
    }

    /* JADX INFO: renamed from: e */
    public String m72468e() {
        String strReplace = this.f61630e;
        for (Map.Entry<String, String> entry : this.f61639n.entrySet()) {
            strReplace = strReplace.replace("{" + entry.getKey() + C3781i.f5608d, String.valueOf(entry.getValue()));
        }
        C16594f.a aVarM72609f = C16594f.m72602c(strReplace).m72609f();
        for (Map.Entry<String, String> entry2 : this.f61638m.entrySet()) {
            aVarM72609f.m72621a(entry2.getKey(), entry2.getValue());
        }
        return aVarM72609f.m72624b().toString();
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public EnumC16587e m72469f() {
        return this.f61633h;
    }

    /* JADX INFO: renamed from: g */
    public int m72470g() {
        return this.f61629d;
    }

    /* JADX INFO: renamed from: h */
    public String m72471h() {
        return this.f61625K;
    }

    public int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC16602a m72472i() {
        return new InterfaceC16602a() { // from class: com.meizu.cloud.pushsdk.c.a.b.1
            @Override // com.meizu.cloud.pushsdk.p1186c.p1190d.InterfaceC16602a
            /* JADX INFO: renamed from: a */
            public void mo72479a(long j, long j2) {
                C16584b.this.f61616B = (int) ((100 * j) / j2);
                if (C16584b.this.f61619E == null || C16584b.this.f61617C) {
                    return;
                }
                C16584b.this.f61619E.mo72479a(j, j2);
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public String m72473j() {
        return this.f61641p;
    }

    /* JADX INFO: renamed from: k */
    public String m72474k() {
        return this.f61642q;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC16589a m72475l() {
        return this.f61615A;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC16598j m72476m() {
        JSONObject jSONObject = this.f61643r;
        if (jSONObject != null) {
            C16595g c16595g = this.f61648y;
            return c16595g != null ? AbstractC16598j.m72663a(c16595g, jSONObject.toString()) : AbstractC16598j.m72663a(f61612w, jSONObject.toString());
        }
        JSONArray jSONArray = this.f61644s;
        if (jSONArray != null) {
            C16595g c16595g2 = this.f61648y;
            return c16595g2 != null ? AbstractC16598j.m72663a(c16595g2, jSONArray.toString()) : AbstractC16598j.m72663a(f61612w, jSONArray.toString());
        }
        String str = this.f61645t;
        if (str != null) {
            C16595g c16595g3 = this.f61648y;
            return c16595g3 != null ? AbstractC16598j.m72663a(c16595g3, str) : AbstractC16598j.m72663a(f61613x, str);
        }
        File file = this.f61647v;
        if (file != null) {
            C16595g c16595g4 = this.f61648y;
            return c16595g4 != null ? AbstractC16598j.m72662a(c16595g4, file) : AbstractC16598j.m72662a(f61613x, file);
        }
        byte[] bArr = this.f61646u;
        if (bArr != null) {
            C16595g c16595g5 = this.f61648y;
            return c16595g5 != null ? AbstractC16598j.m72664a(c16595g5, bArr) : AbstractC16598j.m72664a(f61613x, bArr);
        }
        C16590b.a aVar = new C16590b.a();
        try {
            for (Map.Entry<String, String> entry : this.f61635j.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    aVar.m72558a(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry<String, String> entry2 : this.f61636k.entrySet()) {
                if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                    aVar.m72560b(entry2.getKey(), entry2.getValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar.m72559a();
    }

    /* JADX INFO: renamed from: n */
    public AbstractC16598j m72477n() {
        C16596h.a aVarM72633a = new C16596h.a().m72633a(C16596h.f61767e);
        try {
            for (Map.Entry<String, String> entry : this.f61637l.entrySet()) {
                aVarM72633a.m72632a(C16591c.m72561a("Content-Disposition", "form-data; name=\"" + entry.getKey() + "\""), AbstractC16598j.m72663a((C16595g) null, entry.getValue()));
            }
            for (Map.Entry<String, File> entry2 : this.f61640o.entrySet()) {
                if (entry2.getValue() != null) {
                    String name = entry2.getValue().getName();
                    aVarM72633a.m72632a(C16591c.m72561a("Content-Disposition", "form-data; name=\"" + entry2.getKey() + "\"; filename=\"" + name + "\""), AbstractC16598j.m72662a(C16595g.m72628a(C16624b.m72779a(name)), entry2.getValue()));
                    C16595g c16595g = this.f61648y;
                    if (c16595g != null) {
                        aVarM72633a.m72633a(c16595g);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVarM72633a.m72635a();
    }

    /* JADX INFO: renamed from: o */
    public C16591c m72478o() {
        C16591c.a aVar = new C16591c.a();
        try {
            for (Map.Entry<String, String> entry : this.f61634i.entrySet()) {
                aVar.m72570a(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar.m72571a();
    }

    public String toString() {
        return "ANRequest{sequenceNumber='" + this.f61631f + ", mMethod=" + this.f61627b + ", mPriority=" + this.f61628c + ", mRequestType=" + this.f61629d + ", mUrl=" + this.f61630e + DinamicTokenizer.TokenRBR;
    }
}
