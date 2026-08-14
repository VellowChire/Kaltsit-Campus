package com.xiaomi.push;

import android.os.IBinder;
import com.xiaomi.push.C24189az;

/* JADX INFO: renamed from: com.xiaomi.push.bb */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24192bb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ IBinder f76138a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24189az.b f76139a;

    public RunnableC24192bb(C24189az.b bVar, IBinder iBinder) {
        this.f76139a = bVar;
        this.f76138a = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String packageName = C24189az.this.f76117a.getPackageName();
            String strM84105e = C24189az.this.m84105e();
            C24189az.a aVar = new C24189az.a();
            aVar.f76122a = C24189az.c.m84106a(this.f76138a, packageName, strM84105e, "GUID");
            aVar.f76123b = C24189az.c.m84106a(this.f76138a, packageName, strM84105e, "OUID");
            aVar.f76124c = C24189az.c.m84106a(this.f76138a, packageName, strM84105e, "DUID");
            aVar.f76125d = C24189az.c.m84106a(this.f76138a, packageName, strM84105e, "AUID");
            C24189az.this.f76119a = aVar;
            C24189az.this.m84104b();
            C24189az.this.f76116a = 2;
            synchronized (C24189az.this.f76120a) {
                try {
                    C24189az.this.f76120a.notifyAll();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            C24189az.this.m84104b();
            C24189az.this.f76116a = 2;
            synchronized (C24189az.this.f76120a) {
                try {
                    C24189az.this.f76120a.notifyAll();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            C24189az.this.m84104b();
            C24189az.this.f76116a = 2;
            synchronized (C24189az.this.f76120a) {
                try {
                    C24189az.this.f76120a.notifyAll();
                } catch (Exception unused4) {
                }
                throw th;
            }
        }
    }
}
