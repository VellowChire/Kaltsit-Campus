package com.byazt.bhf;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7122x;
import com.byazt.p278bf.C7178y;
import com.byazt.p419hr.C8154vf;
import com.byazt.p480kh.C8615w;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.EmptyView;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.sto.C10012vf;
import com.byazt.yej.InterfaceC10903vf;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bhf.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7226g {

    /* JADX INFO: renamed from: a */
    public C7088k f30175a;

    /* JADX INFO: renamed from: dt */
    public AbstractC7229t f30176dt;

    /* JADX INFO: renamed from: g */
    public Handler f30177g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i */
    public C10012vf f30178i;

    /* JADX INFO: renamed from: mj */
    public SoftReference<C7230vf> f30179mj;

    /* JADX INFO: renamed from: t */
    public FrameLayout f30180t;

    /* JADX INFO: renamed from: vf */
    public Context f30181vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8941t f30182w;

    /* JADX INFO: renamed from: y */
    public SoftReference<C11075t> f30183y;

    /* JADX INFO: renamed from: com.byazt.bhf.g$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo29640a();

        Context getActivity();

        /* JADX INFO: renamed from: vf */
        void mo29641vf();

        /* JADX INFO: renamed from: vf */
        void mo29642vf(long j);
    }

    /* JADX INFO: renamed from: vf */
    public void m29622vf(Context context, C7088k c7088k) {
        this.f30181vf = context;
        this.f30175a = c7088k;
        this.f30180t = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f30180t.setLayoutParams(layoutParams);
        C7122x.m28976a(this.f30175a);
    }

    /* JADX INFO: renamed from: vf */
    public ViewGroup m29620vf() {
        return this.f30180t;
    }

    /* JADX INFO: renamed from: vf */
    public void m29624vf(String str, int i, C7230vf c7230vf, C11075t c11075t) {
        this.f30179mj = new SoftReference<>(c7230vf);
        if (c11075t != null) {
            this.f30183y = new SoftReference<>(c11075t);
        }
        HashMap map = new HashMap();
        map.put("splash_show_type", Integer.valueOf(i));
        C10012vf c10012vf = new C10012vf(this.f30181vf, this.f30175a, str, 4);
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48090vf(this);
        ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36853vf(map);
        SoftReference<C11075t> softReference = this.f30183y;
        if (softReference == null) {
            m29618vf(str, this.f30180t, null);
        } else {
            m29618vf(str, this.f30180t, softReference.get());
        }
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(this.f30182w);
        C9957vf.vf vfVar = new C9957vf.vf() { // from class: com.byazt.bhf.g.1
            @Override // com.byazt.p658so.C9957vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29626vf(View view, int i2) {
                if (C7226g.this.f30179mj != null && C7226g.this.f30179mj.get() != null) {
                    ((C7230vf) C7226g.this.f30179mj.get()).m29672a();
                }
                C7226g.this.m29614t();
            }
        };
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48088vf(vfVar);
        C7088k c7088k = this.f30175a;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), vfVar, C9957vf.vf.class);
        }
        this.f30178i = c10012vf;
        AbstractC7229t abstractC7229t = this.f30176dt;
        if (abstractC7229t != null) {
            abstractC7229t.mo29609vf(c10012vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8941t m29615vf(C7088k c7088k, String str) {
        if (c7088k.mo28209g() == 4) {
            return C7178y.m29416vf(this.f30181vf, c7088k, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m29618vf(String str, final ViewGroup viewGroup, C11075t c11075t) {
        C7088k c7088k = this.f30175a;
        if (c7088k == null || this.f30181vf == null || viewGroup == null) {
            return;
        }
        this.f30182w = m29615vf(c7088k, str);
        EmptyView emptyView = new EmptyView(this.f30181vf, viewGroup, this.f30175a.m28481vz());
        emptyView.m44346vf(this.f30175a, str);
        emptyView.setAdType(3);
        viewGroup.addView(emptyView);
        if (c11075t != null) {
            m29617vf(c11075t);
        }
        emptyView.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.bhf.g.2
            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view, Map<String, Object> map) {
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z) {
                if (C7226g.this.f30182w != null && z) {
                    C7226g.this.f30182w.mo41805a();
                }
                C7226g.this.m29625vf(z);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                ViewGroup viewGroup2;
                Context context;
                if (C7226g.this.f30182w != null) {
                    C7226g.this.f30182w.mo41813vf();
                }
                if (C7226g.this.f30182w == null || (viewGroup2 = viewGroup) == null || viewGroup2.getParent() == null) {
                    return;
                }
                try {
                    context = ((View) viewGroup.getParent()).getContext();
                } catch (Exception unused) {
                    context = null;
                }
                if (context == null || !(context instanceof Activity)) {
                    return;
                }
                C7226g.this.f30182w.mo41816vf((Activity) context, false);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                if (C7226g.this.f30182w != null) {
                    C7226g.this.f30182w.mo41811t();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m29617vf(final C11075t c11075t) {
        InterfaceC8941t interfaceC8941t = this.f30182w;
        if (interfaceC8941t == null) {
            return;
        }
        interfaceC8941t.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.bhf.g.3
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39213vf();
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str, String str2) {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39214vf(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str, String str2) {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39211a(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str, String str2) {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39212t(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str, String str2) {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39215vf(j, str, str2);
                }
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str, String str2) {
                C11075t c11075t2 = c11075t;
                if (c11075t2 != null) {
                    c11075t2.mo39216vf(str, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m29614t() {
        this.f30177g.postDelayed(new Runnable() { // from class: com.byazt.bhf.g.4
            @Override // java.lang.Runnable
            public void run() {
                if (C8615w.f38230vf) {
                    C8615w.f38230vf = false;
                    if (C7226g.this.f30182w instanceof AbstractC10633vf) {
                        ((AbstractC10633vf) C7226g.this.f30182w).m51827y().m39928vf(new InterfaceC10903vf() { // from class: com.byazt.bhf.g.4.1
                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: a */
                            public void mo29637a() {
                            }

                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: vf */
                            public void mo29639vf() {
                            }

                            @Override // com.byazt.yej.InterfaceC10903vf
                            /* JADX INFO: renamed from: t */
                            public void mo29638t() {
                                C7226g.this.m29619a();
                            }
                        });
                        return;
                    }
                    return;
                }
                C7226g.this.m29619a();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: vf */
    public void m29621vf(int i) {
        if (i == 2 && C7122x.m28985vf(this.f30175a)) {
            this.f30176dt = new ViewOnClickListenerC7224dt();
        }
        AbstractC7229t abstractC7229t = this.f30176dt;
        if (abstractC7229t != null) {
            abstractC7229t.mo29608vf(this.f30181vf, this.f30180t, this.f30175a);
            this.f30176dt.mo29609vf(this.f30178i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29623vf(C10493dt c10493dt, vf vfVar) {
        AbstractC7229t abstractC7229t = this.f30176dt;
        if (abstractC7229t != null) {
            abstractC7229t.mo29610vf(c10493dt, vfVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29619a() {
        AbstractC7229t abstractC7229t = this.f30176dt;
        if (abstractC7229t != null) {
            abstractC7229t.mo29603a();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29625vf(boolean z) {
        AbstractC7229t abstractC7229t = this.f30176dt;
        if (abstractC7229t != null) {
            abstractC7229t.mo29611vf(z);
        }
    }
}
