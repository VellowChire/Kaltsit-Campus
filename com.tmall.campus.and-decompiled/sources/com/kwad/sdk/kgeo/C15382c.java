package com.kwad.sdk.kgeo;

import android.content.Context;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15632t;
import com.kwai.library.ipneigh.C15685c;
import java.util.concurrent.atomic.AtomicBoolean;
import org.scilab.forge.jlatexmath.TeXFormula;

/* JADX INFO: renamed from: com.kwad.sdk.kgeo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15382c {
    private static final AtomicBoolean sHasInit = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.kwad.sdk.kgeo.c$a */
    public interface a {
        void onSuccess(String str);

        /* JADX INFO: renamed from: rc */
        void mo70193rc();
    }

    /* JADX INFO: renamed from: a */
    public static void m70196a(final Context context, final a aVar) {
        if (C15579be.useMacAddressDisable()) {
            aVar.mo70193rc();
            return;
        }
        if (!C15632t.m71422UH()) {
            aVar.mo70193rc();
            return;
        }
        AtomicBoolean atomicBoolean = sHasInit;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        boolean zIsArm64 = AbiUtil.isArm64(context);
        C14363b c14363b = new C14363b();
        c14363b.version = TeXFormula.VERSION;
        c14363b.aFr = zIsArm64 ? "kmc-v8a" : "kmc-v7a";
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(zIsArm64 ? "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/kmac/ks_kmac64" : "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/kmac/ks_kmac32");
        c14363b.aFu = zIsArm64 ? "db9a8da62a0354ec5710ec03e2743f07" : "2440a8221230913d4287c6b1e02b49f1";
        c14363b.enable = true;
        C14349a.m66132a(context, c14363b, new InterfaceC14370b.c() { // from class: com.kwad.sdk.kgeo.c.1
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo64004a(AbstractC14355e abstractC14355e, AbstractC14351a abstractC14351a) {
                m70197Am();
            }

            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* bridge */ /* synthetic */ void mo64005a(AbstractC14355e abstractC14355e, PluginError pluginError) {
                m70198a(pluginError);
            }

            /* JADX INFO: renamed from: Am */
            private void m70197Am() {
                C14994c.m68247d("KGeoSoHelper", "onPostLoad");
                try {
                    System.loadLibrary("ipneigh-android");
                    aVar.onSuccess(C15685c.m71653eV(context).bvn);
                } catch (Throwable unused) {
                    C14994c.m68247d("KGeoSoHelper", "loadLibrary fail");
                    aVar.mo70193rc();
                }
            }

            /* JADX INFO: renamed from: a */
            private void m70198a(PluginError pluginError) {
                C14994c.m68247d("KGeoSoHelper", "onFail error:" + pluginError.getMessage());
                aVar.mo70193rc();
            }
        });
    }
}
