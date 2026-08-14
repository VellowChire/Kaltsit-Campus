package com.kwad.components.offline.p1057e;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1016b.p1017a.C13801n;
import com.kwad.components.offline.api.core.api.IOfflineCompoWrapper;
import com.kwad.components.offline.api.core.soloader.ISoLoader;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig;
import com.kwad.components.offline.p1057e.p1059b.C14247a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.utils.C15581bg;

/* JADX INFO: renamed from: com.kwad.components.offline.e.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14249d implements ITkOfflineCompoInitConfig {
    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final boolean useTkLite() {
        return C14247a.useTkLite();
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final boolean isLocalDebugEnable() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return false;
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final boolean useTkSoAll() {
        return C14969e.m68210a(C14967c.aNG);
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final String getTkJsRootDir(Context context) {
        return C15581bg.getTkJsRootDir(context);
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final String getTkJsFileDir(Context context, String str) {
        return C15581bg.getTkJsFileDir(context, str);
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final String getTkVersion() {
        return "6.2.3";
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final String getSpNameSoLoadTimes() {
        return "ksadsdk_so_load_times";
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final String getSpKeyTkSoLoadTimes() {
        return "tk_so_load_times";
    }

    @Override // com.kwad.components.offline.api.p1051tk.ITkOfflineCompoInitConfig
    public final ISoLoader soLoader() {
        return new ISoLoader() { // from class: com.kwad.components.offline.e.d.1
            @Override // com.kwad.components.offline.api.core.soloader.ISoLoader
            public final void loadSo(Context context, @NonNull SoLoadListener soLoadListener) {
                C14247a.m65544a(context, soLoadListener);
            }
        };
    }

    @Override // com.kwad.components.offline.api.IOfflineCompoInitConfig
    public final IOfflineCompoWrapper wrapper() {
        return new C13801n(ITkOfflineCompo.PACKAGE_NAME);
    }
}
