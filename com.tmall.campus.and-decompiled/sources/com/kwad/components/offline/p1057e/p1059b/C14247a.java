package com.kwad.components.offline.p1057e.p1059b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.TkLoggerReporter;
import com.kwad.components.offline.api.p1051tk.model.report.TKDownloadMsg;
import com.kwad.library.p1070b.C14336a;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1076b.C14360c;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15555aj;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.offline.e.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14247a {
    private static long ayI;
    private static final AtomicBoolean awO = new AtomicBoolean(false);
    private static final String ayC = C15555aj.format("lib%s.so", "tk_runtime_v0_0_161");
    private static final String ayD = C15555aj.format("lib%s.so", "tk_runtime_lite_v0_0_161");
    private static final String ayE = C15555aj.format("lib%s.so", "kwai-v8");
    private static final String ayF = C15555aj.format("lib%s.so", "kwai-v8-lite");
    private static final String ayG = C15555aj.format("lib%s.so", "kwad-fb");
    private static final String ayH = C15555aj.format("lib%s.so", "kwad-yoga");
    private static final String axs = C15555aj.format("lib%s.so", "c++_shared");
    private static Boolean ayJ = null;

    public static boolean useTkLite() {
        if (ayJ == null) {
            ayJ = Boolean.valueOf(!C14969e.m68210a(C14967c.aNG));
        }
        return ayJ.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static void m65544a(Context context, @NonNull final SoLoadListener soLoadListener) {
        String strM68147Jy;
        String str;
        String str2;
        AtomicBoolean atomicBoolean = awO;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        HashMap<String, String> map = new HashMap<>();
        boolean zUseTkLite = useTkLite();
        if (AbiUtil.isArm64(context)) {
            strM68147Jy = C14969e.m68148Jz();
            if (TextUtils.isEmpty(strM68147Jy)) {
                strM68147Jy = zUseTkLite ? "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.58/ks_tk_so_v8_lite_3358" : "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.58/ks_tk_so_v8_3358";
            }
            str = zUseTkLite ? "sotk-v8a-lite" : "sotk-v8a";
            str2 = zUseTkLite ? "0e2d6748c990aa021d01521b6926a5d1" : "581986671ff8549adfa5bcc94410a6d5";
            if (zUseTkLite) {
                map.put(ayD, "0666493e16b18f08ec178a949c41ce30");
                map.put(ayF, "77545ba1892c1a1d4a039db37b3249eb");
            } else {
                map.put(ayC, "a72b02a82df72cd82a3acace986099ad");
                map.put(ayE, "7316cd8d074b04e6cb21486288d314ce");
            }
            map.put(ayG, "31f065607e6da6b741330d1df0b35460");
            map.put(ayH, "76308532f64b68fd5a930c42cceec22b");
            map.put(axs, "2e989e1c8d777ce169376feb637530e9");
        } else {
            strM68147Jy = C14969e.m68147Jy();
            if (TextUtils.isEmpty(strM68147Jy)) {
                strM68147Jy = zUseTkLite ? "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.58/ks_tk_so_v7_lite_3358" : "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/tachikoma/3.3.58/ks_tk_so_v7_3358";
            }
            str = zUseTkLite ? "sotk-v7a-lite" : "sotk-v7a";
            str2 = zUseTkLite ? "e9821df3990aca6fc2cd6b5b71c5a1df" : "16335fa1eb7d19586a6be6aa74778b5b";
            if (zUseTkLite) {
                map.put(ayD, "cb8a97957aa4cb944a27f4353be3384c");
                map.put(ayF, "2dbd72527a0739740746adaae48ed2e0");
            } else {
                map.put(ayC, "75ae8eff358638dcddad68117cbbc494");
                map.put(ayE, "519ba633e88efafb8fbd536d800da734");
            }
            map.put(ayG, "eff11bebb8a3c872fa30b0484b460d12");
            map.put(ayH, "2c6f402c6a565d2e6912b0013fa59380");
            map.put(axs, "2ce4deb75b884953f20ab2e6e149be98");
        }
        C14363b c14363b = new C14363b();
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(strM68147Jy);
        c14363b.enable = true;
        c14363b.aFr = str;
        c14363b.version = zUseTkLite ? "3.3.60-lite" : "3.3.60";
        c14363b.aFv = false;
        c14363b.aFu = str2;
        c14363b.aFx = map;
        C14336a c14336aM66133n = C14349a.m66133n(context, ITkOfflineCompo.PACKAGE_NAME);
        C14994c.m68247d("TkSoLoadHelper", "tkOfflineCompoPlugin: " + c14336aM66133n);
        if (c14336aM66133n instanceof C14336a) {
            c14363b.aFA = c14336aM66133n.m66074DG();
        }
        C14349a.m66132a(context, c14363b, new InterfaceC14370b.c() { // from class: com.kwad.components.offline.e.b.a.1
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo64004a(AbstractC14355e abstractC14355e, AbstractC14351a abstractC14351a) {
                m65545Am();
            }

            /* JADX INFO: renamed from: Am */
            private void m65545Am() {
                soLoadListener.onLoaded();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64005a(C14360c c14360c, PluginError pluginError) {
                soLoadListener.onFailed(pluginError.getCode(), pluginError);
                if (c14360c.getState() == 1) {
                    TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.ERROR_LOG, new TKDownloadMsg().setRetryCount(c14360c.m66170Ed()).setErrorReason(String.valueOf(pluginError.getCode())).setDownloadState(2).toJson());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo65550f(C14360c c14360c) {
                super.mo65550f(c14360c);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo64009e(C14360c c14360c) {
                super.mo64009e(c14360c);
                soLoadListener.onPreUpdate();
                long unused = C14247a.ayI = SystemClock.elapsedRealtime();
                TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setDownloadState(0).setRetryCount(c14360c.m66170Ed()).setThreadPoolCoreSize(c14360c.m66164DX().mo66158DK().m66231El()).toJson());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo64008d(C14360c c14360c) {
                super.mo64008d(c14360c);
                if (c14360c.getState() == 4) {
                    TkLoggerReporter.get().reportTKSODownload(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setRetryCount(c14360c.m66170Ed()).setDownloadTime(SystemClock.elapsedRealtime() - C14247a.ayI).setDownloadState(1).setThreadPoolCoreSize(c14360c.m66164DX().mo66158DK().m66231El()).toJson());
                }
            }
        });
    }
}
