package p007cj.mobile.p013jt.common.video;

import android.net.Uri;
import java.io.File;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2356x;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.h */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2384h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f3396a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2388j f3397b;

    public RunnableC2384h(C2388j c2388j, File file) {
        this.f3397b = c2388j;
        this.f3396a = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (C2388j.m1586a(this.f3397b)) {
                if (this.f3397b.f3404b.f3417k) {
                    C2168a.m1341c("JuTuiVideoPlayer", "Player already released, skipping cache processing");
                    return;
                }
                if (!this.f3396a.exists() || !this.f3396a.canRead() || this.f3396a.length() <= 0) {
                    C2168a.m1339b("JuTuiVideoPlayer", "Temp file is invalid: exists=" + this.f3396a.exists() + ", canRead=" + this.f3396a.canRead() + ", size=" + this.f3396a.length());
                    StringBuilder sb = new StringBuilder("Fallback to direct URL due to invalid temp file: ");
                    sb.append(this.f3397b.f3403a);
                    C2168a.m1336a("JuTuiVideoPlayer", sb.toString());
                    C2388j c2388j = this.f3397b;
                    c2388j.f3404b.f3407a.m1582a(c2388j.f3403a);
                    return;
                }
                String string = Uri.fromFile(this.f3396a).toString();
                if (C2356x.m1554a(this.f3396a)) {
                    C2168a.m1336a("JuTuiVideoPlayer", "Setting cached video data source: " + string);
                    this.f3397b.f3404b.f3407a.m1582a(string);
                } else {
                    C2168a.m1339b("JuTuiVideoPlayer", "Cached file format not supported by MediaPlayer: " + string);
                    C2168a.m1336a("JuTuiVideoPlayer", "Fallback to direct URL due to unsupported format: " + this.f3397b.f3403a);
                    C2388j c2388j2 = this.f3397b;
                    c2388j2.f3404b.f3407a.m1582a(c2388j2.f3403a);
                }
                this.f3397b.f3404b.f3412f.getClass();
            }
        } catch (Exception e) {
            C2168a.m1337a("JuTuiVideoPlayer", "Error processing cached video: " + e.getMessage(), e);
            try {
                if (C2388j.m1586a(this.f3397b)) {
                    C2388j c2388j3 = this.f3397b;
                    c2388j3.f3404b.f3407a.m1582a(c2388j3.f3403a);
                }
            } catch (Exception e2) {
                C2168a.m1337a("JuTuiVideoPlayer", "Error during fallback to direct URL", e2);
                C2390k c2390k = this.f3397b.f3404b;
                int i = C2390k.f3406z;
                c2390k.getClass();
            }
        }
    }
}
