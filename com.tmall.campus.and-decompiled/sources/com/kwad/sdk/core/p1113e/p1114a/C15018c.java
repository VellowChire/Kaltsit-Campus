package com.kwad.sdk.core.p1113e.p1114a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15032c;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15018c {
    public c aUF;
    public Context mContext;
    public final a aUG = new a();
    public final b aUH = new b();
    public final CountDownLatch mCountDownLatch = new CountDownLatch(2);

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.a.c$c */
    public static final class c {
        public boolean aUJ;

        /* JADX INFO: renamed from: id */
        public String f59622id;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.a.c$a */
    public class a extends InterfaceC15032c.a {
        public a() {
        }

        @Override // com.kwad.sdk.core.p1113e.p1115b.InterfaceC15032c.a
        /* JADX INFO: renamed from: a */
        public final void mo68466a(int i, Bundle bundle) {
            C14994c.m68247d("HONORDeviceIDHelper", "OAIDCallBack handleResult retCode = " + i + " retInfo = " + bundle);
            if (i == 0) {
                try {
                    c cVar = C15018c.this.aUF;
                    if (cVar != null) {
                        cVar.f59622id = bundle.getString("oa_id_flag");
                        C14994c.m68247d("HONORDeviceIDHelper", "OAIDCallBack handleResult success");
                    }
                } catch (Throwable th) {
                    C14994c.m68247d("HONORDeviceIDHelper", "OAIDCallBack handleResult error: " + th.getMessage());
                    return;
                }
            }
            C15018c.m68465a(C15018c.this);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.a.c$b */
    public class b extends InterfaceC15032c.a {
        public b() {
        }

        @Override // com.kwad.sdk.core.p1113e.p1115b.InterfaceC15032c.a
        /* JADX INFO: renamed from: a */
        public final void mo68466a(int i, Bundle bundle) {
            C14994c.m68247d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult retCode=" + i + " retInfo= " + bundle);
            if (i == 0) {
                try {
                    if (C15018c.this.aUF != null) {
                        boolean z = bundle.getBoolean("oa_id_limit_state");
                        C15018c.this.aUF.aUJ = z;
                        C14994c.m68247d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult success  isLimit=" + z);
                    }
                } catch (Throwable th) {
                    C14994c.m68247d("HONORDeviceIDHelper", "OAIDLimitCallback handleResult error:  " + th.getMessage());
                    return;
                }
            }
            C15018c.m68465a(C15018c.this);
        }
    }

    public static boolean isAdvertisingIdAvailable(Context context) {
        PackageManager packageManager;
        Intent intent;
        try {
            packageManager = context.getPackageManager();
            intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
        } catch (Exception unused) {
        }
        return !packageManager.queryIntentServices(intent, 0).isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public static void m68465a(C15018c c15018c) {
        try {
            c15018c.mCountDownLatch.countDown();
        } catch (Exception e) {
            C14994c.m68247d("HONORDeviceIDHelper", "doCountDown  error:  " + e.getMessage());
        }
    }
}
