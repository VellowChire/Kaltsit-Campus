package com.kwad.components.p890ad;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.kwad.components.p890ad.adbit.C13022c;
import com.kwad.components.p890ad.adbit.C13024e;
import com.kwad.components.p890ad.p892b.InterfaceC13030b;
import com.kwad.components.p890ad.p930j.C13217d;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsExitInstallListener;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.AbstractC14514e;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.p1079a.p1080a.AlertDialogC14387a;

/* JADX INFO: renamed from: com.kwad.components.ad.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13017a extends AbstractC14514e implements InterfaceC13030b {
    @Override // com.kwad.sdk.components.AbstractC14514e, com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return -100;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
        C13217d.m60547om().init();
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC13030b.class;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13030b
    public final String getBidRequestToken(KsScene ksScene) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = AbstractC15084d.hadCreateInstance;
        C13022c.m59015a(true, z);
        String strM59020a = C13024e.m59020a(SceneImpl.covert(ksScene));
        C13022c.m59013a(jElapsedRealtime, true, z);
        return strM59020a;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13030b
    public final String getBidRequestTokenV2(KsScene ksScene) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = AbstractC15084d.hadCreateInstance;
        C13022c.m59015a(false, z);
        String bidRequestTokenV2 = C13024e.getBidRequestTokenV2(ksScene);
        C13022c.m59013a(jElapsedRealtime, false, z);
        return bidRequestTokenV2;
    }

    @Override // com.kwad.components.p890ad.p892b.InterfaceC13030b
    public final boolean showInstallDialog(Activity activity, final KsExitInstallListener ksExitInstallListener) {
        if (C15472o.m70427Gs().m70448Fx()) {
            return AlertDialogC14387a.m66305a(activity, new DialogInterface.OnDismissListener() { // from class: com.kwad.components.ad.a.1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    KsExitInstallListener ksExitInstallListener2 = ksExitInstallListener;
                    if (ksExitInstallListener2 != null) {
                        ksExitInstallListener2.onDialogClose();
                    }
                }
            }, new DialogInterface.OnClickListener() { // from class: com.kwad.components.ad.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    KsExitInstallListener ksExitInstallListener2 = ksExitInstallListener;
                    if (ksExitInstallListener2 == null || i != -1) {
                        return;
                    }
                    ksExitInstallListener2.onInstallClick();
                }
            });
        }
        return false;
    }
}
