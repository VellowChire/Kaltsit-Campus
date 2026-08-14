package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1448z4.AbstractC19310e;

/* JADX INFO: renamed from: com.smartdigimkt.z.n */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19278n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19281q f71071a;

    public RunnableC19278n(C19281q c19281q) {
        this.f71071a = c19281q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        AbstractC18074c abstractC18074c = this.f71071a.f71079f;
        if (abstractC18074c != null) {
            synchronized (abstractC18074c) {
                i = abstractC18074c.f66747I;
            }
            if (i == 0 && this.f71071a.f71079f.m77076b() == 0) {
                String str = this.f71071a.f71079f.f66774f;
                try {
                    C19050b0.m77962a().getClass();
                    String strM77963a = C19050b0.m77963a(1, str);
                    String str2 = this.f71071a.f71076c;
                    if (TextUtils.isEmpty(strM77963a)) {
                        String str3 = this.f71071a.f71076c;
                        return;
                    }
                    int[] iArrM78413a = AbstractC19310e.m78413a(strM77963a);
                    if (iArrM78413a == null || iArrM78413a.length != 2) {
                        return;
                    }
                    int i2 = iArrM78413a[0];
                    int i3 = iArrM78413a[1];
                    this.f71071a.f71079f.m77078b(i2);
                    this.f71071a.f71079f.m77074a(i3);
                    String str4 = this.f71071a.f71076c;
                } catch (Throwable unused) {
                }
            }
        }
    }
}
