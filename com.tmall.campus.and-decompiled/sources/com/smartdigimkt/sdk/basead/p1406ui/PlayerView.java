package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.anythink.core.common.inner.p124b.C4691b;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1315e0.C17747c;
import com.smartdigimkt.p1315e0.C17753f;
import com.smartdigimkt.p1315e0.C17762j0;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1346j0.C18092c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1395r0.C18552j;
import com.smartdigimkt.p1396r1.C18697p4;
import com.smartdigimkt.p1396r1.C18704q4;
import com.smartdigimkt.p1396r1.HandlerC18665l4;
import com.smartdigimkt.p1396r1.RunnableC18689o4;
import com.smartdigimkt.p1396r1.RunnableC18711r4;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18673m4;
import com.smartdigimkt.p1404s3.C18865b;
import com.smartdigimkt.p1404s3.C18867d;
import com.smartdigimkt.p1408t0.C18941g;
import com.smartdigimkt.p1414u0.C18988n;
import com.smartdigimkt.p1414u0.C18990p;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PlayerView extends BasePlayerView {
    public static final String TAG = "PlayerView";

    /* JADX INFO: renamed from: A */
    public int f69345A;

    /* JADX INFO: renamed from: B */
    public int f69346B;

    /* JADX INFO: renamed from: C */
    public int f69347C;

    /* JADX INFO: renamed from: D */
    public boolean f69348D;

    /* JADX INFO: renamed from: E */
    public boolean f69349E;

    /* JADX INFO: renamed from: F */
    public boolean f69350F;

    /* JADX INFO: renamed from: G */
    public boolean f69351G;

    /* JADX INFO: renamed from: H */
    public boolean f69352H;

    /* JADX INFO: renamed from: I */
    public boolean f69353I;

    /* JADX INFO: renamed from: J */
    public boolean f69354J;

    /* JADX INFO: renamed from: K */
    public final HandlerC18665l4 f69355K;

    /* JADX INFO: renamed from: L */
    public boolean f69356L;

    /* JADX INFO: renamed from: M */
    public Thread f69357M;

    /* JADX INFO: renamed from: N */
    public boolean f69358N;

    /* JADX INFO: renamed from: O */
    public boolean f69359O;

    /* JADX INFO: renamed from: P */
    public int f69360P;

    /* JADX INFO: renamed from: Q */
    public int f69361Q;

    /* JADX INFO: renamed from: R */
    public int f69362R;

    /* JADX INFO: renamed from: S */
    public View f69363S;

    /* JADX INFO: renamed from: T */
    public C18697p4 f69364T;

    /* JADX INFO: renamed from: U */
    public C18704q4 f69365U;

    /* JADX INFO: renamed from: V */
    public boolean f69366V;

    /* JADX INFO: renamed from: W */
    public String f69367W;

    /* JADX INFO: renamed from: a0 */
    public String f69368a0;

    /* JADX INFO: renamed from: b0 */
    public long f69369b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f69370c0;

    /* JADX INFO: renamed from: d0 */
    public C18491c f69371d0;

    /* JADX INFO: renamed from: e0 */
    public final Object f69372e0;

    /* JADX INFO: renamed from: t */
    public C17762j0 f69373t;

    /* JADX INFO: renamed from: u */
    public C18552j f69374u;

    /* JADX INFO: renamed from: v */
    public TextureView f69375v;

    /* JADX INFO: renamed from: w */
    public String f69376w;

    /* JADX INFO: renamed from: x */
    public String f69377x;

    /* JADX INFO: renamed from: y */
    public int f69378y;

    /* JADX INFO: renamed from: z */
    public int f69379z;

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69376w = "";
        this.f69377x = "";
        this.f69378y = -1;
        this.f69351G = false;
        this.f69352H = false;
        this.f69353I = false;
        this.f69354J = false;
        this.f69361Q = 0;
        this.f69362R = 0;
        this.f69366V = false;
        this.f69367W = "";
        this.f69368a0 = "";
        this.f69369b0 = 0L;
        this.f69372e0 = new Object();
        this.f69370c0 = true;
        setSaveEnabled(true);
        this.f69355K = new HandlerC18665l4(this, Looper.getMainLooper());
        setBackgroundColor(-16777216);
    }

    private String getValidVideoPath() {
        return !TextUtils.isEmpty(this.f69376w) ? this.f69376w : this.f69377x;
    }

    /* JADX INFO: renamed from: a */
    public final void m77795a() {
        this.f69351G = false;
        this.f69357M = null;
        this.f69369b0 = 0L;
    }

    public void autoFitVideoSize(int i, int i2, View view) {
        float fMax = Math.max(i / view.getMeasuredWidth(), i2 / view.getMeasuredHeight());
        int iCeil = (int) Math.ceil(r4 / fMax);
        int iCeil2 = (int) Math.ceil(r5 / fMax);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = iCeil;
        layoutParams.height = iCeil2;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public long getCurrentPosition() {
        return Math.max(this.f69378y, 0);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public long getVideoLength() {
        C17762j0 c17762j0 = this.f69373t;
        return c17762j0 != null ? c17762j0.m76692h() : this.f69379z;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean hasVideo() {
        return this.f69358N;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        super.init(abstractC18074c, c18016a, z, list, c18491c);
        this.f69371d0 = c18491c;
        m77798a(z);
        initMuteStatus(z);
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        setVideoRateConfig(abstractC18075d.f66852T, abstractC18075d.f66855U);
        load(abstractC18074c.f66777i, false);
    }

    public void initMuteStatus(boolean z) {
        this.f69356L = z;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean isMute() {
        return this.f69356L;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean isPlaying() {
        C17762j0 c17762j0 = this.f69373t;
        return c17762j0 != null && c17762j0.m76693i();
    }

    public void load(String str, boolean z) {
        this.f69377x = str;
        if (this.f69362R > 0) {
            C19050b0.m77962a().getClass();
            this.f69376w = C19050b0.m77963a(4, str);
        }
        if (TextUtils.isEmpty(this.f69376w) && TextUtils.isEmpty(this.f69377x)) {
            mo77811a(new C17633f(C4691b.f13856k, C4691b.f13828P));
            return;
        }
        this.f69358N = true;
        if (this.f69375v == null) {
            TextureView textureView = new TextureView(getContext());
            this.f69375v = textureView;
            textureView.setKeepScreenOn(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            removeAllViews();
            addView(this.f69375v, layoutParams);
        }
        if (this.f69373t == null) {
            C17762j0 c17762j0 = new C17762j0(new C17753f(getContext()), new C18941g(), new C17747c());
            this.f69373t = c17762j0;
            C18697p4 c18697p4 = new C18697p4(this);
            this.f69364T = c18697p4;
            c17762j0.f65696b.f65714g.add(c18697p4);
            C18704q4 c18704q4 = new C18704q4(this);
            this.f69365U = c18704q4;
            this.f69373t.f65699e.add(c18704q4);
            this.f69373t.m76687a(this.f69356L ? 0.0f : 1.0f);
            this.f69373t.m76691a(z);
            m77797a(getValidVideoPath(), false);
        }
        setOnClickListener(new ViewOnClickListenerC18673m4(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f69525r) {
            return;
        }
        release(5);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        try {
            Bundle bundle = (Bundle) parcelable;
            Parcelable parcelable2 = bundle.getParcelable("superState");
            if (parcelable2 == null) {
                super.onRestoreInstanceState(parcelable);
                return;
            }
            super.onRestoreInstanceState(parcelable2);
            this.f69378y = bundle.getInt("savePosition");
            this.f69348D = bundle.getBoolean("saveVideoPlay25");
            this.f69349E = bundle.getBoolean("saveVideoPlay50");
            this.f69350F = bundle.getBoolean("saveVideoPlay75");
            this.f69352H = bundle.getBoolean("saveIsVideoStart");
            this.f69519l = bundle.getBoolean("saveIsVideoPlayCompletion");
            this.f69356L = bundle.getBoolean("saveIsMute");
            this.f69359O = bundle.getBoolean("saveVideoNeedResumeByCdRate");
            C17762j0 c17762j0 = this.f69373t;
            if (c17762j0 != null) {
                c17762j0.m76687a(this.f69356L ? 0.0f : 1.0f);
            }
            bundle.toString();
        } catch (Throwable unused) {
            super.onRestoreInstanceState(parcelable);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        try {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
            Bundle bundle = new Bundle();
            bundle.putParcelable("superState", parcelableOnSaveInstanceState);
            bundle.putInt("savePosition", this.f69378y);
            bundle.putBoolean("saveVideoPlay25", this.f69348D);
            bundle.putBoolean("saveVideoPlay50", this.f69349E);
            bundle.putBoolean("saveVideoPlay75", this.f69350F);
            bundle.putBoolean("saveIsVideoStart", this.f69352H);
            bundle.putBoolean("saveIsVideoPlayCompletion", this.f69519l);
            bundle.putBoolean("saveIsMute", this.f69356L);
            bundle.putBoolean("saveVideoNeedResumeByCdRate", this.f69359O);
            bundle.toString();
            return bundle;
        } catch (Throwable unused) {
            return super.onSaveInstanceState();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void pause() {
        try {
            if (isPlaying()) {
                m77796a(207);
            }
            m77795a();
            C17762j0 c17762j0 = this.f69373t;
            if (c17762j0 != null) {
                c17762j0.m76691a(false);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void rePlayVideo() {
        if (this.f69373t != null) {
            this.f69378y = 0;
            this.f69352H = false;
            this.f69519l = false;
            synchronized (this.f69372e0) {
                this.f69371d0 = null;
            }
            m77797a(getValidVideoPath(), true);
            start();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void release(int i) {
        C18865b c18865b;
        long currentPosition = getCurrentPosition();
        long videoLength = getVideoLength();
        m77795a();
        this.f69522o = null;
        if (!this.f69519l) {
            m77796a(211);
        }
        C17762j0 c17762j0 = this.f69373t;
        if (c17762j0 != null) {
            if (c17762j0.m76693i()) {
                this.f69373t.m76695k();
            }
            C18697p4 c18697p4 = this.f69364T;
            if (c18697p4 != null) {
                this.f69373t.f65696b.f65714g.remove(c18697p4);
            }
            C18704q4 c18704q4 = this.f69365U;
            if (c18704q4 != null) {
                this.f69373t.f65699e.remove(c18704q4);
            }
            this.f69373t.m76694j();
            this.f69373t = null;
        }
        HandlerC18665l4 handlerC18665l4 = this.f69355K;
        if (handlerC18665l4 != null) {
            handlerC18665l4.removeCallbacksAndMessages(null);
        }
        this.f69353I = false;
        if (!this.f69370c0) {
            C18867d c18867dM77611a = C18867d.m77611a();
            String str = this.f69377x;
            synchronized (c18867dM77611a) {
                if (!TextUtils.isEmpty(str) && (c18865b = (C18865b) c18867dM77611a.f68892a.get(str)) != null) {
                    c18865b.f68882k = false;
                    c18865b.f68878g = 0;
                }
            }
        }
        C19202e.m78157a().m78163a(new RunnableC18711r4(this, i, currentPosition, videoLength), 0L, 8);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void setListener(InterfaceC19011k interfaceC19011k) {
        this.f69522o = interfaceC19011k;
    }

    public void setLoadingView(View view) {
        this.f69363S = view;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void setMute(boolean z) {
        this.f69356L = z;
        if (z) {
            C17762j0 c17762j0 = this.f69373t;
            if (c17762j0 != null) {
                c17762j0.m76687a(0.0f);
            }
            InterfaceC19011k interfaceC19011k = this.f69522o;
            if (interfaceC19011k != null) {
                interfaceC19011k.mo77560b();
            }
        } else {
            C17762j0 c17762j02 = this.f69373t;
            if (c17762j02 != null) {
                c17762j02.m76687a(1.0f);
            }
            InterfaceC19011k interfaceC19011k2 = this.f69522o;
            if (interfaceC19011k2 != null) {
                interfaceC19011k2.mo77563d();
            }
        }
        m77798a(z);
        m77796a(212);
    }

    public void setVideoRateConfig(int i, int i2) {
        this.f69362R = i;
        this.f69361Q = i2;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void start() {
        View view = this.f69363S;
        if (view != null) {
            view.setVisibility(8);
        }
        if (!isPlaying()) {
            m77796a(208);
        }
        C17762j0 c17762j0 = this.f69373t;
        if (c17762j0 != null) {
            c17762j0.m76691a(true);
        }
        if (this.f69357M != null) {
            return;
        }
        this.f69351G = true;
        this.f69369b0 = 0L;
        Thread thread = new Thread(new RunnableC18689o4(this));
        this.f69357M = thread;
        thread.setName("sdm_type_player_progress");
        this.f69357M.start();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void stop() {
        C17762j0 c17762j0 = this.f69373t;
        if (c17762j0 != null) {
            c17762j0.m76695k();
        }
        InterfaceC19011k interfaceC19011k = this.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77562c();
        }
        this.f69522o = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m77794a(PlayerView playerView, long j) {
        InterfaceC19011k interfaceC19011k;
        if (playerView.f69370c0) {
            return;
        }
        int i = playerView.f69362R;
        if (i > 0 && i < 100) {
            if (playerView.f69361Q > i) {
                playerView.f69361Q = i / 2;
            }
            int i2 = playerView.f69361Q;
            if (i2 == 0) {
                playerView.f69360P = 0;
                playerView.f69359O = true;
            } else if (j > 0) {
                playerView.f69360P = Math.round(((i2 * 1.0f) / 100.0f) * j) + AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth;
                playerView.f69359O = true;
            }
            if (playerView.f69360P > 0 || !playerView.f69359O || (interfaceC19011k = playerView.f69522o) == null) {
                return;
            }
            playerView.f69359O = false;
            interfaceC19011k.mo77564e();
            return;
        }
        playerView.f69359O = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m77797a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.f69373t == null) {
                mo77811a(new C17633f(C4691b.f13856k, "Player show fail with some internal error"));
                return;
            }
            this.f69366V = TextUtils.equals(str, this.f69376w);
            if (TextUtils.equals(str, this.f69377x) && this.f69362R > 0) {
                if (z) {
                    AbstractC19029h.m77935a("Video Play Fail:Play Network Url", "AdxPlayer videoUrl:" + str + ",readyRate:" + this.f69362R + ",maxVideoCacheSize:" + C17534a0.m76505a().f65102e + ",lastRecycleCheckDownloadedFileSize:" + C17534a0.m76505a().f65103f + ",isChaoDi:true,ChaoDiThrowableMsg:" + this.f69367W, C19229g.m78213f().m78227g(), "");
                } else {
                    AbstractC19029h.m77935a("Video Play Fail:Play Network Url", "AdxPlayer videoUrl:" + str + ",readyRate:" + this.f69362R + ",maxVideoCacheSize:" + C17534a0.m76505a().f65102e + ",lastRecycleCheckDownloadedFileSize:" + C17534a0.m76505a().f65103f, C19229g.m78213f().m78227g(), "");
                }
            }
            Uri uri = Uri.parse(str);
            if (str.toLowerCase().startsWith("http")) {
                this.f69374u = new C18552j(uri, new C18990p(), new C18092c());
                this.f69370c0 = true;
            } else {
                this.f69374u = new C18552j(uri, new C18988n(getContext()), new C18092c());
                this.f69370c0 = false;
            }
            this.f69373t.m76689a(this.f69375v);
            this.f69373t.m76690a(this.f69374u);
        } catch (Throwable th) {
            th.printStackTrace();
            if (!TextUtils.equals(str, this.f69377x) && !z) {
                this.f69367W = th.getMessage();
                m77797a(this.f69377x, true);
            } else {
                mo77811a(new C17633f(C4691b.f13856k, th.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77796a(int i) {
        synchronized (this.f69372e0) {
            try {
                C18491c c18491c = this.f69371d0;
                if (c18491c != null) {
                    c18491c.m77477a(null, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77798a(boolean z) {
        synchronized (this.f69372e0) {
        }
    }
}
