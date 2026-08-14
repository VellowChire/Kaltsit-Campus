package com.hihonor.push.sdk;

/* JADX INFO: renamed from: com.hihonor.push.sdk.n0 */
/* JADX INFO: loaded from: classes4.dex */
public class C12409n0<TResult> {

    /* JADX INFO: renamed from: a */
    public final C12375a1 f52707a = new C12375a1();

    /* JADX INFO: renamed from: a */
    public void m56067a(TResult tresult) {
        C12375a1 c12375a1 = this.f52707a;
        synchronized (c12375a1.f52646a) {
            try {
                if (!c12375a1.f52647b) {
                    c12375a1.f52647b = true;
                    c12375a1.f52648c = tresult;
                    c12375a1.f52646a.notifyAll();
                    c12375a1.m56021a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56066a(Exception exc) {
        C12375a1 c12375a1 = this.f52707a;
        synchronized (c12375a1.f52646a) {
            try {
                if (!c12375a1.f52647b) {
                    c12375a1.f52647b = true;
                    c12375a1.f52649d = exc;
                    c12375a1.f52646a.notifyAll();
                    c12375a1.m56021a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
