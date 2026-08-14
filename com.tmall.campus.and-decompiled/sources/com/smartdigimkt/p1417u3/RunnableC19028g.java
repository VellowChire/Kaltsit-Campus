package com.smartdigimkt.p1417u3;

import android.app.KeyguardManager;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.text.TextUtils;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.u3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19028g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18016a f70186c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f70187d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f70188e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f70189f = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f70190g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f70191h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f70192i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f70193j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f70194k;

    public RunnableC19028g(String str, String str2, C18016a c18016a, String str3, int i, String str4, String str5, boolean z, String str6, long j) {
        this.f70184a = str;
        this.f70185b = str2;
        this.f70186c = c18016a;
        this.f70187d = str3;
        this.f70188e = i;
        this.f70190g = str4;
        this.f70191h = str5;
        this.f70192i = z;
        this.f70193j = str6;
        this.f70194k = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsScreenOn;
        C18240c c18240c = new C18240c(this.f70184a, this.f70185b);
        c18240c.f67763a = "1004687";
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a == null || !AbstractC19029h.m77939a(c18240c, c19181aM78058a)) {
            c18240c.m77297a(this.f70186c);
            c18240c.f67774l = this.f70187d;
            c18240c.f67775m = String.valueOf(this.f70188e);
            c18240c.f67776n = String.valueOf(this.f70189f);
            try {
                zIsScreenOn = ((PowerManager) C19229g.m78213f().m78225d().getSystemService("power")).isScreenOn();
            } catch (Throwable unused) {
                zIsScreenOn = true;
            }
            boolean zInKeyguardRestrictedInputMode = false;
            try {
                KeyguardManager keyguardManager = (KeyguardManager) C19229g.m78213f().m78225d().getSystemService("keyguard");
                if (keyguardManager != null) {
                    zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                }
            } catch (Throwable unused2) {
            }
            c18240c.f67777o = (zInKeyguardRestrictedInputMode || !zIsScreenOn) ? (zInKeyguardRestrictedInputMode || zIsScreenOn) ? (zInKeyguardRestrictedInputMode && zIsScreenOn) ? "2" : "3" : "1" : "0";
            String str = AbstractC19247k.m78341g(C19229g.m78213f().m78225d()) ? "1" : "0";
            c18240c.f67778p = str;
            c18240c.f67779q = this.f70190g;
            c18240c.f67780r = this.f70191h;
            c18240c.f67781s = this.f70192i ? "1" : "2";
            if (TextUtils.isEmpty(AbstractC19029h.f70195a)) {
                try {
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                    long blockSize = statFs.getBlockSize();
                    String str2 = ((statFs.getAvailableBlocks() * blockSize) / 1048576) + "MB";
                    AbstractC19029h.f70195a = str2;
                    c18240c.f67782t = str2;
                } catch (Throwable unused3) {
                }
            } else {
                c18240c.f67782t = AbstractC19029h.f70195a;
            }
            c18240c.f67783u = this.f70193j;
            c18240c.f67784v = String.valueOf(this.f70194k);
            AbstractC19029h.m77931a(c18240c);
        }
    }
}
