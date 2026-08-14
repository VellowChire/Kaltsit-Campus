package com.kwad.sdk.mobileid;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.mobileid.model.CMTokenResponse;
import com.kwad.sdk.mobileid.model.UaidTokenResponse;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15580bf;
import java.util.UUID;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15460c {
    private static String traceId;

    /* JADX INFO: renamed from: a */
    public static void m70372a(Context context, C15461d c15461d) {
        traceId = UUID.randomUUID().toString();
        m70370C(m70371a(context, 1, c15461d));
    }

    /* JADX INFO: renamed from: b */
    public static void m70376b(Context context, C15461d c15461d) {
        m70370C(m70371a(context, 2, c15461d));
    }

    /* JADX INFO: renamed from: a */
    public static void m70373a(Context context, CMTokenResponse cMTokenResponse) {
        UaidInfo uaidInfoM70371a = m70371a(context, 3, new C15461d(true, "uaidTokenCanRequest"));
        uaidInfoM70371a.token = cMTokenResponse.getResultToken();
        uaidInfoM70371a.errorCode = cMTokenResponse.getResultCode();
        uaidInfoM70371a.errorMsg = cMTokenResponse.getResultMsg();
        uaidInfoM70371a.result = !TextUtils.isEmpty(uaidInfoM70371a.token) ? 1 : 0;
        m70370C(uaidInfoM70371a);
    }

    /* JADX INFO: renamed from: b */
    public static void m70375b(Context context, int i, String str) {
        UaidInfo uaidInfoM70371a = m70371a(context, 3, new C15461d(false, "uaidTokenCanRequest"));
        uaidInfoM70371a.token = null;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        uaidInfoM70371a.errorCode = sb.toString();
        uaidInfoM70371a.errorMsg = str;
        uaidInfoM70371a.result = 0;
        m70370C(uaidInfoM70371a);
    }

    /* JADX INFO: renamed from: c */
    public static void m70378c(Context context, C15461d c15461d) {
        m70370C(m70371a(context, 4, c15461d));
    }

    /* JADX INFO: renamed from: a */
    public static void m70374a(Context context, @Nullable UaidTokenResponse uaidTokenResponse) {
        UaidInfo uaidInfoM70371a = m70371a(context, 5, new C15461d(true, "uaidTokenCanRequest"));
        uaidInfoM70371a.uaid = uaidTokenResponse.uaid;
        StringBuilder sb = new StringBuilder();
        sb.append(uaidTokenResponse.result);
        uaidInfoM70371a.errorCode = sb.toString();
        uaidInfoM70371a.errorMsg = uaidTokenResponse.errorMsg;
        uaidInfoM70371a.result = !TextUtils.isEmpty(uaidInfoM70371a.token) ? 1 : 0;
        m70370C(uaidInfoM70371a);
    }

    /* JADX INFO: renamed from: c */
    public static void m70377c(Context context, int i, String str) {
        UaidInfo uaidInfoM70371a = m70371a(context, 5, new C15461d(false, "uaidTokenCanRequest"));
        uaidInfoM70371a.uaid = null;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        uaidInfoM70371a.errorCode = sb.toString();
        uaidInfoM70371a.errorMsg = str;
        uaidInfoM70371a.result = 0;
        m70370C(uaidInfoM70371a);
    }

    /* JADX INFO: renamed from: a */
    private static UaidInfo m70371a(Context context, int i, C15461d c15461d) {
        boolean zUseNetworkStateDisable = C15579be.useNetworkStateDisable();
        boolean zUsePhoneStateDisable = C15579be.usePhoneStateDisable();
        String strM71108dT = C15580bf.m71108dT(context);
        return UaidInfo.newBuilder().m70329ff(i).m70333hd(traceId).m70332hc(c15461d.m70379Sm()).m70334he(c15461d.m70380Sn()).m70330fg(C15562aq.m70995e(context, strM71108dT, zUseNetworkStateDisable)).m70331fh(C15562aq.m70993dB(context)).m70328cg((strM71108dT == null || TextUtils.isEmpty(strM71108dT.trim())) ? false : true).m70326ce(!zUseNetworkStateDisable).m70327cf(!zUsePhoneStateDisable).m70325So();
    }

    /* JADX INFO: renamed from: C */
    private static void m70370C(final AbstractC14472a abstractC14472a) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.mobileid.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (abstractC14472a != null) {
                    C14994c.m68247d("UAIDMonitor", "asyncReport json: " + abstractC14472a.toJson().toString());
                }
                C14471c.m66830y(abstractC14472a);
            }
        });
    }
}
