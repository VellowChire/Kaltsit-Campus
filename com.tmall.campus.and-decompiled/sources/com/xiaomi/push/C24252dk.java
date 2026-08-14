package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.dk */
/* JADX INFO: loaded from: classes8.dex */
public class C24252dk {

    /* JADX INFO: renamed from: a */
    public static volatile C24252dk f76320a;

    /* JADX INFO: renamed from: a */
    public InterfaceC24251dj f76321a;

    /* JADX INFO: renamed from: a */
    public static C24252dk m84430a() {
        if (f76320a == null) {
            synchronized (C24252dk.class) {
                try {
                    if (f76320a == null) {
                        f76320a = new C24252dk();
                    }
                } finally {
                }
            }
        }
        return f76320a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC24251dj m84431a() {
        return this.f76321a;
    }

    /* JADX INFO: renamed from: a */
    public void m84432a(InterfaceC24251dj interfaceC24251dj) {
        this.f76321a = interfaceC24251dj;
    }
}
