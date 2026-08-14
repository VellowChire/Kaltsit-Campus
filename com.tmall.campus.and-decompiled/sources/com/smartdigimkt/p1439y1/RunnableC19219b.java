package com.smartdigimkt.p1439y1;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1297b3.C17556w;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.y1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19219b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19221d f70811b;

    public RunnableC19219b(C19221d c19221d, int i) {
        this.f70811b = c19221d;
        this.f70810a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long jM78198a = this.f70811b.m78198a();
        BasePlayerView basePlayerView = this.f70811b.f70819h;
        long j2 = 0;
        long videoLength = basePlayerView != null ? basePlayerView.getVideoLength() : 0L;
        if (this.f70811b.f70815d != null) {
            C17534a0 c17534a0M76505a = C17534a0.m76505a();
            String str = this.f70811b.f70815d.f66777i;
            c17534a0M76505a.getClass();
            C17556w c17556wM76998a = TextUtils.isEmpty(str) ? null : c17534a0M76505a.f65099b.m76998a(str);
            if (c17556wM76998a != null) {
                j2 = c17556wM76998a.f65156e;
                j = c17556wM76998a.f65155d;
            } else {
                j = 0;
            }
        }
        C19221d c19221d = this.f70811b;
        C18016a c18016a = c19221d.f70814c;
        AbstractC18074c abstractC18074c = c19221d.f70815d;
        int i = this.f70810a;
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004707";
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
        c18240c.f67780r = String.valueOf(jM78198a);
        c18240c.f67781s = String.format("%.2f", Double.valueOf((j2 / 1024.0d) / 1024.0d));
        c18240c.f67782t = String.valueOf(videoLength);
        c18240c.f67783u = String.format("%.2f", Double.valueOf((j / 1024.0d) / 1024.0d));
        AbstractC19029h.m77931a(c18240c);
    }
}
