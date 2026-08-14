package com.byazt.sql;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.p271az.C7088k;
import com.byazt.p411hi.C8129a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9416vf;
import com.byazt.p587pl.C9488fo;
import com.byazt.p595pw.C9528a;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p662ss.AbstractC10005vf;
import com.byazt.p662ss.C10002i;
import com.byazt.p662ss.InterfaceC10000a;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.rok.C9791t;
import com.byazt.vdc.C10319a;
import com.byazt.ymt.InterfaceC10937vf;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sql.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1668, 63})
public class C9989a extends AbstractC10005vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: cp */
    public C10319a f44936cp;

    /* JADX INFO: renamed from: e */
    public final Handler f44937e;

    /* JADX INFO: renamed from: p */
    public boolean f44938p;

    /* JADX INFO: renamed from: pw */
    public InterfaceC7192dt f44939pw;

    /* JADX INFO: renamed from: td */
    public boolean f44940td;

    /* JADX INFO: renamed from: ww */
    public long f44941ww;

    /* JADX INFO: renamed from: yz */
    public AtomicBoolean f44942yz;

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        return 0;
    }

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

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: dt */
    public void mo48213dt(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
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
    public long mo30485vf() {
        return 0L;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(int i, String str) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(C7088k c7088k) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
    }

    public C9989a(Context context, ViewGroup viewGroup, C8571mj c8571mj, C7088k c7088k, String str, int i) {
        super(context, viewGroup, c8571mj, c7088k, str, i);
        this.f44938p = false;
        this.f44937e = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f44940td = true;
        this.f44942yz = new AtomicBoolean();
        this.f44941ww = System.currentTimeMillis();
    }

    @Override // com.byazt.p662ss.AbstractC10005vf
    /* JADX INFO: renamed from: l */
    public void mo48216l() {
        try {
            this.f45015lg = C9488fo.m45371vf(this.f45011i);
            JSONObject jSONObjectM28256jg = this.f45011i.m28256jg();
            this.f44939pw = new InterfaceC7192dt() { // from class: com.byazt.sql.a.1
                @Override // com.byazt.bfq.InterfaceC7192dt
                /* JADX INFO: renamed from: vf */
                public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                    if (!z) {
                        if (C9989a.this.f45017ot.get() <= 0) {
                            C9989a.this.f45006dt.m39598vf(-3, "ad meta info load fail");
                            if (C9989a.this.f45024w != null) {
                                C9989a.this.f45024w.mo40237vf(-3);
                                return;
                            }
                            return;
                        }
                        C9989a.this.f45017ot.get();
                        C9989a.this.f45017ot.decrementAndGet();
                        C9989a.this.mo48216l();
                        return;
                    }
                    if (list == null || list.size() <= 0) {
                        if (C9989a.this.f45017ot.get() <= 0) {
                            if (C9989a.this.f45024w != null) {
                                C9989a.this.f45024w.mo40237vf(-2);
                                return;
                            }
                            return;
                        } else {
                            C9989a.this.f45017ot.get();
                            C9989a.this.f45017ot.decrementAndGet();
                            C9989a.this.mo48216l();
                            return;
                        }
                    }
                    C9989a.this.m48194a(list);
                }
            };
            C7088k c7088k = this.f45011i;
            if (c7088k == null || c7088k.m28290ls() == null || this.f45011i.m28290ls().m48241t() == null || this.f45011i.m28290ls().m48241t().optInt("use_gnd_prefetch", 0) == 1) {
                if (C8129a.m36552vf().m36561vf(this.f45011i, this.f44939pw)) {
                    return;
                }
            }
            C7088k c7088k2 = this.f45011i;
            C9528a.m45665vf(c7088k2, jSONObjectM28256jg, this.f44939pw, c7088k2.m28208fy());
        } catch (Exception e) {
            if (this.f45017ot.get() <= 0) {
                this.f45006dt.m39598vf(-3, e.getMessage());
                InterfaceC10937vf interfaceC10937vf = this.f45024w;
                if (interfaceC10937vf != null) {
                    interfaceC10937vf.mo40237vf(-3);
                    return;
                }
                return;
            }
            this.f45017ot.get();
            this.f45017ot.decrementAndGet();
            mo48216l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48194a(@NonNull List<C7088k> list) {
        this.f45020qa = list.size();
        this.f45005cz = list.size();
        this.f45012jq = m48308h();
        C7088k c7088k = list.get(0);
        if (c7088k != null) {
            this.f45010h = c7088k.m28256jg();
        }
        this.f45009g = m48310vf(list);
        C10002i.m48295vf(this.f45023vf, new C10002i.vf() { // from class: com.byazt.sql.a.2
            @Override // com.byazt.p662ss.C10002i.vf
            /* JADX INFO: renamed from: vf */
            public void mo48229vf(JSONObject jSONObject) {
                if (jSONObject == null) {
                    C9989a.this.f45006dt.m39598vf(-1, "template info load fail");
                    if (C9989a.this.f45024w != null) {
                        C9989a.this.f45024w.mo40237vf(-1);
                        return;
                    }
                    return;
                }
                C9989a c9989a = C9989a.this;
                c9989a.m48318vf(jSONObject, (List<C9791t>) c9989a.f45009g);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m48220t(boolean z) {
        this.f44938p = z;
        C10319a c10319a = this.f44936cp;
        if (c10319a != null) {
            c10319a.m50416dt(z);
        }
    }

    @Override // com.byazt.p662ss.AbstractC10005vf
    /* JADX INFO: renamed from: z */
    public List<C9791t> mo48228z() {
        this.f45009g = new ArrayList();
        JSONObject jSONObjectM28288ll = this.f45011i.m28288ll();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", "android");
            jSONObjectM28288ll.put("env_info", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        this.f45009g.add(new C9791t(jSONObjectM28288ll, -2134548432));
        return this.f45009g;
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48222vf(int i, int i2) {
        if (i2 > 0) {
            this.f45008fo.set(1);
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48224vf(RecyclerView recyclerView, int i) {
        if (C9488fo.m45365a(this.f45011i)) {
            m48226w(i);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m48226w(int i) {
        if (i == 0) {
            if (this.f44942yz.get()) {
                return;
            }
            this.f44937e.sendEmptyMessageDelayed(10081, 5000L);
            return;
        }
        if (this.f44942yz.get()) {
            InterfaceC10000a interfaceC10000a = this.f45022tn;
            if (interfaceC10000a != null) {
                interfaceC10000a.mo40239a();
            }
            this.f44942yz.set(false);
        }
        this.f44937e.removeMessages(10081);
        this.f44937e.removeMessages(10082);
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48223vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, int i, View view, C9791t c9791t) {
        if (c9791t == null || c9791t.m47209vf() == null) {
            return;
        }
        int iHashCode = c9791t.m47209vf().hashCode();
        if (this.f45027z.get(Integer.valueOf(iHashCode)) != null && this.f45027z.containsKey(Integer.valueOf(iHashCode)) && this.f45027z.get(Integer.valueOf(iHashCode)).booleanValue()) {
            return;
        }
        m48317vf(c9791t.m47209vf());
        if (i == this.f45012jq) {
            m48312vf(abstractViewOnTouchListenerC8137t);
        }
        this.f45027z.put(Integer.valueOf(iHashCode), Boolean.TRUE);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("is_slide", 1);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (this.f45008fo.get() == 1) {
            C8567dt.m39496vf(this.f45011i, this.f45014l, "ugeno_coin_eCommerce_is_slide", jSONObject);
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: i */
    public void mo48214i(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        JSONObject jSONObjectM36676fo;
        if (abstractViewOnTouchListenerC8137t == null || (jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo()) == null) {
            return;
        }
        InterfaceC9095jq.vf vfVarM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("video_".concat(String.valueOf(jSONObjectM36676fo.optInt("image_mode"))));
        if (vfVarM36670dt instanceof C10319a) {
            C10319a c10319a = (C10319a) vfVarM36670dt;
            this.f44936cp = c10319a;
            c10319a.m50416dt(this.f44938p);
            this.f44936cp.m50413au();
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: w */
    public void mo48227w(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        JSONObject jSONObjectM36676fo;
        if (abstractViewOnTouchListenerC8137t == null || (jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo()) == null) {
            return;
        }
        InterfaceC9095jq.vf vfVarM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("video_".concat(String.valueOf(jSONObjectM36676fo.optInt("image_mode"))));
        if (vfVarM36670dt instanceof C10319a) {
            ((C10319a) vfVarM36670dt).m50420tc();
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10004t
    /* JADX INFO: renamed from: t */
    public void mo48219t(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C7088k c7088kM44827vf;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        if (abstractViewOnTouchListenerC8137t.m36676fo().has("ugen_sub_meta")) {
            c7088kM44827vf = C9416vf.m44827vf(abstractViewOnTouchListenerC8137t.m36676fo().optJSONObject("ugen_sub_meta"));
        } else {
            c7088kM44827vf = C9416vf.m44827vf(abstractViewOnTouchListenerC8137t.m36676fo());
        }
        if (c7088kM44827vf != null) {
            m48311vf(c7088kM44827vf, abstractViewOnTouchListenerC8137t);
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
        C10319a c10319a = this.f44936cp;
        if (c10319a == null) {
            C8826qa.m41125dt("BasePageInflater", "onChangeVideoState,mVideoComponent is null !!!!!!!!!!!!");
        } else if (i == 2) {
            c10319a.m50424xp();
        } else if (i == 3) {
            c10319a.m50414dd();
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i != 10081) {
            if (i != 10082) {
                return;
            }
            if (this.f44942yz.get()) {
                m48225vf("\"需要下滑浏览更多才能领取奖励哦\"");
                this.f44937e.sendEmptyMessageDelayed(10082, 6000L);
                return;
            } else {
                this.f44937e.removeMessages(10082);
                return;
            }
        }
        InterfaceC10000a interfaceC10000a = this.f45022tn;
        if (interfaceC10000a != null) {
            interfaceC10000a.mo40240vf();
            this.f44942yz.set(true);
            m48225vf("\"需要下滑浏览更多才能领取奖励哦\"");
            this.f44937e.sendEmptyMessageDelayed(10082, 6000L);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48225vf(String str) {
        ViewGroup viewGroup = this.f45021t;
        if (viewGroup == null || !viewGroup.isShown()) {
            return;
        }
        C8820mg.m41050a(this.f45002a, str, 0, 49, 0, 60);
    }

    /* JADX INFO: renamed from: qa */
    public void m48218qa() {
        ScrollView scrollView = new ScrollView(this.f45002a);
        LinearLayout linearLayout = new LinearLayout(this.f45002a);
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(this.f45002a);
        C8819lg.m41042vf(this.f45002a, "tt_ecomm_page_backup_img", imageView, 320);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        layoutParams.leftMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        layoutParams.rightMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        linearLayout.addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(this.f45002a);
        imageView2.setScaleType(scaleType);
        C8819lg.m41042vf(this.f45002a, "tt_ecomm_page_backup_img", imageView2, 320);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        layoutParams2.leftMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        layoutParams2.rightMargin = C11112ab.m54256t(this.f45002a, 10.0f);
        linearLayout.addView(imageView2, layoutParams2);
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        this.f45021t.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: cz */
    public void m48212cz() {
        m48215jq();
        if (this.f44940td) {
            this.f44940td = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.f44941ww);
                jSONObject.put("end", System.currentTimeMillis());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            C8567dt.m39492vf(this.f45011i, "landingpage", "agg_stay_page", new InterfaceC10342vf() { // from class: com.byazt.sql.a.3
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m48215jq() {
        Handler handler = this.f44937e;
        if (handler != null) {
            handler.removeMessages(10081);
            this.f44937e.removeMessages(10082);
        }
    }

    /* JADX INFO: renamed from: tn */
    public void m48221tn() {
        this.f44937e.removeMessages(10082);
    }

    /* JADX INFO: renamed from: c */
    public void m48211c() {
        if (C9488fo.m45365a(this.f45011i)) {
            this.f44937e.sendEmptyMessageDelayed(10081, 5000L);
        }
    }

    @Override // com.byazt.p662ss.AbstractC10005vf
    /* JADX INFO: renamed from: lg */
    public void mo48217lg() {
        super.mo48217lg();
        C8129a.m36552vf().m36558a(this.f45011i);
        m48215jq();
    }
}
