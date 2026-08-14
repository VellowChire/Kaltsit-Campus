package com.smartdigimkt.p1297b3;

import android.text.TextUtils;
import com.smartdigimkt.p1404s3.C18867d;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.b3.x */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17557x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17534a0 f65157a;

    public RunnableC17557x(C17534a0 c17534a0) {
        this.f65157a = c17534a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f65157a.f65101d = true;
            new ArrayList();
            C17534a0 c17534a0 = this.f65157a;
            c17534a0.f65103f = c17534a0.f65099b.m77000c();
            C17534a0 c17534a02 = this.f65157a;
            String str = c17534a02.f65098a;
            if (c17534a02.f65103f > c17534a02.f65102e) {
                ArrayList<C17556w> arrayListM77002d = c17534a02.f65099b.m77002d();
                String str2 = this.f65157a.f65098a;
                arrayListM77002d.size();
                for (C17556w c17556w : arrayListM77002d) {
                    try {
                        File file = new File(c17556w.f65153b);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        if (TextUtils.isEmpty(c17556w.f65152a)) {
                            continue;
                        } else {
                            String str3 = c17556w.f65152a;
                            this.f65157a.f65100c.remove(str3);
                            C18867d c18867dM77611a = C18867d.m77611a();
                            synchronized (c18867dM77611a) {
                                if (c18867dM77611a.f68892a != null && !TextUtils.isEmpty(str3)) {
                                    c18867dM77611a.f68892a.remove(str3);
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                String str4 = this.f65157a.f65098a;
            }
        } catch (Throwable unused3) {
        }
        this.f65157a.f65101d = false;
    }
}
