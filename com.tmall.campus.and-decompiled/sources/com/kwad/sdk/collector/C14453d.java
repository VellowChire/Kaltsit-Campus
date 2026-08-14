package com.kwad.sdk.collector;

import android.content.Context;
import android.util.Log;
import com.kwad.library.solder.lib.C14376h;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1076b.C14360c;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.utils.AbiUtil;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.collector.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14453d {
    private static final AtomicBoolean ISLOADED = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.kwad.sdk.collector.d$a */
    public interface a {
        /* JADX INFO: renamed from: dk */
        void mo66678dk(String str);

        void onLoaded();
    }

    /* JADX INFO: renamed from: HZ */
    public static boolean m66690HZ() {
        return ISLOADED.get();
    }

    /* JADX INFO: renamed from: a */
    public static void m66691a(Context context, final a aVar) {
        String str;
        String str2;
        String str3;
        if (ISLOADED.get()) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        if (AbiUtil.isArm64(context)) {
            map.put("libkwappstatus.so", "40eb0d1d346cab7ced4d02a3065b7a94");
            str = "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/ks_so-appStatusArm64v8aRelease-3.3.14.apk";
            str2 = "kwappstatus-v8a";
            str3 = "c66bf3f78bd997bbd5b6e5038a23dff6";
        } else {
            map.put("libkwappstatus.so", "b60d5c17b0cc4aa03e8180bc5cedaf3d");
            str = "https://static.yximgs.com/udata/pkg/KS-Android-KSAdSDk/ks_so-appStatusArmeabiv7aRelease-3.3.14.apk";
            str2 = "kwappstatus-v7a";
            str3 = "b9c0eff152a62bd5062844255107f3e0";
        }
        C14363b c14363b = new C14363b();
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(str);
        c14363b.enable = true;
        c14363b.aFr = str2;
        c14363b.version = "3.1";
        c14363b.aFv = false;
        c14363b.aFu = str3;
        c14363b.aFx = map;
        C14349a.m66132a(context, c14363b, new InterfaceC14370b.c() { // from class: com.kwad.sdk.collector.d.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo65550f(C14360c c14360c) {
                super.mo65550f(c14360c);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo66678dk("load canceled");
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64004a(C14360c c14360c, C14376h c14376h) {
                super.mo64004a(c14360c, c14376h);
                C14453d.m66692a(aVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64005a(C14360c c14360c, PluginError pluginError) {
                super.mo64005a(c14360c, pluginError);
                if (aVar != null) {
                    aVar.mo66678dk(pluginError == null ? "load error" : pluginError.toString());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m66692a(a aVar) {
        try {
            System.loadLibrary("kwappstatus");
            ISLOADED.set(true);
            if (aVar != null) {
                aVar.onLoaded();
            }
        } catch (Throwable th) {
            if (aVar != null) {
                aVar.mo66678dk(Log.getStackTraceString(th));
            }
            C14994c.printStackTraceOnly(th);
            if (th instanceof UnsatisfiedLinkError) {
                return;
            }
            C15535d.gatherException(th);
        }
    }
}
