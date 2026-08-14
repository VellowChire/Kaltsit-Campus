package com.smartdigimkt.p1294b0;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.b0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17520b implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65073a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f65074b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17523e f65075c;

    public C17520b(C17523e c17523e, String str, Context context) {
        this.f65075c = c17523e;
        this.f65073a = str;
        this.f65074b = context;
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
            C17523e c17523e = this.f65075c;
            String str = c17523e.f65080a;
            c17523e.f65081b = string;
            C17523e c17523e2 = this.f65075c;
            c17523e2.getClass();
            C19202e.m78157a().m78165c(new RunnableC17521c(c17523e2, string));
            AbstractC19261y.m78365a(this.f65074b, "sdm_adx_rp_sdk", "tracker_mapping", this.f65073a);
            C17523e c17523e3 = this.f65075c;
            c17523e3.m76499a(c17523e3.f65081b);
        }
        this.f65075c.f65085f = false;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f65075c.f65085f = false;
    }
}
