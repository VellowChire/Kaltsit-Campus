package com.kwad.components.core.p984h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.components.core.p973b.C13573c;
import com.kwad.components.core.p984h.RunnableC13625a;
import com.kwad.components.core.video.InterfaceC14008i;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.h.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13627c implements ImageLoadingListener {

    /* JADX INFO: renamed from: SA */
    @Nullable
    private RunnableC13625a f58795SA;

    /* JADX INFO: renamed from: SD */
    private long f58798SD;

    /* JADX INFO: renamed from: Sz */
    private C13626b f58800Sz;

    /* JADX INFO: renamed from: ky */
    private long f58801ky;

    /* JADX INFO: renamed from: SB */
    private int f58796SB = 1;

    /* JADX INFO: renamed from: SC */
    private int f58797SC = 16;

    /* JADX INFO: renamed from: SE */
    private List<InterfaceC14008i> f58799SE = new CopyOnWriteArrayList();

    @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
    public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
        return false;
    }

    @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
    public final void onLoadingCancelled(String str, View view) {
    }

    @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
    public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
    }

    @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
    public final void onLoadingStarted(String str, View view) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m63399a(C13627c c13627c, FailReason.FailType failType) {
        return m63400a(failType);
    }

    public C13627c() {
        RunnableC13625a runnableC13625a = new RunnableC13625a(new Handler(Looper.getMainLooper()));
        this.f58795SA = runnableC13625a;
        runnableC13625a.m63395a(new RunnableC13625a.a() { // from class: com.kwad.components.core.h.c.1

            /* JADX INFO: renamed from: SF */
            private boolean f58802SF = false;

            /* JADX INFO: renamed from: SG */
            private boolean f58803SG = false;

            @Override // com.kwad.components.core.p984h.RunnableC13625a.a
            /* JADX INFO: renamed from: G */
            public final void mo63396G(final long j) {
                C14994c.m68247d("KSImagePlayer", "onTimerProgress: " + j);
                if (j == 0) {
                    m63411qZ();
                }
                C13627c.this.f58801ky = j;
                C13627c.this.m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.1.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                    public void accept(InterfaceC14008i interfaceC14008i) {
                        interfaceC14008i.onMediaPlayProgress(C13627c.this.f58798SD, j);
                    }
                });
                if (C13627c.this.f58801ky < C13627c.this.f58798SD || C13627c.this.f58798SD <= 0) {
                    return;
                }
                m63410mB();
            }

            /* JADX INFO: renamed from: mB */
            private void m63410mB() {
                if (this.f58802SF) {
                    return;
                }
                C13627c.this.m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.1.2
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14008i interfaceC14008i) {
                        m63413e(interfaceC14008i);
                    }

                    /* JADX INFO: renamed from: e */
                    private static void m63413e(InterfaceC14008i interfaceC14008i) {
                        interfaceC14008i.onMediaPlayCompleted();
                    }
                });
                this.f58802SF = true;
            }

            /* JADX INFO: renamed from: qZ */
            private void m63411qZ() {
                if (this.f58803SG) {
                    return;
                }
                C14994c.m68247d("KSImagePlayer", "onFirstFrame: ");
                this.f58803SG = true;
                C13627c.this.m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.1.3
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14008i interfaceC14008i) {
                        m63414e(interfaceC14008i);
                    }

                    /* JADX INFO: renamed from: e */
                    private static void m63414e(InterfaceC14008i interfaceC14008i) {
                        interfaceC14008i.onMediaPlayStart();
                    }
                });
            }
        });
    }

    public final FrameLayout getImagePlayerView(Context context) {
        if (this.f58800Sz == null) {
            this.f58800Sz = new C13626b(context);
        }
        return this.f58800Sz;
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        C13626b c13626b = this.f58800Sz;
        if (c13626b != null) {
            c13626b.setRadius(f, f2, f3, f4);
        }
    }

    public final void setURLs(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        String str = list.get(0);
        C13626b c13626b = this.f58800Sz;
        if (c13626b != null) {
            c13626b.m63398a(str, this);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m63407H(long j) {
        this.f58798SD = j;
    }

    public final void setImageScaleType(ImageView.ScaleType scaleType) {
        C13626b c13626b = this.f58800Sz;
        if (c13626b != null) {
            c13626b.setImageScaleType(scaleType);
        }
    }

    public final void setVerticalGravity(int i) {
        this.f58797SC = C13573c.m62990aI(i);
        m63406qY();
    }

    public final void setHorizontalGravity(int i) {
        this.f58797SC = C13573c.m62991aJ(i);
        m63406qY();
    }

    public final void play() {
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.start();
        }
    }

    public final void pause() {
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.pause();
        }
        m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.2
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC14008i interfaceC14008i) {
                m63415e(interfaceC14008i);
            }

            /* JADX INFO: renamed from: e */
            private static void m63415e(InterfaceC14008i interfaceC14008i) {
                interfaceC14008i.onMediaPlayPaused();
            }
        });
    }

    public final void resume() {
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.resume();
            m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.3
                @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                public final /* synthetic */ void accept(InterfaceC14008i interfaceC14008i) {
                    m63416e(interfaceC14008i);
                }

                /* JADX INFO: renamed from: e */
                private static void m63416e(InterfaceC14008i interfaceC14008i) {
                    interfaceC14008i.onMediaPlaying();
                }
            });
        }
    }

    public final void stop() {
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.stop();
        }
    }

    public final void skipToEnd() {
        m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.4
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC14008i interfaceC14008i) {
                m63417e(interfaceC14008i);
            }

            /* JADX INFO: renamed from: e */
            private static void m63417e(InterfaceC14008i interfaceC14008i) {
                interfaceC14008i.onMediaPlayCompleted();
            }
        });
    }

    public final long getPlayDuration() {
        return this.f58801ky;
    }

    /* JADX INFO: renamed from: c */
    public final void m63408c(InterfaceC14008i interfaceC14008i) {
        if (interfaceC14008i != null) {
            this.f58799SE.add(interfaceC14008i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m63409d(InterfaceC14008i interfaceC14008i) {
        if (interfaceC14008i != null) {
            this.f58799SE.remove(interfaceC14008i);
        }
    }

    public final void destroy() {
        this.f58799SE.clear();
        C13626b c13626b = this.f58800Sz;
        if (c13626b != null && c13626b.getParent() != null) {
            ((ViewGroup) this.f58800Sz.getParent()).removeView(this.f58800Sz);
        }
        this.f58800Sz = null;
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.destroy();
            this.f58795SA = null;
        }
    }

    public final void setSpeed(float f) {
        RunnableC13625a runnableC13625a = this.f58795SA;
        if (runnableC13625a != null) {
            runnableC13625a.setSpeed(f);
        }
    }

    /* JADX INFO: renamed from: qY */
    private void m63406qY() {
        C13626b c13626b = this.f58800Sz;
        if (c13626b != null) {
            c13626b.setImageGravity(this.f58796SB | this.f58797SC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public <T> void m63405c(InterfaceC15341a<InterfaceC14008i> interfaceC15341a) {
        List<InterfaceC14008i> list;
        if (interfaceC15341a == null || (list = this.f58799SE) == null) {
            return;
        }
        Iterator<InterfaceC14008i> it = list.iterator();
        while (it.hasNext()) {
            interfaceC15341a.accept(it.next());
        }
    }

    @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
    public final void onLoadingFailed(String str, View view, final FailReason failReason) {
        m63405c(new InterfaceC15341a<InterfaceC14008i>() { // from class: com.kwad.components.core.h.c.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC14008i interfaceC14008i) {
                interfaceC14008i.onMediaPlayError(-1, C13627c.m63399a(C13627c.this, failReason.getType()));
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.components.core.h.c$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {

        /* JADX INFO: renamed from: $SwitchMap$com$kwad$sdk$core$imageloader$core$assist$FailReason$FailType */
        static final /* synthetic */ int[] f58814x5c614925;

        static {
            int[] iArr = new int[FailReason.FailType.values().length];
            f58814x5c614925 = iArr;
            try {
                iArr[FailReason.FailType.IO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58814x5c614925[FailReason.FailType.DECODING_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58814x5c614925[FailReason.FailType.NETWORK_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58814x5c614925[FailReason.FailType.OUT_OF_MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58814x5c614925[FailReason.FailType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m63400a(FailReason.FailType failType) {
        int i = AnonymousClass6.f58814x5c614925[failType.ordinal()];
        if (i == 1) {
            return -2;
        }
        if (i == 2) {
            return -3;
        }
        if (i != 3) {
            return i != 4 ? -1 : -5;
        }
        return -4;
    }
}
