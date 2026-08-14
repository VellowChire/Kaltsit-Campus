package p007cj.mobile.p013jt.common.video;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.badge.BadgeDrawable;
import com.p1574uc.webview.export.media.MessageID;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.AbstractC2338o;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.common.utils.C2340p;
import p007cj.mobile.p013jt.common.video.cache.C2370c;
import p007cj.mobile.p013jt.common.video.cache.RunnableC2368a;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.nativead.NativeVideoListener;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2390k extends FrameLayout implements InterfaceC2399p {

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ int f3406z = 0;

    /* JADX INFO: renamed from: a */
    public C2385h0 f3407a;

    /* JADX INFO: renamed from: b */
    public C2364b f3408b;

    /* JADX INFO: renamed from: c */
    public C2366c f3409c;

    /* JADX INFO: renamed from: d */
    public View f3410d;

    /* JADX INFO: renamed from: e */
    public C2395m0 f3411e;

    /* JADX INFO: renamed from: f */
    public final C2394m f3412f;

    /* JADX INFO: renamed from: g */
    public String f3413g;

    /* JADX INFO: renamed from: h */
    public boolean f3414h;

    /* JADX INFO: renamed from: i */
    public boolean f3415i;

    /* JADX INFO: renamed from: j */
    public boolean f3416j;

    /* JADX INFO: renamed from: k */
    public boolean f3417k;

    /* JADX INFO: renamed from: l */
    public boolean f3418l;

    /* JADX INFO: renamed from: m */
    public long f3419m;

    /* JADX INFO: renamed from: n */
    public long f3420n;

    /* JADX INFO: renamed from: o */
    public int f3421o;

    /* JADX INFO: renamed from: p */
    public int f3422p;

    /* JADX INFO: renamed from: q */
    public boolean f3423q;

    /* JADX INFO: renamed from: r */
    public boolean f3424r;

    /* JADX INFO: renamed from: s */
    public NativeVideoListener f3425s;

    /* JADX INFO: renamed from: t */
    public Handler f3426t;

    /* JADX INFO: renamed from: u */
    public RunnableC2376d f3427u;

    /* JADX INFO: renamed from: v */
    public boolean f3428v;

    /* JADX INFO: renamed from: w */
    public final String f3429w;

    /* JADX INFO: renamed from: x */
    public boolean f3430x;

    /* JADX INFO: renamed from: y */
    public boolean f3431y;

    public C2390k(Context context, String str, C2394m c2394m) {
        super(context);
        this.f3413g = "";
        this.f3414h = false;
        this.f3415i = false;
        this.f3416j = false;
        this.f3417k = false;
        this.f3418l = false;
        this.f3419m = 0L;
        this.f3420n = 0L;
        this.f3421o = 0;
        this.f3422p = 0;
        this.f3423q = false;
        this.f3424r = true;
        this.f3428v = false;
        this.f3430x = false;
        this.f3431y = true;
        this.f3429w = str;
        this.f3412f = c2394m == null ? new C2394m() : c2394m;
        m1589a();
    }

    private void setSurfacePlayState(boolean z) {
        View view;
        if (this.f3417k || (view = this.f3410d) == null) {
            C2168a.m1336a("JuTuiVideoPlayer", "Player released or no render view, skipping surface state update");
            return;
        }
        try {
            if (view instanceof C2364b) {
                if (z) {
                    C2168a.m1336a("JuTuiVideoPlayer", "Setting surface play state: playing");
                } else {
                    C2168a.m1336a("JuTuiVideoPlayer", "Setting surface play state: paused");
                }
            }
        } catch (Exception e) {
            C2168a.m1337a("JuTuiVideoPlayer", "Error setting surface play state", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1591a(C2394m c2394m) {
        setRenderType(c2394m.f3435a);
        setLooping(c2394m.f3437c);
        setMuted(c2394m.f3438d);
        setScaleType(c2394m.f3446l);
        C2168a.m1336a("JuTuiVideoPlayer", "updateConfig " + c2394m);
    }

    /* JADX INFO: renamed from: b */
    public final void m1593b() {
        C2168a.m1341c("JuTuiVideoPlayer", "onActivityVisible, isCompletion=" + this.f3418l);
        this.f3424r = true;
        if (!this.f3418l) {
            if (this.f3423q && this.f3416j) {
                m1598g();
                this.f3423q = false;
                return;
            }
            return;
        }
        C2385h0 c2385h0 = this.f3407a;
        if (c2385h0 == null || !this.f3416j) {
            return;
        }
        long jM1583c = this.f3420n;
        if (jM1583c <= 0) {
            jM1583c = c2385h0.m1583c();
        }
        C2168a.m1336a("JuTuiVideoPlayer", "Video completed, seeking to last frame: " + jM1583c + "ms");
        if (jM1583c > 2000) {
            C2385h0 c2385h02 = this.f3407a;
            c2385h02.getClass();
            c2385h02.m1565b(new RunnableC2407x(c2385h02, jM1583c - 1000));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1594c() {
        if (this.f3418l || !this.f3416j) {
            return;
        }
        C2168a.m1336a("JuTuiVideoPlayer", MessageID.onPause);
        NativeVideoListener nativeVideoListener = this.f3425s;
        if (nativeVideoListener != null) {
            nativeVideoListener.onVideoPause();
        }
        setSurfacePlayState(false);
        m1599h();
        C2395m0 c2395m0 = this.f3411e;
        if (c2395m0 != null) {
            c2395m0.f3450c.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1595d() {
        C2385h0 c2385h0;
        if (this.f3418l || !this.f3416j) {
            return;
        }
        C2168a.m1336a("JuTuiVideoPlayer", MessageID.onPlay);
        if (this.f3425s != null && (c2385h0 = this.f3407a) != null && c2385h0.f3354i) {
            this.f3425s.onVideoResume();
        }
        setSurfacePlayState(true);
        m1599h();
        C2395m0 c2395m0 = this.f3411e;
        boolean z = this.f3418l;
        if (!c2395m0.f3452e) {
            c2395m0.f3452e = true;
            c2395m0.f3448a.setVisibility(8);
        }
        ImageView imageView = c2395m0.f3450c;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(8);
            }
        }
        if (c2395m0.f3454g) {
            return;
        }
        c2395m0.f3454g = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m1596e() {
        if (this.f3416j) {
            C2168a.m1336a("JuTuiVideoPlayer", "pause");
            C2385h0 c2385h0 = this.f3407a;
            if (c2385h0 != null) {
                c2385h0.m1565b(new RunnableC2377d0(c2385h0));
                this.f3426t.removeCallbacks(this.f3427u);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1597f() {
        C2168a.m1336a("JuTuiVideoPlayer", "release");
        this.f3417k = true;
        this.f3426t.removeCallbacks(this.f3427u);
        C2385h0 c2385h0 = this.f3407a;
        if (c2385h0 != null) {
            c2385h0.m1565b(new RunnableC2408y(c2385h0));
            this.f3407a = null;
        }
        View view = this.f3410d;
        if (view != null) {
            removeView(view);
            this.f3410d = null;
        }
        this.f3408b = null;
        this.f3409c = null;
        this.f3425s = null;
        C2395m0 c2395m0 = this.f3411e;
        if (c2395m0 != null) {
            removeView(c2395m0);
            this.f3411e = null;
        }
        C2397n0 c2397n0M1602a = C2397n0.m1602a();
        synchronized (c2397n0M1602a.f3457a) {
            try {
                Iterator it = c2397n0M1602a.f3457a.iterator();
                while (it.hasNext()) {
                    C2390k c2390k = (C2390k) ((WeakReference) it.next()).get();
                    if (c2390k == null || c2390k == this) {
                        it.remove();
                    }
                }
                C2168a.m1336a("VideoPlayerLifecycleManager", "Player unregistered, total: " + c2397n0M1602a.f3457a.size());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1598g() {
        if (!this.f3416j) {
            performClick();
            m1599h();
            return;
        }
        C2168a.m1336a("JuTuiVideoPlayer", "start");
        this.f3430x = true;
        C2385h0 c2385h0 = this.f3407a;
        if (c2385h0 != null) {
            this.f3418l = false;
            c2385h0.m1565b(new RunnableC2365b0(c2385h0));
            this.f3426t.removeCallbacks(this.f3427u);
            this.f3426t.post(this.f3427u);
            m1599h();
        }
        NativeVideoListener nativeVideoListener = this.f3425s;
        if (nativeVideoListener != null) {
            nativeVideoListener.onVideoStart();
        }
    }

    public Context getAttachActivity() {
        return ((ViewGroup) getParent()).getContext();
    }

    public C2394m getConfig() {
        return this.f3412f;
    }

    public long getCurrentPosition() {
        return this.f3419m;
    }

    public long getDuration() {
        return this.f3420n;
    }

    public int getRenderType() {
        return this.f3412f.f3435a;
    }

    public int getVideoHeight() {
        return this.f3422p;
    }

    public int getVideoWidth() {
        return this.f3421o;
    }

    /* JADX INFO: renamed from: h */
    public final void m1599h() {
        C2395m0 c2395m0 = this.f3411e;
        if (c2395m0 != null) {
            C2385h0 c2385h0 = this.f3407a;
            boolean z = c2385h0 != null && c2385h0.f3353h;
            boolean z2 = this.f3418l;
            if (c2395m0.f3452e != z) {
                c2395m0.f3452e = z;
                if (z) {
                    c2395m0.f3448a.setVisibility(8);
                } else {
                    c2395m0.f3448a.setVisibility(0);
                }
            }
            ImageView imageView = c2395m0.f3450c;
            if (imageView != null) {
                if (z2) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(z ^ true ? 0 : 8);
                }
            }
            if (!c2395m0.f3454g) {
                c2395m0.f3454g = z;
            }
            C2395m0 c2395m02 = this.f3411e;
            boolean z3 = this.f3415i;
            if (c2395m02.f3453f != z3) {
                c2395m02.f3453f = z3;
                if (z3) {
                    c2395m02.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(c2395m02.getContext(), JuTuiAssets.IC_VOLUME_OFF));
                } else {
                    c2395m02.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(c2395m02.getContext(), JuTuiAssets.IC_VOLUME_ON));
                }
            }
        }
    }

    public void setAdVisible(boolean z) {
        C2385h0 c2385h0;
        this.f3431y = z;
        boolean z2 = false;
        boolean z3 = this.f3424r && z && !this.f3417k && this.f3416j && (c2385h0 = this.f3407a) != null && c2385h0.f3354i && this.f3430x;
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" shouldResumeOnSurfaceReady: ");
        sb.append(z3);
        sb.append(" (activityVisible=");
        sb.append(this.f3424r);
        sb.append(", isAdVisible=");
        sb.append(this.f3431y);
        sb.append(", released=");
        sb.append(!this.f3417k);
        sb.append(", isPaused=");
        C2385h0 c2385h02 = this.f3407a;
        if (c2385h02 != null && c2385h02.f3354i) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", manuStart=");
        sb.append(this.f3430x);
        sb.append(", prepared=");
        sb.append(this.f3416j);
        sb.append(")");
        C2168a.m1336a("JuTuiVideoPlayer", sb.toString());
        if (z3) {
            m1598g();
        }
    }

    public void setDataSource(String str) {
        C2168a.m1336a("JuTuiVideoPlayer", "setDataSource: " + str);
        if (str == null || str.trim().isEmpty()) {
            C2168a.m1339b("JuTuiVideoPlayer", "Video URL is null or empty");
            return;
        }
        String strTrim = str.trim();
        if (this.f3407a == null) {
            C2168a.m1336a("JuTuiVideoPlayer", "PlayerController is null, initializing...");
            C2385h0 c2385h0 = this.f3407a;
            if (c2385h0 != null) {
                c2385h0.m1565b(new RunnableC2408y(c2385h0));
            }
            this.f3407a = new C2385h0(this);
        }
        if (this.f3407a == null) {
            C2168a.m1339b("JuTuiVideoPlayer", "PlayerController initialization failed");
            return;
        }
        boolean z = this.f3412f.f3447m;
        if (z && z) {
            try {
                if (C2370c.m1570a() != null) {
                    C2168a.m1336a("JuTuiVideoPlayer", "Cache enabled and available, getting video from cache manager");
                    C2168a.m1336a("JuTuiVideoPlayer", "Loading video " + strTrim);
                    C2370c c2370cM1570a = C2370c.m1570a();
                    if (c2370cM1570a == null) {
                        C2168a.m1339b("JuTuiVideoPlayer", "VideoCacheManager instance is null, fallback to direct URL");
                        C2385h0 c2385h02 = this.f3407a;
                        if (c2385h02 != null) {
                            c2385h02.m1582a(strTrim);
                            return;
                        } else {
                            C2168a.m1339b("JuTuiVideoPlayer", "PlayerController is also null");
                            return;
                        }
                    }
                    C2388j c2388j = new C2388j(this, strTrim);
                    if (C2310e1.m1476a(strTrim)) {
                        C2168a.m1341c("VideoCacheManager", "Invalid parameters for getVideo");
                        c2388j.m1588a("Invalid URL or callback");
                        return;
                    }
                    C2168a.m1336a("VideoCacheManager", "Getting video: " + strTrim);
                    File fileM1577a = c2370cM1570a.f3370a.m1577a(strTrim);
                    if (fileM1577a != null) {
                        C2168a.m1336a("VideoCacheManager", "Video found in disk cache: " + strTrim);
                        c2388j.m1587a(fileM1577a, 1);
                        return;
                    }
                    C2168a.m1336a("VideoCacheManager", "Video not found in cache, downloading from network: " + strTrim);
                    if (!c2370cM1570a.f3371b.containsKey(strTrim)) {
                        c2370cM1570a.f3371b.put(strTrim, Boolean.TRUE);
                        c2370cM1570a.f3372c.put(strTrim, c2388j);
                        int i = C2340p.f3319b;
                        AbstractC2338o.f3314a.f3322a.execute(new RunnableC2368a(c2370cM1570a, strTrim));
                        return;
                    }
                    C2168a.m1336a("VideoCacheManager", "Video already downloading, adding callback: " + strTrim);
                    c2370cM1570a.f3372c.put(strTrim + "_" + System.currentTimeMillis(), c2388j);
                    return;
                }
            } catch (Exception e) {
                C2168a.m1337a("JuTuiVideoPlayer", "Error checking cache system availability", e);
            }
        }
        if (this.f3412f.f3447m) {
            C2168a.m1341c("JuTuiVideoPlayer", "Cache enabled but system unavailable, falling back to direct URL");
        } else {
            C2168a.m1336a("JuTuiVideoPlayer", "Cache disabled, setting data source directly");
        }
        this.f3407a.m1582a(strTrim);
    }

    public void setLooping(boolean z) {
        C2168a.m1336a("JuTuiVideoPlayer", "setLooping: " + z);
        this.f3414h = z;
    }

    public void setMuted(boolean z) {
        C2168a.m1336a("JuTuiVideoPlayer", "setMuted: " + z);
        this.f3415i = z;
        C2385h0 c2385h0 = this.f3407a;
        if (c2385h0 != null) {
            c2385h0.f3355j = z;
            c2385h0.m1565b(new RunnableC2379e0(c2385h0, z));
        }
        m1599h();
    }

    public void setNativeVideoListener(NativeVideoListener nativeVideoListener) {
        this.f3425s = nativeVideoListener;
    }

    public void setPlayerListener(InterfaceC2398o interfaceC2398o) {
    }

    public void setRenderType(int i) {
        if (this.f3412f.f3435a != i || this.f3410d == null) {
            C2168a.m1336a("JuTuiVideoPlayer", "setRenderType: " + i);
            this.f3412f.f3435a = i;
            View view = this.f3410d;
            if (view != null) {
                removeView(view);
                this.f3410d = null;
            }
            if (i == 1) {
                C2168a.m1336a("JuTuiVideoPlayer", "createTextureView");
                C2366c c2366c = new C2366c(getContext());
                this.f3409c = c2366c;
                c2366c.setSurfaceTextureListener(this.f3407a);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                addView(this.f3409c, layoutParams);
                this.f3410d = this.f3409c;
            } else {
                C2168a.m1336a("JuTuiVideoPlayer", "createSurfaceView");
                C2364b c2364b = new C2364b(getContext());
                this.f3408b = c2364b;
                c2364b.setSurfaceCallback(this.f3407a);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                addView(this.f3408b, layoutParams2);
                this.f3410d = this.f3408b;
            }
            C2395m0 c2395m0 = this.f3411e;
            if (c2395m0 != null) {
                c2395m0.bringToFront();
            }
        }
    }

    public void setScaleType(int i) {
        C2168a.m1336a("JuTuiVideoPlayer", "setScaleType: " + i);
        this.f3412f.f3446l = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m1589a() {
        C2168a.m1336a("JuTuiVideoPlayer", "init");
        this.f3426t = new Handler(Looper.getMainLooper());
        this.f3427u = new RunnableC2376d(this);
        C2385h0 c2385h0 = this.f3407a;
        if (c2385h0 != null) {
            c2385h0.m1565b(new RunnableC2408y(c2385h0));
        }
        this.f3407a = new C2385h0(this);
        C2395m0 c2395m0 = new C2395m0(getContext());
        this.f3411e = c2395m0;
        c2395m0.setOnControlListener(new C2378e(this));
        addView(this.f3411e, new FrameLayout.LayoutParams(-1, -1));
        m1599h();
    }

    /* JADX INFO: renamed from: a */
    public final void m1592a(String str, ImageView.ScaleType scaleType) {
        if (str == null) {
            str = "";
        }
        if (this.f3411e == null || this.f3413g.equals(str)) {
            return;
        }
        this.f3413g = str;
        C2395m0 c2395m0 = this.f3411e;
        c2395m0.getClass();
        if (TextUtils.isEmpty(str) || c2395m0.f3450c == null) {
            return;
        }
        C2324j0.m1511a().m1515a(str, new C2391k0(c2395m0, scaleType));
    }

    /* JADX INFO: renamed from: a */
    public final void m1590a(int i, int i2) {
        C2395m0 c2395m0 = this.f3411e;
        if (c2395m0 == null || c2395m0.f3449b == null) {
            return;
        }
        float f = 0;
        int iM1518a = C2325j1.m1518a(c2395m0.getContext(), f);
        int iM1518a2 = C2325j1.m1518a(c2395m0.getContext(), i);
        int iM1518a3 = C2325j1.m1518a(c2395m0.getContext(), i2);
        int iM1518a4 = C2325j1.m1518a(c2395m0.getContext(), f);
        int iM1518a5 = C2325j1.m1518a(c2395m0.getContext(), 48.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM1518a5, iM1518a5);
        layoutParams.gravity = BadgeDrawable.TOP_END;
        layoutParams.setMargins(iM1518a, iM1518a2, iM1518a3, iM1518a4);
        c2395m0.f3449b.setLayoutParams(layoutParams);
    }
}
