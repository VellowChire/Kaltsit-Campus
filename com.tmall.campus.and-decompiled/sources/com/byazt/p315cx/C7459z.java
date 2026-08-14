package com.byazt.p315cx;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hqs.C8151vf;
import com.byazt.hwf.C8179dt;
import com.byazt.hwf.InterfaceC8178a;
import com.byazt.hwf.InterfaceC8181vf;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p489kr.RefreshableBannerView;
import com.byazt.p622rc.C9709a;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cx.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7459z {

    /* JADX INFO: renamed from: a */
    public final SoftReference<Context> f31482a;

    /* JADX INFO: renamed from: dt */
    public C7457w f31483dt;

    /* JADX INFO: renamed from: fo */
    public C8179dt f31484fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC8181vf f31485g;

    /* JADX INFO: renamed from: h */
    public final View.OnAttachStateChangeListener f31486h;

    /* JADX INFO: renamed from: i */
    public C7457w f31487i;

    /* JADX INFO: renamed from: lg */
    public final InterfaceC8181vf f31490lg;

    /* JADX INFO: renamed from: mj */
    public final Handler f31491mj;

    /* JADX INFO: renamed from: qa */
    public final Runnable f31492qa;

    /* JADX INFO: renamed from: t */
    public C10105a f31493t;

    /* JADX INFO: renamed from: w */
    public RefreshableBannerView f31495w;

    /* JADX INFO: renamed from: y */
    public final Handler f31496y;

    /* JADX INFO: renamed from: vf */
    public int f31494vf = 0;

    /* JADX INFO: renamed from: z */
    public SoftReference<Activity> f31497z = new SoftReference<>(null);

    /* JADX INFO: renamed from: l */
    public SoftReference<C8151vf> f31489l = new SoftReference<>(null);

    /* JADX INFO: renamed from: ju */
    public SoftReference<Map<String, Object>> f31488ju = new SoftReference<>(null);

    /* JADX INFO: renamed from: com.byazt.cx.z$3, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 217, 969})
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7459z.this.f31496y.post(new Runnable() { // from class: com.byazt.cx.z.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C7459z.this.f31494vf == 0 || C7459z.this.f31487i == null) {
                        return;
                    }
                    View viewM31572vf = C7459z.this.f31487i.m31572vf((Context) C7459z.this.f31482a.get());
                    if (viewM31572vf == null) {
                        if (C7459z.this.f31487i != null) {
                            C7459z.this.f31487i.mo31404t();
                        }
                        C7459z.this.m31618cz();
                    } else {
                        C7459z c7459z = C7459z.this;
                        c7459z.m31628vf(c7459z.f31487i);
                        if (C7459z.this.f31495w != null) {
                            C7459z.this.f31495w.m40298vf(viewM31572vf);
                        }
                        C7459z.this.f31496y.postDelayed(new Runnable() { // from class: com.byazt.cx.z.3.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (C7459z.this.f31483dt != null) {
                                    C7459z.this.f31483dt.mo31404t();
                                }
                                C7459z c7459z2 = C7459z.this;
                                c7459z2.f31483dt = c7459z2.f31487i;
                                C7459z.this.m31618cz();
                            }
                        }, 250L);
                    }
                    C7459z.this.m31623lg();
                }
            });
        }
    }

    public C7459z(Context context) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.byazt.cx.z.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (C7459z.this.f31494vf == 0) {
                    return;
                }
                C7459z.this.m31618cz();
                C7459z.this.m31623lg();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                C7459z.this.m31625qa();
            }
        };
        this.f31486h = onAttachStateChangeListener;
        this.f31490lg = new InterfaceC8181vf() { // from class: com.byazt.cx.z.2
            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31574vf() {
                C7459z.this.m31625qa();
                if (C7459z.this.f31485g != null) {
                    C7459z.this.f31485g.mo31574vf();
                }
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31577vf(View view) {
                if (C7459z.this.f31485g != null) {
                    C7459z.this.f31485g.mo31577vf(view);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: a */
            public void mo31565a(View view) {
                if (C7459z.this.f31485g != null) {
                    C7459z.this.f31485g.mo31565a(view);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31578vf(C7303vf c7303vf) {
                if (C7459z.this.f31485g != null) {
                    C7459z.this.f31485g.mo31578vf(c7303vf);
                }
            }
        };
        this.f31492qa = new AnonymousClass3();
        this.f31482a = new SoftReference<>(context);
        this.f31483dt = new C7457w(context);
        if (context != null) {
            RefreshableBannerView refreshableBannerView = new RefreshableBannerView(context);
            this.f31495w = refreshableBannerView;
            refreshableBannerView.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f31495w.setVisibilityChangeListener(new RefreshableBannerView.InterfaceC8693vf() { // from class: com.byazt.cx.z.4
                @Override // com.byazt.p489kr.RefreshableBannerView.InterfaceC8693vf
                /* JADX INFO: renamed from: vf */
                public void mo31657vf(boolean z) {
                    if (z) {
                        if (C7459z.this.f31494vf == 0) {
                            return;
                        }
                        C7459z.this.m31623lg();
                        return;
                    }
                    C7459z.this.m31625qa();
                }
            });
        }
        this.f31491mj = new Handler(C8653i.m40016a());
        this.f31496y = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: vf */
    private void m31630vf(C10105a c10105a) {
        C9709a c9709aM41518vf;
        if (c10105a == null || (c9709aM41518vf = C8155a.m36855a().m41518vf(c10105a.mo49178c(), 1, 100)) == null) {
            return;
        }
        int iM46665z = c9709aM41518vf.m46665z(1);
        if (iM46665z >= 10000 && iM46665z <= 180000) {
            this.f31494vf = iM46665z;
            C8651a.m40009vf("TMe", "---==-----banner轮播时间：" + this.f31494vf);
            return;
        }
        C8651a.m40009vf("TMe", "---==-----banner轮播时间下发不在10*1000～180*1000范围内：" + iM46665z + "，禁止banner轮播");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m31623lg() {
        this.f31491mj.removeCallbacksAndMessages(null);
        this.f31491mj.postDelayed(this.f31492qa, this.f31494vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public void m31625qa() {
        this.f31491mj.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m31618cz() {
        Context context;
        SoftReference<Context> softReference = this.f31482a;
        if (softReference == null || (context = softReference.get()) == null) {
            return;
        }
        C7457w c7457w = new C7457w(context);
        this.f31487i = c7457w;
        c7457w.m31580vf(this.f31490lg);
        this.f31487i.m31579vf(this.f31484fo);
        m31630vf(this.f31493t);
        this.f31487i.m31581vf(new C10105a(this.f31493t), (InterfaceC8178a) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m31649vf(C10105a c10105a, InterfaceC8178a interfaceC8178a) {
        SoftReference<Context> softReference;
        if (this.f31483dt == null || (softReference = this.f31482a) == null || softReference.get() == null) {
            return;
        }
        this.f31493t = c10105a;
        m31630vf(c10105a);
        if (!C8155a.m36855a().m41532vf(c10105a.mo49178c(), 1) && interfaceC8178a != null) {
            interfaceC8178a.mo37047vf(new C7303vf(840031, C7303vf.m30599vf(840031)));
        } else if (C8155a.m36855a().m41474e()) {
            this.f31483dt.m31581vf(this.f31493t, interfaceC8178a);
        } else if (interfaceC8178a != null) {
            interfaceC8178a.mo37047vf(new C7303vf(840032, C7303vf.m30599vf(840032)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31648vf(InterfaceC8181vf interfaceC8181vf) {
        this.f31485g = interfaceC8181vf;
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31580vf(this.f31490lg);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31647vf(C8179dt c8179dt) {
        this.f31484fo = c8179dt;
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31579vf(c8179dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31644vf() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31584w();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31633a() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31571ot();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m31642t() {
        this.f31496y.removeCallbacksAndMessages(null);
        m31625qa();
        RefreshableBannerView refreshableBannerView = this.f31495w;
        if (refreshableBannerView != null) {
            refreshableBannerView.removeOnAttachStateChangeListener(this.f31486h);
        }
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.mo31404t();
        }
        C7457w c7457w2 = this.f31487i;
        if (c7457w2 != null) {
            c7457w2.mo31404t();
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m31634dt() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31569dt();
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public View m31638i() {
        C7457w c7457w = this.f31483dt;
        if (c7457w == null) {
            return null;
        }
        View viewM31572vf = c7457w.m31572vf(this.f31482a.get());
        C7457w c7457w2 = this.f31483dt;
        c7457w2.m31408vf(c7457w2.f31344dt);
        if (viewM31572vf == null || this.f31495w == null) {
            return null;
        }
        viewM31572vf.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.byazt.cx.z.5
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view.getVisibility() == 0) {
                    C7459z c7459z = C7459z.this;
                    c7459z.m31628vf(c7459z.f31483dt);
                    view.removeOnLayoutChangeListener(this);
                }
            }
        });
        this.f31495w.removeAllViews();
        ViewParent parent = viewM31572vf.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(viewM31572vf);
        }
        this.f31495w.addView(viewM31572vf);
        return this.f31495w;
    }

    /* JADX INFO: renamed from: w */
    public int m31654w() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31570i();
        }
        return 0;
    }

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> m31641mj() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31393cz();
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: y */
    public List<C7299a> m31655y() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31395fo();
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: g */
    public List<C7302t> m31636g() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31415z();
        }
        return null;
    }

    /* JADX INFO: renamed from: fo */
    public C7302t m31635fo() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31401lg();
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public List<C7302t> m31656z() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31400l();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public C7302t m31640l() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.mo31394f_();
        }
        return null;
    }

    /* JADX INFO: renamed from: ju */
    public int m31639ju() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31403qa();
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public void m31652vf(C11075t c11075t) {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31583vf(c11075t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31651vf(C11074a c11074a) {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31566a(c11074a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31650vf(C10374t c10374t) {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31582vf(c10374t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31645vf(Activity activity, C8151vf c8151vf) {
        this.f31497z = new SoftReference<>(activity);
        this.f31489l = new SoftReference<>(c8151vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m31646vf(Dialog dialog, Integer[] numArr) {
        HashMap map = new HashMap();
        map.put("dislike_dialog", dialog);
        map.put("dislike_ids", numArr);
        this.f31488ju = new SoftReference<>(map);
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9904mj m31643vf(Activity activity) {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31573vf(activity);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC9896dt m31637h() {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            return c7457w.m31567cp();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31628vf(@NonNull C7457w c7457w) {
        Map<String, Object> map = this.f31488ju.get();
        if (map != null) {
            Dialog dialog = (Dialog) map.get("dislike_dialog");
            Integer[] numArr = (Integer[]) map.get("dislike_ids");
            if (dialog != null && numArr != null) {
                c7457w.m31576vf(dialog, numArr);
            }
        }
        Activity activity = this.f31497z.get();
        C8151vf c8151vf = this.f31489l.get();
        if (activity == null || c8151vf == null) {
            return;
        }
        c7457w.m31575vf(activity, c8151vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m31653vf(String str) {
        C7457w c7457w = this.f31483dt;
        if (c7457w != null) {
            c7457w.m31568dt(str);
        }
    }
}
