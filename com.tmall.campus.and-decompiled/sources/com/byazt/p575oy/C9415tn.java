package com.byazt.p575oy;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.dvn.CreativeContainer;
import com.byazt.nqo.C9198a;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7129z;
import com.byazt.p278bf.C7178y;
import com.byazt.p334dt.C7555a;
import com.byazt.p349el.AbstractC7647vf;
import com.byazt.p349el.C7646t;
import com.byazt.p399gv.C8075y;
import com.byazt.p417hp.AbstractC8146vf;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8570i;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8817ju;
import com.byazt.p505ln.C8825pw;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.EmptyView;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p749wp.InterfaceC10497vf;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11140s;
import com.byazt.p817zn.C11147xj;
import com.byazt.p821zr.C11180vf;
import com.byazt.sto.C10008a;
import com.byazt.sto.C10012vf;
import com.byazt.wmo.C10478vf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 86})
public class C9415tn {

    /* JADX INFO: renamed from: a */
    public final Context f41938a;

    /* JADX INFO: renamed from: c */
    public InterfaceC8942vf f41939c;

    /* JADX INFO: renamed from: cz */
    public C11180vf f41941cz;

    /* JADX INFO: renamed from: dt */
    public AbstractC9901ju f41942dt;

    /* JADX INFO: renamed from: e */
    public View f41943e;

    /* JADX INFO: renamed from: gn */
    public WeakReference<NativeVideoTsView> f41946gn;

    /* JADX INFO: renamed from: h */
    public ViewGroup f41947h;

    /* JADX INFO: renamed from: lg */
    public WeakReference<ViewGroup> f41952lg;

    /* JADX INFO: renamed from: mg */
    public Activity f41953mg;

    /* JADX INFO: renamed from: mj */
    public String f41954mj;

    /* JADX INFO: renamed from: p */
    public EmptyView f41957p;

    /* JADX INFO: renamed from: pw */
    public volatile C10008a f41958pw;

    /* JADX INFO: renamed from: qa */
    public View f41959qa;

    /* JADX INFO: renamed from: r */
    public InterfaceC10497vf f41960r;

    /* JADX INFO: renamed from: s */
    public CreativeContainer f41961s;

    /* JADX INFO: renamed from: t */
    public volatile InterfaceC8941t f41962t;

    /* JADX INFO: renamed from: td */
    public C10012vf f41963td;

    /* JADX INFO: renamed from: tn */
    public C8825pw f41964tn;

    /* JADX INFO: renamed from: vf */
    public final C7088k f41965vf;

    /* JADX INFO: renamed from: w */
    public final C8570i f41966w;

    /* JADX INFO: renamed from: ww */
    public volatile C10012vf f41967ww;

    /* JADX INFO: renamed from: xj */
    public vf f41968xj;

    /* JADX INFO: renamed from: y */
    public C11180vf f41969y;

    /* JADX INFO: renamed from: yz */
    public C10012vf f41970yz;

    /* JADX INFO: renamed from: i */
    public List<View> f41948i = new ArrayList();

    /* JADX INFO: renamed from: g */
    public Double f41945g = null;

    /* JADX INFO: renamed from: fo */
    public final AtomicBoolean f41944fo = new AtomicBoolean(false);

    /* JADX INFO: renamed from: z */
    public final AtomicBoolean f41971z = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f41951l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ju */
    public final AtomicBoolean f41950ju = new AtomicBoolean(false);

    /* JADX INFO: renamed from: jq */
    public int f41949jq = 5;

    /* JADX INFO: renamed from: ot */
    public volatile long f41956ot = 0;

    /* JADX INFO: renamed from: cp */
    public volatile boolean f41940cp = true;

    /* JADX INFO: renamed from: n */
    public volatile boolean f41955n = false;

    public C9415tn(Context context, AbstractC9901ju abstractC9901ju, C7088k c7088k, String str) {
        this.f41954mj = C7555a.AD_TAG_FEED;
        this.f41942dt = abstractC9901ju;
        this.f41965vf = c7088k;
        this.f41938a = context;
        this.f41954mj = str;
        this.f41966w = new C8570i(c7088k, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m44810vf(AbstractC9901ju abstractC9901ju) {
        this.f41942dt = abstractC9901ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m44803vf(Activity activity) {
        this.f41953mg = activity;
        if (this.f41962t != null) {
            this.f41962t.mo41816vf(activity, false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44804vf(View view, int i) {
        AbstractC9901ju abstractC9901ju = this.f41942dt;
        C6965a.m26588t(abstractC9901ju != null ? abstractC9901ju.getLifecycleId() : null);
        C11180vf c11180vf = this.f41969y;
        if (c11180vf != null) {
            c11180vf.mo32409a(view, this.f41942dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44807vf(CreativeContainer creativeContainer) {
        this.f41961s = creativeContainer;
        if (creativeContainer == null || this.f41958pw == null) {
            return;
        }
        this.f41961s.setOnClickListener(this.f41958pw);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8941t m44801vf() {
        return this.f41962t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m44787t() {
        C7088k c7088k = this.f41965vf;
        if (c7088k == null || c7088k.mo28209g() != 4) {
            return;
        }
        if (this.f41955n) {
            m44769dt();
        } else {
            this.f41955n = true;
            C8075y.m36204vf(new AbstractRunnableC10183mj("feed_register_download") { // from class: com.byazt.oy.tn.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C9415tn.this.f41962t == null) {
                        C9415tn c9415tn = C9415tn.this;
                        c9415tn.f41962t = C7178y.m29416vf(c9415tn.f41938a, C9415tn.this.f41965vf, C9415tn.this.f41954mj);
                    }
                    C9415tn.this.f41962t.mo41816vf(C9415tn.this.f41953mg, false);
                    C9415tn.this.m44769dt();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m44769dt() {
        if (this.f41962t != null) {
            if (this.f41958pw != null) {
                ((C9957vf) this.f41958pw.m48344vf(C9957vf.class)).m48087vf(this.f41962t);
            }
            if (this.f41967ww != null) {
                ((C9957vf) this.f41967ww.m48344vf(C9957vf.class)).m48087vf(this.f41962t);
            }
            C10012vf c10012vf = this.f41970yz;
            if (c10012vf != null) {
                ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(this.f41962t);
            }
            C10012vf c10012vf2 = this.f41963td;
            if (c10012vf2 != null) {
                ((C9957vf) c10012vf2.m48344vf(C9957vf.class)).m48087vf(this.f41962t);
            }
            try {
                this.f41962t.mo41813vf();
                this.f41962t.mo41819vf(this.f41939c);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.oy.tn$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 1780})
    public static class vf implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f41995a;

        /* JADX INFO: renamed from: vf */
        public final C8570i f41996vf;

        public vf(C8570i c8570i, ViewGroup viewGroup) {
            this.f41996vf = c8570i;
            this.f41995a = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f41996vf.m39584vf(C9411r.m44708a(this.f41995a), 17);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44806vf(final ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, final C11180vf c11180vf, C11180vf c11180vf2) {
        EmptyView emptyView;
        this.f41969y = c11180vf;
        this.f41947h = viewGroup;
        this.f41952lg = new WeakReference<>(this.f41947h);
        this.f41959qa = view;
        this.f41941cz = c11180vf2;
        C8567dt.m39479vf(this.f41965vf);
        Context context = this.f41938a;
        C7088k c7088k = this.f41965vf;
        String str = this.f41954mj;
        this.f41970yz = new C10012vf(context, c7088k, str, C11136po.m54487dt(str));
        vf vfVar = new vf(this.f41966w, viewGroup);
        this.f41968xj = vfVar;
        viewGroup.addOnLayoutChangeListener(vfVar);
        m44792vf(viewGroup);
        EmptyView emptyViewM44786t = m44786t(viewGroup);
        if (emptyViewM44786t == null) {
            C7088k c7088k2 = this.f41965vf;
            EmptyView emptyView2 = new EmptyView(this.f41938a, viewGroup, c7088k2 != null ? c7088k2.m28481vz() : 1000) { // from class: com.byazt.oy.tn.3
                @Override // android.view.View
                public void onVisibilityChanged(View view2, int i) {
                    super.onVisibilityChanged(view2, i);
                    C8825pw c8825pw = C9415tn.this.f41964tn;
                    if (c8825pw == null) {
                        return;
                    }
                    try {
                        C9415tn.this.f41940cp = isShown();
                        if (isShown()) {
                            c8825pw.m41115vf(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                        } else {
                            c8825pw.m41101a(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                        }
                    } catch (Throwable unused) {
                    }
                }
            };
            emptyView2.setAdType(this.f41949jq);
            emptyView2.m44346vf(this.f41965vf, this.f41954mj);
            viewGroup.addView(emptyView2);
            emptyView = emptyView2;
        } else {
            emptyView = emptyViewM44786t;
        }
        emptyView.m44345vf();
        emptyView.setRefClickViews(list2);
        emptyView.setRefCreativeViews(list3);
        emptyView.setRefDirectDownloadViews(list4);
        this.f41957p = emptyView;
        m44793vf(this.f41970yz, this.f41947h, this.f41959qa, c11180vf, this.f41941cz, 3);
        this.f41948i = list;
        Context context2 = this.f41938a;
        C7088k c7088k3 = this.f41965vf;
        String str2 = this.f41954mj;
        this.f41958pw = new C10008a(context2, c7088k3, str2, C11136po.m54487dt(str2));
        m44793vf(this.f41958pw, viewGroup, view, c11180vf, c11180vf2, 0);
        Context context3 = this.f41938a;
        C7088k c7088k4 = this.f41965vf;
        String str3 = this.f41954mj;
        this.f41967ww = new C10012vf(context3, c7088k4, str3, C11136po.m54487dt(str3));
        m44793vf(this.f41967ww, viewGroup, view, c11180vf, c11180vf2, 1);
        if (!C8817ju.m41025vf(list4)) {
            Context context4 = this.f41938a;
            C7088k c7088k5 = this.f41965vf;
            String str4 = this.f41954mj;
            C10012vf c10012vf = new C10012vf(context4, c7088k5, str4, C11136po.m54487dt(str4));
            this.f41963td = c10012vf;
            c10012vf.m48340vf(2);
            m44793vf(this.f41963td, viewGroup, view, c11180vf, c11180vf2, 2);
        }
        CreativeContainer creativeContainer = this.f41961s;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(this.f41958pw);
        }
        emptyView.m44348vf(list2, this.f41958pw);
        emptyView.m44348vf(list3, this.f41967ww);
        emptyView.m44348vf(list4, this.f41963td);
        emptyView.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.oy.tn.4
            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z) {
                C9415tn.this.f41966w.m39584vf(C9411r.m44708a(viewGroup), z ? 12 : 13);
                C8825pw c8825pw = C9415tn.this.f41964tn;
                if (c8825pw != null) {
                    if (z) {
                        c8825pw.m41115vf(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                    } else {
                        try {
                            c8825pw.m41101a(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                        } catch (Throwable th) {
                            C8826qa.m41125dt("ShakeUtils", "onPause error:" + th.getMessage());
                        }
                    }
                }
                if (C9415tn.this.f41949jq == 9) {
                    if (z) {
                        C7646t.m33134vf().m33148vf(C9415tn.this.f41947h.getContext(), C9415tn.this.f41965vf, C11136po.m54530pw(C9415tn.this.f41965vf));
                    } else {
                        C7646t.m33134vf().m33140a(C9415tn.this.f41947h.getContext(), C9415tn.this.f41965vf, true);
                    }
                }
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                C9415tn.this.m44787t();
                if (C9415tn.this.f41949jq == 9) {
                    C7646t.m33134vf().m33148vf(C9415tn.this.f41947h.getContext(), C9415tn.this.f41965vf, C11136po.m54530pw(C9415tn.this.f41965vf));
                }
                C9415tn.this.f41966w.m39584vf(C9411r.m44708a(viewGroup), 14);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                if (C9415tn.this.f41962t != null) {
                    C9415tn.this.f41962t.mo41811t();
                }
                try {
                    if (C9415tn.this.f41964tn != null) {
                        C9415tn.this.f41964tn.m41101a(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                    }
                } catch (Throwable th) {
                    C8826qa.m41125dt("ShakeUtils", "onPause error:" + th.getMessage());
                }
                C9415tn.this.f41944fo.set(false);
                C9415tn.this.f41971z.set(false);
                if (C9415tn.this.f41949jq == 9) {
                    C7646t.m33134vf().m33140a(C9415tn.this.f41947h.getContext(), C9415tn.this.f41965vf, true);
                }
                C9415tn.this.f41966w.m39584vf(C9411r.m44708a(viewGroup), 15);
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view2, Map<String, Object> map) {
                AbstractC8146vf.m36792vf(C9415tn.this.f41949jq, C9415tn.this.f41965vf);
                C9415tn.this.m44787t();
                C9415tn.this.f41966w.m39584vf(C9411r.m44708a(viewGroup), 11);
                Map mapM44781mj = C9415tn.this.m44781mj();
                mapM44781mj.put("is_repeat", Boolean.valueOf(C9415tn.this.f41951l.get()));
                if (map != null && map.containsKey("show_send_type")) {
                    mapM44781mj.put("show_send_type", map.get("show_send_type"));
                }
                mapM44781mj.put("is_repeat", Boolean.valueOf(C9415tn.this.f41951l.get()));
                C9415tn.this.f41944fo.set(true);
                if (!C9415tn.this.f41971z.get()) {
                    C9415tn.this.f41971z.set(true);
                    C8567dt.m39500vf(C9415tn.this.f41965vf, C9415tn.this.f41954mj, (Map<String, Object>) mapM44781mj, C9415tn.this.f41945g);
                    C8391vf.m38418vf().m38421dt();
                    C11147xj.m54692vf(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                }
                if (c11180vf != null) {
                    boolean zM52298j = C9390c.m44357a().m52298j();
                    if (!C9415tn.this.f41951l.getAndSet(true) || zM52298j) {
                        C6965a.m26595vf(C9415tn.this.f41942dt != null ? C9415tn.this.f41942dt.getLifecycleId() : null, false);
                        c11180vf.mo32411vf(C9415tn.this.f41942dt);
                        if (C9415tn.this.f41965vf != null && C9415tn.this.f41965vf.m28497ww() && C9415tn.this.f41965vf.mo28227h() != null) {
                            C10478vf.m51089vf().m51090vf(C9415tn.this.f41938a, C9415tn.this.f41965vf.mo28227h().m27665a());
                        }
                    }
                    C9415tn.this.f41956ot = System.currentTimeMillis();
                    C9415tn.this.m44795w();
                }
                if (C9415tn.this.f41960r != null) {
                    C9415tn.this.f41960r.mo37171vf();
                }
                if (!C9415tn.this.f41971z.get() || C9415tn.this.f41950ju.get()) {
                    return;
                }
                C9415tn.this.f41950ju.set(true);
                C9198a.m43285vf(C9415tn.this.f41965vf, C9415tn.this.f41954mj, viewGroup, C9415tn.this.f41965vf != null && C9415tn.this.f41965vf.m28542zq());
            }
        });
        emptyView.setNeedCheckingShow(true);
        m44787t();
    }

    /* JADX INFO: renamed from: vf */
    public void m44811vf(InterfaceC10497vf interfaceC10497vf) {
        this.f41960r = interfaceC10497vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m44813vf(WeakReference<NativeVideoTsView> weakReference) {
        this.f41946gn = weakReference;
    }

    /* JADX INFO: renamed from: vf */
    private void m44793vf(final C10008a c10008a, ViewGroup viewGroup, View view, final C11180vf c11180vf, final C11180vf c11180vf2, final int i) {
        m44808vf((C8153t) c10008a.m48344vf(C8153t.class));
        if (i != 3) {
            HashMap map = new HashMap();
            map.put("click_type", 1);
            ((C8154vf) c10008a.m48344vf(C8154vf.class)).m36853vf(map);
        }
        c10008a.m48341vf(viewGroup);
        c10008a.m48337a(view);
        ((C9957vf) c10008a.m48344vf(C9957vf.class)).m48090vf(this.f41942dt);
        C9957vf.vf vfVar = new C9957vf.vf() { // from class: com.byazt.oy.tn.5
            @Override // com.byazt.p658so.C9957vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29626vf(View view2, int i2) {
                C6965a.m26588t(C9415tn.this.f41942dt != null ? C9415tn.this.f41942dt.getLifecycleId() : null);
                if (c10008a instanceof C10012vf) {
                    C11180vf c11180vf3 = c11180vf;
                    if (c11180vf3 != null) {
                        c11180vf3.mo32409a(view2, C9415tn.this.f41942dt);
                    }
                    C11180vf c11180vf4 = c11180vf2;
                    if (c11180vf4 != null) {
                        c11180vf4.mo32409a(view2, C9415tn.this.f41942dt);
                    }
                } else {
                    C11180vf c11180vf5 = c11180vf;
                    if (c11180vf5 != null) {
                        c11180vf5.mo32410vf(view2, C9415tn.this.f41942dt);
                    }
                    C11180vf c11180vf6 = c11180vf2;
                    if (c11180vf6 != null) {
                        c11180vf6.mo32410vf(view2, C9415tn.this.f41942dt);
                    }
                }
                if (i != 2 || C9415tn.this.f41965vf == null) {
                    return;
                }
                C9415tn.this.f41965vf.m28395t(true);
            }
        };
        ((C9957vf) c10008a.m48344vf(C9957vf.class)).m48088vf(vfVar);
        C7088k c7088k = this.f41965vf;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), vfVar, C9957vf.vf.class);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44802vf(int i) {
        this.f41949jq = i;
    }

    /* JADX INFO: renamed from: vf */
    private void m44792vf(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        View viewM44764a = m44764a(viewGroup);
        if (viewM44764a != null) {
            HashMap map = new HashMap();
            map.put("tag", "shake_compat");
            map.put("click_listener", this.f41970yz);
            try {
                viewM44764a.setTag(2114387349, map);
            } catch (Throwable th) {
                C8826qa.m41125dt("ShakeUtils", "onPause error:" + th.getMessage());
                C11140s.m54620vf(2114387349, th.getMessage());
            }
            this.f41943e = viewM44764a;
            return;
        }
        View view = new View(this.f41938a);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.oy.tn.6
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                try {
                    if (C9415tn.this.f41964tn != null) {
                        C9415tn.this.f41964tn.m41101a(C9415tn.this.f41965vf != null ? C9415tn.this.f41965vf.m28315n() : 0);
                    }
                } catch (Throwable th2) {
                    C8826qa.m41125dt("ShakeUtils", "onPause error:" + th2.getMessage());
                }
            }
        });
        HashMap map2 = new HashMap();
        map2.put("tag", "shake_compat");
        map2.put("click_listener", this.f41970yz);
        try {
            view.setTag(2114387349, map2);
        } catch (Throwable th2) {
            C8826qa.m41125dt("ShakeUtils", "onPause error:" + th2.getMessage());
            C11140s.m54620vf(2114387349, th2.getMessage());
        }
        view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        viewGroup.addView(view);
        this.f41943e = view;
    }

    /* JADX INFO: renamed from: a */
    private View m44764a(ViewGroup viewGroup) {
        Object obj;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            Object tag = childAt.getTag();
            String string = "";
            if ((tag instanceof Map) && (obj = ((Map) tag).get("tag")) != null) {
                string = obj.toString();
            }
            if ("shake_compat".equals(string)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private C7129z m44775i() {
        C7088k c7088k;
        C7129z c7129zM28258jo;
        if (this.f41949jq == 5 && (c7088k = this.f41965vf) != null && (c7129zM28258jo = c7088k.m28258jo()) != null && c7129zM28258jo.m29125vf() == 1) {
            return c7129zM28258jo;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m44795w() {
        C7129z c7129zM44775i = m44775i();
        if (c7129zM44775i == null) {
            return;
        }
        final float fM29122a = c7129zM44775i.m29122a();
        final float fM29124t = c7129zM44775i.m29124t();
        if (this.f41964tn == null) {
            this.f41964tn = new C8825pw(C9390c.getContext(), 1, C9420y.m44864qa().m44888dt());
        }
        this.f41964tn.m41100a(this.f41965vf.m28207fx());
        this.f41964tn.m41112vf(this.f41965vf.m28508xn());
        this.f41964tn.m41102a(this.f41965vf.m28250iu());
        this.f41964tn.m41116w(this.f41965vf.m28338pb());
        this.f41964tn.m41107t(this.f41965vf.m28130am());
        this.f41964tn.m41108vf(this.f41965vf.m28193fb());
        this.f41964tn.m41104i(this.f41965vf.m28137bh());
        this.f41964tn.m41111vf(new C8825pw.vf() { // from class: com.byazt.oy.tn.7
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i) {
                if (i == 1 && C9415tn.this.f41940cp && C9411r.m44716vf(C9415tn.this.f41947h)) {
                    C11140s.m54622vf(C9415tn.this.f41952lg, fM29122a, fM29124t, C9415tn.this.f41956ot);
                }
            }
        });
        C8825pw c8825pw = this.f41964tn;
        C7088k c7088k = this.f41965vf;
        c8825pw.m41115vf(c7088k != null ? c7088k.m28315n() : 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m44808vf(final C8153t c8153t) {
        c8153t.m36837vf(new C8153t.vf() { // from class: com.byazt.oy.tn.8
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t.m36838vf(C9415tn.this.f41957p);
                c8153t.m36841vf(C9415tn.this.m44781mj());
                c8153t.m36840vf(C9415tn.this.f41954mj);
                c8153t.m36839vf(C9415tn.this.f41945g);
                return C9415tn.this.f41944fo.get();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public Map<String, Object> m44781mj() {
        NativeVideoTsView nativeVideoTsView;
        HashMap map = new HashMap();
        if (this.f41948i != null) {
            JSONArray jSONArray = new JSONArray();
            for (View view : this.f41948i) {
                if (view != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("width", view.getWidth());
                        jSONObject.put("height", view.getHeight());
                        jSONObject.put("alpha", view.getAlpha());
                    } catch (Throwable unused) {
                    }
                    jSONArray.put(jSONObject);
                }
            }
            map.put("image_view", jSONArray.toString());
        }
        if (this.f41947h != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", this.f41947h.getWidth());
                jSONObject2.put("height", this.f41947h.getHeight());
                jSONObject2.put("alpha", this.f41947h.getAlpha());
            } catch (Throwable unused2) {
            }
            map.put("root_view", jSONObject2.toString());
        }
        WeakReference<NativeVideoTsView> weakReference = this.f41946gn;
        if (weakReference != null && (nativeVideoTsView = weakReference.get()) != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("width", nativeVideoTsView.getWidth());
                jSONObject3.put("height", nativeVideoTsView.getHeight());
                jSONObject3.put("alpha", nativeVideoTsView.getAlpha());
            } catch (JSONException unused3) {
            }
            map.put("video_view", jSONObject3.toString());
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    private EmptyView m44786t(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m44809vf(InterfaceC8942vf interfaceC8942vf) {
        this.f41939c = interfaceC8942vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m44805vf(View view, C7076fo c7076fo) {
        if (this.f41967ww != null) {
            this.f41967ww.mo30494vf(view, c7076fo);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44800a(View view, C7076fo c7076fo) {
        if (this.f41958pw != null) {
            this.f41958pw.mo30494vf(view, c7076fo);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44812vf(Double d) {
        this.f41945g = d;
    }

    /* JADX INFO: renamed from: a */
    public void m44799a() {
        vf vfVar;
        if (this.f41962t != null) {
            this.f41962t.mo41811t();
        }
        WeakReference<ViewGroup> weakReference = this.f41952lg;
        if (weakReference != null) {
            weakReference.clear();
        }
        final ViewGroup viewGroup = this.f41947h;
        final EmptyView emptyView = this.f41957p;
        if (viewGroup != null && emptyView != null) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.oy.tn.9
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(emptyView);
                }
            });
            vf vfVar2 = this.f41968xj;
            if (vfVar2 != null) {
                viewGroup.removeOnLayoutChangeListener(vfVar2);
            }
        }
        final View view = this.f41943e;
        if (viewGroup != null && view != null) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.oy.tn.10
                @Override // java.lang.Runnable
                public void run() {
                    viewGroup.removeView(view);
                }
            });
        }
        C8825pw c8825pw = this.f41964tn;
        if (c8825pw != null) {
            C7088k c7088k = this.f41965vf;
            c8825pw.m41101a(c7088k != null ? c7088k.m28315n() : 0);
        }
        C7088k c7088k2 = this.f41965vf;
        C11147xj.m54689a(c7088k2 != null ? c7088k2.m28315n() : 0);
        CreativeContainer creativeContainer = this.f41961s;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
        int i = this.f41949jq;
        if (i == 9 && this.f41947h != null && AbstractC7647vf.m33155dt(i)) {
            C7646t.m33134vf().m33140a(this.f41947h.getContext(), this.f41965vf, true);
        }
        if (viewGroup != null && (vfVar = this.f41968xj) != null) {
            viewGroup.removeOnLayoutChangeListener(vfVar);
        }
        C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.oy.tn.2
            @Override // java.lang.Runnable
            public void run() {
                C8570i c8570i = C9415tn.this.f41966w;
                if (c8570i != null) {
                    c8570i.m39585vf(16);
                }
            }
        });
    }
}
