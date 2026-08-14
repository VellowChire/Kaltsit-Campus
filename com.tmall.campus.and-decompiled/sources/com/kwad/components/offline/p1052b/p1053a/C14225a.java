package com.kwad.components.offline.p1052b.p1053a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adLive.IAdLiveOfflineCompo;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.library.p1070b.C14336a;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15555aj;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.offline.b.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14225a {
    private static final AtomicBoolean awO = new AtomicBoolean(false);
    private static final String axs = C15555aj.format("lib%s.so", "c++_shared");
    private static final String axt = C15555aj.format("lib%s.so", "kwaiplayer");
    private static final String axu = C15555aj.format("lib%s.so", "kste");
    private static final String awV = C15555aj.format("lib%s.so", "hodor");
    private static final String awP = C15555aj.format("lib%s.so", "aegon");

    /* JADX INFO: renamed from: a */
    public static void m65499a(Context context, @NonNull final SoLoadListener soLoadListener) {
        String str;
        String str2;
        String str3;
        AtomicBoolean atomicBoolean = awO;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        HashMap<String, String> map = new HashMap<>();
        if (AbiUtil.isArm64(context)) {
            map.put(axs, "dcd68cd059cb06a9596ba6839c2e8858");
            map.put(axt, "cf71bcc476b2b25e2e62b541275ad78c");
            map.put(axu, "ebb56fa9c5701350497e281c2446660f");
            map.put(awV, "a61edf93bc5abc7799c5444ccbaf140b");
            map.put(awP, "c256c0d7f79ad4d47db61cb8e8ab142a");
            str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adLive/ks_so-adLiveArm64v8aRelease-3.3.44.2-e8fbb3a5f8-666.apk";
            str2 = "adLive-v8a";
            str3 = "41a4213dcbf3ed262fc69daf7d4a29e5";
        } else {
            map.put(axs, "e3fdbf82716c2cb9b666a3880ab94003");
            map.put(axt, "2ba24f9d0a6e786af477ed1e2dad148b");
            map.put(axu, "71a9baa45905a6f0e527e5a2e06e8808");
            map.put(awV, "d997935a035d00a67dc46e26427b8bf9");
            map.put(awP, "bdac6eea0d25da98061c21234f3b20c5");
            str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/adLive/ks_so-adLiveArmeabiv7aRelease-3.3.44.2-e8fbb3a5f8-666.apk";
            str2 = "adLive-v7a";
            str3 = "ceddd5a3aae9148992bee153a29a25fb";
        }
        C14363b c14363b = new C14363b();
        C14336a c14336aM66133n = C14349a.m66133n(context, IAdLiveOfflineCompo.PACKAGE_NAME);
        C14994c.m68247d("AdLiveSoLoadHelper", "adLiveOfflineCompoPlugin: " + c14336aM66133n);
        if (c14336aM66133n instanceof C14336a) {
            c14363b.aFA = c14336aM66133n.m66074DG();
        }
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(str);
        c14363b.enable = true;
        c14363b.aFr = str2;
        c14363b.version = "3.3.44.3";
        c14363b.aFx = map;
        c14363b.aFu = str3;
        c14363b.aFv = true;
        C14349a.m66132a(context, c14363b, new InterfaceC14370b.c() { // from class: com.kwad.components.offline.b.a.a.1
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo64004a(AbstractC14355e abstractC14355e, AbstractC14351a abstractC14351a) {
                m65500Am();
            }

            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* bridge */ /* synthetic */ void mo64005a(AbstractC14355e abstractC14355e, PluginError pluginError) {
                m65501a(pluginError);
            }

            /* JADX INFO: renamed from: Am */
            private void m65500Am() {
                soLoadListener.onLoaded();
            }

            /* JADX INFO: renamed from: a */
            private void m65501a(PluginError pluginError) {
                soLoadListener.onFailed(pluginError.getCode(), pluginError);
            }
        });
    }
}
