package com.smartdigimkt.p1327g;

import android.text.TextUtils;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.C18076e;

/* JADX INFO: renamed from: com.smartdigimkt.g.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17879e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f66099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17889o f66100b;

    public RunnableC17879e(C17889o c17889o, C17892r c17892r) {
        this.f66100b = c17889o;
        this.f66099a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17983g c17983g;
        C18076e c18076eM76965a;
        String str = this.f66099a.f66136F;
        if (TextUtils.isEmpty(str) && (c17983g = this.f66100b.f66122b) != null && (c18076eM76965a = c17983g.m76965a(this.f66099a.f66152o)) != null) {
            str = c18076eM76965a.f66955G;
        }
        String str2 = this.f66099a.f66152o;
        if (TextUtils.isEmpty(str)) {
            this.f66100b.m76851a(this.f66099a, "at_offer_action_1");
            this.f66100b.m76851a(this.f66099a, "at_offer_action_2");
        } else if (str.equals("at_offer_action_1")) {
            this.f66100b.m76851a(this.f66099a, "at_offer_action_2");
        }
    }
}
