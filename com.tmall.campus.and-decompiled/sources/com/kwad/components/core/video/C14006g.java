package com.kwad.components.core.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a;
import com.kwad.components.core.video.p1038a.C14000e;
import com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.AbstractC15168a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import com.taobao.android.dinamicx.DXMsgConstant;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.video.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14006g extends AbstractC15168a {
    private static AtomicBoolean anD = new AtomicBoolean(false);
    private InterfaceC13779a anB;
    private IAdWaynePlayerPlayModule anC;
    private String anz;
    private AdTemplate mAdTemplate;
    private final String TAG = "KwaiWaynePlayer";
    private final Object any = new Object();
    private boolean anE = false;
    private boolean anF = false;
    private boolean anG = false;
    private final a anA = new a(this, "KwaiWaynePlayer");

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getMediaPlayerType() {
        return 3;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(Context context, Uri uri) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(Context context, Uri uri, Map<String, String> map) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(FileDescriptor fileDescriptor) {
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setScreenOnWhilePlaying(boolean z) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m64893a(C14006g c14006g, boolean z) {
        c14006g.anG = true;
        return true;
    }

    public C14006g(@NonNull C14531b c14531b, AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        InterfaceC13779a interfaceC13779a = (InterfaceC13779a) C14513d.m67002f(InterfaceC13779a.class);
        this.anB = interfaceC13779a;
        if (interfaceC13779a == null || !interfaceC13779a.mo63971tt()) {
            return;
        }
        if (!TextUtils.isEmpty(c14531b.manifest)) {
            String str = c14531b.manifest;
            this.anz = str;
            this.anC = this.anB.getAdWaynePlayerPlayModule(str, true);
        } else {
            String str2 = c14531b.videoUrl;
            this.anz = str2;
            this.anC = this.anB.getAdWaynePlayerPlayModule(str2, false);
        }
        if (this.anC != null) {
            anD.set(true);
            this.anC.setLooping(false);
            m64900xK();
        }
    }

    public static boolean isWaynePlayerReady() {
        return anD.get();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDisplay(SurfaceHolder surfaceHolder) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule;
        synchronized (this.any) {
            try {
                if (!this.anE && (iAdWaynePlayerPlayModule = this.anC) != null) {
                    iAdWaynePlayerPlayModule.setDisplay(surfaceHolder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setDataSource(String str) {
        if (this.anC != null) {
            this.anz = str;
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase(FileSchemeHandler.SCHEME)) {
                this.anC.setDataSource(uri.getPath(), false);
            } else {
                this.anC.setDataSource(str, false);
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: b */
    public final void mo64902b(@NonNull C14531b c14531b) {
        if (this.anC != null) {
            if (!TextUtils.isEmpty(c14531b.manifest)) {
                String str = c14531b.manifest;
                this.anz = str;
                this.anC.setDataSource(str, true);
            } else {
                String str2 = c14531b.videoUrl;
                this.anz = str2;
                this.anC.setDataSource(str2, false);
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getDataSource() {
        return this.anz;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean prepareAsync() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule;
        if (!this.anF && (iAdWaynePlayerPlayModule = this.anC) != null) {
            try {
                this.anF = true;
                boolean zPrepareAsync = iAdWaynePlayerPlayModule.prepareAsync();
                m69261OF();
                C14994c.m68254i("KwaiWaynePlayer", "prepareAsync result: " + zPrepareAsync);
                return zPrepareAsync;
            } catch (IllegalStateException e) {
                C14994c.m68250e("KwaiWaynePlayer", "prepareAsync failed ", e);
            }
        }
        return false;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void start() {
        if (this.anC != null) {
            C14994c.m68254i("KwaiWaynePlayer", "start");
            this.anC.start();
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    /* JADX INFO: renamed from: xJ */
    public final boolean mo64904xJ() {
        return prepareAsync();
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void stop() {
        if (this.anC != null) {
            C14994c.m68254i("KwaiWaynePlayer", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX);
            this.anC.stop();
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void pause() {
        if (this.anC != null) {
            C14994c.m68254i("KwaiWaynePlayer", "pause");
            this.anC.pause();
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoWidth() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getVideoWidth();
        }
        return 0;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getVideoHeight() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getVideoHeight();
        }
        return 0;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final String getCurrentPlayingUrl() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getCurrentPlayingUrl();
        }
        return "";
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isPlaying() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.isPlaying();
        }
        return false;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void seekTo(long j) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.seekTo(j);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getCurrentPosition() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final long getDuration() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getDuration();
        }
        return 0L;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void release() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            this.anE = true;
            iAdWaynePlayerPlayModule.release();
            try {
                resetListeners();
                m64901xL();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void reset() {
        this.anF = false;
        try {
            IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
            if (iAdWaynePlayerPlayModule != null) {
                iAdWaynePlayerPlayModule.reset();
                resetListeners();
                m64900xK();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setVolume(float f, float f2) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setVolume(f, f2);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setSpeed(float f) {
        try {
            IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
            if (iAdWaynePlayerPlayModule != null) {
                iAdWaynePlayerPlayModule.setSpeed(f);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final int getAudioSessionId() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.getAudioSessionId();
        }
        return 0;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setLooping(boolean z) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setLooping(z);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final boolean isLooping() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            return iAdWaynePlayerPlayModule.isLooping();
        }
        return false;
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    @TargetApi(14)
    public final void setSurface(Surface surface) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setSurface(surface);
        }
    }

    @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c
    public final void setAudioStreamType(int i) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setAudioStreamType(i);
        }
    }

    /* JADX INFO: renamed from: xK */
    private void m64900xK() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setOnPreparedListener(this.anA);
            this.anC.setOnCompletionListener(this.anA);
            this.anC.setOnBufferingUpdateListener(this.anA);
            this.anC.setOnSeekCompleteListener(this.anA);
            this.anC.setOnVideoSizeChangedListener(this.anA);
            this.anC.setOnErrorListener(this.anA);
            this.anC.setOnInfoListener(this.anA);
            this.anC.setOnVseReportListener(this.anA);
        }
    }

    /* JADX INFO: renamed from: xL */
    private void m64901xL() {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setOnPreparedListener(null);
            this.anC.setOnCompletionListener(null);
            this.anC.setOnBufferingUpdateListener(null);
            this.anC.setOnSeekCompleteListener(null);
            this.anC.setOnVideoSizeChangedListener(null);
            this.anC.setOnErrorListener(null);
            this.anC.setOnInfoListener(null);
            this.anC.setOnVseReportListener(null);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m64903p(String str, String str2) {
        final C14000e c14000e = new C14000e();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            c14000e.setAdTemplate(adTemplate);
        }
        c14000e.m64819br(str);
        c14000e.m64820bs(str2);
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.video.g.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66828w(c14000e);
            }
        });
    }

    public final void setClickCoordForOpaque(float f, float f2) {
        IAdWaynePlayerPlayModule iAdWaynePlayerPlayModule = this.anC;
        if (iAdWaynePlayerPlayModule != null) {
            iAdWaynePlayerPlayModule.setClickCoordForOpaque(f, f2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.video.g$a */
    public static class a implements IAdWaynePlayerPlayModule.OnBufferingUpdateListener, IAdWaynePlayerPlayModule.OnCompletionListener, IAdWaynePlayerPlayModule.OnErrorListener, IAdWaynePlayerPlayModule.OnInfoListener, IAdWaynePlayerPlayModule.OnPreparedListener, IAdWaynePlayerPlayModule.OnSeekCompleteListener, IAdWaynePlayerPlayModule.OnVideoSizeChangedListener, IAdWaynePlayerPlayModule.OnVseReportListener {
        final String TAG;
        final WeakReference<C14006g> mWeakMediaPlayer;

        public a(C14006g c14006g, String str) {
            this.mWeakMediaPlayer = new WeakReference<>(c14006g);
            this.TAG = str;
        }

        /* JADX INFO: renamed from: xM */
        private C14006g m64905xM() {
            return this.mWeakMediaPlayer.get();
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnPreparedListener
        public final void onPrepared() {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.notifyOnPrepared();
            }
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnInfoListener
        public final boolean onInfo(int i, int i2) {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM == null) {
                return false;
            }
            if (i == 3) {
                if (c14006gM64905xM.anG) {
                    return false;
                }
                C14006g.m64893a(c14006gM64905xM, true);
                return c14006gM64905xM.notifyOnInfo(i, i2);
            }
            return c14006gM64905xM.notifyOnInfo(i, i2);
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnErrorListener
        public final boolean onError(int i, int i2) {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                return c14006gM64905xM.notifyOnError(i, i2);
            }
            return false;
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnVideoSizeChangedListener
        public final void onVideoSizeChanged(int i, int i2) {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.m69260D(i, i2);
            }
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnSeekCompleteListener
        public final void onSeekComplete() {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.notifyOnSeekComplete();
            }
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnBufferingUpdateListener
        public final void onBufferingUpdate(int i) {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.notifyOnBufferingUpdate(i);
            }
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnCompletionListener
        public final void onCompletion() {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.notifyOnCompletion();
            }
        }

        @Override // com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule.OnVseReportListener
        public final void onVseReport(String str, String str2) {
            C14006g c14006gM64905xM = m64905xM();
            if (c14006gM64905xM != null) {
                c14006gM64905xM.m64903p(str, str2);
            }
        }
    }
}
