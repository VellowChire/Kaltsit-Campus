package com.byazt.bxq;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.cpd.InterfaceC7410a;
import com.byazt.cpd.InterfaceC7411vf;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p357ew.C7716a;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8312ot;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p537nb.InterfaceC9105w;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11087g;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.kuaishou.weapon.p887p0.C13009t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bxq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 587, 16})
public class C7305vf extends C7304a {

    /* JADX INFO: renamed from: fy */
    public View f30769fy;

    /* JADX INFO: renamed from: gm */
    public boolean f30770gm;

    public C7305vf(Context context) {
        super(context);
        this.f30770gm = false;
    }

    @Override // com.byazt.bxq.C7304a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj */
    public UgenLottieView mo29260vf() {
        LottieAnimationView.InterfaceC8295a interfaceC8295a = new LottieAnimationView.InterfaceC8295a() { // from class: com.byazt.bxq.vf.1
            @Override // com.byazt.p433if.LottieAnimationView.InterfaceC8295a
            /* JADX INFO: renamed from: vf */
            public void mo30646vf(String str, JSONArray jSONArray) {
                C9101qa c9101qa = new C9101qa();
                c9101qa.m42689vf(1);
                c9101qa.m42690vf(C7305vf.this);
                if (jSONArray != null && jSONArray.length() > 0) {
                    C7305vf.this.m30637vf(c9101qa, jSONArray);
                }
                if (C7305vf.this.f35324wh == null || TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lottieEvent", true);
                    jSONObject.put("uttieUrl", ((C7304a) C7305vf.this).f30758vf);
                    if (TextUtils.equals("CSJCLOSE", str)) {
                        jSONObject.put("type", "close");
                    } else if (TextUtils.equals("clickEvent", str)) {
                        jSONObject.put("type", "clickEvent");
                    }
                    c9101qa.m42692vf(jSONObject);
                    InterfaceC9095jq interfaceC9095jq = C7305vf.this.f35324wh;
                    C7305vf c7305vf = C7305vf.this;
                    interfaceC9095jq.mo27537vf(c9101qa, c7305vf, c7305vf);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
        UgenLottieView ugenLottieViewMo29260vf = super.mo29260vf();
        ugenLottieViewMo29260vf.setTextDelegate(new C8300c(ugenLottieViewMo29260vf) { // from class: com.byazt.bxq.vf.2
            @Override // com.byazt.p433if.C8300c
            /* JADX INFO: renamed from: vf */
            public String mo30647vf(String str) {
                return C7716a.m33684vf(str, C7305vf.this.f35242dt);
            }
        });
        ugenLottieViewMo29260vf.setViewDelegate(new C8312ot() { // from class: com.byazt.bxq.vf.3
            @Override // com.byazt.p433if.C8312ot
            /* JADX INFO: renamed from: vf */
            public View mo30648vf(String str, Map<String, Object> map) {
                if (!"view:".equals(str) || map == null || map.isEmpty()) {
                    return null;
                }
                if (!C7305vf.this.f30770gm) {
                    C7305vf.this.f30770gm = true;
                    C7305vf.this.m30638vf(map);
                }
                return C7305vf.this.f30769fy;
            }
        });
        ugenLottieViewMo29260vf.setLottieClicklistener(interfaceC8295a);
        ugenLottieViewMo29260vf.setLottieAnimListener(new LottieAnimationView.InterfaceC8298vf() { // from class: com.byazt.bxq.vf.4
            @Override // com.byazt.p433if.LottieAnimationView.InterfaceC8298vf
            /* JADX INFO: renamed from: vf */
            public void mo30650vf(Map<String, Object> map) {
                C7305vf.this.m30639vf(map, 19);
            }

            @Override // com.byazt.p433if.LottieAnimationView.InterfaceC8298vf
            /* JADX INFO: renamed from: a */
            public void mo30649a(Map<String, Object> map) {
                C7305vf.this.m30639vf(map, 20);
            }
        });
        ugenLottieViewMo29260vf.setEventMonitorProxy(new vf(this, interfaceC8295a));
        return ugenLottieViewMo29260vf;
    }

    @Override // com.byazt.bxq.C7304a
    /* JADX INFO: renamed from: y */
    public void mo30618y() {
        T t = this.f35261i;
        if (t == 0 || ((UgenLottieView) t).getVisibility() != 0) {
            return;
        }
        ((UgenLottieView) this.f35261i).setImageAssetDelegate(new AnonymousClass5());
        m30613au();
        ((UgenLottieView) this.f35261i).m37932vf();
        m30643xp();
    }

    /* JADX INFO: renamed from: com.byazt.bxq.vf$5, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 587, 43})
    public class AnonymousClass5 implements InterfaceC8302dt {
        public AnonymousClass5() {
        }

        @Override // com.byazt.p433if.InterfaceC8302dt
        /* JADX INFO: renamed from: vf */
        public Bitmap mo30619vf(final C8304g c8304g) {
            final String strM33684vf;
            if (c8304g == null) {
                return null;
            }
            String strM37954h = c8304g.m37954h();
            String strM37956ju = c8304g.m37956ju();
            String strM37951dt = c8304g.m37951dt();
            if (!TextUtils.isEmpty(strM37951dt) && strM37951dt.startsWith("${") && "image:".equals(strM37954h)) {
                strM33684vf = C7716a.m33684vf(strM37951dt, C7305vf.this.f35242dt);
            } else if (!TextUtils.isEmpty(strM37954h) && TextUtils.isEmpty(strM37956ju)) {
                strM33684vf = C7716a.m33684vf(strM37954h, C7305vf.this.f35242dt);
            } else if (!TextUtils.isEmpty(strM37956ju) && TextUtils.isEmpty(strM37954h)) {
                strM33684vf = C7716a.m33684vf(strM37956ju, C7305vf.this.f35242dt);
            } else if (TextUtils.isEmpty(strM37956ju) || TextUtils.isEmpty(strM37954h)) {
                strM33684vf = null;
            } else {
                strM33684vf = C7716a.m33684vf(strM37954h, C7305vf.this.f35242dt) + C7716a.m33684vf(strM37956ju, C7305vf.this.f35242dt);
            }
            if (TextUtils.isEmpty(strM33684vf)) {
                return null;
            }
            Bitmap bitmap = ((C7304a) C7305vf.this).f30750fk.get(strM33684vf);
            if (bitmap != null) {
                return bitmap;
            }
            Integer num = ((C7304a) C7305vf.this).f30755st.get(strM33684vf);
            if (num == null || num.intValue() == 2) {
                ((C7304a) C7305vf.this).f30755st.put(strM33684vf, 1);
            } else if (num.intValue() == 1) {
                return null;
            }
            ((UgenLottieView) C7305vf.this.f35261i).m37936vf(strM33684vf, new InterfaceC7740g() { // from class: com.byazt.bxq.vf.5.1
                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30621vf(Bitmap bitmap2) {
                    C7305vf.this.m30617vf(c8304g, strM33684vf, bitmap2);
                }

                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30620vf() {
                    C7247i.m29957vf().m29959a().mo29972vf(C7305vf.this.f35252g, strM33684vf, new InterfaceC7249vf.vf() { // from class: com.byazt.bxq.vf.5.1.1
                        @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo27550vf(Bitmap bitmap2) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C7305vf.this.m30617vf(c8304g, strM33684vf, bitmap2);
                        }
                    });
                }
            });
            return ((C7304a) C7305vf.this).f30750fk.get(strM33684vf);
        }
    }

    /* JADX INFO: renamed from: xp */
    private void m30643xp() {
        C9101qa c9101qa = new C9101qa();
        c9101qa.m42689vf(21);
        c9101qa.m42690vf(this);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            jSONObject.put("uttieUrl", ((C7304a) this).f30758vf);
            c9101qa.m42692vf(jSONObject);
            this.f35324wh.mo27537vf(c9101qa, this, this);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30639vf(Map<String, Object> map, int i) {
        C9101qa c9101qa = new C9101qa();
        c9101qa.m42689vf(i);
        c9101qa.m42690vf(this);
        if (map != null) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                m30637vf(c9101qa, (JSONArray) obj);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            if (map != null) {
                Object obj2 = map.get("duration");
                if (obj2 instanceof Long) {
                    jSONObject.put("duration", obj2);
                    jSONObject.put("uttieUrl", ((C7304a) this).f30758vf);
                }
                Object obj3 = map.get(C13009t.f54753n);
                if (obj3 instanceof String) {
                    jSONObject.put("type", obj3);
                }
            }
            c9101qa.m42692vf(jSONObject);
            this.f35324wh.mo27537vf(c9101qa, this, this);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(m36693n());
        arrayList.add(i == 19 ? "start" : "complete");
        m30636vf(m36658a((AbstractViewOnTouchListenerC8137t) this), "Lottie://state", arrayList.toArray());
    }

    /* JADX INFO: renamed from: vf */
    private void m30636vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, Object... objArr) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        abstractViewOnTouchListenerC8137t.m36729vf(str, objArr);
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m30636vf(it.next(), str, objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30637vf(C9101qa c9101qa, JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("vid");
                    if (!TextUtils.isEmpty(strOptString)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt(LiveConfigKey.HIGH, 0);
                        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM30630vf = m30630vf(c9101qa.m42688vf(), strOptString);
                        if (abstractViewOnTouchListenerC8137tM30630vf != null) {
                            abstractViewOnTouchListenerC8137tM30630vf.m36660a(iOptInt == 0 ? 0 : 8);
                            View viewM36677g = abstractViewOnTouchListenerC8137tM30630vf.m36677g();
                            if (viewM36677g instanceof UgenLottieView) {
                                UgenLottieView ugenLottieView = (UgenLottieView) viewM36677g;
                                if (iOptInt == 0) {
                                    ugenLottieView.m37932vf();
                                    m30643xp();
                                } else {
                                    ugenLottieView.m37940w();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private AbstractViewOnTouchListenerC8137t m30630vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return null;
        }
        while (abstractViewOnTouchListenerC8137t.m36679gn() != null) {
            abstractViewOnTouchListenerC8137t = abstractViewOnTouchListenerC8137t.m36679gn();
        }
        return abstractViewOnTouchListenerC8137t.m36670dt(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30638vf(Map<String, Object> map) {
        Object obj = map.get("ugen_url");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("ugen_md5");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("ugen_v");
        final String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("ugen_w");
        final int iIntValue = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
        Object obj5 = map.get("ugen_h");
        final int iIntValue2 = obj5 instanceof Integer ? ((Integer) obj5).intValue() : 0;
        if (iIntValue <= 0 || iIntValue2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        C9488fo.m45374vf(str, str2, new InterfaceC9492t() { // from class: com.byazt.bxq.vf.6
            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30651vf() {
            }

            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30652vf(String str4) {
                try {
                    C7305vf.this.m30640vf(new JSONObject(str4), iIntValue, iIntValue2, str3);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30640vf(JSONObject jSONObject, int i, int i2, String str) {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42663vf;
        C9098lg c9098lg = new C9098lg(this.f35222a);
        if (str.startsWith("2")) {
            abstractViewOnTouchListenerC8137tM42663vf = c9098lg.m42662vf(jSONObject);
            c9098lg.m42657a(this.f35242dt);
        } else {
            abstractViewOnTouchListenerC8137tM42663vf = str.startsWith("3") ? c9098lg.m42663vf(jSONObject, this.f35242dt, (JSONObject) null) : null;
        }
        if (abstractViewOnTouchListenerC8137tM42663vf != null) {
            this.f30769fy = abstractViewOnTouchListenerC8137tM42663vf.m36677g();
        }
    }

    /* JADX INFO: renamed from: com.byazt.bxq.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 587, 303})
    public static class vf implements InterfaceC7410a {

        /* JADX INFO: renamed from: a */
        public final LottieAnimationView.InterfaceC8295a f30784a;

        /* JADX INFO: renamed from: dt */
        public int f30785dt;

        /* JADX INFO: renamed from: i */
        public int f30786i;

        /* JADX INFO: renamed from: t */
        public final Map<String, C11087g> f30787t = new ConcurrentHashMap();

        /* JADX INFO: renamed from: vf */
        public final WeakReference<AbstractViewOnTouchListenerC8137t> f30788vf;

        public vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, LottieAnimationView.InterfaceC8295a interfaceC8295a) {
            this.f30788vf = new WeakReference<>(abstractViewOnTouchListenerC8137t);
            this.f30784a = interfaceC8295a;
        }

        @Override // com.byazt.cpd.InterfaceC7410a
        /* JADX INFO: renamed from: vf */
        public void mo30653vf(MotionEvent motionEvent, String str, C8304g c8304g, String str2, JSONArray jSONArray, int i, String str3, final InterfaceC7411vf interfaceC7411vf, boolean z) {
            if (motionEvent == null || c8304g == null) {
                return;
            }
            String strM37959mj = c8304g.m37959mj();
            JSONArray jSONArrayM37953g = c8304g.m37953g();
            if (str == null) {
                jSONArray = jSONArrayM37953g;
            } else {
                if (!TextUtils.isEmpty(strM37959mj) || str.contains("CSJNO")) {
                    str2 = strM37959mj;
                }
                if ((jSONArrayM37953g == null || jSONArrayM37953g.length() <= 0) && !str.contains("CSJLELNO")) {
                    strM37959mj = str2;
                } else {
                    strM37959mj = str2;
                    jSONArray = jSONArrayM37953g;
                }
            }
            if (!TextUtils.isEmpty(c8304g.m37960qa())) {
                str3 = c8304g.m37960qa();
            }
            if (!TextUtils.isEmpty(str3)) {
                C11087g c11087gM54100vf = this.f30787t.get(str);
                if (c11087gM54100vf == null) {
                    c11087gM54100vf = C11087g.m54100vf(this.f30788vf.get(), str3);
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f30788vf.get();
                    if (abstractViewOnTouchListenerC8137t != null) {
                        c11087gM54100vf.m54114vf(abstractViewOnTouchListenerC8137t.m36665b());
                        c11087gM54100vf.m54115vf(abstractViewOnTouchListenerC8137t.m36694o());
                    }
                    c11087gM54100vf.m54113vf(new InterfaceC9105w() { // from class: com.byazt.bxq.vf.vf.1
                        @Override // com.byazt.p537nb.InterfaceC9105w
                        /* JADX INFO: renamed from: vf */
                        public void mo29944vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2, String str4, List<C11095w.vf> list) {
                            InterfaceC7411vf interfaceC7411vf2 = interfaceC7411vf;
                            if (interfaceC7411vf2 != null) {
                                interfaceC7411vf2.mo31193vf();
                            }
                        }
                    });
                    this.f30787t.put(str, c11087gM54100vf);
                }
                if (c11087gM54100vf.m54110vf() != null) {
                    c11087gM54100vf.m54110vf().mo45224vf("lastEventInView", Boolean.valueOf(z));
                }
                c11087gM54100vf.m54119vf(motionEvent);
                return;
            }
            if (motionEvent.getAction() == 0) {
                this.f30785dt = (int) motionEvent.getX();
                this.f30786i = (int) motionEvent.getY();
            }
            if (motionEvent.getAction() == 1) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int iAbs = Math.abs(this.f30785dt - x);
                int iAbs2 = Math.abs(this.f30786i - y);
                float f = (int) (i * Resources.getSystem().getDisplayMetrics().density);
                if ((iAbs * iAbs) + (iAbs2 * iAbs2) <= f * f) {
                    if (!TextUtils.isEmpty(strM37959mj) || (jSONArray != null && jSONArray.length() > 0)) {
                        this.f30784a.mo30646vf(strM37959mj, jSONArray);
                    }
                    if (interfaceC7411vf != null) {
                        interfaceC7411vf.mo31193vf();
                    }
                }
            }
        }
    }
}
