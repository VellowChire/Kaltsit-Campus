package p007cj.mobile.p012fw.component.videoplayer2;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import java.io.IOException;
import p007cj.mobile._jv;
import p007cj.mobile._l6;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.C2091_c;

/* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2._b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2090_b implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f2870_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ long f2871_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ C2091_c._a f2872_c;

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2._b$_a */
    public class _a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Bitmap f2873_a;

        public _a(Bitmap bitmap) {
            this.f2873_a = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageView imageView;
            C2091_c._a _aVar = RunnableC2090_b.this.f2872_c;
            Bitmap bitmap = this.f2873_a;
            PtgCoreVideo ptgCoreVideo = ((C2089_a) _aVar).f2869_a;
            ptgCoreVideo.f2853_p = bitmap;
            _jv _jvVar = ptgCoreVideo.f2855_r;
            if (_jvVar != null) {
                PtgVideoView ptgVideoView = ((_l6) _jvVar).f1748_a;
                int i = PtgVideoView.f2771_v;
                ptgVideoView.getClass();
                if (bitmap == null || bitmap.isRecycled() || (imageView = ptgVideoView.f2777_g) == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
                ptgVideoView.f2777_g.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.component.videoplayer2._b$_b */
    public class _b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Exception f2875_a;

        public _b(Exception exc) {
            this.f2875_a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2091_c._a _aVar = RunnableC2090_b.this.f2872_c;
            Exception exc = this.f2875_a;
            PtgCoreVideo ptgCoreVideo = ((C2089_a) _aVar).f2869_a;
            exc.getMessage();
            ptgCoreVideo.getClass();
        }
    }

    public RunnableC2090_b(String str, long j, C2089_a c2089_a) {
        this.f2870_a = str;
        this.f2871_b = j;
        this.f2872_c = c2089_a;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(this.f2870_a);
                new Handler(Looper.getMainLooper()).post(new _a(mediaMetadataRetriever.getFrameAtTime(this.f2871_b, 2)));
            } catch (Exception e) {
                new Handler(Looper.getMainLooper()).post(new _b(e));
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }
}
