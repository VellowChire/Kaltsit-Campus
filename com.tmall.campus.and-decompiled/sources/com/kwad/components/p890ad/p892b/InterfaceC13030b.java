package com.kwad.components.p890ad.p892b;

import android.app.Activity;
import com.kwad.sdk.api.KsExitInstallListener;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.components.InterfaceC14511b;

/* JADX INFO: renamed from: com.kwad.components.ad.b.b */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13030b extends InterfaceC14511b {
    String getBidRequestToken(KsScene ksScene);

    String getBidRequestTokenV2(KsScene ksScene);

    boolean showInstallDialog(Activity activity, KsExitInstallListener ksExitInstallListener);
}
