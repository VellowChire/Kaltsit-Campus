package com.byazt.p426hy;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.api.ATAdConst;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.ckr.C7385dt;
import com.byazt.dvn.CreativeContainer;
import com.byazt.fim.C7774dt;
import com.byazt.gpz.C8039i;
import com.byazt.hqs.C8151vf;
import com.byazt.kmn.C8661a;
import com.byazt.kur.C8704a;
import com.byazt.p256af.C6965a;
import com.byazt.p256af.C6966dt;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7090l;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7114td;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.C7824e;
import com.byazt.p370fm.C7835p;
import com.byazt.p370fm.C7836pw;
import com.byazt.p377fu.C7887t;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p396gr.C8052t;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8075y;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8567dt;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8718fo;
import com.byazt.p491kv.C8720i;
import com.byazt.p491kv.C8723t;
import com.byazt.p491kv.C8725w;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8830tn;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p568on.C9321a;
import com.byazt.p568on.C9323vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9415tn;
import com.byazt.p610qo.C9619dt;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p677ti.C10120a;
import com.byazt.p677ti.C10121t;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p730vw.C10373a;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.InterfaceC10497vf;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11130mg;
import com.byazt.p817zn.C11136po;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.wmo.C10478vf;
import com.byazt.wuj.C10554vf;
import com.byazt.xft.C10707dt;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hy.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 772, 15})
public class C8189t extends AbstractC9901ju {

    /* JADX INFO: renamed from: a */
    public final C7088k f35664a;

    /* JADX INFO: renamed from: c */
    public C11180vf f35665c;

    /* JADX INFO: renamed from: dt */
    public Dialog f35668dt;

    /* JADX INFO: renamed from: e */
    public final boolean f35669e;

    /* JADX INFO: renamed from: fo */
    public AbstractC9899h f35670fo;

    /* JADX INFO: renamed from: g */
    public C7762a f35671g;

    /* JADX INFO: renamed from: i */
    public AbstractC9904mj f35674i;

    /* JADX INFO: renamed from: l */
    public View f35677l;

    /* JADX INFO: renamed from: lg */
    public float f35678lg;

    /* JADX INFO: renamed from: mj */
    public int f35680mj;

    /* JADX INFO: renamed from: ot */
    public TextView f35682ot;

    /* JADX INFO: renamed from: qa */
    public float f35685qa;

    /* JADX INFO: renamed from: t */
    public final Context f35686t;

    /* JADX INFO: renamed from: td */
    public C8718fo f35687td;

    /* JADX INFO: renamed from: tn */
    public C11179t f35688tn;

    /* JADX INFO: renamed from: vf */
    public final C9415tn f35689vf;

    /* JADX INFO: renamed from: w */
    public AbstractC9900i f35690w;

    /* JADX INFO: renamed from: ww */
    public C8720i f35691ww;

    /* JADX INFO: renamed from: y */
    public int f35692y;

    /* JADX INFO: renamed from: yz */
    public C8725w f35693yz;

    /* JADX INFO: renamed from: z */
    public volatile ViewGroup f35694z;

    /* JADX INFO: renamed from: ju */
    public boolean f35676ju = false;

    /* JADX INFO: renamed from: h */
    public boolean f35673h = true;

    /* JADX INFO: renamed from: cz */
    public AtomicBoolean f35667cz = new AtomicBoolean(false);

    /* JADX INFO: renamed from: jq */
    public AtomicBoolean f35675jq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cp */
    public boolean f35666cp = false;

    /* JADX INFO: renamed from: p */
    public boolean f35683p = false;

    /* JADX INFO: renamed from: pw */
    public volatile WeakReference<NativeVideoTsView> f35684pw = null;

    /* JADX INFO: renamed from: mg */
    public final InterfaceC10497vf f35679mg = new InterfaceC10497vf() { // from class: com.byazt.hy.t.1
        @Override // com.byazt.p749wp.InterfaceC10497vf
        /* JADX INFO: renamed from: vf */
        public void mo37171vf() {
            C8075y.m36206vf(new Runnable() { // from class: com.byazt.hy.t.1.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewM37149vf = C8189t.this.m37149vf();
                    C8189t c8189t = C8189t.this;
                    c8189t.m37124a(c8189t.f35694z, viewM37149vf);
                    C8189t.this.m37146t(viewM37149vf);
                    C8189t.this.m37123a(viewM37149vf);
                    C8189t.this.m37158vf(viewM37149vf);
                    C8189t.this.m37131dt(viewM37149vf);
                }
            }, C9390c.m44357a().m52349pe());
        }
    };

    /* JADX INFO: renamed from: gn */
    public volatile boolean f35672gn = false;

    /* JADX INFO: renamed from: n */
    public C11180vf f35681n = null;

    @Override // com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C11180vf c11180vf, C7774dt c7774dt) {
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void showInteractionExpressAd(Activity activity) {
    }

    public C8189t(Context context, C7088k c7088k, int i, C7762a c7762a, boolean z) {
        C8830tn.m41155vf(c7088k, "materialMeta不能为null");
        this.f35669e = z;
        this.f35664a = c7088k;
        if (context == null) {
            this.f35686t = C9390c.getContext();
        } else {
            this.f35686t = context;
        }
        this.f35680mj = i;
        this.f35671g = c7762a;
        C9415tn c9415tn = new C9415tn(this.f35686t, this, c7088k, m37153vf(i));
        this.f35689vf = c9415tn;
        c9415tn.m44802vf(i);
        AbstractC9899h abstractC9899hM37152vf = m37152vf(c7088k);
        this.f35670fo = abstractC9899hM37152vf;
        if (abstractC9899hM37152vf == null) {
            C6965a.m26591vf(c7088k, c7762a, i, getLifecycleId());
        }
        initComponentEngine();
    }

    public void initComponentEngine() {
        AbstractC8724vf abstractC8724vf = new AbstractC8724vf() { // from class: com.byazt.hy.t.3
            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public void mo30475a(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30476dt() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30477dt(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30480i() {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public int mo30483t() {
                return 0;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public void mo30484t(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30486vf(float f) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30488vf(int i) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30489vf(int i, String str) {
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34596vf(ViewGroup viewGroup) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30490vf(C7088k c7088k) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public long mo30485vf() {
                NativeVideoTsView nativeVideoTsView;
                InterfaceC8551t nativeVideoController;
                if (C8189t.this.f35684pw == null || (nativeVideoTsView = (NativeVideoTsView) C8189t.this.f35684pw.get()) == null || (nativeVideoController = nativeVideoTsView.getNativeVideoController()) == null) {
                    return 0L;
                }
                return ((int) nativeVideoController.mo33219z()) / 1000;
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public int mo30474a() {
                NativeVideoTsView nativeVideoTsView;
                if (C8189t.this.f35684pw == null || (nativeVideoTsView = (NativeVideoTsView) C8189t.this.f35684pw.get()) == null) {
                    return 0;
                }
                InterfaceC8551t nativeVideoController = nativeVideoTsView.getNativeVideoController();
                if (nativeVideoController == null) {
                    return 4;
                }
                if (nativeVideoController.mo33182c()) {
                    return 5;
                }
                if (nativeVideoController.mo34005cp()) {
                    return 1;
                }
                return ((nativeVideoController instanceof C10493dt) && ((C10493dt) nativeVideoController).m51304mp()) ? 2 : 3;
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34593vf(View view) {
                C6965a.m26588t(C8189t.this.getLifecycleId());
                if (C8189t.this.f35665c != null) {
                    C8189t.this.f35665c.mo32410vf(view, C8189t.this);
                }
                C8723t.m40420a(C8189t.this.f35664a, C7114td.m28838mj(C8189t.this.f35664a), true, null);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34595vf(View view, int i, InterfaceC8047t interfaceC8047t, C7097mq c7097mq) {
                String strOptString;
                C7076fo c7076fo;
                boolean zOptBoolean;
                if (!(interfaceC8047t instanceof C7072e)) {
                    strOptString = "";
                    c7076fo = null;
                    zOptBoolean = false;
                } else {
                    C7072e c7072e = (C7072e) interfaceC8047t;
                    c7076fo = new C7076fo();
                    c7076fo.m27889vf(c7072e.f28942vf);
                    c7076fo.m27854a(c7072e.f28926a);
                    c7076fo.m27883t(c7072e.f28940t);
                    c7076fo.m27863dt(c7072e.f28929dt);
                    c7076fo.m27891vf(c7072e.f28933i);
                    c7076fo.m27856a(c7072e.f28943w);
                    c7076fo.m27859a(c7072e.f28937lg);
                    c7076fo.m27895vf(true);
                    strOptString = c7072e.m27781vf().optString("uchain_event_name");
                    c7076fo.m27885t(strOptString);
                    zOptBoolean = c7072e.m27781vf().optBoolean("isLottieInternalClick", false);
                }
                boolean zM40430vf = C8723t.m40430vf(C8189t.this.f35684pw == null ? null : (NativeVideoTsView) C8189t.this.f35684pw.get(), interfaceC8047t);
                if (i == 1) {
                    C8189t.this.f35689vf.m44800a(view, c7076fo);
                    C8723t.m40428vf(C8189t.this.f35664a, c7097mq, zM40430vf, (JSONObject) null, zOptBoolean);
                    return;
                }
                if (i == 2) {
                    C8189t.this.f35689vf.m44805vf(view, c7076fo);
                    C8723t.m40428vf(C8189t.this.f35664a, c7097mq, zM40430vf, (JSONObject) null, zOptBoolean);
                } else {
                    if (i == 3) {
                        C8189t.this.m37138i();
                        return;
                    }
                    if (i != 5) {
                        if (i == 7 && !C11136po.m54573vf(strOptString, C8189t.this.f35664a, C8189t.this.f35686t)) {
                            C11124i.m54369vf(C8189t.this.f35686t, C8189t.this.f35664a);
                            return;
                        }
                        return;
                    }
                    C8189t.this.m37126a(!(C8189t.this.f35664a.m28388sz() == 1));
                }
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34594vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                C7076fo c7076fo;
                if ((i == 1 || i == 2) && (interfaceC8047t instanceof C7072e)) {
                    C7072e c7072e = (C7072e) interfaceC8047t;
                    c7076fo = new C7076fo();
                    c7076fo.m27889vf(c7072e.f28942vf);
                    c7076fo.m27854a(c7072e.f28926a);
                    c7076fo.m27883t(c7072e.f28940t);
                    c7076fo.m27863dt(c7072e.f28929dt);
                    c7076fo.m27891vf(c7072e.f28933i);
                    c7076fo.m27856a(c7072e.f28943w);
                    c7076fo.m27859a(c7072e.f28937lg);
                } else {
                    c7076fo = null;
                }
                if (i == 2) {
                    C8189t.this.f35689vf.m44805vf(view, c7076fo);
                }
                if (i == 1) {
                    C8189t.this.f35689vf.m44800a(view, c7076fo);
                }
            }
        };
        this.f35691ww = new C8720i(this.f35664a, abstractC8724vf, this.f35671g, this.f35686t);
        this.f35687td = new C8718fo(this.f35664a, abstractC8724vf, this.f35671g, this.f35686t);
        this.f35693yz = new C8725w(this.f35664a, abstractC8724vf, this.f35671g, this.f35686t);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, View view, C11180vf c11180vf) {
        C8830tn.m41158vf(viewGroup != null || this.f35675jq.get(), "container不能为null");
        C8830tn.m41158vf(view != null || this.f35675jq.get(), "clickView不能为null");
        this.f35694z = viewGroup;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        registerViewForInteraction(viewGroup, arrayList, null, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, C11180vf c11180vf) {
        C8830tn.m41158vf(viewGroup != null || this.f35675jq.get(), "container不能为null");
        C8830tn.m41158vf(list != null || this.f35675jq.get(), "clickView不能为null");
        C8830tn.m41158vf(list != null && list.size() > 0, "clickViews数量必须大于等于1");
        this.f35694z = viewGroup;
        registerViewForInteraction(viewGroup, list, list2, null, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, C11180vf c11180vf) {
        C8830tn.m41158vf(viewGroup != null || this.f35675jq.get(), "container不能为null");
        C8830tn.m41158vf(list != null || this.f35675jq.get(), "clickView不能为null");
        C8830tn.m41158vf(list != null && list.size() > 0, "clickViews数量必须大于等于1");
        this.f35694z = viewGroup;
        registerViewForInteraction(viewGroup, null, list, list2, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, C11180vf c11180vf) {
        C8830tn.m41158vf(viewGroup != null || this.f35675jq.get(), "container不能为null");
        C8830tn.m41158vf(list2 != null || this.f35675jq.get(), "clickView不能为null");
        C8830tn.m41158vf(list2 != null && list2.size() > 0, "clickViews数量必须大于等于1");
        this.f35694z = viewGroup;
        registerViewForInteraction(viewGroup, list, list2, list3, (List<View>) null, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, C11180vf c11180vf) {
        int i;
        List<View> listM37155vf = list3;
        boolean z = false;
        C8830tn.m41158vf(viewGroup != null || this.f35675jq.get(), "container不能为null");
        C8830tn.m41158vf(list2 != null || this.f35675jq.get(), "clickView不能为null");
        C8830tn.m41158vf(list2 != null && list2.size() > 0, "clickViews数量必须大于等于1");
        this.f35694z = viewGroup;
        this.f35665c = c11180vf;
        if (listM37155vf != null && list3.size() > 0) {
            z = true;
        }
        m37164vf(z);
        if (m37127a()) {
            listM37155vf = m37155vf(list2, listM37155vf);
        }
        List<View> list5 = listM37155vf;
        if (this.f35675jq.get() && ((i = this.f35680mj) == 5 || i == 1 || i == 9)) {
            m37130dt();
        }
        if (!this.f35675jq.get()) {
            C9415tn c9415tn = this.f35689vf;
            if (c9415tn != null) {
                c9415tn.m44811vf(this.f35679mg);
                this.f35689vf.m44806vf(viewGroup, list, list2, list5, list4, view, c11180vf, this.f35681n);
            }
            m37170vf(viewGroup);
        }
        AbstractC9904mj abstractC9904mj = this.f35674i;
        if (abstractC9904mj instanceof C7555a) {
            ((C7555a) abstractC9904mj).setMonitorView(this.f35694z);
        }
        if (!C9390c.m44357a().m52263fo() || C7088k.m28108t(this.f35664a) || CreativeContainer.m32378vf(this.f35664a)) {
            return;
        }
        m37159vf(viewGroup, list, list2, list5, list4);
    }

    /* JADX INFO: renamed from: vf */
    private void m37159vf(final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final List<View> list4) {
        C8075y.m36201dt(new Runnable() { // from class: com.byazt.hy.t.4
            @Override // java.lang.Runnable
            public void run() {
                int i;
                try {
                    View viewM37121a = C8189t.this.m37121a(viewGroup);
                    if (C8189t.m37128a((List<View>) list2, viewM37121a)) {
                        i = 1;
                    } else if (C8189t.m37128a((List<View>) list3, viewM37121a)) {
                        i = 2;
                    } else if (C8189t.m37128a((List<View>) list4, viewM37121a)) {
                        i = 3;
                    } else {
                        i = C8189t.m37128a((List<View>) list, viewM37121a) ? 4 : 0;
                    }
                    C10944h.m53426vf().m53469vf(C8189t.this.f35664a, C8189t.this.f35680mj, i, viewM37121a);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m37128a(List<View> list, View view) {
        if (view != null && list != null) {
            for (int i = 0; i < list.size(); i++) {
                View view2 = list.get(i);
                if (view2 == view) {
                    return true;
                }
                if ((view2 instanceof ViewGroup) && m37165vf((ViewGroup) view2, view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m37165vf(ViewGroup viewGroup, View view) {
        if (viewGroup != null && view != null) {
            if (viewGroup == view) {
                return true;
            }
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt == view) {
                    return true;
                }
                if (childAt instanceof ViewGroup) {
                    return m37165vf((ViewGroup) childAt, view);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public View m37121a(ViewGroup viewGroup) {
        ImageView imageView = null;
        if (viewGroup != null) {
            ArrayList arrayList = new ArrayList();
            UpieImageView[] upieImageViewArr = {null};
            m37160vf(viewGroup, arrayList, upieImageViewArr);
            UpieImageView upieImageView = upieImageViewArr[0];
            if (upieImageView != null) {
                return upieImageView;
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ImageView imageView2 = arrayList.get(i);
                    if (imageView == null || (imageView2.getWidth() > imageView.getWidth() && imageView2.getHeight() > imageView.getHeight())) {
                        imageView = imageView2;
                    }
                }
            }
        }
        return imageView;
    }

    /* JADX INFO: renamed from: vf */
    private void m37160vf(ViewGroup viewGroup, List<ImageView> list, UpieImageView[] upieImageViewArr) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ImageView) {
                    list.add((ImageView) childAt);
                } else if (childAt instanceof UpieImageView) {
                    upieImageViewArr[0] = (UpieImageView) childAt;
                    return;
                } else if (childAt instanceof ViewGroup) {
                    m37160vf((ViewGroup) childAt, list, upieImageViewArr);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<View> m37155vf(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public void setWeakReferenceTsView(WeakReference<NativeVideoTsView> weakReference) {
        this.f35684pw = weakReference;
        C9415tn c9415tn = this.f35689vf;
        if (c9415tn != null) {
            c9415tn.m44813vf(weakReference);
        }
    }

    public void setVideoViewEasyPlayableSender() {
        if (this.f35684pw == null || this.f35684pw.get() == null) {
            return;
        }
        this.f35684pw.get().setEasyPlayableEventSender(this.f35691ww.m40412vf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37158vf(View view) {
        InterfaceC8722mj interfaceC8722mjM40412vf = this.f35691ww.m40412vf();
        if (interfaceC8722mjM40412vf != null) {
            interfaceC8722mjM40412vf.mo38863dt();
        }
        if (view instanceof NativeVideoTsView) {
            ((NativeVideoTsView) view).setEasyPlayableEventSender(interfaceC8722mjM40412vf);
        }
        this.f35691ww.m40413vf(this.f35694z, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37123a(View view) {
        this.f35687td.m40408vf(this.f35694z, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m37146t(View view) {
        if (C9390c.m44357a().m52321lw()) {
            return;
        }
        this.f35693yz.m40434vf(this.f35694z, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public View m37149vf() {
        if (C7088k.m28108t(this.f35664a)) {
            if (this.f35684pw == null || this.f35684pw.get() == null) {
                return null;
            }
            NativeVideoTsView nativeVideoTsView = this.f35684pw.get();
            C7088k c7088k = this.f35664a;
            if (c7088k == null) {
                return nativeVideoTsView;
            }
            C9407ot.m44696a(c7088k.m28480vp(), nativeVideoTsView, NativeVideoTsView.class);
            return nativeVideoTsView;
        }
        return m37121a(this.f35694z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37124a(ViewGroup viewGroup, View view) {
        float fM54235dt;
        float fM54235dt2;
        float fM54235dt3;
        float fM54235dt4;
        if (viewGroup != null) {
            fM54235dt2 = C11112ab.m54235dt(this.f35686t, viewGroup.getWidth());
            fM54235dt = C11112ab.m54235dt(this.f35686t, viewGroup.getHeight());
        } else {
            fM54235dt = 0.0f;
            fM54235dt2 = 0.0f;
        }
        if (view != null) {
            fM54235dt4 = C11112ab.m54235dt(this.f35686t, view.getWidth());
            fM54235dt3 = C11112ab.m54235dt(this.f35686t, view.getHeight());
        } else {
            fM54235dt3 = 0.0f;
            fM54235dt4 = 0.0f;
        }
        boolean z = false;
        boolean z2 = fM54235dt2 > 0.0f && fM54235dt > 0.0f;
        if (fM54235dt4 > 0.0f && fM54235dt3 > 0.0f) {
            z = true;
        }
        if (z2 || z) {
            C7088k c7088k = this.f35664a;
            InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(c7088k == null ? null : c7088k.m28184el(), "ad_show_real_size");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, fM54235dt2);
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, fM54235dt);
                jSONObject.put("image_width", fM54235dt4);
                jSONObject.put("image_height", fM54235dt3);
            } catch (JSONException unused) {
            }
            interfaceC10751tM52709vf.put(this.f35671g.mo28810dt(), jSONObject.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m37131dt(View view) {
        final JSONObject jSONObject;
        if (this.f35694z == null || C6966dt.m26607w(getLifecycleId())) {
            return;
        }
        final JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("x", 0);
            jSONObject2.put("y", 0);
            jSONObject2.put("w", this.f35694z.getWidth());
            jSONObject2.put(IAdInterListener.AdReqParam.HEIGHT, this.f35694z.getHeight());
        } catch (JSONException unused) {
        }
        if (view != null) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("x", (int) view.getX());
                jSONObject.put("y", (int) view.getY());
                jSONObject.put("w", view.getWidth());
                jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, view.getHeight());
            } catch (JSONException unused2) {
            }
        } else {
            jSONObject = null;
        }
        C6966dt.m26603vf().m46970vf(getLifecycleId(), new AbstractC9741dt.vf() { // from class: com.byazt.hy.t.5
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8039i) {
                    C8039i c8039i = (C8039i) interfaceC9740a;
                    c8039i.f34749vf = jSONObject2;
                    if (C7088k.m28108t(C8189t.this.f35664a)) {
                        JSONObject jSONObject3 = jSONObject;
                        if (jSONObject3 != null) {
                            c8039i.f34748t = jSONObject3;
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject4 = jSONObject;
                    if (jSONObject4 != null) {
                        c8039i.f34746a = jSONObject4;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m37170vf(ViewGroup viewGroup) {
        if (viewGroup != null && this.f35669e && C8070l.m36175vf(this.f35664a)) {
            NativeVideoTsView nativeVideoTsViewM37143t = m37143t(viewGroup);
            if (nativeVideoTsViewM37143t != null) {
                if (5 == this.f35680mj) {
                    nativeVideoTsViewM37143t.setIsAutoPlay(this.f35676ju ? this.f35671g.mo28815i() : this.f35673h);
                    return;
                } else {
                    nativeVideoTsViewM37143t.setIsAutoPlay(this.f35673h);
                    return;
                }
            }
            NativeVideoTsView nativeVideoTsView = new NativeVideoTsView(this.f35686t, this.f35664a, false, false, C11136po.m54471a(this.f35680mj), false, false);
            if (5 == this.f35680mj) {
                nativeVideoTsView.setIsAutoPlay(this.f35676ju ? this.f35671g.mo28815i() : this.f35673h);
            } else {
                nativeVideoTsView.setIsAutoPlay(this.f35673h);
            }
            nativeVideoTsView.setTag("ado_tag");
            nativeVideoTsView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            viewGroup.addView(nativeVideoTsView);
        }
    }

    /* JADX INFO: renamed from: t */
    private NativeVideoTsView m37143t(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ("ado_tag".equals(childAt.getTag()) && (childAt instanceof NativeVideoTsView)) {
                return (NativeVideoTsView) childAt;
            }
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDownloadListener(C11075t c11075t) {
        C8830tn.m41155vf(c11075t, "downloadListener不能为null");
        this.f35689vf.m44809vf(InterfaceC8942vf.vf.m41824vf(c11075t));
        AbstractC9899h abstractC9899h = this.f35670fo;
        if (abstractC9899h != null) {
            abstractC9899h.setDownloadListener(c11075t);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getVideoCoverImage() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return C7109r.m28750vf(0, 0, "", 0.0d);
        }
        if (C10554vf.m51549vf(c7088k)) {
            if (TextUtils.isEmpty(C7096mp.m28599y(this.f35664a))) {
                return C7109r.m28750vf(0, 0, "", 0.0d);
            }
            return C7109r.m28750vf(C7096mp.m28593ju(this.f35664a), C7096mp.m28594l(this.f35664a), C7096mp.m28599y(this.f35664a), 0.0d);
        }
        if (C7104ox.m28719lg(this.f35664a) != null) {
            return C7109r.m28750vf(C7104ox.m28722t(this.f35664a), C7104ox.m28711dt(this.f35664a), C7104ox.m28709a(this.f35664a), 0.0d);
        }
        List<C7109r> listM28346pv = this.f35664a.m28346pv();
        if (listM28346pv != null && !listM28346pv.isEmpty() && listM28346pv.get(0) != null && listM28346pv.get(0).m28756i() && CreativeContainer.m32378vf(this.f35664a)) {
            return C7109r.m28750vf(listM28346pv.get(0).m28758t(), listM28346pv.get(0).m28752a(), listM28346pv.get(0).m28759vf(), 0.0d);
        }
        return C7109r.m28750vf(0, 0, "", 0.0d);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Bitmap getAdLogo() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return C7385dt.m31128vf(1);
        }
        String strM28404te = c7088k.m28404te();
        if (TextUtils.isEmpty(strM28404te)) {
            return C7385dt.m31128vf(1);
        }
        if (this.f35682ot == null) {
            this.f35682ot = new TextView(C9390c.getContext());
            this.f35682ot.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        C11112ab.m54283vf(this.f35682ot, strM28404te, C9390c.getContext());
        return C11112ab.m54252mj(this.f35682ot);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getTitle() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return "";
        }
        if (C10554vf.m51549vf(c7088k) && !TextUtils.isEmpty(C7096mp.m28596t(this.f35664a))) {
            return C7096mp.m28596t(this.f35664a);
        }
        if (C9390c.m44357a().m52224bh()) {
            if (!TextUtils.isEmpty(this.f35664a.mo28422v_())) {
                return this.f35664a.mo28422v_();
            }
            if (this.f35664a.mo28284lg() != null && !TextUtils.isEmpty(this.f35664a.mo28284lg().m28041t())) {
                return this.f35664a.mo28284lg().m28041t();
            }
            if (!TextUtils.isEmpty(getSource())) {
                return getSource();
            }
        } else {
            if (this.f35664a.mo28284lg() != null && !TextUtils.isEmpty(this.f35664a.mo28284lg().m28041t())) {
                return this.f35664a.mo28284lg().m28041t();
            }
            if (!TextUtils.isEmpty(getSource())) {
                return getSource();
            }
            if (!TextUtils.isEmpty(this.f35664a.mo28422v_())) {
                return this.f35664a.mo28422v_();
            }
        }
        return "";
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getDescription() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return "";
        }
        if (C10554vf.m51549vf(c7088k) && !TextUtils.isEmpty(C7096mp.m28598w(this.f35664a))) {
            return C7096mp.m28598w(this.f35664a);
        }
        if (C9390c.m44357a().m52224bh()) {
            if (!TextUtils.isEmpty(this.f35664a.m28345pr())) {
                return this.f35664a.m28345pr();
            }
            if (!TextUtils.isEmpty(this.f35664a.mo28422v_())) {
                return this.f35664a.mo28422v_();
            }
        } else {
            if (!TextUtils.isEmpty(this.f35664a.mo28422v_())) {
                return this.f35664a.mo28422v_();
            }
            if (!TextUtils.isEmpty(this.f35664a.m28345pr())) {
                return this.f35664a.m28345pr();
            }
        }
        return "";
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getButtonText() {
        return this.f35664a.m28526yr();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppScore() {
        if (this.f35664a.mo28284lg() != null) {
            return this.f35664a.mo28284lg().m28039i();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppCommentNum() {
        if (this.f35664a.mo28284lg() != null) {
            return this.f35664a.mo28284lg().m28047w();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppSize() {
        if (this.f35664a.mo28284lg() != null) {
            return this.f35664a.mo28284lg().m28040mj();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getSource() {
        return this.f35664a.m28340pe();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getIcon() {
        if (!C10554vf.m51549vf(this.f35664a)) {
            return this.f35664a.m28385su() == null ? C7109r.m28750vf(0, 0, "", 0.0d) : C7109r.m28751vf(this.f35664a.m28385su());
        }
        if (TextUtils.isEmpty(C7096mp.m28590g(this.f35664a))) {
            return C7109r.m28750vf(0, 0, "", 0.0d);
        }
        return C7109r.m28750vf(C7096mp.m28600z(this.f35664a), C7096mp.m28589fo(this.f35664a), C7096mp.m28590g(this.f35664a), 0.0d);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public List<AbstractC9902l> getImageList() {
        ArrayList arrayList = new ArrayList();
        if (C7088k.m28101a(this.f35664a)) {
            C10944h.m53426vf().m53470vf(this.f35664a, 1, "Invalid invoke getImageList");
            return arrayList;
        }
        if (this.f35664a.m28346pv() != null && !this.f35664a.m28346pv().isEmpty()) {
            Iterator<C7109r> it = this.f35664a.m28346pv().iterator();
            while (it.hasNext()) {
                AbstractC9902l abstractC9902lM28751vf = C7109r.m28751vf(it.next());
                if (abstractC9902lM28751vf != null) {
                    arrayList.add(abstractC9902lM28751vf);
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getInteractionType() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return -1;
        }
        return c7088k.mo28209g();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getImageMode() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null) {
            return -1;
        }
        if (C7088k.m28101a(c7088k)) {
            int iM28539zc = this.f35664a.m28539zc();
            if (iM28539zc == 5) {
                return 2001;
            }
            if (iM28539zc == 15) {
                return 2002;
            }
            if (C10554vf.m51549vf(this.f35664a)) {
                return C7096mp.m28594l(this.f35664a) > C7096mp.m28593ju(this.f35664a) ? 2001 : 2002;
            }
            List<C7109r> listM28346pv = this.f35664a.m28346pv();
            if (listM28346pv != null && !listM28346pv.isEmpty() && listM28346pv.get(0) != null && listM28346pv.get(0).m28756i() && CreativeContainer.m32378vf(this.f35664a)) {
                return listM28346pv.get(0).m28752a() >= listM28346pv.get(0).m28758t() ? 2001 : 2002;
            }
        }
        List<C7109r> listM28346pv2 = this.f35664a.m28346pv();
        if (listM28346pv2 == null || listM28346pv2.isEmpty() || listM28346pv2.get(0) == null || !listM28346pv2.get(0).m28756i() || !CreativeContainer.m32378vf(this.f35664a)) {
            return this.f35664a.m28539zc();
        }
        return listM28346pv2.get(0).m28752a() >= listM28346pv2.get(0).m28758t() ? 5 : 15;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9896dt getDislikeInfo() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null || c7088k.m28319nn() == null) {
            return null;
        }
        this.f35664a.m28319nn().m44037a(m37153vf(this.f35680mj));
        return new C9323vf(this.f35664a.m28319nn());
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public C7090l getComplianceInfo() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null || c7088k.mo28209g() != 4) {
            return null;
        }
        return new C7090l(this.f35664a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        if (this.f35670fo != null && this.f35675jq.get()) {
            return this.f35670fo.getDislikeDialog(activity);
        }
        if (this.f35674i == null) {
            m37156vf(activity);
        }
        return this.f35674i;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(final Dialog dialog, Integer[] numArr) {
        if (dialog == null) {
            throw new IllegalArgumentException("dialog is null, please check");
        }
        C8704a.m40349vf(this.f35664a.m28319nn(), dialog, numArr, new C8704a.vf() { // from class: com.byazt.hy.t.6
            @Override // com.byazt.kur.C8704a.vf
            /* JADX INFO: renamed from: vf */
            public void mo37176vf(C9907w c9907w) {
                C6965a.m26589t(C8189t.this.getLifecycleId(), 1);
            }
        });
        return new AbstractC9904mj() { // from class: com.byazt.hy.t.7
            @Override // com.byazt.p649se.AbstractC9904mj
            public boolean isShow() {
                return false;
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void resetDislikeStatus() {
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void setDislikeInteractionCallback(C8151vf c8151vf) {
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void setDislikeSource(String str) {
            }

            @Override // com.byazt.p649se.AbstractC9904mj
            public void showDislikeDialog() {
                if (!(dialog.getContext() instanceof Activity) || ((Activity) dialog.getContext()).isFinishing()) {
                    return;
                }
                dialog.show();
            }
        };
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9900i getDownloadStatusController() {
        if (this.f35670fo != null && this.f35667cz.get()) {
            return null;
        }
        C7088k c7088k = this.f35664a;
        boolean z = c7088k != null && c7088k.mo28209g() == 4;
        if (this.f35690w == null && this.f35689vf != null && z) {
            this.f35690w = new AbstractC9900i() { // from class: com.byazt.hy.t.8
                @Override // com.byazt.p649se.AbstractC9900i
                public void changeDownloadStatus() {
                    int iM51815h;
                    if (C8189t.this.f35681n != null) {
                        InterfaceC8941t interfaceC8941tM44801vf = C8189t.this.f35689vf.m44801vf();
                        if ((interfaceC8941tM44801vf instanceof AbstractC10633vf) && (1 == (iM51815h = ((AbstractC10633vf) interfaceC8941tM44801vf).m51815h()) || 4 == iM51815h || 6 == iM51815h || 7 == iM51815h)) {
                            HashMap map = new HashMap();
                            map.put("downloadstatuscontroller_type", 1);
                            C8189t c8189t = C8189t.this;
                            String strM37153vf = c8189t.m37153vf(c8189t.f35680mj);
                            C7077g.vf vfVar = new C7077g.vf();
                            float fM54288w = C11112ab.m54288w(C8189t.this.f35686t);
                            C8567dt.m39506vf("click", C8189t.this.f35664a, vfVar.m27949vf(fM54288w).m27931a(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi()).m27930a(C11112ab.m54251mj(C8189t.this.f35686t)).m27950vf(C10635y.m51835a(C8189t.this.f35664a)).m27956vf(), strM37153vf, true, map, 1, false, false);
                        }
                        if (interfaceC8941tM44801vf != null) {
                            interfaceC8941tM44801vf.mo41812t(true);
                            interfaceC8941tM44801vf.mo41821vf(C11136po.m54482cp(C8189t.this.f35664a), false);
                        }
                    }
                }

                @Override // com.byazt.p649se.AbstractC9900i
                public void cancelDownload() {
                    InterfaceC8941t interfaceC8941tM44801vf;
                    if (C8189t.this.f35681n == null || (interfaceC8941tM44801vf = C8189t.this.f35689vf.m44801vf()) == null) {
                        return;
                    }
                    interfaceC8941tM44801vf.mo41809i();
                }
            };
        }
        return this.f35690w;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setActivityForDownloadApp(Activity activity) {
        if (activity != null) {
            this.f35689vf.m44803vf(activity);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            return c7088k.m28372rm();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void render() {
        m37145t();
        C10707dt.m52517vf().m52520vf(this.f35664a).m52519vf(this.f35680mj).m52518a(this.f35692y);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        this.f35672gn = true;
        AbstractC9899h abstractC9899h = this.f35670fo;
        if (abstractC9899h != null) {
            abstractC9899h.destroy();
        }
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            C9407ot.m44699vf(c7088k.mo28330ot());
            C9407ot.m44699vf(this.f35664a.m28480vp());
        }
        C9415tn c9415tn = this.f35689vf;
        if (c9415tn != null) {
            c9415tn.m44799a();
        }
        this.f35691ww.m40411a();
        this.f35687td.m40407vf();
        this.f35693yz.m40433vf();
        C6965a.m26589t(getLifecycleId(), 2);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getLifecycleId() {
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9758i getMediationManager() {
        return new C8052t();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setExpressRenderListener(C11179t c11179t) {
        this.f35688tn = c11179t;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setEasyPlayWidgetListener(C11178a c11178a) {
        this.f35691ww.m40414vf(c11178a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        AbstractC9899h abstractC9899h;
        if (c8151vf == null || activity == null || (abstractC9899h = this.f35670fo) == null) {
            return;
        }
        abstractC9899h.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void uploadDislikeEvent(String str) {
        C8567dt.m39449a(this.f35664a, str);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeDialog(final Dialog dialog, final Integer[] numArr) {
        AbstractC9899h abstractC9899h = this.f35670fo;
        if (abstractC9899h != null) {
            abstractC9899h.setDislikeDialog(dialog, numArr);
        }
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.hy.t.9
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    C9321a c9321aM28319nn = C8189t.this.f35664a != null ? C8189t.this.f35664a.m28319nn() : null;
                    if (c9321aM28319nn != null) {
                        C8704a.m40349vf(c9321aM28319nn, dialog, numArr, new C8704a.vf() { // from class: com.byazt.hy.t.9.1
                            @Override // com.byazt.kur.C8704a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo37176vf(C9907w c9907w) {
                                C6965a.m26589t(C8189t.this.getLifecycleId(), 1);
                            }
                        });
                    }
                }
            });
        } catch (Throwable unused) {
        }
        m37157vf(dialog);
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), dialog, Dialog.class);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m37156vf(Activity activity) {
        Context context = this.f35686t;
        Context context2 = activity;
        if (context instanceof Activity) {
            context2 = activity;
            if (!((Activity) context).isFinishing()) {
                context2 = this.f35686t;
            }
        }
        C7555a c7555a = new C7555a(context2, this.f35664a.m28319nn(), m37153vf(this.f35680mj), false, C8661a.m40081vf()) { // from class: com.byazt.hy.t.10
            @Override // com.byazt.p334dt.C7555a, com.byazt.p649se.AbstractC9904mj
            public void setDislikeInteractionCallback(final C8151vf c8151vf) {
                setDislikeInteractionCallback(new C7555a.vf() { // from class: com.byazt.hy.t.10.1
                    @Override // com.byazt.p334dt.C7555a.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32271vf() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31608vf();
                        }
                    }

                    @Override // com.byazt.p334dt.C7555a.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32272vf(int i, String str, boolean z) {
                        C6965a.m26589t(C8189t.this.getLifecycleId(), 1);
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31585vf(i, str, z);
                        }
                    }

                    @Override // com.byazt.p334dt.C7555a.vf
                    /* JADX INFO: renamed from: a */
                    public void mo32270a() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31607a();
                        }
                    }
                });
            }
        };
        this.f35674i = c7555a;
        C7887t.m34887vf(context2, this.f35664a, c7555a);
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            C9407ot.m44696a(c7088k.m28480vp(), this.f35674i, C7555a.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public String m37153vf(int i) {
        if (i == 1) {
            return C7555a.AD_TAG_BANNER;
        }
        if (i == 2) {
            return "interaction";
        }
        if (i == 5) {
            return C7555a.AD_TAG_FEED;
        }
        if (i == 6) {
            return WXStreamModule.MODULE_NAME;
        }
        if (i != 9) {
            return C7555a.AD_TAG_FEED;
        }
        return "draw_ad";
    }

    /* JADX INFO: renamed from: vf */
    private void m37164vf(boolean z) {
        C10944h.m53426vf().m53461vf(this.f35680mj, this.f35664a, z);
    }

    /* JADX INFO: renamed from: a */
    private boolean m37127a() {
        C7088k c7088k = this.f35664a;
        if (c7088k == null || c7088k.mo28209g() == 5) {
            return false;
        }
        if (this.f35692y == 0) {
            this.f35692y = C11136po.m54514l(this.f35664a);
        }
        return C9390c.m44357a().m52326mj(this.f35692y) == 1;
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC9899h m37152vf(C7088k c7088k) {
        C7088k c7088k2 = this.f35664a;
        if (c7088k2 == null || C7084if.m28061vf(c7088k2) != 2) {
            return null;
        }
        boolean z = C7104ox.m28719lg(c7088k) != null;
        int i = this.f35680mj;
        if (i == 1) {
            if (z) {
                return new C10121t(this.f35686t, c7088k, this.f35671g);
            }
            return new C10120a(this.f35686t, c7088k, this.f35671g);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new C7824e(this.f35686t, c7088k, this.f35671g, i);
        }
        if (z) {
            return new C7836pw(this.f35686t, c7088k, this.f35671g, i);
        }
        return new C7835p(this.f35686t, c7088k, this.f35671g, i);
    }

    /* JADX INFO: renamed from: t */
    private void m37145t() {
        C11179t c11179t;
        if (this.f35670fo == null) {
            C11179t c11179t2 = this.f35688tn;
            if (c11179t2 != null) {
                c11179t2.mo39314vf(this.f35694z, this.f35671g.mo28830y(), this.f35671g.mo28813g(), false);
                return;
            }
            return;
        }
        if (this.f35667cz.get() && (c11179t = this.f35688tn) != null) {
            c11179t.mo39314vf(this.f35677l, this.f35678lg, this.f35685qa, this.f35675jq.get());
        } else {
            this.f35670fo.setExpressInteractionListener(new C10373a(null) { // from class: com.byazt.hy.t.2
                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37174vf(View view, int i) {
                    C6965a.m26588t(C8189t.this.getLifecycleId());
                    if (C8189t.this.f35665c != null) {
                        C8189t.this.f35665c.mo32410vf(view, C8189t.this);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: a */
                public void mo37172a(View view, int i) {
                    C6965a.m26595vf(C8189t.this.getLifecycleId(), false);
                    if (C8189t.this.f35665c != null) {
                        C8189t.this.f35665c.mo32411vf(C8189t.this);
                    }
                    if (C8189t.this.f35691ww != null && C8189t.this.f35691ww.m40412vf() != null) {
                        C8189t.this.f35691ww.m40412vf().mo38863dt();
                    }
                    if (!C8189t.this.f35664a.m28497ww() || C8189t.this.f35664a.mo28227h() == null) {
                        return;
                    }
                    C10478vf.m51089vf().m51090vf(C8189t.this.f35686t, C8189t.this.f35664a.mo28227h().m27665a());
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37175vf(View view, String str, int i) {
                    C8189t.this.f35667cz.set(true);
                    C8189t c8189t = C8189t.this;
                    c8189t.f35677l = c8189t.f35694z;
                    C8189t c8189t2 = C8189t.this;
                    c8189t2.f35678lg = c8189t2.f35671g.mo28830y();
                    C8189t c8189t3 = C8189t.this;
                    c8189t3.f35685qa = c8189t3.f35671g.mo28813g();
                    if (C8189t.this.f35688tn != null) {
                        C8189t.this.f35688tn.mo39314vf(C8189t.this.f35694z, C8189t.this.f35671g.mo28830y(), C8189t.this.f35671g.mo28813g(), false);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37173vf(View view, float f, float f2) {
                    C8189t.this.f35667cz.set(true);
                    C8189t.this.f35675jq.set(true);
                    C8189t.this.f35677l = view;
                    C8189t.this.f35678lg = f;
                    C8189t.this.f35685qa = f2;
                    if (C8189t.this.f35688tn != null) {
                        C8189t.this.f35688tn.mo39314vf(view, f, f2, true);
                    }
                }
            });
            this.f35670fo.render();
        }
    }

    public C9415tn getInteractionManager() {
        return this.f35689vf;
    }

    /* JADX INFO: renamed from: dt */
    private void m37130dt() {
        if (this.f35694z == null || this.f35670fo == null || this.f35677l == null) {
            return;
        }
        this.f35694z.removeAllViews();
        if (this.f35677l.getParent() != null) {
            ((ViewGroup) this.f35677l.getParent()).removeAllViews();
        }
        this.f35694z.addView(this.f35677l);
    }

    /* JADX INFO: renamed from: vf */
    private void m37157vf(Dialog dialog) {
        if (dialog == null) {
            C8826qa.m41126t("dialog is null, please check");
        } else {
            this.f35668dt = dialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m37138i() {
        Dialog dialog = this.f35668dt;
        if (dialog != null) {
            dialog.show();
            return;
        }
        AbstractC9904mj abstractC9904mj = this.f35674i;
        if (abstractC9904mj != null) {
            abstractC9904mj.showDislikeDialog();
        } else {
            TTDelegateActivity.m55485vf(getContext(), this.f35664a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37126a(boolean z) {
        NativeVideoTsView nativeVideoTsView = (this.f35684pw == null || this.f35684pw.get() == null) ? null : this.f35684pw.get();
        if (nativeVideoTsView == null) {
            return;
        }
        nativeVideoTsView.m51132a(z, true);
        nativeVideoTsView.setIsQuiet(z);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        if (this.f35666cp) {
            return;
        }
        C11130mg.m54433vf(this.f35664a, d);
        this.f35666cp = true;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        if (this.f35683p) {
            return;
        }
        C11130mg.m54434vf(this.f35664a, d, str, str2);
        this.f35683p = true;
    }

    public C7088k getMaterialMeta() {
        return this.f35664a;
    }

    public ViewGroup getContainer() {
        return this.f35694z;
    }

    public Context getContext() {
        return this.f35686t;
    }

    public boolean isAutoPlay() {
        return this.f35673h;
    }

    public void setAutoPlay(boolean z) {
        this.f35673h = z;
    }

    public boolean isAllowDevOperate() {
        return this.f35676ju;
    }

    public void setAllowDevOperate(boolean z) {
        this.f35676ju = z;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        C9415tn c9415tn = this.f35689vf;
        if (c9415tn != null) {
            c9415tn.m44812vf(d);
        }
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        C7088k c7088k = this.f35664a;
        if (c7088k != null) {
            C9407ot.m44700vf(c7088k.mo28330ot(), c11074a, C11074a.class);
        }
    }

    public void setPluginAdInteractionListener(C11180vf c11180vf) {
        this.f35681n = c11180vf;
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.f35672gn) {
            return;
        }
        destroy();
    }
}
