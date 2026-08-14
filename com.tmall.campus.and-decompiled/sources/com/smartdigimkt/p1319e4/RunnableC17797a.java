package com.smartdigimkt.p1319e4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.api.IntegrationCheckListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.e4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17797a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ IntegrationCheckListener f65898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f65899b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f65900c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17798b f65901d;

    public RunnableC17797a(C17798b c17798b, IntegrationCheckListener integrationCheckListener, Map map, Context context) {
        this.f65901d = c17798b;
        this.f65898a = integrationCheckListener;
        this.f65899b = map;
        this.f65900c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65901d.f65903b) {
            try {
                if (this.f65901d.f65904c != null) {
                    if (this.f65898a != null) {
                        C17798b c17798b = this.f65901d;
                        String str = c17798b.f65902a;
                        if (TextUtils.isEmpty(c17798b.f65904c)) {
                            this.f65898a.onValidationSucceed();
                        } else {
                            this.f65898a.onValidationFail(this.f65901d.f65904c);
                        }
                    }
                    return;
                }
                try {
                    AbstractC19244h.m78262a(new HashMap(this.f65899b));
                } catch (Throwable unused) {
                }
                C17798b c17798b2 = this.f65901d;
                Context context = this.f65900c;
                c17798b2.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add("sdm_myoffer_full_screen");
                arrayList.add("sdm_myoffer_splash_ad_layout_asseblem_vertical_port");
                String strM76783a = C17798b.m76783a(context, arrayList, C19229g.m78213f().f70873h);
                String str2 = this.f65901d.f65902a;
                TextUtils.isEmpty(strM76783a);
                if (this.f65898a != null) {
                    String str3 = this.f65901d.f65902a;
                    if (TextUtils.isEmpty(strM76783a)) {
                        this.f65901d.f65904c = "";
                        this.f65898a.onValidationSucceed();
                    } else {
                        this.f65901d.f65904c = "The " + strM76783a + " resources are missing, If shrinkResources is enabled, the " + strM76783a + " resources must be added to the whitelist (keep.xml)";
                        this.f65898a.onValidationFail(this.f65901d.f65904c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
