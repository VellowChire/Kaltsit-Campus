package p007cj.mobile.p013jt.common.download;

import android.os.Environment;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2152c {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f3015a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final C2161l f3016b = new C2161l();

    /* JADX INFO: renamed from: c */
    public final String f3017c = JuTuiAdSdk.getAppContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/jutui_download";

    /* JADX INFO: renamed from: b */
    public static C2152c m1318b() {
        return AbstractC2150a.f3014a;
    }

    /* JADX INFO: renamed from: a */
    public final String m1319a() {
        return this.f3017c;
    }

    /* JADX INFO: renamed from: c */
    public final C2161l m1320c() {
        return this.f3016b;
    }
}
