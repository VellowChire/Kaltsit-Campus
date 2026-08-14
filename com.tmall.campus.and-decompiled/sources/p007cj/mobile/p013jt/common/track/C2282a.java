package p007cj.mobile.p013jt.common.track;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2336n0;
import p007cj.mobile.p013jt.common.utils.C2359y0;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.a */
/* JADX INFO: loaded from: classes.dex */
public class C2282a {

    /* JADX INFO: renamed from: a */
    public String f3186a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f3187b;

    /* JADX INFO: renamed from: c */
    public final long f3188c;

    /* JADX INFO: renamed from: d */
    public int f3189d;

    /* JADX INFO: renamed from: e */
    public int f3190e;

    /* JADX INFO: renamed from: f */
    public final String f3191f;

    public C2282a() {
        this("", "");
    }

    /* JADX INFO: renamed from: a */
    public void mo1454a() {
        int i = this.f3189d;
        if (i != 0) {
            this.f3187b.put("_WIDTH_", String.valueOf(i));
        }
        int i2 = this.f3190e;
        if (i2 != 0) {
            this.f3187b.put("_HEIGHT_", String.valueOf(i2));
        }
        if (!C2310e1.m1476a(this.f3191f)) {
            this.f3187b.put("_QID_", this.f3191f);
        }
        this.f3187b.put("_ORIGINTIME_", String.valueOf(this.f3188c));
        this.f3187b.put("_ORIGIN_TIME_S_", String.valueOf(this.f3188c / 1000));
        C2336n0.m1536b().getClass();
        String strM1315a = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_latitude_encode"));
        if (!C2310e1.m1476a(strM1315a)) {
            this.f3187b.put("_LATITUDE_", strM1315a);
        }
        C2336n0.m1536b().getClass();
        String strM1315a2 = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_longitude_encode"));
        if (!C2310e1.m1476a(strM1315a2)) {
            this.f3187b.put("_LONGITUDE_", strM1315a2);
        }
        String string = UUID.randomUUID().toString();
        if (C2310e1.m1476a(string)) {
            return;
        }
        this.f3187b.put("_UUID_", string);
    }

    public C2282a(String str) {
        this(str, "");
    }

    public C2282a(String str, String str2) {
        this(str, str2, "");
    }

    public C2282a(String str, String str2, String str3) {
        this.f3189d = 0;
        this.f3190e = 0;
        this.f3186a = str2;
        this.f3191f = str;
        this.f3188c = System.currentTimeMillis();
        this.f3187b = new ConcurrentHashMap();
    }
}
