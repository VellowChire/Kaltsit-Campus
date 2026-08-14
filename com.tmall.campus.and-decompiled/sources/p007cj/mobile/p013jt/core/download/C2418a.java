package p007cj.mobile.p013jt.core.download;

import java.io.File;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.List;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.modle.AppInformation;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2418a implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f3541a;

    /* JADX INFO: renamed from: b */
    public final String f3542b;

    /* JADX INFO: renamed from: c */
    public final String f3543c;

    /* JADX INFO: renamed from: d */
    public final String f3544d;

    /* JADX INFO: renamed from: e */
    public final List f3545e;

    /* JADX INFO: renamed from: f */
    public final List f3546f;

    /* JADX INFO: renamed from: g */
    public final List f3547g;

    /* JADX INFO: renamed from: h */
    public final List f3548h;

    /* JADX INFO: renamed from: i */
    public final String f3549i;

    /* JADX INFO: renamed from: j */
    public int f3550j = 0;

    /* JADX INFO: renamed from: k */
    public boolean f3551k;

    /* JADX INFO: renamed from: l */
    public boolean f3552l;

    /* JADX INFO: renamed from: m */
    public boolean f3553m;

    public C2418a(File file, C2468g0 c2468g0) {
        JuTuiAdSdk.getAppContext();
        this.f3551k = false;
        this.f3552l = false;
        this.f3553m = false;
        if (C2310e1.m1476a(c2468g0.m1688b().m1678f())) {
            throw new IllegalArgumentException("download url must be not null");
        }
        AppInformation appInformationM1687a = c2468g0.m1687a();
        if (appInformationM1687a != null) {
            appInformationM1687a.getAppPackageName();
            this.f3544d = appInformationM1687a.getAppDesc();
        }
        this.f3549i = c2468g0.m1691e();
        String strM1678f = c2468g0.m1688b().m1678f();
        this.f3541a = strM1678f;
        String strM1629a = m1629a(strM1678f);
        this.f3543c = new File(file, strM1629a + ".TempFile").getAbsolutePath();
        this.f3542b = new File(file, strM1629a).getAbsolutePath();
        this.f3545e = c2468g0.m1692f();
        this.f3546f = c2468g0.m1689c();
        this.f3547g = c2468g0.m1693g();
        this.f3548h = c2468g0.m1690d();
        c2468g0.m1688b().getClass();
    }

    /* JADX INFO: renamed from: a */
    public static String m1629a(String str) {
        try {
            return C2310e1.m1474a(MessageDigest.getInstance("MD5").digest(str.getBytes())).toLowerCase() + ".apk";
        } catch (Exception e) {
            e.printStackTrace();
            return "tempName.apk";
        }
    }

    public final String toString() {
        return String.format("DownloadInfo: DisplayName: %s\r\nUrl: %s\r\nDownloadFile:%s", this.f3544d, this.f3541a, this.f3542b);
    }
}
