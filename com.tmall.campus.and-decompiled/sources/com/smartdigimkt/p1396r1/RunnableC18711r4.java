package com.smartdigimkt.p1396r1;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1297b3.C17556w;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r4 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18711r4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68694a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f68695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f68696c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PlayerView f68697d;

    public RunnableC18711r4(PlayerView playerView, int i, long j, long j2) {
        this.f68697d = playerView;
        this.f68694a = i;
        this.f68695b = j;
        this.f68696c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        PlayerView playerView = this.f68697d;
        String str = PlayerView.TAG;
        if (playerView.f69524q == null || playerView.f69523p == null) {
            return;
        }
        C17534a0 c17534a0M76505a = C17534a0.m76505a();
        String str2 = this.f68697d.f69523p.f66777i;
        c17534a0M76505a.getClass();
        C17556w c17556wM76998a = TextUtils.isEmpty(str2) ? null : c17534a0M76505a.f65099b.m76998a(str2);
        if (c17556wM76998a != null) {
            j = c17556wM76998a.f65156e;
            j2 = c17556wM76998a.f65155d;
        } else {
            j = 0;
            j2 = 0;
        }
        PlayerView playerView2 = this.f68697d;
        C18016a c18016a = playerView2.f69524q;
        AbstractC18074c abstractC18074c = playerView2.f69523p;
        int i = this.f68694a;
        long j3 = this.f68695b;
        long j4 = this.f68696c;
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004708";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = String.valueOf(c18016a.f66597j);
        c18240c.f67775m = c18016a.f66592e;
        c18240c.f67776n = String.valueOf(c18016a.f66589b);
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67777o = c18073b.f67010o0;
            c18240c.f67778p = c18073b.f66765a;
        }
        c18240c.f67779q = String.valueOf(i);
        c18240c.f67780r = String.valueOf(j3);
        c18240c.f67781s = String.format("%.2f", Double.valueOf((j / 1024.0d) / 1024.0d));
        c18240c.f67782t = String.valueOf(j4);
        c18240c.f67783u = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d != null) {
            long j5 = abstractC18075d.f66885e1;
            if (j5 > 0) {
                c18240c.f67784v = String.valueOf(j5);
            }
        }
        AbstractC19029h.m77931a(c18240c);
    }
}
