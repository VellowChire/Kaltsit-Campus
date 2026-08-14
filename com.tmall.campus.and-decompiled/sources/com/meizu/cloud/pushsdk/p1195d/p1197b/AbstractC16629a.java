package com.meizu.cloud.pushsdk.p1195d.p1197b;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16593e;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16595g;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16597i;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1189c.InterfaceC16589a;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16627b;
import com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.b.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16629a {

    /* JADX INFO: renamed from: a */
    public final Context f61872a;

    /* JADX INFO: renamed from: c */
    public final int f61873c;

    /* JADX INFO: renamed from: d */
    public final int f61874d;

    /* JADX INFO: renamed from: e */
    public final int f61875e;

    /* JADX INFO: renamed from: f */
    public final TimeUnit f61876f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f61877g;

    /* JADX INFO: renamed from: h */
    public final String f61878h;

    /* JADX INFO: renamed from: i */
    public final C16595g f61879i;

    /* JADX INFO: renamed from: j */
    public Uri.Builder f61880j;

    /* JADX INFO: renamed from: k */
    public EnumC16634d f61881k;

    /* JADX INFO: renamed from: l */
    public EnumC16632b f61882l;

    /* JADX INFO: renamed from: m */
    public EnumC16638h f61883m;

    /* JADX INFO: renamed from: n */
    public final SSLSocketFactory f61884n;

    /* JADX INFO: renamed from: o */
    public final HostnameVerifier f61885o;

    /* JADX INFO: renamed from: p */
    public String f61886p;

    /* JADX INFO: renamed from: q */
    public final long f61887q;

    /* JADX INFO: renamed from: r */
    public final long f61888r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC16589a f61889s;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.b.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f61890a;

        /* JADX INFO: renamed from: b */
        public final Context f61891b;

        /* JADX INFO: renamed from: m */
        public SSLSocketFactory f61901m;

        /* JADX INFO: renamed from: n */
        public HostnameVerifier f61902n;

        /* JADX INFO: renamed from: d */
        public EnumC16634d f61892d = EnumC16634d.POST;

        /* JADX INFO: renamed from: e */
        public EnumC16632b f61893e = EnumC16632b.Single;

        /* JADX INFO: renamed from: f */
        public EnumC16638h f61894f = EnumC16638h.HTTPS;

        /* JADX INFO: renamed from: g */
        public int f61895g = 5;

        /* JADX INFO: renamed from: h */
        public int f61896h = 250;

        /* JADX INFO: renamed from: i */
        public int f61897i = 5;

        /* JADX INFO: renamed from: j */
        public long f61898j = 40000;

        /* JADX INFO: renamed from: k */
        public long f61899k = 40000;

        /* JADX INFO: renamed from: l */
        public TimeUnit f61900l = TimeUnit.SECONDS;

        /* JADX INFO: renamed from: o */
        public InterfaceC16589a f61903o = new C16593e();

        public a(String str, Context context, Class<? extends AbstractC16629a> cls) {
            this.f61890a = str;
            this.f61891b = context;
        }

        /* JADX INFO: renamed from: a */
        public a m72808a(int i) {
            this.f61895g = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72809a(InterfaceC16589a interfaceC16589a) {
            if (interfaceC16589a != null) {
                this.f61903o = interfaceC16589a;
                C16651c.m72926c(a.class.getSimpleName(), "set new call " + interfaceC16589a, new Object[0]);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72810a(EnumC16632b enumC16632b) {
            this.f61893e = enumC16632b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72811a(InterfaceC16636f interfaceC16636f) {
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m72812b(int i) {
            this.f61896h = i;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m72813c(int i) {
            this.f61897i = i;
            return this;
        }
    }

    public AbstractC16629a(a aVar) {
        String simpleName = AbstractC16629a.class.getSimpleName();
        this.f61878h = simpleName;
        this.f61879i = C16595g.m72628a("application/json; charset=utf-8");
        this.f61877g = new AtomicBoolean(false);
        this.f61881k = aVar.f61892d;
        this.f61872a = aVar.f61891b;
        this.f61882l = aVar.f61893e;
        this.f61883m = aVar.f61894f;
        this.f61884n = aVar.f61901m;
        this.f61885o = aVar.f61902n;
        this.f61873c = aVar.f61895g;
        this.f61874d = aVar.f61897i;
        this.f61875e = aVar.f61896h;
        this.f61887q = aVar.f61898j;
        this.f61888r = aVar.f61899k;
        this.f61886p = aVar.f61890a;
        this.f61876f = aVar.f61900l;
        this.f61889s = aVar.f61903o;
        m72797c();
        C16651c.m72926c(simpleName, "Emitter created successfully!", new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    private void m72797c() {
        StringBuilder sb;
        String str;
        C16651c.m72924a(this.f61878h, "security " + this.f61883m, new Object[0]);
        if (this.f61883m == EnumC16638h.HTTP) {
            sb = new StringBuilder();
            str = "http://";
        } else {
            sb = new StringBuilder();
            str = "https://";
        }
        sb.append(str);
        sb.append(this.f61886p);
        this.f61880j = Uri.parse(sb.toString()).buildUpon();
        if (this.f61881k == EnumC16634d.GET) {
            this.f61880j.appendPath("i");
        } else {
            this.f61880j.appendEncodedPath("push_data_report/mobile");
        }
    }

    /* JADX INFO: renamed from: a */
    public int m72798a(C16597i c16597i) {
        C16599k c16599kMo72553a = null;
        try {
            try {
                C16651c.m72925b(this.f61878h, "Sending request: %s", c16597i);
                c16599kMo72553a = this.f61889s.mo72553a(c16597i);
                return c16599kMo72553a.m72666a();
            } catch (IOException e) {
                C16651c.m72924a(this.f61878h, "Request sending failed: %s", Log.getStackTraceString(e));
                m72803a(c16599kMo72553a);
                return -1;
            }
        } finally {
            m72803a(c16599kMo72553a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16597i m72799a(InterfaceC16626a interfaceC16626a) {
        m72804a(interfaceC16626a, "");
        this.f61880j.clearQuery();
        HashMap map = (HashMap) interfaceC16626a.mo72790a();
        for (String str : map.keySet()) {
            this.f61880j.appendQueryParameter(str, (String) map.get(str));
        }
        return new C16597i.a().m72654a(this.f61880j.build().toString()).m72650a().m72660c();
    }

    /* JADX INFO: renamed from: a */
    public final C16597i m72800a(ArrayList<InterfaceC16626a> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC16626a> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().mo72790a());
        }
        C16627b c16627b = new C16627b("push_group_data", arrayList2);
        C16651c.m72925b(this.f61878h, "final SelfDescribingJson " + c16627b, new Object[0]);
        return new C16597i.a().m72654a(this.f61880j.build().toString()).m72653a(AbstractC16598j.m72663a(this.f61879i, c16627b.toString())).m72660c();
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: a */
    public LinkedList<C16635e> m72801a(C16633c c16633c) {
        int size = c16633c.m72830a().size();
        LinkedList<Long> linkedListM72831b = c16633c.m72831b();
        LinkedList<C16635e> linkedList = new LinkedList<>();
        long j = 22;
        boolean z = true;
        if (this.f61881k == EnumC16634d.GET) {
            for (int i = 0; i < size; i++) {
                LinkedList linkedList2 = new LinkedList();
                linkedList2.add(linkedListM72831b.get(i));
                InterfaceC16626a interfaceC16626a = c16633c.m72830a().get(i);
                linkedList.add(new C16635e(interfaceC16626a.mo72792b() + 22 > this.f61887q, m72799a(interfaceC16626a), linkedList2));
            }
        } else {
            int iM72829a = 0;
            while (iM72829a < size) {
                LinkedList linkedList3 = new LinkedList();
                ArrayList<InterfaceC16626a> arrayList = new ArrayList<>();
                long j2 = 0;
                int i2 = iM72829a;
                ?? r8 = z;
                while (i2 < this.f61882l.m72829a() + iM72829a && i2 < size) {
                    InterfaceC16626a interfaceC16626a2 = c16633c.m72830a().get(i2);
                    long jMo72792b = interfaceC16626a2.mo72792b();
                    long j3 = jMo72792b + j;
                    if (jMo72792b + 110 > this.f61888r) {
                        ArrayList<InterfaceC16626a> arrayList2 = new ArrayList<>();
                        LinkedList linkedList4 = new LinkedList();
                        arrayList2.add(interfaceC16626a2);
                        linkedList4.add(linkedListM72831b.get(i2));
                        linkedList.add(new C16635e(r8, m72800a(arrayList2), linkedList4));
                    } else {
                        j2 += j3;
                        if (88 + j2 + ((long) (arrayList.size() - r8)) > this.f61888r) {
                            linkedList.add(new C16635e(false, m72800a(arrayList), linkedList3));
                            ArrayList<InterfaceC16626a> arrayList3 = new ArrayList<>();
                            LinkedList linkedList5 = new LinkedList();
                            arrayList3.add(interfaceC16626a2);
                            linkedList5.add(linkedListM72831b.get(i2));
                            arrayList = arrayList3;
                            linkedList3 = linkedList5;
                            j2 = j3;
                        } else {
                            arrayList.add(interfaceC16626a2);
                            linkedList3.add(linkedListM72831b.get(i2));
                        }
                    }
                    i2++;
                    j = 22;
                    r8 = 1;
                }
                if (!arrayList.isEmpty()) {
                    linkedList.add(new C16635e(false, m72800a(arrayList), linkedList3));
                }
                iM72829a += this.f61882l.m72829a();
                j = 22;
                z = true;
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo72802a();

    /* JADX INFO: renamed from: a */
    public final void m72803a(C16599k c16599k) {
        if (c16599k != null) {
            try {
                if (c16599k.m72667b() != null) {
                    c16599k.m72667b().close();
                }
            } catch (Exception unused) {
                C16651c.m72925b(this.f61878h, "Unable to close source data", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72804a(InterfaceC16626a interfaceC16626a, String str) {
        if ("".equals(str)) {
            str = C16653e.m72931a();
        }
        interfaceC16626a.mo72791a("stm", str);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo72805a(InterfaceC16626a interfaceC16626a, boolean z);

    /* JADX INFO: renamed from: a */
    public boolean m72806a(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: b */
    public String m72807b() {
        return this.f61880j.clearQuery().build().toString();
    }
}
