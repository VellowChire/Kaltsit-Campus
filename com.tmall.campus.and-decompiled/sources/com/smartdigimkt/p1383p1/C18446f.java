package com.smartdigimkt.p1383p1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.p1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18446f implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68195a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68196b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18448h f68197c;

    public C18446f(C18448h c18448h, Context context, String str) {
        this.f68197c = c18448h;
        this.f68195a = context;
        this.f68196b = str;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        String string = obj != null ? obj.toString() : "";
        if (!TextUtils.isEmpty(string)) {
            this.f68197c.f68202a = string;
            C18448h c18448h = this.f68197c;
            c18448h.getClass();
            C19202e.m78157a().m78165c(new RunnableC18447g(c18448h, string));
            AbstractC19261y.m78365a(this.f68195a, "sdm_adx_rp_sdk", "mraid_js", this.f68196b);
        }
        this.f68197c.f68205d = false;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f68197c.f68205d = false;
    }
}
