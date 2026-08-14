package com.byazt.p501lh;

import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.lh.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1725, 15})
public class C8795t implements InterfaceC8204mj {

    /* JADX INFO: renamed from: i */
    public static final ArrayList<String> f39026i;

    /* JADX INFO: renamed from: a */
    public final long f39027a;

    /* JADX INFO: renamed from: fo */
    public boolean f39029fo;

    /* JADX INFO: renamed from: g */
    public boolean f39030g;

    /* JADX INFO: renamed from: mj */
    public int f39031mj;

    /* JADX INFO: renamed from: t */
    public List<C9879t> f39032t;

    /* JADX INFO: renamed from: vf */
    public final String f39033vf;

    /* JADX INFO: renamed from: y */
    public long f39035y;

    /* JADX INFO: renamed from: z */
    public InterfaceC8204mj f39036z;

    /* JADX INFO: renamed from: w */
    public Map<String, String> f39034w = null;

    /* JADX INFO: renamed from: dt */
    public final Object f39028dt = new Object();

    /* JADX INFO: renamed from: vf */
    public boolean m40920vf(int i) {
        return i >= 200 && i < 300;
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>(6);
        f39026i = arrayList;
        arrayList.add(Constants.Protocol.CONTENT_LENGTH);
        arrayList.add("Content-Range");
        arrayList.add("Transfer-Encoding");
        arrayList.add("Accept-Ranges");
        arrayList.add("Etag");
        arrayList.add("Content-Disposition");
    }

    public C8795t(String str, List<C9879t> list, long j) {
        this.f39033vf = str;
        this.f39032t = list;
        this.f39027a = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m40919vf() throws Exception {
        if (this.f39034w != null) {
            return;
        }
        try {
            this.f39029fo = true;
            this.f39036z = C9018t.m42267vf(this.f39033vf, this.f39032t);
            synchronized (this.f39028dt) {
                try {
                    if (this.f39036z != null) {
                        HashMap map = new HashMap();
                        this.f39034w = map;
                        m40914vf(this.f39036z, map);
                        this.f39031mj = this.f39036z.mo32902a();
                        this.f39035y = System.currentTimeMillis();
                        this.f39030g = m40920vf(this.f39031mj);
                    }
                    this.f39029fo = false;
                    this.f39028dt.notifyAll();
                } finally {
                }
            }
        } catch (Throwable th) {
            synchronized (this.f39028dt) {
                try {
                    if (this.f39036z != null) {
                        HashMap map2 = new HashMap();
                        this.f39034w = map2;
                        m40914vf(this.f39036z, map2);
                        this.f39031mj = this.f39036z.mo32902a();
                        this.f39035y = System.currentTimeMillis();
                        this.f39030g = m40920vf(this.f39031mj);
                    }
                    this.f39029fo = false;
                    this.f39028dt.notifyAll();
                    throw th;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40914vf(InterfaceC8204mj interfaceC8204mj, Map<String, String> map) {
        if (interfaceC8204mj == null || map == null) {
            return;
        }
        for (String str : f39026i) {
            map.put(str, interfaceC8204mj.mo32907vf(str));
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m40915dt() throws InterruptedException {
        synchronized (this.f39028dt) {
            try {
                if (this.f39029fo && this.f39034w == null) {
                    this.f39028dt.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: vf */
    public String mo32907vf(String str) {
        Map<String, String> map = this.f39034w;
        if (map != null) {
            return map.get(str);
        }
        InterfaceC8204mj interfaceC8204mj = this.f39036z;
        if (interfaceC8204mj != null) {
            return interfaceC8204mj.mo32907vf(str);
        }
        return null;
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: a */
    public int mo32902a() throws IOException {
        return this.f39031mj;
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: t */
    public void mo32905t() {
        InterfaceC8204mj interfaceC8204mj = this.f39036z;
        if (interfaceC8204mj != null) {
            interfaceC8204mj.mo32905t();
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m40917i() {
        return this.f39030g;
    }

    /* JADX INFO: renamed from: w */
    public boolean m40921w() {
        return System.currentTimeMillis() - this.f39035y < C8793a.f39014a;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m40918mj() {
        return this.f39029fo;
    }

    /* JADX INFO: renamed from: y */
    public List<C9879t> m40922y() {
        return this.f39032t;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, String> m40916g() {
        return this.f39034w;
    }
}
