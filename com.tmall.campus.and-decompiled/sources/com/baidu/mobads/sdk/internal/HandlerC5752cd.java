package com.baidu.mobads.sdk.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.mobads.sdk.internal.C5750cb;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cd */
/* JADX INFO: loaded from: classes2.dex */
class HandlerC5752cd extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5750cb f21411a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5752cd(C5750cb c5750cb, Looper looper) {
        super(looper);
        this.f21411a = c5750cb;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String string = message.getData().getString("CODE");
        C5747bz c5747bz = (C5747bz) message.getData().getParcelable(C5750cb.f21392m);
        if (!C5750cb.f21390k.equals(string)) {
            this.f21411a.f21408z.m18294a(C5750cb.f21380a, "mOnApkDownloadCompleted: download failed, code: " + string);
            this.f21411a.m18342a(false);
            if (this.f21411a.f21401A) {
                this.f21411a.f21401A = false;
                this.f21411a.m18343a(false, "Refused to download remote for version...");
                return;
            }
            return;
        }
        C5742bu c5742bu = new C5742bu(c5747bz.m18327e(), this.f21411a.f21407y, c5747bz);
        try {
            try {
                C5750cb c5750cb = this.f21411a;
                if (c5750cb.f21404u != C5750cb.f21399t) {
                    c5750cb.m18337a(c5742bu);
                    c5742bu.m18288a(C5750cb.m18365f());
                    this.f21411a.m18342a(true);
                } else {
                    c5742bu.m18287a();
                    c5742bu.m18288a(C5750cb.m18365f());
                    if (C5750cb.f21395p != null) {
                        C5750cb.f21395p.f21314b = c5747bz.m18324b();
                    }
                    this.f21411a.m18367l();
                    if (this.f21411a.f21401A) {
                        this.f21411a.f21401A = false;
                        C5750cb c5750cb2 = this.f21411a;
                        c5750cb2.m18343a(c5750cb2.m18371p(), "load remote file just downloaded");
                    }
                }
            } catch (C5750cb.a e) {
                String str = "download apk file failed: " + e.toString();
                this.f21411a.m18342a(false);
                this.f21411a.f21408z.m18294a(C5750cb.f21380a, str);
            }
            c5742bu.delete();
        } catch (Throwable th) {
            c5742bu.delete();
            throw th;
        }
    }
}
