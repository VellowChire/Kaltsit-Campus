package com.huawei.updatesdk.p874b.p882f;

import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p871b.C12812b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.f.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12847c {

    /* JADX INFO: renamed from: a */
    private static C12847c f54060a = new C12847c();

    /* JADX INFO: renamed from: b */
    private static InterfaceC12845a f54061b = new a();

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.f.c$a */
    public static class a implements InterfaceC12845a {

        /* JADX INFO: renamed from: a */
        private final List<InterfaceC12846b> f54062a = new ArrayList();

        @Override // com.huawei.updatesdk.p874b.p882f.InterfaceC12845a
        /* JADX INFO: renamed from: a */
        public void mo57865a(int i, C12812b c12812b) {
            synchronized (this.f54062a) {
                try {
                    Iterator<InterfaceC12846b> it = this.f54062a.iterator();
                    while (it.hasNext()) {
                        it.next().mo57868a(i, c12812b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.updatesdk.p874b.p882f.InterfaceC12845a
        /* JADX INFO: renamed from: a */
        public void mo57866a(InterfaceC12846b interfaceC12846b) {
            String str;
            String str2;
            synchronized (this.f54062a) {
                try {
                    if (interfaceC12846b == null) {
                        return;
                    }
                    if (!this.f54062a.contains(interfaceC12846b)) {
                        try {
                            this.f54062a.add(interfaceC12846b);
                        } catch (ClassCastException unused) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver ClassCastException";
                            C12796a.m57642b(str, str2);
                        } catch (IllegalArgumentException unused2) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver IllegalArgumentException";
                            C12796a.m57642b(str, str2);
                        } catch (UnsupportedOperationException unused3) {
                            str = "InstallObserverManager";
                            str2 = "registerObserver UnsupportedOperationException";
                            C12796a.m57642b(str, str2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.updatesdk.p874b.p882f.InterfaceC12845a
        /* JADX INFO: renamed from: b */
        public void mo57867b(InterfaceC12846b interfaceC12846b) {
            synchronized (this.f54062a) {
                try {
                    this.f54062a.remove(interfaceC12846b);
                } catch (UnsupportedOperationException unused) {
                    C12796a.m57642b("InstallObserverManager", "unRegisterObserver UnsupportedOperationException");
                }
            }
        }
    }

    private C12847c() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12845a m57869a() {
        return f54061b;
    }

    /* JADX INFO: renamed from: b */
    public static C12847c m57870b() {
        return f54060a;
    }

    /* JADX INFO: renamed from: a */
    public void m57871a(C12812b c12812b) {
        f54061b.mo57865a(1, c12812b);
    }

    /* JADX INFO: renamed from: b */
    public void m57872b(C12812b c12812b) {
        f54061b.mo57865a(0, c12812b);
    }

    /* JADX INFO: renamed from: c */
    public void m57873c(C12812b c12812b) {
        f54061b.mo57865a(2, c12812b);
    }
}
