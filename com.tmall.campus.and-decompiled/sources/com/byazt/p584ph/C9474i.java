package com.byazt.p584ph;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import com.byazt.bmr.C7251t;
import com.byazt.fdf.C7761vf;
import com.byazt.fdf.InterfaceC7759a;
import com.byazt.jbv.C8496i;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p277be.C7169vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p357ew.C7716a;
import com.byazt.p365ff.C7767a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p418hq.C8150vf;
import com.byazt.p422hu.C8164mj;
import com.byazt.p454ja.InterfaceC8490dt;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8717dt;
import com.byazt.p491kv.C8727z;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p491kv.InterfaceC8726y;
import com.byazt.p505ln.C8825pw;
import com.byazt.p537nb.C9092g;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p537nb.InterfaceC9106y;
import com.byazt.p575oy.C9390c;
import com.byazt.p635rq.C9834a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.EnumC10123a;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.p763xd.C10674z;
import com.byazt.p794yq.C10944h;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11140s;
import com.byazt.sto.InterfaceC10011t;
import com.byazt.uyg.C10293vf;
import com.byazt.wuu.C10556t;
import com.byazt.wwl.C10582vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ph.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 73})
public class C9474i implements InterfaceC9087c, InterfaceC9095jq, InterfaceC10648dt<View>, InterfaceC8490dt {

    /* JADX INFO: renamed from: a */
    public Context f42265a;

    /* JADX INFO: renamed from: c */
    public C8825pw f42266c;

    /* JADX INFO: renamed from: cp */
    public List<AbstractViewOnTouchListenerC8137t<View>> f42267cp;

    /* JADX INFO: renamed from: cz */
    public AbstractViewOnTouchListenerC8137t f42268cz;

    /* JADX INFO: renamed from: dt */
    public JSONObject f42269dt;

    /* JADX INFO: renamed from: e */
    public String f42270e;

    /* JADX INFO: renamed from: fo */
    public InterfaceC8726y f42271fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC10661y f42272g;

    /* JADX INFO: renamed from: i */
    public JSONObject f42274i;

    /* JADX INFO: renamed from: jq */
    public InterfaceC8722mj f42275jq;

    /* JADX INFO: renamed from: ju */
    public InterfaceC7759a f42276ju;

    /* JADX INFO: renamed from: lg */
    public WeakReference<ViewGroup> f42278lg;

    /* JADX INFO: renamed from: mj */
    public C9472a f42279mj;

    /* JADX INFO: renamed from: ot */
    public C7169vf f42280ot;

    /* JADX INFO: renamed from: p */
    public String f42281p;

    /* JADX INFO: renamed from: pw */
    public C8496i f42282pw;

    /* JADX INFO: renamed from: qa */
    public AbstractViewOnTouchListenerC8137t f42283qa;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t<View> f42284t;

    /* JADX INFO: renamed from: td */
    public final C8164mj f42285td;

    /* JADX INFO: renamed from: tn */
    public AtomicBoolean f42286tn;

    /* JADX INFO: renamed from: vf */
    public C9098lg f42287vf;

    /* JADX INFO: renamed from: w */
    public C7088k f42288w;

    /* JADX INFO: renamed from: ww */
    public AbstractC8724vf f42289ww;

    /* JADX INFO: renamed from: y */
    public UGTimerContainer f42290y;

    /* JADX INFO: renamed from: yz */
    public boolean f42291yz;

    /* JADX INFO: renamed from: z */
    public C10651h f42292z;

    /* JADX INFO: renamed from: l */
    public List<InterfaceC9106y> f42277l = new ArrayList();

    /* JADX INFO: renamed from: h */
    public C7076fo f42273h = new C7076fo();

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C9474i(Context context, C7088k c7088k, C9472a c9472a, ViewGroup viewGroup) {
        JSONObject jSONObjectOptJSONObject;
        this.f42291yz = false;
        this.f42265a = context;
        this.f42287vf = new C9098lg(context);
        this.f42288w = c7088k;
        this.f42279mj = c9472a;
        C8164mj c8164mj = new C8164mj(c7088k);
        this.f42285td = c8164mj;
        this.f42290y = new UGTimerContainer(context, c8164mj);
        this.f42278lg = new WeakReference<>(viewGroup);
        this.f42286tn = new AtomicBoolean(false);
        JSONObject jSONObjectMo43841vf = mo43841vf();
        this.f42269dt = jSONObjectMo43841vf;
        if (c7088k != null && jSONObjectMo43841vf != null && (jSONObjectOptJSONObject = jSONObjectMo43841vf.optJSONObject("event_template")) != null) {
            this.f42291yz = true;
            EnumC10123a.INSTANCE.m49304vf(jSONObjectOptJSONObject);
        }
        if (C10582vf.m51630dt(c7088k)) {
            m45296vf(new InterfaceC9106y() { // from class: com.byazt.ph.i.1
                @Override // com.byazt.p537nb.InterfaceC9106y
                /* JADX INFO: renamed from: vf */
                public void mo34453vf(C9092g.vf vfVar) {
                    C10582vf.m51641vf(true, vfVar);
                }

                @Override // com.byazt.p537nb.InterfaceC9106y
                /* JADX INFO: renamed from: a */
                public void mo34452a(C9092g.vf vfVar) {
                    C10582vf.m51641vf(false, vfVar);
                }
            });
        }
        this.f42287vf.m42671vf(new InterfaceC9106y() { // from class: com.byazt.ph.i.2
            @Override // com.byazt.p537nb.InterfaceC9106y
            /* JADX INFO: renamed from: vf */
            public void mo34453vf(C9092g.vf vfVar) {
                Iterator<InterfaceC9106y> it = C9474i.this.f42277l.iterator();
                while (it.hasNext()) {
                    it.next().mo34453vf(vfVar);
                }
            }

            @Override // com.byazt.p537nb.InterfaceC9106y
            /* JADX INFO: renamed from: a */
            public void mo34452a(C9092g.vf vfVar) {
                Iterator<InterfaceC9106y> it = C9474i.this.f42277l.iterator();
                while (it.hasNext()) {
                    it.next().mo34452a(vfVar);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public boolean m45280a() {
        if (this.f42279mj == null) {
            return false;
        }
        C10674z c10674zM44357a = C9390c.m44357a();
        int iM45182fj = this.f42279mj.m45182fj();
        boolean z = this instanceof C9475mj;
        if (z && iM45182fj == 1) {
            return c10674zM44357a.m52286hu();
        }
        if (z && iM45182fj == 2) {
            return c10674zM44357a.m52354q();
        }
        if (z || iM45182fj != 2) {
            return false;
        }
        return c10674zM44357a.m52434yw();
    }

    /* JADX INFO: renamed from: vf */
    public void m45292vf(InterfaceC7759a interfaceC7759a) {
        this.f42276ju = interfaceC7759a;
    }

    /* JADX INFO: renamed from: vf */
    public void m45297vf(InterfaceC10661y interfaceC10661y) {
        this.f42272g = interfaceC10661y;
    }

    /* JADX INFO: renamed from: vf */
    public void m45295vf(InterfaceC8726y interfaceC8726y) {
        this.f42271fo = interfaceC8726y;
    }

    /* JADX INFO: renamed from: vf */
    public void m45294vf(AbstractC8724vf abstractC8724vf) {
        this.f42289ww = abstractC8724vf;
    }

    /* JADX INFO: renamed from: dt */
    public void m45282dt() {
        List<AbstractViewOnTouchListenerC8137t<View>> list = this.f42267cp;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = this.f42267cp.iterator();
        while (it.hasNext()) {
            it.next().m36687k();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45273vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t, List<AbstractViewOnTouchListenerC8137t<View>> list) {
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            if (abstractViewOnTouchListenerC8137t.m36731vf(4)) {
                list.add(abstractViewOnTouchListenerC8137t);
            }
            List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj();
            if (listM36740mj == null || listM36740mj.size() == 0) {
                return;
            }
            Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
            while (it.hasNext()) {
                m45273vf(it.next(), list);
            }
            return;
        }
        if (abstractViewOnTouchListenerC8137t == null || !abstractViewOnTouchListenerC8137t.m36731vf(4)) {
            return;
        }
        list.add(abstractViewOnTouchListenerC8137t);
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf */
    public void mo34607vf(InterfaceC10656mj interfaceC10656mj) {
        this.f42279mj.m45186s().mo34489vf();
        this.f42269dt = mo43841vf();
        JSONObject jSONObjectMo45303z = mo45303z();
        this.f42274i = jSONObjectMo45303z;
        if (this.f42269dt == null || jSONObjectMo45303z == null) {
            interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, (String) null);
            return;
        }
        mo45279a(interfaceC10656mj);
        if (this.f42284t != null) {
            C9476t c9476t = new C9476t();
            this.f42292z = c9476t;
            c9476t.m51985vf(true);
            this.f42292z.m51982vf(mo34644t());
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tMo45301w = mo45301w();
            this.f42283qa = abstractViewOnTouchListenerC8137tMo45301w;
            if (abstractViewOnTouchListenerC8137tMo45301w != null && (abstractViewOnTouchListenerC8137tMo45301w instanceof C10293vf)) {
                ((C9476t) this.f42292z).m45316vf((FrameLayout) abstractViewOnTouchListenerC8137tMo45301w.m36677g());
            }
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM45302y = m45302y();
            this.f42268cz = abstractViewOnTouchListenerC8137tM45302y;
            if (abstractViewOnTouchListenerC8137tM45302y != null && (abstractViewOnTouchListenerC8137tM45302y instanceof C8150vf)) {
                ((C9476t) this.f42292z).m45312a((FrameLayout) abstractViewOnTouchListenerC8137tM45302y.m36677g());
            }
            C10651h c10651h = this.f42292z;
            if (c10651h instanceof C9476t) {
                ((C9476t) c10651h).m45317vf(this.f42280ot);
            }
            this.f42290y.setTimerHolder(this.f42280ot);
            int iM36702s = this.f42284t.m36702s();
            int iM36734xj = this.f42284t.m36734xj();
            ArrayList arrayList = new ArrayList();
            this.f42267cp = arrayList;
            m45273vf(this.f42284t, arrayList);
            View viewM36677g = this.f42284t.m36677g();
            ViewGroup viewGroup = (ViewGroup) viewM36677g.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(viewM36677g);
            }
            this.f42290y.addView(this.f42284t.m36677g(), new FrameLayout.LayoutParams(iM36702s, iM36734xj));
            float fM45183gn = this.f42279mj.m45183gn();
            float fM45184n = this.f42279mj.m45184n();
            float fM54256t = C11112ab.m54256t(this.f42265a, fM45183gn);
            float fM54256t2 = C11112ab.m54256t(this.f42265a, fM45184n);
            int iM54234dt = C11112ab.m54234dt(this.f42265a);
            int iM54292y = (int) (C11112ab.m54292y(this.f42265a) + C11112ab.m54239fo(this.f42265a));
            float f = iM54234dt;
            if (fM54256t > f) {
                fM54256t = f;
            }
            float f2 = iM54292y;
            if (fM54256t2 > f2) {
                fM54256t2 = f2;
            }
            if (fM45184n <= 0.0f) {
                this.f42290y.setLayoutParams(new FrameLayout.LayoutParams((int) fM54256t, -2));
            } else {
                this.f42290y.setLayoutParams(new FrameLayout.LayoutParams((int) fM54256t, (int) fM54256t2));
            }
            if (fM45184n <= 0.0f) {
                this.f42290y.measure(View.MeasureSpec.makeMeasureSpec((int) fM54256t, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                int iM54235dt = C11112ab.m54235dt(this.f42265a, this.f42290y.getMeasuredWidth());
                int iM54235dt2 = C11112ab.m54235dt(this.f42265a, this.f42290y.getMeasuredHeight());
                this.f42292z.m51980vf(iM54235dt);
                this.f42292z.m51960a(iM54235dt2);
            } else {
                this.f42292z.m51980vf(C11112ab.m54235dt(this.f42265a, fM54256t));
                this.f42292z.m51960a(C11112ab.m54235dt(this.f42265a, fM54256t2));
            }
            if (this.f42286tn.get()) {
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, (String) null);
                return;
            } else {
                interfaceC10656mj.mo30414vf(this.f42290y, this.f42292z);
                return;
            }
        }
        interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, (String) null);
    }

    /* JADX INFO: renamed from: i */
    public float[] m45286i() {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return null;
        }
        InterfaceC9095jq.vf vfVarM36681i = abstractViewOnTouchListenerC8137t.m36681i("InteractContainerView");
        if (vfVarM36681i instanceof C8727z) {
            return ((C8727z) vfVarM36681i).m40436dd();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public AbstractViewOnTouchListenerC8137t mo45301w() {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return null;
        }
        return abstractViewOnTouchListenerC8137t.m36681i("VideoPlaceholder");
    }

    /* JADX INFO: renamed from: y */
    public AbstractViewOnTouchListenerC8137t m45302y() {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return null;
        }
        return abstractViewOnTouchListenerC8137t.m36681i("PlayableComponent");
    }

    /* JADX INFO: renamed from: a */
    public void mo45279a(InterfaceC10656mj interfaceC10656mj) {
        this.f42287vf.m42669vf((InterfaceC9095jq) this);
        this.f42287vf.m42667vf((InterfaceC9087c) this);
        this.f42284t = this.f42287vf.m42662vf(this.f42269dt);
        this.f42279mj.m45186s().mo34475a();
        this.f42279mj.m45186s().mo34487t();
        this.f42287vf.m42657a(this.f42274i);
    }

    /* JADX INFO: renamed from: g */
    public List<AbstractViewOnTouchListenerC8137t<View>> m45284g() {
        return this.f42267cp;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m45283fo() {
        return this.f42291yz;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject mo43841vf() {
        return this.f42279mj.m52000i();
    }

    /* JADX INFO: renamed from: z */
    public JSONObject mo45303z() {
        return this.f42279mj.m45185r();
    }

    /* JADX INFO: renamed from: vf */
    public void m45300vf(boolean z) {
        this.f42286tn.set(z);
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: mj */
    public View mo34605mj() {
        return this.f42290y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public int m45268jq() {
        C7088k c7088k = this.f42288w;
        if (c7088k != null) {
            return c7088k.m28315n();
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public void m45288l() {
        this.f42286tn.set(false);
        C8825pw c8825pw = this.f42266c;
        if (c8825pw != null) {
            c8825pw.m41101a(m45268jq());
        }
        C7169vf c7169vf = this.f42280ot;
        if (c7169vf != null) {
            c7169vf.m29356a();
        }
        List<InterfaceC9106y> list = this.f42277l;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: t */
    public int mo34644t() {
        return C7084if.m28049a(this.f42288w);
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        if (c9101qa == null) {
            return;
        }
        if (c9101qa.m42684a() == 18) {
            m45270t(c9101qa, aVar, vfVar);
        } else if (c9101qa.m42684a() == 3) {
            m45264dt(c9101qa, aVar, vfVar);
        } else if (c9101qa.m42684a() == 9) {
            m45263a(c9101qa.m42687t());
        } else if (c9101qa.m42684a() == 10) {
            m45277vf(c9101qa.m42687t());
        } else if (c9101qa.m42684a() == 21) {
            m45261a(c9101qa);
        } else if (c9101qa.m42684a() == 19) {
            m45262a(c9101qa, aVar, vfVar);
            m45269t(c9101qa);
        } else if (c9101qa.m42684a() == 20 || m45266dt(c9101qa)) {
            m45262a(c9101qa, aVar, vfVar);
        } else if (c9101qa.m42684a() == 22) {
            m45274vf(c9101qa);
        } else {
            m45275vf(c9101qa, aVar, vfVar, 0, false);
        }
        if (c9101qa.m42687t() != null) {
            String strOptString = c9101qa.m42687t().optString("next");
            try {
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                C9101qa c9101qa2 = new C9101qa();
                c9101qa2.m42689vf(1);
                c9101qa2.m42692vf(new JSONObject(strOptString));
                c9101qa2.m42690vf(this.f42284t);
                mo27537vf(c9101qa2, (InterfaceC9095jq.a) null, (InterfaceC9095jq.vf) null);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45274vf(C9101qa c9101qa) {
        JSONObject jSONObjectM42687t;
        if (c9101qa == null || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
            return;
        }
        String strOptString = jSONObjectM42687t.optString("type");
        String strOptString2 = jSONObjectM42687t.optString("uchain");
        JSONObject jSONObjectOptJSONObject = jSONObjectM42687t.optJSONObject("params");
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, C7716a.m33684vf(jSONObjectOptJSONObject.optString(next), mo45303z()));
                } catch (Throwable unused) {
                }
            }
        }
        if ("true".equals(strOptString2)) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("material_meta", this.f42288w);
            HashMap map3 = new HashMap();
            map3.put("ugen_event_params", jSONObject);
            String strM54473a = C11136po.m54473a(this.f42288w);
            C11136po.m54585yz();
            C10556t.m51581vf(this.f42288w, map, strOptString, map2, strM54473a, map3, -1L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45261a(C9101qa c9101qa) {
        JSONObject jSONObjectM42687t;
        if (c9101qa == null || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
            return;
        }
        C10944h.m53426vf().m53439a(this.f42288w, jSONObjectM42687t.optString("uttieUrl"));
    }

    /* JADX INFO: renamed from: t */
    private void m45269t(C9101qa c9101qa) {
        JSONObject jSONObjectM42687t;
        if (c9101qa == null || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
            return;
        }
        C10944h.m53426vf().m53474vf(this.f42288w, jSONObjectM42687t.optString("uttieUrl"), jSONObjectM42687t.optLong("duration"));
    }

    /* JADX INFO: renamed from: dt */
    private boolean m45266dt(C9101qa c9101qa) {
        JSONObject jSONObjectM42687t;
        return c9101qa != null && c9101qa.m42684a() == 1 && (jSONObjectM42687t = c9101qa.m42687t()) != null && jSONObjectM42687t.optBoolean("lottieEvent", false);
    }

    /* JADX INFO: renamed from: a */
    private void m45262a(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        if (jSONObjectM42687t == null) {
            return;
        }
        String strOptString = jSONObjectM42687t.optString("type", null);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        strOptString.hashCode();
        if (strOptString.equals("clickEvent")) {
            m45275vf(c9101qa, aVar, vfVar, 0, true);
            return;
        }
        if (strOptString.equals("close")) {
            InterfaceC8726y interfaceC8726y = this.f42271fo;
            if (interfaceC8726y != null) {
                interfaceC8726y.mo32394vf();
            }
            C10944h.m53426vf().m53455t(this.f42288w, jSONObjectM42687t.optString("uttieUrl"));
        }
    }

    /* JADX INFO: renamed from: t */
    private void m45270t(final C9101qa c9101qa, final InterfaceC9095jq.a aVar, final InterfaceC9095jq.vf vfVar) {
        if (this.f42266c == null) {
            C8825pw c8825pw = new C8825pw(C9390c.getContext(), 2, this.f42279mj.m51998g());
            this.f42266c = c8825pw;
            c8825pw.m41108vf(this.f42288w.m28193fb());
            this.f42266c.m41105t(this.f42288w.m28147cf());
            this.f42266c.m41100a(this.f42288w.m28207fx());
            this.f42266c.m41112vf(this.f42288w.m28508xn());
            this.f42266c.m41116w(this.f42288w.m28338pb());
            this.f42266c.m41104i(this.f42288w.m28137bh());
            this.f42266c.m41102a(this.f42288w.m28250iu());
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        final float[] fArr = {0.0f};
        this.f42266c.m41111vf(new C8825pw.vf() { // from class: com.byazt.ph.i.3
            @Override // com.byazt.p505ln.C8825pw.vf
            /* JADX INFO: renamed from: vf */
            public void mo29568vf(int i) {
                if (i != 2) {
                    return;
                }
                C9474i c9474i = C9474i.this;
                c9474i.f42266c.m41101a(c9474i.m45268jq());
                fArr[0] = 0.0f;
                View viewM36677g = ((AbstractViewOnTouchListenerC8137t) aVar).m36677g();
                if (viewM36677g != null) {
                    viewM36677g.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.byazt.ph.i.3.1
                        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                        public void onWindowFocusChanged(boolean z) {
                            if (z) {
                                C9474i c9474i2 = C9474i.this;
                                c9474i2.f42266c.m41115vf(c9474i2.m45268jq());
                            } else {
                                C9474i c9474i3 = C9474i.this;
                                c9474i3.f42266c.m41101a(c9474i3.m45268jq());
                                fArr[0] = 0.0f;
                            }
                        }
                    });
                }
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(true);
                }
                C9474i.this.m45275vf(c9101qa, aVar, vfVar, 2, false);
            }
        });
        this.f42266c.m41109vf(new C8825pw.a() { // from class: com.byazt.ph.i.4

            /* JADX INFO: renamed from: vf */
            public float f42310vf = 0.0f;

            /* JADX INFO: renamed from: a */
            public float f42302a = 0.0f;

            /* JADX INFO: renamed from: t */
            public float f42309t = 0.0f;

            /* JADX INFO: renamed from: dt */
            public float f42303dt = 0.0f;

            /* JADX INFO: renamed from: i */
            public float f42306i = 0.0f;

            /* JADX INFO: renamed from: w */
            public float f42311w = 0.0f;

            /* JADX INFO: renamed from: mj */
            public long f42308mj = System.currentTimeMillis();

            @Override // com.byazt.p505ln.C8825pw.a
            /* JADX INFO: renamed from: vf */
            public void mo41117vf(float f, float f2, float f3) {
                JSONObject jSONObjectM42687t;
                View viewM36677g;
                boolean z;
                float f4;
                float fCeil;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f42308mj < 100) {
                    return;
                }
                this.f42308mj = jCurrentTimeMillis;
                C9101qa c9101qa2 = c9101qa;
                if (c9101qa2 == null || (jSONObjectM42687t = c9101qa2.m42687t()) == null) {
                    return;
                }
                double dOptDouble = jSONObjectM42687t.optDouble(MUSConstants.ROTATE_Z, -1.0d);
                if (dOptDouble == -1.0d) {
                    return;
                }
                InterfaceC9095jq.a aVar2 = aVar;
                if ((aVar2 instanceof AbstractViewOnTouchListenerC8137t) && (viewM36677g = ((AbstractViewOnTouchListenerC8137t) aVar2).m36677g()) != null && viewM36677g.isShown()) {
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    float fAbs3 = Math.abs(f3);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (atomicBoolean2 != null && atomicBoolean2.get()) {
                        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f) {
                            atomicBoolean.set(false);
                        }
                        this.f42310vf = fAbs;
                        this.f42302a = fAbs2;
                        this.f42309t = fAbs3;
                        this.f42303dt = f;
                        this.f42306i = f2;
                        this.f42311w = f3;
                        return;
                    }
                    float fMax = Math.max(Math.abs(fAbs - this.f42310vf), Math.max(Math.abs(fAbs2 - this.f42302a), Math.abs(fAbs3 - this.f42309t)));
                    int iM28207fx = C9474i.this.f42288w.m28207fx();
                    if (iM28207fx <= 0) {
                        iM28207fx = 50;
                    }
                    if (Math.abs(fAbs - this.f42310vf) == fMax) {
                        f4 = f >= this.f42303dt ? fMax : -fMax;
                        z = true;
                    } else {
                        z = false;
                        f4 = 0.0f;
                    }
                    if (Math.abs(fAbs2 - this.f42302a) == fMax) {
                        f4 = f2 >= this.f42306i ? fMax : -fMax;
                        z = true;
                    }
                    if (Math.abs(fAbs3 - this.f42309t) == fMax) {
                        if (f3 < this.f42311w) {
                            fMax = -fMax;
                        }
                        f4 = fMax;
                    }
                    if (C9474i.this.f42288w.m28338pb() == 0) {
                        fCeil = (float) Math.ceil(((double) (f4 * 180.0f)) / dOptDouble);
                    } else {
                        double degrees = Math.toDegrees(f4);
                        float fCeil2 = (float) Math.ceil(degrees / dOptDouble);
                        if (z && Math.abs(degrees) < iM28207fx - 8) {
                            return;
                        } else {
                            fCeil = z ? -Math.abs(fCeil2) : fCeil2;
                        }
                    }
                    if (Math.abs(fCeil - fArr[0]) < 1.3d) {
                        return;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewM36677g, Key.ROTATION, fArr[0], fCeil);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    objectAnimatorOfFloat.setDuration(100L);
                    objectAnimatorOfFloat.start();
                    fArr[0] = fCeil;
                }
            }
        });
        this.f42266c.m41115vf(m45268jq());
    }

    /* JADX INFO: renamed from: vf */
    private void m45277vf(JSONObject jSONObject) {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt;
        if (jSONObject == null) {
            return;
        }
        String strM33684vf = C7716a.m33684vf(jSONObject.optString("type"), mo45303z());
        String strM33684vf2 = C7716a.m33684vf(jSONObject.optString("nodeId"), mo45303z());
        if (TextUtils.isEmpty(strM33684vf2) || (abstractViewOnTouchListenerC8137t = this.f42284t) == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t).m36670dt(strM33684vf2)) == null) {
            return;
        }
        if (TextUtils.equals(strM33684vf, MessageID.onShow)) {
            abstractViewOnTouchListenerC8137tM36670dt.m36660a(0);
            return;
        }
        if (TextUtils.equals(strM33684vf, "onDismiss")) {
            abstractViewOnTouchListenerC8137tM36670dt.m36660a(8);
        } else if (TextUtils.equals(strM33684vf, "haptic")) {
            m45271t(jSONObject);
        } else if (TextUtils.equals(strM33684vf, "dismissScene")) {
            m45267i(jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45263a(JSONObject jSONObject) {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt;
        if (jSONObject == null) {
            return;
        }
        String strM33684vf = C7716a.m33684vf(jSONObject.optString("type"), mo45303z());
        String strM33684vf2 = C7716a.m33684vf(jSONObject.optString("nodeId"), mo45303z());
        if (TextUtils.isEmpty(strM33684vf2) || (abstractViewOnTouchListenerC8137t = this.f42284t) == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t).m36670dt(strM33684vf2)) == null) {
            return;
        }
        if (TextUtils.equals(strM33684vf, "onDismiss")) {
            abstractViewOnTouchListenerC8137tM36670dt.m36660a(8);
            return;
        }
        if (TextUtils.equals(strM33684vf, MessageID.onShow)) {
            abstractViewOnTouchListenerC8137tM36670dt.m36660a(0);
        } else if (TextUtils.equals(strM33684vf, "haptic")) {
            m45271t(jSONObject);
        } else if (TextUtils.equals(strM33684vf, "dismissScene")) {
            m45267i(jSONObject);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m45264dt(final C9101qa c9101qa, final InterfaceC9095jq.a aVar, final InterfaceC9095jq.vf vfVar) {
        WeakReference<ViewGroup> weakReference = this.f42278lg;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C11140s.m54623vf(this.f42278lg, new InterfaceC10011t() { // from class: com.byazt.ph.i.5
            @Override // com.byazt.sto.InterfaceC10011t
            /* JADX INFO: renamed from: vf */
            public void mo34602vf() {
                WeakReference<ViewGroup> weakReference2 = C9474i.this.f42278lg;
                if (weakReference2 == null || weakReference2.get() == null || !C11140s.m54625vf(C9474i.this.f42278lg.get())) {
                    return;
                }
                C9474i.this.m45275vf(c9101qa, aVar, vfVar, 1, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45275vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar, int i, boolean z) {
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM42688vf;
        int i2;
        String strOptString;
        int iOptInt;
        JSONObject jSONObjectM45185r;
        CharSequence text;
        if (c9101qa == null || (abstractViewOnTouchListenerC8137tM42688vf = c9101qa.m42688vf()) == null) {
            return;
        }
        JSONObject jSONObjectM42687t = c9101qa.m42687t();
        String strM33684vf = C7716a.m33684vf(jSONObjectM42687t.optString("nodeId"), mo45303z());
        String strM33684vf2 = C7716a.m33684vf(jSONObjectM42687t.optString("type"), mo45303z());
        if (m45280a()) {
            HashMap map = new HashMap();
            map.put("ugen_click_event_params", this.f42273h);
            map.put("convert_action_type", Integer.valueOf(i));
            if (C7761vf.m34098vf().m34112vf(c9101qa, this.f42288w, this.f42265a, abstractViewOnTouchListenerC8137tM42688vf, mo45303z(), this.f42276ju, map)) {
                return;
            }
        }
        if (TextUtils.equals(strM33684vf2, "clickEvent")) {
            strOptString = jSONObjectM42687t.optString("subConvertLinkTag");
            iOptInt = jSONObjectM42687t.optInt("dpaPosition", -1);
            i2 = 2;
        } else {
            if (TextUtils.equals(strM33684vf2, "muteVideo")) {
                this.f42281p = jSONObjectM42687t.optString("muteSrc");
                this.f42270e = jSONObjectM42687t.optString("unmuteSrc");
                i2 = 5;
            } else if (TextUtils.equals(strM33684vf2, C7555a.AD_TAG_DISLIKE)) {
                i2 = 3;
            } else if (TextUtils.equals(strM33684vf2, "skip")) {
                i2 = 6;
            } else if (TextUtils.equals(strM33684vf2, "openPolicy")) {
                i2 = 7;
            } else if (TextUtils.equals(strM33684vf2, "openAppPolicy")) {
                i2 = 9;
            } else if (TextUtils.equals(strM33684vf2, "openAppPermission")) {
                i2 = 10;
            } else {
                i2 = 8;
                if (!TextUtils.equals(strM33684vf2, "close")) {
                    if (TextUtils.equals(strM33684vf2, "openAppFunctionDesc")) {
                        i2 = 12;
                    } else if (TextUtils.equals(strM33684vf2, "videoControl") || TextUtils.equals(strM33684vf2, "pauseVideo")) {
                        i2 = 4;
                    } else if (TextUtils.equals(strM33684vf2, "openCommonUrl")) {
                        i2 = 13;
                    } else {
                        if (TextUtils.equals(strM33684vf2, "onDismiss")) {
                            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = c9101qa.m42688vf().m36658a(c9101qa.m42688vf()).m36670dt(strM33684vf);
                            if (abstractViewOnTouchListenerC8137tM36670dt != null) {
                                abstractViewOnTouchListenerC8137tM36670dt.m36660a(8);
                                return;
                            }
                            return;
                        }
                        if (TextUtils.equals(strM33684vf2, MessageID.onShow)) {
                            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt2 = c9101qa.m42688vf().m36658a(c9101qa.m42688vf()).m36670dt(strM33684vf);
                            if (abstractViewOnTouchListenerC8137tM36670dt2 != null) {
                                abstractViewOnTouchListenerC8137tM36670dt2.m36660a(0);
                                return;
                            }
                            return;
                        }
                        if (TextUtils.equals(strM33684vf2, "haptic")) {
                            m45271t(c9101qa.m42687t());
                            return;
                        }
                        if (TextUtils.equals(strM33684vf2, "closeWidget")) {
                            InterfaceC8722mj interfaceC8722mj = this.f42275jq;
                            if (interfaceC8722mj != null) {
                                interfaceC8722mj.mo38864i();
                                return;
                            }
                            return;
                        }
                        if (TextUtils.equals(strM33684vf2, "dismiss")) {
                            abstractViewOnTouchListenerC8137tM42688vf.m36660a(8);
                            return;
                        } else if (TextUtils.equals(strM33684vf2, "renderScene")) {
                            m45265dt(jSONObjectM42687t);
                            return;
                        } else {
                            if (TextUtils.equals(strM33684vf2, "dismissScene")) {
                                m45267i(jSONObjectM42687t);
                                return;
                            }
                            i2 = 0;
                        }
                    }
                }
            }
            strOptString = "";
            iOptInt = -1;
        }
        C7072e.vf vfVarM27808i = new C7072e.vf().m27805dt(this.f42273h.m27862cz()).m27810t(this.f42273h.m27873jq()).m27801a(this.f42273h.m27887tn()).m27814vf(this.f42273h.m27860c()).m27818vf(abstractViewOnTouchListenerC8137tM42688vf.m36693n()).m27803a(this.f42273h.m27876lg()).m27816vf(this.f42273h.m27881qa()).m27809i(strOptString).m27808i(iOptInt);
        JSONObject jSONObject = new JSONObject();
        if (i > 0) {
            try {
                jSONObject.put("convertActionType", i);
            } catch (Throwable unused) {
            }
        }
        View viewM36677g = abstractViewOnTouchListenerC8137tM42688vf.m36677g();
        try {
            if ((viewM36677g instanceof TextView) && (text = ((TextView) viewM36677g).getText()) != null && text.toString().contains("下载")) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused2) {
        }
        try {
            if (this.f42288w != null && this.f42291yz && jSONObjectM42687t.optBoolean("uchain", false)) {
                jSONObject.put("uchain_event_name", strM33684vf2);
            }
        } catch (JSONException unused3) {
        }
        try {
            C9472a c9472a = this.f42279mj;
            if (c9472a != null && (jSONObjectM45185r = c9472a.m45185r()) != null) {
                jSONObject.put("ugen_id", jSONObjectM45185r.optString("ugen_id"));
            }
        } catch (JSONException unused4) {
        }
        try {
            String strM33684vf3 = C7716a.m33684vf(jSONObjectM42687t.optString("webUrl"), mo45303z());
            String strM33684vf4 = C7716a.m33684vf(jSONObjectM42687t.optString("webTitle"), mo45303z());
            jSONObject.put("openCommonWebUrl", strM33684vf3);
            jSONObject.put("openCommonWebTitle", strM33684vf4);
        } catch (JSONException unused5) {
        }
        if (z) {
            try {
                jSONObject.put("isLottieInternalClick", true);
            } catch (JSONException unused6) {
            }
        }
        vfVarM27808i.m27819vf(jSONObject);
        C7072e c7072eM27821vf = vfVarM27808i.m27821vf();
        InterfaceC10661y interfaceC10661y = this.f42272g;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30416vf(viewM36677g, i2, c7072eM27821vf, -1);
        }
        if (aVar == null || c9101qa.m42686dt() == null) {
            return;
        }
        aVar.mo36724vf(c9101qa.m42686dt());
    }

    /* JADX INFO: renamed from: t */
    private void m45271t(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) == null) {
            return;
        }
        C7251t.m29984vf(jSONObjectOptJSONObject, this.f42265a, this.f42288w);
    }

    /* JADX INFO: renamed from: dt */
    private void m45265dt(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) == null) {
            return;
        }
        m45299vf(jSONObjectOptJSONObject.optString("scene"), jSONObjectOptJSONObject.optString("ugen_id"), jSONObjectOptJSONObject.optString("ugen_md5"), jSONObjectOptJSONObject.optString("ugen_url"), jSONObjectOptJSONObject.optString("displayAreaAndroid"), jSONObjectOptJSONObject.optString("render_sequence"));
    }

    /* JADX INFO: renamed from: vf */
    public void m45299vf(String str, String str2, String str3, String str4, String str5, String str6) {
        int i;
        int i2;
        C7097mq c7097mqM40397vf;
        String strM33684vf = C7716a.m33684vf(str, mo45303z());
        String strM33684vf2 = C7716a.m33684vf(str2, mo45303z());
        String strM33684vf3 = C7716a.m33684vf(str3, mo45303z());
        String strM33684vf4 = C7716a.m33684vf(str4, mo45303z());
        try {
            i = Integer.parseInt(C7716a.m33684vf(str5, mo45303z()));
        } catch (Exception unused) {
            i = 0;
        }
        int i3 = i;
        try {
            i2 = Integer.parseInt(C7716a.m33684vf(str6, mo45303z()));
        } catch (Exception unused2) {
            i2 = 2;
        }
        int i4 = i2;
        if (m45278vf(strM33684vf, i3)) {
            AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
            View viewM36677g = abstractViewOnTouchListenerC8137t != null ? abstractViewOnTouchListenerC8137t.m36677g() : null;
            if (viewM36677g == null || this.f42288w == null || (c7097mqM40397vf = C8717dt.m40397vf(strM33684vf2, strM33684vf3, strM33684vf4, i3, i4, 5)) == null || !c7097mqM40397vf.m28607l()) {
                return;
            }
            C8496i c8496i = new C8496i(this.f42288w, this.f42289ww, c7097mqM40397vf);
            this.f42282pw = c8496i;
            c8496i.m38850vf(viewM36677g);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m45267i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) == null) {
            return;
        }
        m45298vf(jSONObjectOptJSONObject.optString("scene"));
    }

    /* JADX INFO: renamed from: vf */
    public void m45298vf(String str) {
        InterfaceC8722mj interfaceC8722mj;
        if (!TextUtils.equals("scene1", C7716a.m33684vf(str, mo45303z())) || (interfaceC8722mj = this.f42275jq) == null) {
            return;
        }
        interfaceC8722mj.mo38864i();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45278vf(String str, int i) {
        return TextUtils.equals("scene1", str) && C8717dt.m40403vf(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m45293vf(InterfaceC8722mj interfaceC8722mj) {
        this.f42275jq = interfaceC8722mj;
    }

    /* JADX INFO: renamed from: ju */
    public void m45287ju() {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("corver_container")) == 0 || abstractViewOnTouchListenerC8137tM36670dt.m36677g() == null) {
            return;
        }
        abstractViewOnTouchListenerC8137tM36670dt.m36677g().setVisibility(0);
    }

    /* JADX INFO: renamed from: h */
    public void m45285h() {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("corver_container")) == 0 || abstractViewOnTouchListenerC8137tM36670dt.m36677g() == null) {
            return;
        }
        abstractViewOnTouchListenerC8137tM36670dt.m36677g().setVisibility(8);
    }

    /* JADX INFO: renamed from: vf */
    public void m45291vf(long j, long j2) {
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f42283qa;
        if (abstractViewOnTouchListenerC8137t instanceof C10293vf) {
            ((C10293vf) abstractViewOnTouchListenerC8137t).m50335vf(j, j2);
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    /* JADX INFO: renamed from: vf */
    public void mo34448vf(CharSequence charSequence, int i, int i2, boolean z) {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("count_down_skip_container");
        if (abstractViewOnTouchListenerC8137tM36670dt != 0 && abstractViewOnTouchListenerC8137tM36670dt.m36677g() != null) {
            abstractViewOnTouchListenerC8137tM36670dt.m36677g().setVisibility(0);
        }
        InterfaceC9095jq.vf vfVarM36670dt = this.f42284t.m36670dt("count_down");
        InterfaceC9095jq.vf vfVarM36670dt2 = this.f42284t.m36670dt("skip");
        if ((vfVarM36670dt instanceof C9834a) && (vfVarM36670dt2 instanceof C9834a)) {
            if (i2 != 0) {
                ((C9834a) vfVarM36670dt).m47247l(((Object) charSequence) + "s ");
                return;
            }
            if (!TextUtils.equals(charSequence, "0") && !z) {
                ((C9834a) vfVarM36670dt).m47247l(((Object) charSequence) + "s ");
                C9834a c9834a = (C9834a) vfVarM36670dt2;
                c9834a.m47247l("| 跳过");
                c9834a.m36677g().setVisibility(0);
                return;
            }
            ((C9834a) vfVarM36670dt).m36677g().setVisibility(8);
            ((C9834a) vfVarM36670dt2).m47247l("跳过");
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    public void setSoundMute(boolean z) {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null || (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("mute_image")) == 0) {
            return;
        }
        if (z) {
            if (!TextUtils.isEmpty(this.f42281p)) {
                ((C7767a) abstractViewOnTouchListenerC8137tM36670dt).m34214l(this.f42281p);
            }
        } else if (!TextUtils.isEmpty(this.f42270e)) {
            ((C7767a) abstractViewOnTouchListenerC8137tM36670dt).m34214l(this.f42270e);
        }
        abstractViewOnTouchListenerC8137tM36670dt.mo27545a();
    }

    @Override // com.byazt.p537nb.InterfaceC9087c
    /* JADX INFO: renamed from: vf */
    public void mo42602vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                return;
            }
            this.f42273h.m27883t(motionEvent.getRawX());
            this.f42273h.m27863dt(motionEvent.getRawY());
            this.f42273h.m27856a(System.currentTimeMillis());
            return;
        }
        this.f42273h.m27872i((int) motionEvent.getRawX());
        this.f42273h.m27898w((int) motionEvent.getRawY());
        this.f42273h.m27889vf(motionEvent.getRawX());
        this.f42273h.m27854a(motionEvent.getRawY());
        this.f42273h.m27891vf(System.currentTimeMillis());
        this.f42273h.m27855a(motionEvent.getToolType(0));
        this.f42273h.m27884t(motionEvent.getDeviceId());
        this.f42273h.m27864dt(motionEvent.getSource());
    }

    /* JADX INFO: renamed from: vf */
    public void m45296vf(InterfaceC9106y interfaceC9106y) {
        this.f42277l.add(interfaceC9106y);
    }

    /* JADX INFO: renamed from: lg */
    public void m45289lg() {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        this.f42285td.m36982vf(abstractViewOnTouchListenerC8137t);
    }

    /* JADX INFO: renamed from: qa */
    public void m45290qa() {
        this.f42285td.m36980vf();
    }

    /* JADX INFO: renamed from: cz */
    public void m45281cz() {
        this.f42285td.m36980vf();
    }
}
