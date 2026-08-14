package com.huawei.hms.hatool;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.i0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12636i0 implements InterfaceRunnableC12648m0 {

    /* JADX INFO: renamed from: a */
    public byte[] f53311a;

    /* JADX INFO: renamed from: b */
    public String f53312b;

    /* JADX INFO: renamed from: c */
    public String f53313c;

    /* JADX INFO: renamed from: d */
    public String f53314d;

    /* JADX INFO: renamed from: e */
    public String f53315e;

    /* JADX INFO: renamed from: f */
    public List<C12656q> f53316f;

    public C12636i0(byte[] bArr, String str, String str2, String str3, String str4, List<C12656q> list) {
        this.f53311a = (byte[]) bArr.clone();
        this.f53312b = str;
        this.f53313c = str2;
        this.f53315e = str3;
        this.f53314d = str4;
        this.f53316f = list;
    }

    /* JADX INFO: renamed from: a */
    public final C12615b0 m56837a(Map<String, String> map) {
        return AbstractC12612a0.m56687a(this.f53312b, this.f53311a, map);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m56838a() {
        return C12616b1.m56712b(this.f53313c, this.f53315e, this.f53314d);
    }

    /* JADX INFO: renamed from: b */
    public final void m56839b() {
        C12651n0.m56942b().m56943a(new C12645l0(this.f53316f, this.f53313c, this.f53314d, this.f53315e));
    }

    @Override // java.lang.Runnable
    public void run() {
        C12672y.m57055c("hmsSdk", "send data running");
        int iM56707a = m56837a(m56838a()).m56707a();
        if (iM56707a != 200) {
            m56839b();
            return;
        }
        C12672y.m57053b("hmsSdk", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.f53314d, this.f53315e, this.f53313c, Integer.valueOf(iM56707a));
    }
}
