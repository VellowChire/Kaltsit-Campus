package com.kwad.sdk.crash.online.monitor.block;

import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15291b;
import com.kwad.sdk.p1162m.C15450e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15297c {
    private static volatile boolean bfe;

    /* JADX INFO: renamed from: b */
    public static void m69743b(C15290a c15290a) {
        if (bfe) {
            return;
        }
        try {
            C15291b c15291bM69744c = m69744c(c15290a);
            C15450e.m70295a(m69742b(c15291bM69744c), m69741a(c15291bM69744c), new C15450e.a() { // from class: com.kwad.sdk.crash.online.monitor.block.c.1
                @Override // com.kwad.sdk.p1162m.C15450e.a
                public final void onError(String str) {
                    C15297c.onError(str);
                }

                @Override // com.kwad.sdk.p1162m.C15450e.a
                /* JADX INFO: renamed from: a */
                public final void mo69746a(String str, long j, long j2, String str2, String str3) {
                    C15300f.m69754a(str, j, j2, str2, str3, false);
                }
            });
            bfe = true;
        } catch (Exception e) {
            onError(Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: renamed from: c */
    private static C15291b m69744c(C15290a c15290a) {
        String appId;
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h == null) {
            appId = "";
        } else {
            appId = interfaceC15530h.getAppId();
        }
        if (TextUtils.isEmpty(appId)) {
            return null;
        }
        return c15290a.m69729gB(appId);
    }

    /* JADX INFO: renamed from: a */
    private static String m69741a(C15291b c15291b) {
        String str;
        if (c15291b != null && !TextUtils.isEmpty(c15291b.bfx)) {
            str = c15291b.bfx;
        } else {
            str = "b25SZXBvcnRJc3N1ZQ==";
        }
        String str2 = new String(C14537c.m67040LP().decode(str));
        C14994c.m68247d("perfMonitor.Injector", "report methodName:" + str2);
        return str2;
    }

    /* JADX INFO: renamed from: b */
    private static String m69742b(C15291b c15291b) {
        String str;
        if (c15291b != null && !TextUtils.isEmpty(c15291b.bfw)) {
            str = c15291b.bfw;
        } else {
            str = "Y29tLnRlbmNlbnQubWF0cml4LnBsdWdpbi5QbHVnaW5MaXN0ZW5lcg==";
        }
        String str2 = new String(C14537c.m67040LP().decode(str));
        C14994c.m68247d("perfMonitor.Injector", "ListenerName:" + str2);
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onError(String str) {
        C15300f.m69757gA(str);
        C14994c.m68256w("perfMonitor.Injector", str);
    }
}
