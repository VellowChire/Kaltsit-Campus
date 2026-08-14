package p007cj.mobile.p013jt.common.video;

import java.io.File;
import mtopsdk.network.impl.ResponseProtocolType;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.video.cache.AbstractC2369b;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2388j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2390k f3404b;

    public C2388j(C2390k c2390k, String str) {
        this.f3404b = c2390k;
        this.f3403a = str;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1586a(C2388j c2388j) {
        if (c2388j.f3404b.f3407a != null) {
            return true;
        }
        C2168a.m1339b("JuTuiVideoPlayer", "PlayerController is null, cannot set data source");
        c2388j.f3404b.getClass();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m1587a(File file, int i) {
        C2168a.m1336a("JuTuiVideoPlayer", "Video loaded from " + AbstractC2369b.m1569a(i) + ResponseProtocolType.COMMENT + this.f3403a);
        this.f3404b.post(new RunnableC2382g(this));
        this.f3404b.post(new RunnableC2384h(this, file));
    }

    /* JADX INFO: renamed from: a */
    public final void m1588a(String str) {
        C2168a.m1339b("JuTuiVideoPlayer", "Failed to load video from cache: " + str + " for URL: " + this.f3403a);
        this.f3404b.post(new RunnableC2386i(this));
    }
}
