package com.kwad.components.p890ad.interstitial.p928g;

import android.app.Activity;
import android.content.DialogInterface;
import com.alibaba.fastjson.asm.Opcodes;
import com.kwad.components.core.page.widget.DialogC13885a;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.p923c.C13185b;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.p929h.ViewOnClickListenerC13205b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13202a {
    /* JADX INFO: renamed from: e */
    public static boolean m60443e(final C13197c c13197c) {
        Activity ownerActivity;
        AlertDialogC13186d alertDialogC13186d = c13197c.f56005lx;
        if (alertDialogC13186d != null && (ownerActivity = alertDialogC13186d.getOwnerActivity()) != null && !ownerActivity.isFinishing()) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(c13197c.mAdTemplate);
            int iM60219dV = C13185b.m60219dV();
            int iM60220dW = C13185b.m60220dW();
            if (iM60219dV > C15132a.m68900cD(adInfoM69168eO) && iM60220dW < C15132a.m68901cE(adInfoM69168eO)) {
                if (C15132a.m68902cF(adInfoM69168eO) == 2) {
                    ViewOnClickListenerC13205b.m60447f(c13197c);
                    return true;
                }
                if (C15132a.m68902cF(adInfoM69168eO) == 1) {
                    new DialogC13885a(ownerActivity, C15132a.m68903cG(adInfoM69168eO), new DialogC13885a.a() { // from class: com.kwad.components.ad.interstitial.g.a.1
                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: c */
                        public final void mo60446c(DialogInterface dialogInterface) {
                        }

                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: a */
                        public final void mo60444a(DialogInterface dialogInterface) {
                            dialogInterface.dismiss();
                            C14552c.m67150c(c13197c.mAdTemplate, (JSONObject) null, new C14554b().m67236ej(8));
                        }

                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: b */
                        public final void mo60445b(DialogInterface dialogInterface) {
                            C13197c c13197c2 = c13197c;
                            c13197c2.m60339a(false, -1, c13197c2.f55999cB);
                            dialogInterface.dismiss();
                            C14552c.m67173e(c13197c.mAdTemplate, null, new C14554b().m67229ee(151).m67236ej(8));
                            c13197c.f56005lx.dismiss();
                        }
                    }).show();
                    C14552c.m67171d(c13197c.mAdTemplate, new JSONObject(), new C14554b().m67229ee(Opcodes.FCMPL).m67236ej(8));
                    return true;
                }
            }
        }
        return false;
    }
}
