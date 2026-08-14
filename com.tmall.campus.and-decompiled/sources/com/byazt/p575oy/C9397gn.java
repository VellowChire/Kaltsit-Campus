package com.byazt.p575oy;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.bfq.InterfaceC7191a;
import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.bfq.InterfaceC7193i;
import com.byazt.bfq.InterfaceC7194mj;
import com.byazt.bfq.InterfaceC7195t;
import com.byazt.bfq.InterfaceC7196vf;
import com.byazt.bfq.InterfaceC7197w;
import com.byazt.ckr.C7388vf;
import com.byazt.ckr.InterfaceC7384a;
import com.byazt.egh.InterfaceC7631vf;
import com.byazt.lgj.C8791a;
import com.byazt.lra.C8853a;
import com.byazt.lra.C8857vf;
import com.byazt.lra.InterfaceC8854dt;
import com.byazt.lra.InterfaceC8855i;
import com.byazt.lra.InterfaceC8856t;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7075fj;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7078gn;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7120wh;
import com.byazt.p271az.C7123xj;
import com.byazt.p278bf.C7178y;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.C7831l;
import com.byazt.p370fm.InterfaceC7837qa;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p399gv.C8075y;
import com.byazt.p405hc.InterfaceC8110vf;
import com.byazt.p419hr.C8154vf;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.InterfaceC8222l;
import com.byazt.p468js.C8567dt;
import com.byazt.p480kh.C8615w;
import com.byazt.p491kv.InterfaceC8719g;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8814h;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p582pf.C9455vf;
import com.byazt.p587pl.InterfaceC9486a;
import com.byazt.p595pw.C9528a;
import com.byazt.p615qt.InterfaceC9663a;
import com.byazt.p619qz.C9682a;
import com.byazt.p619qz.C9683dt;
import com.byazt.p619qz.C9684i;
import com.byazt.p619qz.C9685t;
import com.byazt.p619qz.C9686vf;
import com.byazt.p619qz.C9687w;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p658so.C9957vf;
import com.byazt.p662ss.InterfaceC10000a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p683tr.C10150vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p703uo.C10247mj;
import com.byazt.p752ws.C10505a;
import com.byazt.p752ws.C10506ab;
import com.byazt.p752ws.C10507bp;
import com.byazt.p752ws.C10508c;
import com.byazt.p752ws.C10509cp;
import com.byazt.p752ws.C10510cz;
import com.byazt.p752ws.C10511dt;
import com.byazt.p752ws.C10512e;
import com.byazt.p752ws.C10513f;
import com.byazt.p752ws.C10514fj;
import com.byazt.p752ws.C10515fo;
import com.byazt.p752ws.C10516g;
import com.byazt.p752ws.C10517gn;
import com.byazt.p752ws.C10518h;
import com.byazt.p752ws.C10519i;
import com.byazt.p752ws.C10520jq;
import com.byazt.p752ws.C10521ju;
import com.byazt.p752ws.C10522k;
import com.byazt.p752ws.C10523l;
import com.byazt.p752ws.C10524lg;
import com.byazt.p752ws.C10525m;
import com.byazt.p752ws.C10526mg;
import com.byazt.p752ws.C10527mj;
import com.byazt.p752ws.C10528mp;
import com.byazt.p752ws.C10529n;
import com.byazt.p752ws.C10530oi;
import com.byazt.p752ws.C10531ot;
import com.byazt.p752ws.C10532p;
import com.byazt.p752ws.C10533po;
import com.byazt.p752ws.C10534pw;
import com.byazt.p752ws.C10535qa;
import com.byazt.p752ws.C10536r;
import com.byazt.p752ws.C10537s;
import com.byazt.p752ws.C10538sh;
import com.byazt.p752ws.C10539t;
import com.byazt.p752ws.C10540td;
import com.byazt.p752ws.C10541tn;
import com.byazt.p752ws.C10542vf;
import com.byazt.p752ws.C10543w;
import com.byazt.p752ws.C10544ww;
import com.byazt.p752ws.C10545xj;
import com.byazt.p752ws.C10546y;
import com.byazt.p752ws.C10547yq;
import com.byazt.p752ws.C10548yz;
import com.byazt.p752ws.C10549z;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.byazt.sto.C10012vf;
import com.byazt.xyy.InterfaceC10866vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.ubixnow.ooooo.oO00OOOo;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.xstate.util.XStateConstants;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 1750})
public class C9397gn implements InterfaceC9663a, InterfaceC9804fj.vf, InterfaceC8856t {

    /* JADX INFO: renamed from: t */
    public static final Map<String, Boolean> f41752t;

    /* JADX INFO: renamed from: u */
    public static volatile boolean f41753u;

    /* JADX INFO: renamed from: b */
    public WeakReference<InterfaceC7837qa> f41757b;

    /* JADX INFO: renamed from: c */
    public JSONObject f41759c;

    /* JADX INFO: renamed from: cp */
    public WeakReference<InterfaceC7196vf> f41760cp;

    /* JADX INFO: renamed from: dd */
    public AtomicBoolean f41762dd;

    /* JADX INFO: renamed from: dg */
    public WeakReference<InterfaceC7197w> f41763dg;

    /* JADX INFO: renamed from: dt */
    public WeakReference<SSWebView> f41764dt;

    /* JADX INFO: renamed from: e */
    public WeakReference<InterfaceC8110vf> f41765e;

    /* JADX INFO: renamed from: em */
    public JSONObject f41766em;

    /* JADX INFO: renamed from: fj */
    public String f41768fj;

    /* JADX INFO: renamed from: fo */
    public String f41769fo;

    /* JADX INFO: renamed from: g */
    public WeakReference<View> f41770g;

    /* JADX INFO: renamed from: gn */
    public HashMap<String, C9396g> f41771gn;

    /* JADX INFO: renamed from: h */
    public String f41772h;

    /* JADX INFO: renamed from: if */
    public List<JSONObject> f41774if;

    /* JADX INFO: renamed from: jq */
    public SoftReference<InterfaceC10662z> f41775jq;

    /* JADX INFO: renamed from: jr */
    public WeakReference<InterfaceC10000a> f41776jr;

    /* JADX INFO: renamed from: ju */
    public C7088k f41777ju;

    /* JADX INFO: renamed from: l */
    public String f41779l;

    /* JADX INFO: renamed from: m */
    public boolean f41781m;

    /* JADX INFO: renamed from: mg */
    public List<C7088k> f41782mg;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8854dt f41783mj;

    /* JADX INFO: renamed from: mp */
    public boolean f41784mp;

    /* JADX INFO: renamed from: o */
    public WeakReference<InterfaceC8719g> f41786o;

    /* JADX INFO: renamed from: ot */
    public WeakReference<InterfaceC8855i> f41788ot;

    /* JADX INFO: renamed from: p */
    public WeakReference<InterfaceC7193i> f41789p;

    /* JADX INFO: renamed from: po */
    public InterfaceC10866vf f41790po;

    /* JADX INFO: renamed from: pw */
    public JSONObject f41791pw;

    /* JADX INFO: renamed from: s */
    public InterfaceC7631vf f41794s;

    /* JADX INFO: renamed from: sh */
    public C10247mj.vf f41795sh;

    /* JADX INFO: renamed from: td */
    public WeakReference<InterfaceC7195t> f41797td;

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> f41799vf;

    /* JADX INFO: renamed from: w */
    public final WeakReference<Context> f41800w;

    /* JADX INFO: renamed from: ww */
    public WeakReference<InterfaceC7191a> f41801ww;

    /* JADX INFO: renamed from: xj */
    public C8213cz f41802xj;

    /* JADX INFO: renamed from: y */
    public String f41804y;

    /* JADX INFO: renamed from: yq */
    public InterfaceC9486a f41805yq;

    /* JADX INFO: renamed from: yz */
    public WeakReference<InterfaceC7194mj> f41806yz;

    /* JADX INFO: renamed from: z */
    public int f41807z;

    /* JADX INFO: renamed from: a */
    public boolean f41754a = false;

    /* JADX INFO: renamed from: lg */
    public boolean f41780lg = false;

    /* JADX INFO: renamed from: qa */
    public boolean f41792qa = true;

    /* JADX INFO: renamed from: cz */
    public boolean f41761cz = true;

    /* JADX INFO: renamed from: tn */
    public final C7831l f41798tn = new C7831l();

    /* JADX INFO: renamed from: n */
    public boolean f41785n = false;

    /* JADX INFO: renamed from: r */
    public boolean f41793r = false;

    /* JADX INFO: renamed from: ab */
    public boolean f41755ab = false;

    /* JADX INFO: renamed from: f */
    public boolean f41767f = false;

    /* JADX INFO: renamed from: k */
    public boolean f41778k = false;

    /* JADX INFO: renamed from: bp */
    public boolean f41758bp = false;

    /* JADX INFO: renamed from: oi */
    public boolean f41787oi = false;

    /* JADX INFO: renamed from: au */
    public byte f41756au = -1;

    /* JADX INFO: renamed from: xp */
    public final AtomicBoolean f41803xp = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tc */
    public final Map<String, InterfaceC8941t> f41796tc = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public HandlerC8813gn f41773i = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: com.byazt.oy.gn$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 734})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f41831a;

        /* JADX INFO: renamed from: dt */
        public JSONObject f41832dt;

        /* JADX INFO: renamed from: i */
        public int f41833i;

        /* JADX INFO: renamed from: t */
        public String f41834t;

        /* JADX INFO: renamed from: vf */
        public String f41835vf;
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void adAnalysisData(String str) {
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f41752t = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
        f41753u = false;
    }

    public C9397gn(Context context) {
        this.f41800w = new WeakReference<>(context);
        C11136po.m54577w();
    }

    public Context getContext() {
        return this.f41800w.get();
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m44507vf(List<C7088k> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).m28288ll());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44595vf(String str) {
        this.f41768fj = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44598vf(boolean z) {
        this.f41778k = z;
        return this;
    }

    /* JADX INFO: renamed from: ab */
    private boolean m44480ab() {
        return C9420y.m44864qa().m44877bp();
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44592vf(SSWebView sSWebView) {
        C8826qa.m41125dt("webviewpool", "===useJsb2 webView hashCode:" + sSWebView.hashCode());
        C8213cz c8213czM37299a = C8213cz.m37274vf(sSWebView).m37304vf(new C10150vf()).m37305vf("ToutiaoJSBridge").m37303vf(new InterfaceC8222l() { // from class: com.byazt.oy.gn.1
            @Override // com.byazt.p429ia.InterfaceC8222l
            /* JADX INFO: renamed from: vf */
            public <T> T mo37313vf(String str, Type type) {
                return null;
            }

            @Override // com.byazt.p429ia.InterfaceC8222l
            /* JADX INFO: renamed from: vf */
            public <T> String mo37314vf(T t) {
                return null;
            }
        }).m37306vf(m44480ab()).m37300a(true).m37302vf().m37299a();
        this.f41802xj = c8213czM37299a;
        C10534pw.m51469vf(c8213czM37299a, this);
        C10543w.m51486vf(this.f41802xj, this);
        C10546y.m51493vf(this.f41802xj, this, this.f41777ju);
        C10535qa.m51471vf(this.f41802xj);
        C10517gn.m51447vf(this.f41802xj, sSWebView);
        C10516g.m51446vf(this.f41802xj, this);
        C10521ju.m51451vf(this.f41802xj, this);
        C10507bp.m51430vf(this.f41802xj, this);
        C9683dt.m46232vf(this.f41802xj, this);
        C10532p.m51467vf(this.f41802xj, this);
        C10508c.m51431vf(this.f41802xj, this);
        C9685t.m46234vf(this.f41802xj, this);
        C9686vf.m46235vf(this.f41802xj, this);
        C9684i.m46233vf(this.f41802xj, this);
        C9687w.m46236vf(this.f41802xj, this);
        C9682a.m46230vf(this.f41802xj, this);
        m44498mp();
        C10539t.m51481vf(this.f41802xj, this.f41764dt.get(), this.f41804y);
        C10536r.m51473vf(this.f41802xj, this.f41764dt.get(), this.f41804y);
        C10505a.m51427vf(this.f41802xj, this.f41764dt.get(), this.f41804y);
        C10529n.m51461vf(this.f41802xj, this.f41764dt.get(), this.f41804y);
        C10527mj.m51459vf(this.f41802xj, this);
        C10512e.m51437vf(this.f41802xj, this);
        C10522k.m51453vf(this.f41802xj, this);
        C10520jq.m51450vf(this.f41802xj, this);
        C10510cz.m51433vf(this.f41802xj, this.f41777ju);
        C10540td.m51483vf(this.f41802xj, this.f41800w.get(), this.f41777ju);
        C10523l.m51454vf(this.f41802xj, this.f41777ju, this.f41774if);
        C10525m.m51457vf(this.f41802xj, this);
        C10526mg.m51458vf(this.f41802xj, this, this.f41776jr);
        C10514fj.m51444vf(this.f41802xj, this, this.f41776jr);
        C10547yq.m51497vf(this.f41802xj, sSWebView, this);
        C10549z.m51499vf(this.f41802xj, this.f41777ju, this);
        C10524lg.m51456vf(this.f41802xj, this.f41777ju, this);
        C10538sh.m51478vf(this.f41802xj, this.f41795sh);
        C10530oi.m51463vf(this.f41802xj, this);
        C10537s.m51475vf(this.f41802xj, this.f41805yq);
        C10545xj.m51489vf(this.f41802xj, this, this.f41777ju);
        C10518h.m51448vf(this.f41802xj, this.f41759c);
        C10515fo.m51445vf(this.f41802xj, this.f41777ju, this);
        C10542vf.m51485vf(this.f41802xj, this.f41800w.get());
        C10528mp.m51460vf(this.f41802xj, this.f41777ju);
        C10511dt.m51434vf(this.f41802xj, this);
        C10548yz.m51498vf(this.f41802xj, this);
        C10509cp.m51432vf(this.f41802xj, this, this.f41800w.get(), this.f41777ju);
        C10519i.m51449vf(this.f41802xj);
        C10531ot.m51465vf(this.f41802xj);
        C10544ww.m51487vf(this.f41802xj, this, this.f41777ju);
        C10513f.m51443vf(this.f41802xj, this);
        C10541tn.m51484vf(this.f41802xj, this.f41777ju);
        C10533po.m51468vf(this.f41802xj, this.f41777ju);
        C10506ab.m51429vf(this.f41802xj, this.f41777ju);
        return this;
    }

    /* JADX INFO: renamed from: mp */
    private void m44498mp() {
        C7088k c7088k;
        WeakReference<SSWebView> weakReference = this.f41764dt;
        if (weakReference == null || weakReference.get() == null || (c7088k = this.f41777ju) == null) {
            return;
        }
        int iM28193fb = c7088k.m28193fb();
        int iM28147cf = this.f41777ju.m28147cf();
        int iM28207fx = this.f41777ju.m28207fx();
        int iM28137bh = this.f41777ju.m28137bh();
        int iM28338pb = this.f41777ju.m28338pb();
        JSONObject jSONObjectM28508xn = this.f41777ju.m28508xn();
        JSONObject jSONObjectM28130am = this.f41777ju.m28130am();
        JSONObject jSONObjectM28250iu = this.f41777ju.m28250iu();
        this.f41764dt.get().setShakeValue(iM28193fb);
        this.f41764dt.get().setDeepShakeValue(iM28147cf);
        this.f41764dt.get().setWriggleValue(iM28207fx);
        this.f41764dt.get().setTwistConfig(jSONObjectM28508xn);
        this.f41764dt.get().setShakeInteractConf(jSONObjectM28130am);
        this.f41764dt.get().setTwistInteractConf(jSONObjectM28250iu);
        this.f41764dt.get().setCalculationMethod(iM28137bh);
        this.f41764dt.get().setCalculationTwistMethod(iM28338pb);
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m44600vf() {
        WeakReference<InterfaceC8719g> weakReference = this.f41786o;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f41786o.get().getContainerInfo();
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m44521a() {
        WeakReference<InterfaceC8719g> weakReference = this.f41786o;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f41786o.get().getCreativeVideoViewInfo();
    }

    /* JADX INFO: renamed from: vf */
    public void m44610vf(SSWebView.InterfaceC8859a interfaceC8859a) {
        WeakReference<SSWebView> weakReference = this.f41764dt;
        if (weakReference == null || weakReference.get() == null || interfaceC8859a == null) {
            return;
        }
        this.f41764dt.get().setOnShakeListener(interfaceC8859a);
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44587vf(InterfaceC7837qa interfaceC7837qa) {
        this.f41757b = new WeakReference<>(interfaceC7837qa);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44593vf(InterfaceC10000a interfaceC10000a) {
        this.f41776jr = new WeakReference<>(interfaceC10000a);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44590vf(InterfaceC8719g interfaceC8719g) {
        this.f41786o = new WeakReference<>(interfaceC8719g);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC8719g m44569t() {
        WeakReference<InterfaceC8719g> weakReference = this.f41786o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m44532dt() {
        WeakReference<SSWebView> weakReference = this.f41764dt;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        return this.f41764dt.get().m41253N_();
    }

    /* JADX INFO: renamed from: a */
    public static void m44479a(boolean z) {
        f41753u = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m44605vf(int i) {
        if (f41753u) {
            C8826qa.m41121a("TTAndroidObject", "blocked Twist");
            return;
        }
        if (i != 1) {
            if (i == 2) {
                mo41240a("twist_callback", (JSONObject) null);
            }
        } else {
            if (this.f41777ju != null && m44532dt()) {
                C8615w.f38228dt = true;
            }
            mo41240a("wobble_callback", (JSONObject) null);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m44576t(boolean z) {
        this.f41784mp = z;
        this.f41767f = z;
    }

    /* JADX INFO: renamed from: dt */
    public void m44531dt(boolean z) {
        this.f41781m = z;
    }

    /* JADX INFO: renamed from: i */
    public int m44544i(boolean z) {
        if (!this.f41767f && C7123xj.m28998vf(this.f41777ju) != 0 && z) {
            return 2;
        }
        if (this.f41784mp) {
            return 1;
        }
        return this.f41781m ? C7123xj.m28998vf(this.f41777ju) == 2 ? 2 : 1 : C7123xj.m28998vf(this.f41777ju) == 0 ? 1 : 2;
    }

    /* JADX INFO: renamed from: i */
    public void m44546i() {
        C8213cz c8213cz = this.f41802xj;
        if (c8213cz == null) {
            return;
        }
        c8213cz.m37279vf();
        this.f41802xj = null;
    }

    /* JADX INFO: renamed from: w */
    public C8213cz m44619w() {
        return this.f41802xj;
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC9139dt m44488f() {
        WeakReference<SSWebView> weakReference = this.f41764dt;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C9397gn m44518a(SSWebView sSWebView) {
        this.f41764dt = new WeakReference<>(sSWebView);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44586vf(InterfaceC7631vf interfaceC7631vf) {
        this.f41794s = interfaceC7631vf;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C9397gn m44620w(boolean z) {
        this.f41793r = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9397gn m44519a(String str) {
        this.f41804y = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44579vf(View view) {
        this.f41770g = new WeakReference<>(view);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9397gn m44520a(List<JSONObject> list) {
        this.f41774if = list;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9397gn m44517a(int i) {
        this.f41780lg = true;
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m44560mj() {
        return this.f41758bp;
    }

    /* JADX INFO: renamed from: mj */
    public void m44559mj(boolean z) {
        this.f41758bp = z;
    }

    /* JADX INFO: renamed from: y */
    public void m44628y(boolean z) {
        this.f41787oi = z;
    }

    /* JADX INFO: renamed from: m */
    private JSONObject m44497m() {
        View view;
        SSWebView sSWebView;
        try {
            view = this.f41770g.get();
            sSWebView = this.f41764dt.get();
        } catch (Throwable unused) {
        }
        if (view == null || sSWebView == null) {
            C8826qa.m41125dt("TTAndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        }
        int[] iArrM54233a = C11112ab.m54233a(view);
        int[] iArrM54233a2 = C11112ab.m54233a(sSWebView);
        if (iArrM54233a != null && iArrM54233a2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", C11112ab.m54235dt(C9390c.getContext(), iArrM54233a[0] - iArrM54233a2[0]));
            jSONObject.put("y", C11112ab.m54235dt(C9390c.getContext(), iArrM54233a[1] - iArrM54233a2[1]));
            jSONObject.put("w", C11112ab.m54235dt(C9390c.getContext(), view.getWidth()));
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, C11112ab.m54235dt(C9390c.getContext(), view.getHeight()));
            jSONObject.put("isExist", true);
            return jSONObject;
        }
        C8826qa.m41125dt("TTAndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44581vf(InterfaceC7191a interfaceC7191a) {
        this.f41801ww = new WeakReference<>(interfaceC7191a);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44584vf(InterfaceC7195t interfaceC7195t) {
        this.f41797td = new WeakReference<>(interfaceC7195t);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44583vf(InterfaceC7194mj interfaceC7194mj) {
        this.f41806yz = new WeakReference<>(interfaceC7194mj);
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C7088k m44626y() {
        return this.f41777ju;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44580vf(C7088k c7088k) {
        this.f41777ju = c7088k;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9397gn m44571t(String str) {
        this.f41772h = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public boolean m44540g() {
        C7088k c7088k = this.f41777ju;
        return c7088k != null && c7088k.m28512xz();
    }

    /* JADX INFO: renamed from: dt */
    public C9397gn m44528dt(String str) {
        this.f41769fo = str;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9397gn m44570t(int i) {
        this.f41807z = i;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C9397gn m44545i(String str) {
        this.f41779l = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44594vf(InterfaceC10662z interfaceC10662z) {
        this.f41775jq = new SoftReference<>(interfaceC10662z);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44588vf(InterfaceC7845z interfaceC7845z) {
        this.f41798tn.m34552vf(interfaceC7845z);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44591vf(InterfaceC8855i interfaceC8855i) {
        this.f41788ot = new WeakReference<>(interfaceC8855i);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44597vf(JSONObject jSONObject) {
        this.f41791pw = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44596vf(Map<String, Object> map) {
        this.f41799vf = map;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44585vf(InterfaceC7196vf interfaceC7196vf) {
        this.f41760cp = new WeakReference<>(interfaceC7196vf);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44582vf(InterfaceC7193i interfaceC7193i) {
        this.f41789p = new WeakReference<>(interfaceC7193i);
        return this;
    }

    /* JADX INFO: renamed from: fo */
    public WeakReference<InterfaceC7193i> m44535fo() {
        return this.f41789p;
    }

    /* JADX INFO: renamed from: vf */
    public C9397gn m44589vf(InterfaceC8110vf interfaceC8110vf) {
        this.f41765e = new WeakReference<>(interfaceC8110vf);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9397gn m44572t(List<C7088k> list) {
        this.f41782mg = list;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public boolean m44632z() {
        return this.f41754a;
    }

    /* JADX INFO: renamed from: g */
    public void m44539g(boolean z) {
        this.f41754a = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m44612vf(C10247mj.vf vfVar) {
        this.f41795sh = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m44611vf(InterfaceC9486a interfaceC9486a) {
        this.f41805yq = interfaceC9486a;
    }

    /* JADX INFO: renamed from: a */
    public void m44523a(JSONObject jSONObject) {
        this.f41766em = jSONObject;
    }

    /* JADX INFO: renamed from: l */
    public JSONObject m44552l() {
        return this.f41766em;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44524a(C7088k c7088k) {
        WeakReference<InterfaceC7837qa> weakReference;
        InterfaceC7837qa interfaceC7837qa;
        if (c7088k != null && (weakReference = this.f41757b) != null && (interfaceC7837qa = weakReference.get()) != null) {
            interfaceC7837qa.mo34430a(c7088k);
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private static List<String> m44495k() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    /* JADX INFO: renamed from: vf */
    public static void m44512vf(JSONObject jSONObject, int i) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = m44495k().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", C7388vf.m31152vf());
        jSONObject.put("innerAppName", C7388vf.m31154w());
        jSONObject.put(oO00OOOo.OooO0OO, C7388vf.m31144a());
        jSONObject.put("sdkEdition", C7388vf.m31150t());
        jSONObject.put("sdkApiVersion", C7388vf.m31145dt());
        jSONObject.put("appVersion", C7388vf.m31148i());
        jSONObject.put(XStateConstants.KEY_NETTYPE, C7388vf.m31149mj());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", C7388vf.m31155y());
        jSONObject.put("osVersion", Build.VERSION.SDK_INT);
        jSONObject.put("appId", C9420y.m44864qa().m44925ot());
        if (C7084if.m28067vf(i)) {
            jSONObject.put("themeStatus", C9420y.m44864qa().m44905if());
        }
    }

    /* JADX INFO: renamed from: ju */
    public JSONObject m44550ju() throws Exception {
        return C8791a.m40897vf(this.f41777ju, this.f41772h);
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0236 A[PHI: r3
  0x0236: PHI (r3v22 org.json.JSONObject) = (r3v18 org.json.JSONObject), (r3v23 org.json.JSONObject) binds: [B:167:0x025e, B:156:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m44601vf(vf vfVar, int i) throws Exception {
        JSONObject jSONObject;
        Context context;
        JSONObject jSONObjectM44497m;
        if (!"call".equals(vfVar.f41835vf)) {
            return null;
        }
        m44480ab();
        jSONObject = new JSONObject();
        String str = vfVar.f41834t;
        str.hashCode();
        switch (str) {
            case "subscribe_app_ad":
                m44494jr();
                WeakReference<Context> weakReference = this.f41800w;
                if (weakReference != null && (context = weakReference.get()) != null) {
                    this.f41783mj.mo41232vf(context, vfVar.f41832dt, this.f41769fo, this.f41807z, this.f41780lg, this.f41787oi);
                    break;
                }
                break;
            case "adInfoStash":
                m44543h(vfVar.f41832dt);
                break;
            case "adInfo":
                jSONObject = m44550ju();
                break;
            case "pauseWebView":
                m44482bp();
                break;
            case "changeVideoState":
                m44622w(vfVar.f41832dt);
                break;
            case "webview_time_track":
                m44575t(vfVar.f41832dt);
                break;
            case "clickEvent":
                m44538g(vfVar.f41832dt);
                break;
            case "appInfo":
                m44512vf(jSONObject, C11136po.m54586z(this.f41777ju));
                break;
            case "getScreenSize":
                WeakReference<InterfaceC7196vf> weakReference2 = this.f41760cp;
                InterfaceC7196vf interfaceC7196vf = weakReference2 != null ? weakReference2.get() : null;
                if (interfaceC7196vf != null) {
                    int iMo29488a = interfaceC7196vf.mo29488a();
                    int iMo29489vf = interfaceC7196vf.mo29489vf();
                    jSONObject.put("width", iMo29488a);
                    jSONObject.put("height", iMo29489vf);
                    break;
                }
                break;
            case "getMaterialMeta":
                m44554l(jSONObject);
                break;
            case "send_temai_product_ids":
                m44504tn(vfVar.f41832dt);
                break;
            case "getTeMaiAds":
                jSONObjectM44497m = this.f41791pw;
                if (jSONObjectM44497m != null) {
                    jSONObject = jSONObjectM44497m;
                    break;
                }
                break;
            case "download_app_ad":
                m44537fo(true);
                JSONObject jSONObject2 = vfVar.f41832dt;
                m44617vf(vfVar.f41832dt, jSONObject2 != null ? jSONObject2.optBoolean("is_compliant_download") : false);
                break;
            case "unsubscribe_app_ad":
                InterfaceC8854dt interfaceC8854dt = this.f41783mj;
                if (interfaceC8854dt != null) {
                    interfaceC8854dt.mo41235vf(vfVar.f41832dt);
                    break;
                }
                break;
            case "getDownloadStatus":
                jSONObject = C10535qa.m51470vf(vfVar.f41832dt);
                break;
            case "getCloseButtonInfo":
                jSONObjectM44497m = m44497m();
                if (jSONObjectM44497m != null) {
                }
                break;
            case "isViewable":
                jSONObject.put("viewStatus", this.f41793r ? 1 : 0);
                break;
            case "sendReward":
                this.f41754a = true;
                JSONObject jSONObject3 = vfVar.f41832dt;
                int iOptInt = jSONObject3 != null ? jSONObject3.optInt(MediationConstant.KEY_REWARD_TYPE) : 0;
                WeakReference<InterfaceC7193i> weakReference3 = this.f41789p;
                if (weakReference3 != null && weakReference3.get() != null) {
                    this.f41789p.get().mo29484vf(iOptInt);
                }
                this.f41798tn.mo30477dt(iOptInt);
                break;
            case "dynamicTrack":
                m44630z(vfVar.f41832dt);
                break;
            case "getTemplateInfo":
                m44555lg();
                jSONObject = this.f41759c;
                break;
            case "cancel_download_app_ad":
                InterfaceC8854dt interfaceC8854dt2 = this.f41783mj;
                if (interfaceC8854dt2 != null) {
                    interfaceC8854dt2.mo41227a(vfVar.f41832dt);
                    break;
                }
                break;
            case "getCurrentVideoState":
                m44501qa(jSONObject);
                break;
            case "getVolume":
                AudioManager audioManager = (AudioManager) C9390c.getContext().getSystemService("audio");
                jSONObject.put("endcard_mute", audioManager == null || audioManager.getStreamVolume(3) <= 0);
                break;
            case "pauseWebViewTimers":
                m44499oi();
                break;
            case "muteVideo":
                m44548i(vfVar.f41832dt);
                break;
            case "renderDidFinish":
                m44536fo(vfVar.f41832dt);
                break;
            case "endcard_load":
                m44496lg(vfVar.f41832dt);
                break;
            case "getNetworkData":
                m44509vf(vfVar, jSONObject);
                break;
            case "skipVideo":
                m44566qa();
                break;
        }
        if (i == 1 && !TextUtils.isEmpty(vfVar.f41831a)) {
            m44486dt(vfVar.f41831a, jSONObject);
            m44480ab();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: t */
    public void m44575t(JSONObject jSONObject) {
        InterfaceC7631vf interfaceC7631vf;
        if (jSONObject == null || (interfaceC7631vf = this.f41794s) == null) {
            return;
        }
        interfaceC7631vf.mo33051dt(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private void m44478a(String str, boolean z) {
        if (this.f41794s == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.f41794s.mo39566w(str);
        } else {
            this.f41794s.mo39553mj(str);
        }
    }

    /* JADX INFO: renamed from: bp */
    private void m44482bp() {
        WeakReference<InterfaceC7194mj> weakReference = this.f41806yz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41806yz.get().mo29486vf();
    }

    /* JADX INFO: renamed from: oi */
    private void m44499oi() {
        WeakReference<InterfaceC7194mj> weakReference = this.f41806yz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41806yz.get().mo29485a();
    }

    /* JADX INFO: renamed from: lg */
    private void m44496lg(JSONObject jSONObject) {
        WeakReference<InterfaceC7191a> weakReference = this.f41801ww;
        if (weakReference == null || jSONObject == null || weakReference.get() == null) {
            return;
        }
        this.f41801ww.get().mo29480vf(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    /* JADX INFO: renamed from: h */
    public void m44542h() {
        WeakReference<InterfaceC7195t> weakReference = this.f41797td;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41797td.get().mo29487vf();
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = m44550ju();
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            m44512vf(jSONObject, C11136po.m54586z(this.f41777ju));
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public String getTemplateInfo() {
        m44478a("getTemplateInfo", true);
        try {
            m44555lg();
            m44478a("getTemplateInfo", false);
            return this.f41759c.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: dt */
    public C9397gn m44529dt(JSONObject jSONObject) {
        this.f41759c = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: lg */
    public JSONObject m44555lg() {
        JSONObject jSONObject = this.f41759c;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        if (this.f41777ju != null) {
            jSONObject.put(C3770a.f5520v, m44502sh());
            jSONObject.put("extension", this.f41777ju.m28249ir());
        }
        this.f41759c = jSONObject;
        return jSONObject;
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            m44536fo(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void muteVideo(final String str) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.gn.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9397gn.this.m44548i(new JSONObject(str));
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            m44630z(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void changeVideoState(final String str) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.gn.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9397gn.this.m44622w(new JSONObject(str));
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void clickEvent(final String str) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.gn.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9397gn.this.m44538g(new JSONObject(str));
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void skipVideo() {
        C10944h.m53426vf().m53445dt(this.f41777ju, "stats_reward_full_call_skip_video");
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.gn.9
            @Override // java.lang.Runnable
            public void run() {
                C9397gn.this.m44566qa();
            }
        });
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        m44501qa(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void initRenderFinish() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.oy.gn.10
            @Override // java.lang.Runnable
            public void run() {
                if (C9397gn.this.f41790po != null) {
                    InterfaceC10866vf unused = C9397gn.this.f41790po;
                }
            }
        });
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public void requestPauseVideo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f41798tn.mo30489vf(jSONObject.optInt("time"), jSONObject.optString(AgooConstants.MESSAGE_FLAG));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("state_type", 2);
            jSONObject2.put("jsb_name", "requestPauseVideo");
            C10944h.m53426vf().m53476vf(this.f41777ju, jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p615qt.InterfaceC9663a
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.f41759c.toString();
        }
        try {
            JSONObject jSONObjectM40899vf = C8791a.m40899vf(this.f41759c, new JSONObject(str));
            if (jSONObjectM40899vf == null) {
                return this.f41759c.toString();
            }
            return jSONObjectM40899vf.toString();
        } catch (Exception unused) {
            return this.f41759c.toString();
        }
    }

    @JavascriptInterface
    public void reportJsbBridgeMissing(String str) {
        if (this.f41803xp.compareAndSet(false, true)) {
            final JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("reason", jSONObject2.optString("reason"));
                    jSONObject.putOpt("msg_type", jSONObject2.optString("msg_type"));
                    jSONObject.putOpt(UTDataCollectorNodeColumn.EVENT_ID, jSONObject2.optString(UTDataCollectorNodeColumn.EVENT_ID));
                }
                jSONObject.putOpt("tag", this.f41768fj);
                InterfaceC9139dt interfaceC9139dtM44488f = m44488f();
                if (interfaceC9139dtM44488f != null) {
                    jSONObject.putOpt("url", interfaceC9139dtM44488f.getUrl());
                }
            } catch (Throwable unused) {
            }
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.oy.gn.11
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() {
                    C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("jsb_bridge_missing");
                    c10935aM53397vf.m53378a(jSONObject.toString());
                    if (C9397gn.this.f41777ju != null) {
                        c10935aM53397vf.m53399w(C9397gn.this.f41777ju.mo28151cp());
                    }
                    return c10935aM53397vf;
                }
            }, "jsb_bridge_missing");
        }
    }

    /* JADX INFO: renamed from: qa */
    public void m44566qa() {
        C10944h.m53426vf().m53445dt(this.f41777ju, "stats_reward_full_deal_skip_video");
        this.f41798tn.mo30492w();
    }

    /* JADX INFO: renamed from: cz */
    public void m44527cz() {
        this.f41798tn.mo30482mj();
    }

    /* JADX INFO: renamed from: t */
    public void m44573t(C7088k c7088k) {
        this.f41798tn.mo30490vf(c7088k);
    }

    /* JADX INFO: renamed from: i */
    public void m44548i(JSONObject jSONObject) {
        if (this.f41798tn.m34553z() == null || jSONObject == null) {
            return;
        }
        try {
            this.f41798tn.m34553z().mo30491vf(jSONObject.optBoolean("mute", false));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public void m44622w(JSONObject jSONObject) {
        if (this.f41798tn.m34553z() == null || jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("stateType", -1);
            this.f41798tn.m34553z().mo30488vf(iOptInt);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jsb_name", "changeVideoState");
            jSONObject2.put("state_type", iOptInt);
            C10944h.m53426vf().m53476vf(this.f41777ju, jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44603vf(float f) {
        if (this.f41798tn.m34553z() == null) {
            return;
        }
        try {
            this.f41798tn.m34553z().mo30486vf(f);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m44549jq() {
        this.f41798tn.mo30476dt();
    }

    /* JADX INFO: renamed from: tn */
    public void m44578tn() {
        this.f41798tn.mo30480i();
    }

    /* JADX INFO: renamed from: dt */
    public void m44530dt(int i) {
        this.f41798tn.mo30475a(i);
    }

    /* JADX INFO: renamed from: c */
    public void m44525c() {
        WeakReference<InterfaceC8110vf> weakReference = this.f41765e;
        if (weakReference != null && weakReference.get() != null) {
            this.f41765e.get().mo36470vf();
        } else {
            this.f41798tn.mo30478fo();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m44547i(int i) {
        this.f41798tn.mo30481i(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m44604vf(float f, float f2, float f3, float f4, int i) {
        this.f41798tn.mo30487vf(f, f2, f3, f4, i);
    }

    /* JADX INFO: renamed from: qa */
    private boolean m44501qa(JSONObject jSONObject) {
        if (this.f41798tn.m34553z() != null && jSONObject != null) {
            double dMo30485vf = this.f41798tn.m34553z().mo30485vf();
            int iMo30474a = this.f41798tn.m34553z().mo30474a();
            try {
                jSONObject.put("currentTime", dMo30485vf / 1000.0d);
                jSONObject.put("state", iMo30474a);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: sh */
    private JSONObject m44502sh() {
        return m44508vf(this.f41777ju, this.f41762dd);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m44508vf(C7088k c7088k, AtomicBoolean atomicBoolean) {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        if (C9390c.m44357a() == null) {
            return jSONObject;
        }
        try {
            int iM54514l = C11136po.m54514l(c7088k);
            int iM54586z = C11136po.m54586z(c7088k);
            boolean z2 = true;
            int iM52246dt = C7110s.m28771a(true, c7088k, true) ? 0 : C9390c.m44357a().m52246dt(iM54514l);
            int iM52288i = (C7110s.m28771a(false, c7088k, true) || (C7094mg.m28579vf(c7088k) && C7094mg.m28576a(c7088k) > 0)) ? 0 : C9390c.m44357a().m52288i(iM54514l);
            boolean zM52289i = C9390c.m44357a().m52289i(String.valueOf(iM54514l));
            if (atomicBoolean != null) {
                z = atomicBoolean.get();
            } else {
                z = c7088k.m28388sz() == 1;
            }
            jSONObject.put("ad_slot_type", iM54586z);
            jSONObject.put("voice_control", z);
            jSONObject.put("rv_skip_time", iM52246dt);
            jSONObject.put("fv_skip_show", zM52289i);
            jSONObject.put("iv_skip_time", iM52288i);
            if (c7088k == null || !c7088k.m28492wj()) {
                z2 = false;
            }
            jSONObject.put("show_dislike", z2);
            jSONObject.put("video_adaptation", c7088k != null ? c7088k.m28415ud() : 0);
            jSONObject.put("h5_cache_resources_enable", C7078gn.f29073vf);
            jSONObject.put("dark_mode_config", C7084if.m28063vf());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: mj */
    public int m44557mj(JSONObject jSONObject) {
        if (jSONObject.optBoolean("interactShowDownloadDialog", false)) {
            this.f41777ju.m28395t(true);
            return 2;
        }
        if (jSONObject.optInt("downloadDialogStatus") != 1) {
            return 0;
        }
        if (this.f41777ju.mo28414u_().m27650vf() == 2) {
            this.f41777ju.m28395t(true);
        }
        return 1;
    }

    /* JADX INFO: renamed from: cz */
    private int m44484cz(JSONObject jSONObject) {
        if (jSONObject == null) {
            return -1;
        }
        return jSONObject.optInt("forceShowDownloadDialog", -1);
    }

    /* JADX INFO: renamed from: y */
    public void m44627y(JSONObject jSONObject) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double dOptDouble;
        String str;
        String str2;
        double d7;
        double d8;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("subConvertLinkTag");
            int iOptInt2 = jSONObject.optInt("dpaPosition", -1);
            String strOptString3 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            jSONObject2.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            double d9 = -1.0d;
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("down_x", -1.0d);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("down_y", -1.0d);
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("up_x", -1.0d);
                double dOptDouble5 = jSONObjectOptJSONObject.optDouble("up_y", -1.0d);
                double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_time", -1.0d);
                double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", -1.0d);
                double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", -1.0d);
                double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", -1.0d);
                double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", -1.0d);
                dOptDouble = jSONObjectOptJSONObject.optDouble("button_height", -1.0d);
                str = strOptString;
                d9 = dOptDouble2;
                d = dOptDouble3;
                d7 = dOptDouble4;
                d2 = dOptDouble6;
                d3 = dOptDouble7;
                d4 = dOptDouble8;
                d5 = dOptDouble9;
                d6 = dOptDouble10;
                str2 = strOptString2;
                d8 = dOptDouble5;
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                d5 = -1.0d;
                d6 = -1.0d;
                dOptDouble = -1.0d;
                str = strOptString;
                str2 = strOptString2;
                d7 = -1.0d;
                d8 = -1.0d;
            }
            C7072e c7072eM27821vf = new C7072e.vf().m27805dt((int) d9).m27810t((int) d).m27801a((int) d7).m27814vf((int) d8).m27803a((long) d2).m27816vf((long) d3).m27815vf((int) d4).m27802a((int) d5).m27811t((int) d6).m27806dt((int) dOptDouble).m27818vf(strOptString3).m27820vf(true).m27819vf(jSONObject2).m27817vf((SparseArray<AbstractViewOnClickListenerC10009dt.vf>) null).m27809i(str2).m27808i(iOptInt2).m27821vf();
            SoftReference<InterfaceC10662z> softReference = this.f41775jq;
            if (softReference != null && softReference.get() != null) {
                this.f41775jq.get().mo40380a(null, iOptInt, c7072eM27821vf, m44557mj(jSONObject));
            }
            m44514vf(str, iOptInt, c7072eM27821vf);
        } catch (Exception unused) {
            SoftReference<InterfaceC10662z> softReference2 = this.f41775jq;
            if (softReference2 == null || softReference2.get() == null) {
                return;
            }
            this.f41775jq.get().mo40380a(null, -1, null, 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m44538g(JSONObject jSONObject) {
        C9397gn c9397gn;
        double d;
        double d2;
        double d3;
        double d4;
        double dOptDouble;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        double d5;
        double d6;
        double d7;
        double d8;
        SoftReference<InterfaceC10662z> softReference;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            String strOptString3 = jSONObject.optString("clickAreaId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            String strOptString4 = jSONObject.optString("subConvertLinkTag");
            int iOptInt2 = jSONObject.optInt("dpaPosition", -1);
            JSONObject jSONObject2 = new JSONObject();
            C7065cz.m27664vf(jSONObject.optString("clickScene"));
            jSONObject2.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            jSONObject2.put("live_saas_param_interaction_type", jSONObject.optInt("live_saas_param_interaction_type", -1));
            jSONObject2.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            double d9 = -1.0d;
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("down_x", -1.0d);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("down_y", -1.0d);
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("up_x", -1.0d);
                double dOptDouble5 = jSONObjectOptJSONObject.optDouble("up_y", -1.0d);
                double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_time", -1.0d);
                double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", -1.0d);
                double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", -1.0d);
                double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", -1.0d);
                double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", -1.0d);
                dOptDouble = jSONObjectOptJSONObject.optDouble("button_height", -1.0d);
                d9 = dOptDouble2;
                d2 = dOptDouble3;
                d = dOptDouble6;
                d3 = dOptDouble9;
                d4 = dOptDouble10;
                str = strOptString;
                i = iOptInt;
                d5 = dOptDouble5;
                str2 = strOptString2;
                str3 = strOptString3;
                d6 = dOptDouble4;
                d7 = dOptDouble8;
                str4 = strOptString4;
                i2 = iOptInt2;
                d8 = dOptDouble7;
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                dOptDouble = -1.0d;
                str = strOptString;
                i = iOptInt;
                str2 = strOptString2;
                str3 = strOptString3;
                str4 = strOptString4;
                i2 = iOptInt2;
                d5 = -1.0d;
                d6 = -1.0d;
                d7 = -1.0d;
                d8 = -1.0d;
            }
            try {
                C7072e c7072eM27821vf = new C7072e.vf().m27805dt((float) d9).m27810t((float) d2).m27801a((float) d6).m27814vf((float) d5).m27803a((long) d).m27816vf((long) d8).m27815vf((int) d7).m27802a((int) d3).m27811t((int) d4).m27806dt((int) dOptDouble).m27818vf(str2).m27804a(str3).m27820vf(true).m27817vf((SparseArray<AbstractViewOnClickListenerC10009dt.vf>) null).m27819vf(jSONObject2).m27809i(str4).m27808i(i2).m27821vf();
                c9397gn = this;
                int i3 = i;
                try {
                    if (!c9397gn.m44514vf(str, i3, c7072eM27821vf) && (softReference = c9397gn.f41775jq) != null && softReference.get() != null) {
                        c9397gn.f41775jq.get().mo40381vf(null, i3, c7072eM27821vf, m44484cz(jSONObject));
                    } else {
                        m44516yq();
                    }
                } catch (Exception unused) {
                    SoftReference<InterfaceC10662z> softReference2 = c9397gn.f41775jq;
                    if (softReference2 != null && softReference2.get() != null) {
                        c9397gn.f41775jq.get().mo40381vf(null, -1, null, -1);
                    } else {
                        m44516yq();
                    }
                }
            } catch (Exception unused2) {
                c9397gn = this;
            }
        } catch (Exception unused3) {
            c9397gn = this;
        }
    }

    /* JADX INFO: renamed from: yq */
    private void m44516yq() {
        C7120wh c7120whMo28112A_;
        Context context;
        C7088k c7088k = this.f41777ju;
        if (c7088k != null && (c7120whMo28112A_ = c7088k.mo28112A_()) != null && c7120whMo28112A_.m28953a() == 1 && c7120whMo28112A_.m28968w() == 1) {
            m44494jr();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONObject());
            } catch (Throwable unused) {
            }
            WeakReference<Context> weakReference = this.f41800w;
            if (weakReference == null || (context = weakReference.get()) == null) {
                return;
            }
            this.f41783mj.mo41232vf(context, jSONObject, this.f41769fo, this.f41807z, this.f41780lg, true);
            m44617vf(jSONObject, false);
        }
    }

    /* JADX INFO: renamed from: fo */
    public void m44536fo(final JSONObject jSONObject) {
        InterfaceC7631vf interfaceC7631vf = this.f41794s;
        if (interfaceC7631vf != null) {
            interfaceC7631vf.mo39557t(jSONObject);
        }
        C10182i.m49719a(new AbstractRunnableC10183mj("renderDidFinish") { // from class: com.byazt.oy.gn.12
            @Override // java.lang.Runnable
            public void run() {
                int i;
                double dOptDouble;
                double dOptDouble2;
                boolean z;
                double d;
                double d2;
                double d3;
                double d4;
                double d5;
                if (C9397gn.this.f41775jq == null || C9397gn.this.f41775jq.get() == null || jSONObject == null || C9397gn.this.f41800w == null) {
                    return;
                }
                C10651h c10651h = new C10651h();
                c10651h.m51982vf(1);
                try {
                    boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
                    if (jSONObjectOptJSONObject != null) {
                        dOptDouble = jSONObjectOptJSONObject.optDouble("width");
                        dOptDouble2 = jSONObjectOptJSONObject.optDouble("height");
                    } else {
                        dOptDouble = 0.0d;
                        dOptDouble2 = 0.0d;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
                    if (jSONObjectOptJSONObject2 != null) {
                        float f = ((Context) C9397gn.this.f41800w.get()).getResources().getDisplayMetrics().density;
                        float f2 = Resources.getSystem().getDisplayMetrics().density;
                        double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                        z = zOptBoolean;
                        double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                        d2 = dOptDouble2;
                        double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                        double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                        if (C9397gn.this.m44493jq(jSONObjectOptJSONObject2)) {
                            d = dOptDouble;
                            double dOptDouble7 = jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft");
                            d4 = dOptDouble6;
                            double dOptDouble8 = jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight");
                            d5 = dOptDouble5;
                            double dOptDouble9 = jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft");
                            d3 = dOptDouble4;
                            double dOptDouble10 = jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight");
                            if (C9390c.m44357a().m52345oy()) {
                                c10651h.m51981vf(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) dOptDouble7)));
                                c10651h.m51961a(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) dOptDouble8)));
                                c10651h.m51977t(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) dOptDouble9)));
                                c10651h.m51966dt(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) dOptDouble10)));
                            } else {
                                c10651h.m51981vf((float) dOptDouble7);
                                c10651h.m51961a((float) dOptDouble8);
                                c10651h.m51977t((float) dOptDouble9);
                                c10651h.m51966dt((float) dOptDouble10);
                            }
                        } else {
                            d3 = dOptDouble4;
                            d4 = dOptDouble6;
                            d = dOptDouble;
                            d5 = dOptDouble5;
                        }
                        if (C9390c.m44357a().m52345oy()) {
                            c10651h.m51976t(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) dOptDouble3)));
                            c10651h.m51965dt(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) d3)));
                            c10651h.m51971i(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) d5)));
                            c10651h.m51987w(C11112ab.m54225a(f, C11112ab.m54262vf(f2, (float) d4)));
                        } else {
                            c10651h.m51976t(dOptDouble3);
                            c10651h.m51965dt(d3);
                            c10651h.m51971i(d5);
                            c10651h.m51987w(d4);
                        }
                    } else {
                        z = zOptBoolean;
                        d = dOptDouble;
                        d2 = dOptDouble2;
                    }
                } catch (Exception unused) {
                    i = 101;
                }
                try {
                    String strOptString = jSONObject.optString("msg", C9405mj.m44681vf(101));
                    int iOptInt = jSONObject.optInt("code", 101);
                    c10651h.m51985vf(z);
                    c10651h.m51980vf(d);
                    c10651h.m51960a(d2);
                    c10651h.m51984vf(strOptString);
                    c10651h.m51962a(iOptInt);
                    ((InterfaceC10662z) C9397gn.this.f41775jq.get()).mo40382vf(c10651h);
                } catch (Exception unused2) {
                    i = 101;
                    c10651h.m51962a(i);
                    c10651h.m51984vf(C9405mj.m44681vf(i));
                    ((InterfaceC10662z) C9397gn.this.f41775jq.get()).mo40382vf(c10651h);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public boolean m44493jq(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* JADX INFO: renamed from: z */
    public void m44630z(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                C11113c.m54299vf(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: tn */
    private void m44504tn(JSONObject jSONObject) {
        WeakReference<InterfaceC8855i> weakReference;
        InterfaceC8855i interfaceC8855i;
        if (jSONObject == null || (weakReference = this.f41788ot) == null || (interfaceC8855i = weakReference.get()) == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                interfaceC8855i.mo38321vf(true, jSONArrayOptJSONArray);
            } else {
                interfaceC8855i.mo38321vf(false, null);
            }
        } catch (Exception unused) {
            interfaceC8855i.mo38321vf(false, null);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m44554l(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", m44507vf(this.f41782mg));
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m44509vf(final vf vfVar, final JSONObject jSONObject) {
        if (vfVar == null) {
            return;
        }
        try {
            m44616vf(vfVar.f41832dt, new InterfaceC7192dt() { // from class: com.byazt.oy.gn.13
                @Override // com.byazt.bfq.InterfaceC7192dt
                /* JADX INFO: renamed from: vf */
                public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                    if (!z) {
                        C9397gn.this.m44486dt(vfVar.f41831a, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", C9397gn.m44507vf(list));
                        C9397gn.this.m44486dt(vfVar.f41831a, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ot */
    public void m44562ot() {
        m44616vf((JSONObject) null, new InterfaceC7192dt() { // from class: com.byazt.oy.gn.2
            @Override // com.byazt.bfq.InterfaceC7192dt
            /* JADX INFO: renamed from: vf */
            public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                C9397gn.this.f41782mg = list;
                C9397gn.this.m44487em();
                C9397gn.this.m44526cp();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: em */
    public void m44487em() {
        Context context;
        List<C7088k> list = this.f41782mg;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f41771gn = new HashMap<>();
        WeakReference<SSWebView> weakReference = this.f41764dt;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        WeakReference<Context> weakReference2 = this.f41800w;
        if (weakReference2 == null || (context = weakReference2.get()) == null) {
            return;
        }
        for (C7088k c7088k : this.f41782mg) {
            this.f41771gn.put(c7088k.mo28171dt(), new C9396g(context, c7088k, sSWebView, this.f41768fj));
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44514vf(String str, int i, C7072e c7072e) {
        HashMap<String, C9396g> map;
        C9396g c9396g;
        if (TextUtils.isEmpty(str) || (map = this.f41771gn) == null || (c9396g = map.get(str)) == null) {
            return false;
        }
        c9396g.m44475vf(i, c7072e);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m44616vf(JSONObject jSONObject, InterfaceC7192dt interfaceC7192dt) {
        C9528a.m45665vf(this.f41777ju, jSONObject, interfaceC7192dt, (C7762a) null);
    }

    /* JADX INFO: renamed from: cp */
    public void m44526cp() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material", m44507vf(this.f41782mg));
            mo41240a("materialMeta", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: if */
    private boolean m44492if() {
        C7088k c7088k = this.f41777ju;
        if (c7088k == null || c7088k.m28256jg() == null || C11134ot.m54447a(this.f41777ju) || this.f41785n || this.f41777ju.m28256jg().optInt("parent_type") != 2) {
            return false;
        }
        int iM54586z = C11136po.m54586z(this.f41777ju);
        if (iM54586z != 8 && iM54586z != 7) {
            return false;
        }
        this.f41785n = true;
        return true;
    }

    /* JADX INFO: renamed from: fo */
    public void m44537fo(boolean z) {
        this.f41755ab = z;
    }

    /* JADX INFO: renamed from: p */
    public boolean m44563p() {
        return this.f41755ab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m44486dt(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m44483c(jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m44483c(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m44500ot(jSONObject);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.oy.gn.3
                @Override // java.lang.Runnable
                public void run() {
                    C9397gn.this.m44500ot(jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ot */
    public void m44500ot(JSONObject jSONObject) {
        InterfaceC9139dt interfaceC9139dtM44488f = m44488f();
        if (interfaceC9139dtM44488f != null) {
            C8814h.m41003vf(interfaceC9139dtM44488f, "javascript:(function(){var __msg=" + jSONObject.toString() + ";var b=window.ToutiaoJSBridge;if(b&&typeof b._handleMessageFromToutiao==='function'){b._handleMessageFromToutiao(__msg);}else{var r=b?'handle_not_function':'bridge_null';var g=window.SDK_INJECT_GLOBAL;if(g&&typeof g.reportJsbBridgeMissing==='function'){g.reportJsbBridgeMissing(JSON.stringify({reason:r,msg_type:__msg.__msg_type,event_id:__msg.__event_id}));}}})();");
        }
    }

    /* JADX INFO: renamed from: i */
    private void m44491i(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            m44483c(jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    private void m44515y(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                vf vfVar = new vf();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        vfVar.f41835vf = jSONObjectOptJSONObject.optString("__msg_type", null);
                        vfVar.f41831a = jSONObjectOptJSONObject.optString("__callback_id", null);
                        vfVar.f41834t = jSONObjectOptJSONObject.optString("func");
                        vfVar.f41832dt = jSONObjectOptJSONObject.optJSONObject("params");
                        vfVar.f41833i = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(vfVar.f41835vf) && !TextUtils.isEmpty(vfVar.f41834t)) {
                    Message messageObtainMessage = this.f41773i.obtainMessage(11);
                    messageObtainMessage.obj = vfVar;
                    this.f41773i.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (C8826qa.m41140vf()) {
                C8826qa.m41121a("TTAndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            C8826qa.m41121a("TTAndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44618vf(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (f41752t.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m44522a(final Uri uri) {
        long j;
        JSONObject jSONObjectM44551ju;
        C7088k c7088k;
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    C8826qa.m41121a("TTAndroidObject", "handlrUir: not match schema host");
                    return;
                }
                C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.oy.gn.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C9397gn.this.m44489g(uri.toString());
                    }
                });
                return;
            }
            String queryParameter = uri.getQueryParameter("category");
            String queryParameter2 = uri.getQueryParameter("tag");
            String queryParameter3 = uri.getQueryParameter("label");
            if (m44623w(queryParameter3)) {
                if (C7075fj.m27848a(this.f41777ju) && TextUtils.equals(queryParameter3, "track")) {
                    return;
                }
                long j2 = 0;
                try {
                    j = Long.parseLong(uri.getQueryParameter("value"));
                } catch (Exception unused) {
                    j = 0;
                }
                if (j == 0 && (c7088k = this.f41777ju) != null) {
                    try {
                        j = Long.parseLong(c7088k.mo28171dt());
                    } catch (Exception unused2) {
                    }
                }
                try {
                    j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                } catch (Exception unused3) {
                }
                long j3 = j2;
                JSONObject jSONObject = new JSONObject();
                String queryParameter4 = uri.getQueryParameter("extra");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    try {
                        jSONObject = new JSONObject(queryParameter4);
                    } catch (Exception unused4) {
                    }
                }
                m44614vf(queryParameter3, jSONObject);
                if ("click".equals(queryParameter3)) {
                    jSONObjectM44551ju = m44551ju(jSONObject);
                    WeakReference<InterfaceC7193i> weakReference = this.f41789p;
                    if (weakReference != null && weakReference.get() != null) {
                        this.f41789p.get().mo29482a();
                    }
                } else {
                    jSONObjectM44551ju = jSONObject;
                }
                String strM44599vf = m44599vf(queryParameter2, queryParameter3);
                if (TextUtils.isEmpty(strM44599vf)) {
                    strM44599vf = queryParameter2;
                }
                String strOptString = jSONObjectM44551ju.optString("log_extra");
                if (this.f41777ju != null && queryParameter3.contains("sanfang") && TextUtils.isEmpty(strOptString)) {
                    jSONObjectM44551ju.putOpt("log_extra", this.f41777ju.mo28488w_());
                }
                C8567dt.m39508vf(queryParameter, strM44599vf, queryParameter3, j, j3, jSONObjectM44551ju, this.f41756au);
            }
        } catch (Exception e) {
            C8826qa.m41122a("TTAndroidObject", "handleUri exception: ", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m44608vf(int i, C7088k c7088k, int i2, int i3) {
        WeakReference<Context> weakReference = this.f41800w;
        if (weakReference == null || c7088k == null || weakReference.get() == null) {
            return;
        }
        Context context = this.f41800w.get();
        C10012vf c10012vf = new C10012vf(context, c7088k, this.f41768fj, this.f41807z);
        C9455vf.m45130vf().m45131vf(c7088k.hashCode() + c7088k.mo28151cp()).put("live_saas_interaction_type", Integer.valueOf(i2));
        if (i == 0) {
            ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36845a(true);
        }
        final String strMo28171dt = c7088k.mo28171dt();
        InterfaceC8941t interfaceC8941tM29414a = this.f41796tc.get(strMo28171dt);
        if (interfaceC8941tM29414a == null) {
            if (i3 == 1) {
                if (c7088k.mo28209g() == 4) {
                    interfaceC8941tM29414a = C7178y.m29416vf(context, c7088k, this.f41768fj);
                }
            } else {
                interfaceC8941tM29414a = C7178y.m29414a(context, c7088k, this.f41768fj);
            }
            if (interfaceC8941tM29414a != null) {
                interfaceC8941tM29414a.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.oy.gn.5
                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29633vf() {
                        C8857vf.m41245vf(strMo28171dt);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29634vf(long j, long j2, String str, String str2) {
                        C8857vf.m41246vf(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: a */
                    public void mo29631a(long j, long j2, String str, String str2) {
                        C8857vf.m41242a(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: t */
                    public void mo29632t(long j, long j2, String str, String str2) {
                        C8857vf.m41244t(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29635vf(long j, String str, String str2) {
                        C8857vf.m41241a(strMo28171dt);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29636vf(String str, String str2) {
                        C8857vf.m41243t(strMo28171dt);
                    }
                });
                m44613vf(strMo28171dt, interfaceC8941tM29414a);
            }
        }
        if (interfaceC8941tM29414a != null) {
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(interfaceC8941tM29414a);
        }
        c10012vf.mo30494vf(null, new C7076fo());
        if (m44481b()) {
            WeakReference<InterfaceC8719g> weakReference2 = this.f41786o;
            if (weakReference2 == null || weakReference2.get() == null) {
                return;
            }
            this.f41786o.get().mo40371dt();
            return;
        }
        if (context instanceof InterfaceC7384a) {
            ((InterfaceC7384a) context).mo31124vf(1);
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m44623w(String str) {
        return TextUtils.isEmpty(str) || !"click_other".equals(str) || m44533e();
    }

    /* JADX INFO: renamed from: e */
    public boolean m44533e() {
        C7088k c7088k = this.f41777ju;
        return c7088k != null && C7063c.m27644z(c7088k) == 1;
    }

    /* JADX INFO: renamed from: ju */
    public JSONObject m44551ju(JSONObject jSONObject) {
        C7762a c7762aM28208fy;
        if (this.f41799vf != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                if (C9414td.m44762y()) {
                    try {
                        C7088k c7088k = this.f41777ju;
                        if (c7088k != null && (c7762aM28208fy = c7088k.m28208fy()) != null) {
                            String strMo28817ju = c7762aM28208fy.mo28817ju();
                            if (!TextUtils.isEmpty(strMo28817ju)) {
                                jSONObject2.putOpt("media_extra", strMo28817ju);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                for (Map.Entry<String, Object> entry : this.f41799vf.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            } catch (Exception e) {
                C8826qa.m41126t(e.toString());
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m44614vf(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        JSONObject jSONObject2;
        String str2 = "click";
        String strM54471a = "";
        try {
            if ("show".equals(str)) {
                jSONArray = jSONObject.optJSONArray("show_url");
                str2 = "show";
            } else if ("click".equals(str)) {
                jSONArray = jSONObject.getJSONArray("click_url");
            } else {
                str2 = null;
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                String strM54407vf = C11128lg.m54407vf();
                if (TextUtils.isEmpty(strM54407vf)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                String strOptString5 = jSONObject.optString("log_extra");
                try {
                    jSONObject2 = new JSONObject(strOptString5);
                    strOptString = jSONObject2.optString(MediationConstant.EXTRA_ADID);
                    try {
                        strOptString2 = jSONObject2.optString("creative_id");
                    } catch (Throwable unused) {
                        strOptString2 = "";
                        strOptString3 = strOptString2;
                        strOptString4 = strOptString3;
                        HashMap map = new HashMap();
                        map.put(oO00OOOo.OooO0OO, strOptString);
                        map.put(InnoMain.INNO_KEY_CID, strOptString2);
                        map.put("req_id", strOptString3);
                        map.put("customer_id", strOptString4);
                        C10940a.m53418vf(strM54407vf, arrayList, true, map, C8567dt.m39474vf(strOptString5, strOptString, strOptString3, strM54471a, str2));
                    }
                } catch (Throwable unused2) {
                    strOptString = "";
                    strOptString2 = strOptString;
                }
                try {
                    strOptString3 = jSONObject2.optString("req_id");
                    try {
                        strOptString4 = jSONObject2.optString("customer_id");
                        try {
                            strM54471a = C11136po.m54471a(jSONObject2.optInt("ad_slot_type"));
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable unused4) {
                        strOptString4 = "";
                    }
                } catch (Throwable unused5) {
                    strOptString3 = "";
                    strOptString4 = strOptString3;
                }
                HashMap map2 = new HashMap();
                map2.put(oO00OOOo.OooO0OO, strOptString);
                map2.put(InnoMain.INNO_KEY_CID, strOptString2);
                map2.put("req_id", strOptString3);
                map2.put("customer_id", strOptString4);
                C10940a.m53418vf(strM54407vf, arrayList, true, map2, C8567dt.m39474vf(strOptString5, strOptString, strOptString3, strM54471a, str2));
            }
        } catch (Throwable unused6) {
        }
    }

    /* JADX INFO: renamed from: pw */
    public void m44565pw() {
        C7088k c7088k = this.f41777ju;
        if (c7088k == null) {
            return;
        }
        C11124i.m54358a(c7088k, this.f41800w.get(), m44629yz());
    }

    /* JADX INFO: renamed from: ww */
    public void m44624ww() {
        C7088k c7088k = this.f41777ju;
        if (c7088k == null) {
            return;
        }
        C11124i.m54365t(c7088k, this.f41800w.get(), m44629yz());
    }

    /* JADX INFO: renamed from: td */
    public JSONObject m44577td() {
        JSONObject jSONObject = new JSONObject();
        C7088k c7088k = this.f41777ju;
        if (c7088k == null) {
            return jSONObject;
        }
        String strM28360qr = c7088k.m28360qr();
        if (TextUtils.isEmpty(strM28360qr)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strM28360qr);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: yz */
    public String m44629yz() {
        return C11136po.m54552vf(this.f41807z);
    }

    /* JADX INFO: renamed from: vf */
    public String m44599vf(String str, String str2) {
        return ((("landing_perf_stats".equals(str2) || "landing_perf_exception".equals(str2)) && "landingpage".equals(str)) || this.f41775jq != null || m44481b()) ? str : C11136po.m54552vf(this.f41807z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m44489g(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    InterfaceC9139dt interfaceC9139dtM44488f = m44488f();
                    if (interfaceC9139dtM44488f != null) {
                        C8814h.m41003vf(interfaceC9139dtM44488f, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (iIndexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String strSubstring = str.substring(30, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                    return;
                }
                m44515y(strSubstring2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: mg */
    public void m44556mg() {
        InterfaceC8854dt interfaceC8854dt = this.f41783mj;
        if (interfaceC8854dt != null) {
            interfaceC8854dt.mo41231vf();
        }
        if (m44492if()) {
            m44562ot();
        }
    }

    /* JADX INFO: renamed from: gn */
    public void m44541gn() {
        InterfaceC8854dt interfaceC8854dt = this.f41783mj;
        if (interfaceC8854dt != null) {
            interfaceC8854dt.mo41226a();
        }
        this.f41767f = false;
    }

    /* JADX INFO: renamed from: n */
    public void m44561n() {
        m44546i();
        InterfaceC8854dt interfaceC8854dt = this.f41783mj;
        if (interfaceC8854dt != null) {
            interfaceC8854dt.mo41229t();
        }
        for (InterfaceC8941t interfaceC8941t : this.f41796tc.values()) {
            if (interfaceC8941t != null) {
                interfaceC8941t.mo41811t();
            }
        }
        this.f41796tc.clear();
        WeakReference<SSWebView> weakReference = this.f41764dt;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<View> weakReference2 = this.f41770g;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        WeakReference<Context> weakReference3 = this.f41800w;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        this.f41790po = null;
        this.f41805yq = null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof vf) {
                try {
                    m44601vf((vf) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m44543h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f41804y = jSONObject.optString(InnoMain.INNO_KEY_CID);
        this.f41769fo = jSONObject.optString("log_extra");
    }

    /* JADX INFO: renamed from: jr */
    private void m44494jr() {
        if (this.f41783mj == null) {
            this.f41783mj = C8853a.m41219vf(this, this.f41777ju, this.f41778k);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44615vf(String str, boolean z) {
        InterfaceC8854dt interfaceC8854dt = this.f41783mj;
        if (interfaceC8854dt != null) {
            interfaceC8854dt.mo41234vf(str, z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44613vf(String str, InterfaceC8941t interfaceC8941t) {
        this.f41796tc.put(str, interfaceC8941t);
    }

    /* JADX INFO: renamed from: mj */
    public InterfaceC8941t m44558mj(String str) {
        return this.f41796tc.get(str);
    }

    @Override // com.byazt.lra.InterfaceC8856t
    /* JADX INFO: renamed from: a */
    public void mo41240a(String str, JSONObject jSONObject) {
        m44480ab();
        m44491i(str, jSONObject);
    }

    /* JADX INFO: renamed from: t */
    public void m44574t(String str, JSONObject jSONObject) {
        try {
            C8213cz c8213cz = this.f41802xj;
            if (c8213cz != null) {
                c8213cz.m37280vf(str, jSONObject);
            }
        } catch (Throwable th) {
            C8826qa.m41128t("TTAndroidObject", "sendJsMsg2020 error", th);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m44567r() {
        WeakReference<InterfaceC7193i> weakReference = this.f41789p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41789p.get().mo29483vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m44617vf(JSONObject jSONObject, boolean z) {
        WeakReference<Context> weakReference;
        if (this.f41783mj == null || (weakReference = this.f41800w) == null || weakReference.get() == null) {
            return;
        }
        this.f41783mj.mo41236vf(this.f41761cz && this.f41792qa);
        this.f41783mj.mo41228a(z);
        this.f41783mj.mo41230t(this.f41756au == 3);
        this.f41783mj.mo41233vf(this.f41800w.get(), jSONObject, this.f41768fj, this.f41769fo);
    }

    /* JADX INFO: renamed from: s */
    public int m44568s() {
        if (this.f41798tn.m34553z() == null) {
            return 0;
        }
        return this.f41798tn.m34553z().mo30483t();
    }

    /* JADX INFO: renamed from: vf */
    public void m44609vf(InterfaceC7197w interfaceC7197w) {
        this.f41763dg = new WeakReference<>(interfaceC7197w);
    }

    /* JADX INFO: renamed from: z */
    public void m44631z(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z ? 1 : 0);
        } catch (Exception e) {
            C8826qa.m41125dt("TTAndroidObject", e.getMessage());
        }
        m44491i("visibleStateChange", jSONObject);
    }

    /* JADX INFO: renamed from: xj */
    public void m44625xj() {
        WeakReference<InterfaceC7197w> weakReference = this.f41763dg;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41763dg.get().mo29490vf();
    }

    /* JADX INFO: renamed from: b */
    private boolean m44481b() {
        return this.f41786o != null;
    }

    /* JADX INFO: renamed from: vf */
    public void m44606vf(int i, int i2) {
        int iM54256t = C11112ab.m54256t(C9390c.getContext(), i);
        int iM54256t2 = C11112ab.m54256t(C9390c.getContext(), i2);
        WeakReference<InterfaceC8719g> weakReference = this.f41786o;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41786o.get().mo40375vf(Integer.MIN_VALUE, Integer.MIN_VALUE, iM54256t, iM54256t2);
    }

    /* JADX INFO: renamed from: vf */
    public void m44607vf(int i, int i2, int i3, int i4) {
        int iM54256t;
        int iM54256t2;
        int iM54256t3;
        int iM54256t4 = Integer.MIN_VALUE;
        if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
            iM54256t = Integer.MIN_VALUE;
            iM54256t2 = Integer.MIN_VALUE;
        } else {
            iM54256t = C11112ab.m54256t(C9390c.getContext(), i);
            iM54256t2 = C11112ab.m54256t(C9390c.getContext(), i2);
        }
        if (i3 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) {
            iM54256t3 = Integer.MIN_VALUE;
        } else {
            iM54256t4 = C11112ab.m54256t(C9390c.getContext(), i3);
            iM54256t3 = C11112ab.m54256t(C9390c.getContext(), i4);
        }
        WeakReference<InterfaceC8719g> weakReference = this.f41786o;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f41786o.get().mo40375vf(iM54256t, iM54256t2, iM54256t4, iM54256t3);
    }

    /* JADX INFO: renamed from: l */
    public void m44553l(boolean z) {
        this.f41762dd = new AtomicBoolean(z);
    }

    /* JADX INFO: renamed from: fj */
    public void m44534fj() {
        if (this.f41798tn.m34553z() != null) {
            this.f41798tn.m34553z().mo30493y();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m44621w(int i) {
        this.f41798tn.mo30484t(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m44602vf(byte b) {
        this.f41756au = b;
    }

    /* JADX INFO: renamed from: po */
    public byte m44564po() {
        return this.f41756au;
    }
}
