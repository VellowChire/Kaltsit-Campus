package com.byazt.p393go;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.alibaba.wireless.security.SecExceptionCode;
import com.amap.api.services.core.AMapException;
import com.byazt.bvr.AbstractC7295vf;
import com.byazt.bvr.C7288dt;
import com.byazt.bvr.C7289fo;
import com.byazt.bvr.C7293mj;
import com.byazt.bvr.C7294t;
import com.byazt.bvr.C7297y;
import com.byazt.ckr.C7389w;
import com.byazt.ckr.InterfaceC7384a;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.gsp.C8058a;
import com.byazt.gsp.InterfaceC8060vf;
import com.byazt.ivl.C8457mj;
import com.byazt.kmn.C8661a;
import com.byazt.mcc.C8903a;
import com.byazt.mcc.C8906vf;
import com.byazt.mzf.C9041a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7114td;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7127yq;
import com.byazt.p334dt.C7555a;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7588dt;
import com.byazt.p339dz.C7589i;
import com.byazt.p339dz.C7590t;
import com.byazt.p339dz.C7591vf;
import com.byazt.p339dz.C7592w;
import com.byazt.p349el.C7646t;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.C7843ww;
import com.byazt.p370fm.C7844y;
import com.byazt.p377fu.C7887t;
import com.byazt.p386gf.C7966vf;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8073vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p435ih.C8322a;
import com.byazt.p435ih.C8323dt;
import com.byazt.p435ih.C8324t;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p443ip.C8391vf;
import com.byazt.p452iz.BaseThemeActivity;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8677i;
import com.byazt.p487kp.RewardAuthToastLayout;
import com.byazt.p487kp.RewardFullBaseLayout;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8720i;
import com.byazt.p491kv.C8723t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p542nh.C9141vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9393dt;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9420y;
import com.byazt.p587pl.C9488fo;
import com.byazt.p601qb.SaasAuthRewardDialog;
import com.byazt.p610qo.C9619dt;
import com.byazt.p619qz.C9682a;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p637rs.C9839a;
import com.byazt.p637rs.C9840dt;
import com.byazt.p637rs.C9841t;
import com.byazt.p637rs.InterfaceC9842vf;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10214a;
import com.byazt.p699ui.C10219vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p741wh.AbstractEndCardFrameLayout;
import com.byazt.p759wz.C10635y;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11147xj;
import com.byazt.pny.C9503dt;
import com.byazt.sto.AbstractC10010i;
import com.byazt.sto.C10008a;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.wmo.C10478vf;
import com.byazt.wuj.C10554vf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 51, 52})
public abstract class TTBaseVideoActivity extends BaseThemeActivity implements InterfaceC9804fj.vf, InterfaceC7384a {

    /* JADX INFO: renamed from: a */
    public final HandlerC8813gn f34631a;

    /* JADX INFO: renamed from: ab */
    public C7590t f34632ab;

    /* JADX INFO: renamed from: au */
    public final InterfaceC9842vf f34633au;

    /* JADX INFO: renamed from: b */
    public C8906vf f34634b;

    /* JADX INFO: renamed from: bp */
    public String f34635bp;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f34636c;

    /* JADX INFO: renamed from: cp */
    public boolean f34637cp;

    /* JADX INFO: renamed from: cz */
    public final AtomicBoolean f34638cz;

    /* JADX INFO: renamed from: d */
    public C7591vf.a f34639d;

    /* JADX INFO: renamed from: da */
    public long f34640da;

    /* JADX INFO: renamed from: dd */
    public final InterfaceC8060vf f34641dd;

    /* JADX INFO: renamed from: dg */
    public int f34642dg;

    /* JADX INFO: renamed from: dh */
    public float f34643dh;

    /* JADX INFO: renamed from: dt */
    public final ConcurrentHashMap<Integer, Boolean> f34644dt;

    /* JADX INFO: renamed from: e */
    public long f34645e;

    /* JADX INFO: renamed from: em */
    public AbstractC10010i f34646em;

    /* JADX INFO: renamed from: f */
    public TTBaseVideoActivity f34647f;

    /* JADX INFO: renamed from: fc */
    public final C7966vf.vf f34648fc;

    /* JADX INFO: renamed from: fo */
    public final AtomicBoolean f34649fo;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f34650g;

    /* JADX INFO: renamed from: gn */
    public AbstractEndCardFrameLayout f34651gn;

    /* JADX INFO: renamed from: gq */
    public Double f34652gq;

    /* JADX INFO: renamed from: gt */
    public int f34653gt;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f34654h;

    /* JADX INFO: renamed from: hz */
    public int f34655hz;

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap<Integer, Boolean> f34656i;

    /* JADX INFO: renamed from: if */
    public C8720i f34657if;

    /* JADX INFO: renamed from: jq */
    public final AtomicBoolean f34658jq;

    /* JADX INFO: renamed from: jr */
    public C9041a f34659jr;

    /* JADX INFO: renamed from: ju */
    public final AtomicBoolean f34660ju;

    /* JADX INFO: renamed from: k */
    public int f34661k;

    /* JADX INFO: renamed from: kn */
    public int f34662kn;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f34663l;

    /* JADX INFO: renamed from: lg */
    public final AtomicBoolean f34664lg;

    /* JADX INFO: renamed from: ls */
    public long f34665ls;

    /* JADX INFO: renamed from: m */
    public C8324t f34666m;

    /* JADX INFO: renamed from: mg */
    public C8677i f34667mg;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f34668mj;

    /* JADX INFO: renamed from: mp */
    public AbstractC7295vf f34669mp;

    /* JADX INFO: renamed from: mq */
    public long f34670mq;

    /* JADX INFO: renamed from: my */
    public AbstractC10133a.vf f34671my;

    /* JADX INFO: renamed from: n */
    public C7589i f34672n;

    /* JADX INFO: renamed from: o */
    public AbstractC7748vf.vf f34673o;

    /* JADX INFO: renamed from: oi */
    public String f34674oi;

    /* JADX INFO: renamed from: or */
    public C7591vf.vf f34675or;

    /* JADX INFO: renamed from: ot */
    public boolean f34676ot;

    /* JADX INFO: renamed from: ox */
    public C8323dt f34677ox;

    /* JADX INFO: renamed from: p */
    public boolean f34678p;

    /* JADX INFO: renamed from: po */
    public C7588dt f34679po;

    /* JADX INFO: renamed from: pw */
    public boolean f34680pw;

    /* JADX INFO: renamed from: qa */
    public final AtomicBoolean f34681qa;

    /* JADX INFO: renamed from: r */
    public C7587a f34682r;

    /* JADX INFO: renamed from: s */
    public C7591vf f34683s;

    /* JADX INFO: renamed from: sh */
    public C7555a f34684sh;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f34685t;

    /* JADX INFO: renamed from: tc */
    public boolean f34686tc;

    /* JADX INFO: renamed from: td */
    public RewardFullBaseLayout f34687td;

    /* JADX INFO: renamed from: tn */
    public final AtomicBoolean f34688tn;

    /* JADX INFO: renamed from: u */
    public AbstractC8724vf f34689u;

    /* JADX INFO: renamed from: vc */
    public boolean f34690vc;

    /* JADX INFO: renamed from: vf */
    public final String f34691vf;

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f34692w;

    /* JADX INFO: renamed from: wh */
    public C8073vf f34693wh;

    /* JADX INFO: renamed from: ww */
    public int f34694ww;

    /* JADX INFO: renamed from: x */
    public long f34695x;

    /* JADX INFO: renamed from: xj */
    public C7592w f34696xj;

    /* JADX INFO: renamed from: xp */
    public final AtomicBoolean f34697xp;

    /* JADX INFO: renamed from: xz */
    public AtomicBoolean f34698xz;

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f34699y;

    /* JADX INFO: renamed from: yf */
    public C10008a f34700yf;

    /* JADX INFO: renamed from: yq */
    public int f34701yq;

    /* JADX INFO: renamed from: yz */
    public C8673a f34702yz;

    /* JADX INFO: renamed from: z */
    public final AtomicBoolean f34703z;

    /* JADX INFO: renamed from: dt */
    public void mo35880dt(int i) {
    }

    /* JADX INFO: renamed from: mg */
    public int mo35908mg() {
        return 0;
    }

    /* JADX INFO: renamed from: oi */
    public void mo35914oi() {
    }

    /* JADX INFO: renamed from: t */
    public void mo35925t(int i) {
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo35927t(boolean z);

    /* JADX INFO: renamed from: td */
    public abstract void mo35929td();

    /* JADX INFO: renamed from: vf */
    public String mo35932vf() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo35944vf(String str, Bundle bundle);

    /* JADX INFO: renamed from: ww */
    public abstract boolean mo35951ww();

    /* JADX INFO: renamed from: y */
    public void mo35956y(int i) {
    }

    /* JADX INFO: renamed from: yz */
    public boolean mo35958yz() {
        return false;
    }

    public TTBaseVideoActivity() {
        this.f34691vf = mo35951ww() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.f34631a = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f34685t = new AtomicBoolean(false);
        this.f34644dt = new ConcurrentHashMap<>();
        this.f34656i = new ConcurrentHashMap<>();
        this.f34692w = new AtomicBoolean(false);
        this.f34668mj = new AtomicBoolean(false);
        this.f34699y = new AtomicBoolean(false);
        this.f34697xp = new AtomicBoolean(false);
        this.f34650g = new AtomicBoolean(false);
        this.f34649fo = new AtomicBoolean(false);
        this.f34703z = new AtomicBoolean(false);
        this.f34663l = new AtomicBoolean(false);
        this.f34660ju = new AtomicBoolean(false);
        this.f34654h = new AtomicBoolean(false);
        this.f34664lg = new AtomicBoolean(false);
        this.f34681qa = new AtomicBoolean(false);
        this.f34638cz = new AtomicBoolean(false);
        this.f34658jq = new AtomicBoolean(false);
        this.f34688tn = new AtomicBoolean(false);
        this.f34636c = new AtomicBoolean(false);
        this.f34694ww = -1;
        this.f34665ls = 0L;
        this.f34695x = 0L;
        this.f34662kn = 1;
        this.f34652gq = null;
        this.f34670mq = 0L;
        this.f34690vc = false;
        this.f34673o = new AbstractC7748vf.vf() { // from class: com.byazt.go.TTBaseVideoActivity.1
            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34051vf() {
                TTBaseVideoActivity.this.f34631a.removeMessages(300);
                TTBaseVideoActivity.this.m35919qa();
                if (!TTBaseVideoActivity.this.f34696xj.m32635l()) {
                    C7592w c7592w = TTBaseVideoActivity.this.f34696xj;
                    c7592w.m32617a(c7592w.m32637mg() + 1000);
                }
                if (TTBaseVideoActivity.this.f34669mp.mo30356w() && !TTBaseVideoActivity.this.f34696xj.m32635l()) {
                    TTBaseVideoActivity.this.f34667mg.m40169a(true);
                }
                TTBaseVideoActivity.this.m35954xp();
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34052vf(int i, String str) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.f34637cp) {
                    tTBaseVideoActivity.f34631a.removeMessages(300);
                    TTBaseVideoActivity.this.m35899ju();
                    TTBaseVideoActivity.this.f34696xj.m32653vf(5);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    tTBaseVideoActivity2.m35866a(tTBaseVideoActivity2.f34696xj.m32620a());
                }
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: a */
            public void mo34049a() {
                TTBaseVideoActivity.this.f34631a.removeMessages(300);
                TTBaseVideoActivity.this.m35919qa();
                TTBaseVideoActivity.this.m35945vf(false, false);
                TTBaseVideoActivity.this.f34696xj.m32653vf(6);
                TTBaseVideoActivity.this.f34696xj.m32629g();
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34053vf(long j, long j2) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity.f34637cp && tTBaseVideoActivity.f34696xj.m32620a()) {
                    TTBaseVideoActivity.this.f34696xj.m32662vf((Map<String, Object>) null);
                }
                boolean z = true;
                if (TTBaseVideoActivity.this.f34682r.m32513xj()) {
                    TTBaseVideoActivity.this.f34696xj.m32648t(true);
                    return;
                }
                TTBaseVideoActivity.this.f34631a.removeMessages(300);
                if (j != TTBaseVideoActivity.this.f34696xj.m32637mg()) {
                    TTBaseVideoActivity.this.m35919qa();
                }
                if (TTBaseVideoActivity.this.f34696xj.m32620a() || j2 == j) {
                    TTBaseVideoActivity.this.f34696xj.m32617a(j);
                    if (TTBaseVideoActivity.this.m35856wh()) {
                        TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                        C8677i c8677i = tTBaseVideoActivity2.f34667mg;
                        String strValueOf = String.valueOf(tTBaseVideoActivity2.f34696xj.m32671yz());
                        int iM32637mg = (int) (TTBaseVideoActivity.this.f34696xj.m32637mg() / 1000);
                        if (j != j2 && !TTBaseVideoActivity.this.f34696xj.m32640n()) {
                            z = false;
                        }
                        c8677i.m40191vf(strValueOf, iM32637mg, 0, z);
                    }
                    TTBaseVideoActivity.this.mo35925t(0);
                    TTBaseVideoActivity.this.mo35914oi();
                    TTBaseVideoActivity.this.f34669mp.mo30455ot();
                }
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: t */
            public void mo34050t() {
                C8720i c8720i = TTBaseVideoActivity.this.f34657if;
                if (c8720i == null || c8720i.m40412vf() == null) {
                    return;
                }
                TTBaseVideoActivity.this.f34657if.m40412vf().mo38866vf();
            }
        };
        this.f34689u = new AbstractC8724vf() { // from class: com.byazt.go.TTBaseVideoActivity.12
            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34596vf(ViewGroup viewGroup) {
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30488vf(int i) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30488vf(i);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public long mo30485vf() {
                return TTBaseVideoActivity.this.f34669mp.m30458sh().mo30485vf();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public int mo30474a() {
                return TTBaseVideoActivity.this.f34669mp.m30458sh().mo30474a();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public int mo30483t() {
                return TTBaseVideoActivity.this.f34669mp.m30458sh().mo30483t();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30476dt() {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30476dt();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: a */
            public void mo30475a(int i) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30475a(i);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: i */
            public void mo30480i() {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30480i();
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30489vf(int i, String str) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30489vf(i, str);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            public void setPauseFromExpressView(boolean z) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().setPauseFromExpressView(z);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30486vf(float f) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30486vf(f);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: t */
            public void mo30484t(int i) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30484t(i);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34593vf(View view) {
                TTBaseVideoActivity.this.mo31124vf(2);
                C8723t.m40420a(TTBaseVideoActivity.this.f37357fj, C7114td.m28838mj(TTBaseVideoActivity.this.f37357fj), true, null);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: dt */
            public void mo30477dt(int i) {
                TTBaseVideoActivity.this.mo35925t(i);
            }

            @Override // com.byazt.p370fm.InterfaceC7845z
            /* JADX INFO: renamed from: vf */
            public void mo30490vf(C7088k c7088k) {
                TTBaseVideoActivity.this.f34669mp.m30458sh().mo30490vf(c7088k);
            }

            @Override // com.byazt.p491kv.AbstractC8724vf
            /* JADX INFO: renamed from: vf */
            public void mo34595vf(View view, int i, InterfaceC8047t interfaceC8047t, C7097mq c7097mq) {
                boolean zOptBoolean;
                C7076fo c7076fo;
                if (TTBaseVideoActivity.this.f34646em != null) {
                    if (interfaceC8047t instanceof C7072e) {
                        C7072e c7072e = (C7072e) interfaceC8047t;
                        c7076fo = new C7076fo();
                        c7076fo.m27889vf(c7072e.f28942vf);
                        c7076fo.m27854a(c7072e.f28926a);
                        c7076fo.m27883t(c7072e.f28940t);
                        c7076fo.m27863dt(c7072e.f28929dt);
                        c7076fo.m27891vf(c7072e.f28933i);
                        c7076fo.m27856a(c7072e.f28943w);
                        c7076fo.m27859a(c7072e.f28937lg);
                        zOptBoolean = c7072e.m27781vf().optBoolean("isLottieInternalClick", false);
                    } else {
                        c7076fo = null;
                        zOptBoolean = false;
                    }
                    TTBaseVideoActivity.this.f34646em.mo30494vf(view, c7076fo);
                } else {
                    zOptBoolean = false;
                }
                C8723t.m40428vf(TTBaseVideoActivity.this.f37357fj, (AbstractC7087ju) c7097mq, false, (JSONObject) null, zOptBoolean);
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
                    TTBaseVideoActivity.this.f34646em.mo30494vf(view, c7076fo);
                }
                if (i == 1) {
                    TTBaseVideoActivity.this.f34646em.mo30494vf(view, c7076fo);
                }
            }
        };
        this.f34648fc = new C7966vf.vf() { // from class: com.byazt.go.TTBaseVideoActivity.16
            @Override // com.byazt.p386gf.C7966vf.vf
            public boolean getHasUseCustomizeVideo() {
                return false;
            }

            @Override // com.byazt.p386gf.C7966vf.vf
            public C7966vf getVideoModel() {
                C7966vf c7966vf = new C7966vf();
                C7592w c7592w = TTBaseVideoActivity.this.f34696xj;
                if (c7592w != null) {
                    c7966vf.f34338mj = c7592w.m32645qa();
                    c7966vf.f34340vf = TTBaseVideoActivity.this.f34696xj.m32665vf();
                    c7966vf.f34342y = TTBaseVideoActivity.this.f34676ot;
                }
                return c7966vf;
            }
        };
        this.f34633au = new C9839a(new InterfaceC9842vf.vf() { // from class: com.byazt.go.TTBaseVideoActivity.17
            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            public TTBaseVideoActivity getActivity() {
                return TTBaseVideoActivity.this.f34647f;
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: vf */
            public RewardFullBaseLayout mo35968vf() {
                return TTBaseVideoActivity.this.f34687td;
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: a */
            public boolean mo35961a() {
                return TTBaseVideoActivity.this.mo35951ww();
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: t */
            public C7088k mo35967t() {
                return TTBaseVideoActivity.this.f37357fj;
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: dt */
            public boolean mo35962dt() {
                return TTBaseVideoActivity.this.f34686tc;
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: i */
            public int mo35965i() {
                return TTBaseVideoActivity.this.f34669mp.m30472yz();
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: w */
            public int mo35971w() {
                return TTBaseVideoActivity.this.f34669mp.m30469w(true);
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: mj */
            public boolean mo35966mj() {
                return TTBaseVideoActivity.this.f34688tn.get();
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: y */
            public boolean mo35972y() {
                return TTBaseVideoActivity.this.m35913o();
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: g */
            public boolean mo35964g() {
                return TTBaseVideoActivity.this.f34669mp.m30446if();
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo35970vf(int i, int i2) {
                if (i == 3) {
                    TTBaseVideoActivity.this.m35892h(2);
                }
                TTBaseVideoActivity.this.m35935vf(i, i2);
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo35969vf(int i) {
                if (i == 3) {
                    TTBaseVideoActivity.this.m35905lg(2);
                }
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: fo */
            public void mo35963fo() {
                AbstractC7295vf abstractC7295vf = TTBaseVideoActivity.this.f34669mp;
                if (abstractC7295vf instanceof C7289fo) {
                    ((C7289fo) abstractC7295vf).m30343kn();
                }
            }

            @Override // com.byazt.p637rs.InterfaceC9842vf.vf
            /* JADX INFO: renamed from: z */
            public void mo35973z() {
                AbstractC7295vf abstractC7295vf = TTBaseVideoActivity.this.f34669mp;
                if (abstractC7295vf instanceof C7289fo) {
                    ((C7289fo) abstractC7295vf).m30341hz();
                }
            }
        });
        this.f34641dd = new C8058a(new InterfaceC8060vf.vf() { // from class: com.byazt.go.TTBaseVideoActivity.18
            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            public Activity getActivity() {
                return TTBaseVideoActivity.this.f34647f;
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: vf */
            public C7088k mo35978vf() {
                return TTBaseVideoActivity.this.f37357fj;
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: a */
            public String mo35974a() {
                return TTBaseVideoActivity.this.f34635bp;
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: t */
            public void mo35977t() {
                TTBaseVideoActivity.this.finish();
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo35979vf(int i, TTProgressBar tTProgressBar) {
                try {
                    TTBaseVideoActivity.this.f34687td.m40121vf(i, tTProgressBar);
                } catch (Exception unused) {
                }
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo35980vf(boolean z, String str, String str2) {
                if (C11134ot.m54451t(TTBaseVideoActivity.this.f37357fj)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("visible", z);
                    jSONObject.put("entrance_text", C7127yq.m29112vf(TTBaseVideoActivity.this.f37357fj, str, str2));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                TTBaseVideoActivity.this.f34667mg.m40192vf("showPlayAgainEntrance", jSONObject);
                TTBaseVideoActivity.this.f34682r.m32507vf(jSONObject);
                if (TTBaseVideoActivity.this.f34682r.m32513xj()) {
                    return;
                }
                TTBaseVideoActivity.this.f34672n.m32544mj(z);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.f34672n.m32553vf(C7127yq.m29112vf(tTBaseVideoActivity.f37357fj, str, str2));
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: dt */
            public void mo35975dt() {
                TTBaseVideoActivity.this.m35884f();
            }

            @Override // com.byazt.gsp.InterfaceC8060vf.vf
            /* JADX INFO: renamed from: i */
            public void mo35976i() {
                C7592w c7592w = TTBaseVideoActivity.this.f34696xj;
                if (c7592w != null) {
                    c7592w.m32638mj();
                }
            }
        });
        this.f34698xz = new AtomicBoolean(true);
    }

    @Override // com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        C8457mj.m38671a(this);
        super.onCreate(bundle);
        this.f34647f = this;
        m35823d();
        mo35940vf(getIntent());
        m35864a(bundle);
        m35863a(getIntent());
        if (mo35947vf(bundle)) {
            m35837kn();
            m35843or();
            m35830gq();
            m35888g();
            this.f34669mp.m30465vf(this.f34655hz, this.f34653gt);
            setContentView(this.f34687td);
            mo35879dt();
            this.f34669mp.m30433a();
            C8677i c8677i = this.f34667mg;
            if (c8677i != null) {
                c8677i.m40188vf(this.f34648fc);
            }
            if (m35859yf()) {
                this.f34677ox = new C8323dt();
            }
            SaasAuthRewardDialog saasAuthRewardDialog = (SaasAuthRewardDialog) findViewById(2114387968);
            if (saasAuthRewardDialog != null) {
                saasAuthRewardDialog.m45873vf(this.f37357fj, this.f34691vf, mo35951ww() ? 7 : 5);
            }
            if (C7110s.m28771a(mo35951ww(), this.f37357fj, true)) {
                m35922s().getSceneFrameContainer().post(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.19
                    @Override // java.lang.Runnable
                    public void run() {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, TTBaseVideoActivity.this.m35922s().getSceneFrameContainer().getHeight(), 0.0f);
                        translateAnimation.setDuration(300L);
                        translateAnimation.setFillAfter(true);
                        TTBaseVideoActivity.this.m35922s().getSceneFrameContainer().startAnimation(translateAnimation);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: yf */
    private boolean m35859yf() {
        if (this.f37357fj != null && C9285a.m43852vf().m43854a(this.f37357fj)) {
            String strMo28352qa = this.f37357fj.mo28352qa();
            if (TextUtils.isEmpty(strMo28352qa)) {
                return false;
            }
            try {
                return new JSONObject(strMo28352qa).optInt("saas_play_time_type") == 1;
            } catch (JSONException e) {
                C8826qa.m41123a("TTBaseVideoActivity", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m35823d() {
        this.f34687td = new RewardFullBaseLayout(this.f34647f);
        this.f34672n = new C7589i(this.f34647f);
        this.f34682r = new C7587a(this.f34647f);
        this.f34683s = new C7591vf(this.f34647f);
        this.f34696xj = new C7592w(this.f34647f);
        this.f34679po = new C7588dt(this.f34647f);
        this.f34632ab = new C7590t(this.f34647f);
    }

    /* JADX INFO: renamed from: a */
    public void mo35861a() {
        finish();
    }

    /* JADX INFO: renamed from: t */
    public void m35924t() {
        this.f34696xj.m32627fj();
        this.f34696xj.m32653vf(2);
        this.f34696xj.m32629g();
        m35891h();
        m35950w(2);
    }

    public void onSkipBorderClick(View view) {
        this.f34669mp.mo30353vf(view);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo35947vf(Bundle bundle) {
        this.f34683s.m32600vf(this.f37357fj, this.f34691vf, this.f34635bp);
        if (bundle != null) {
            this.f34683s.m32598vf();
        }
        C9393dt.m44375vf().m44380a(this.f37357fj);
        if (this.f37357fj != null) {
            return true;
        }
        C8826qa.m41125dt("TTBaseVideoActivity", "mMaterialMeta is null , no data to display ,the TTBaseVideoActivity finished !!");
        mo35861a();
        return false;
    }

    /* JADX INFO: renamed from: or */
    private void m35843or() {
        AbstractC7295vf abstractC7295vfM30331vf = C7288dt.m30331vf(this.f34647f, this.f37357fj);
        this.f34669mp = abstractC7295vfM30331vf;
        if (abstractC7295vfM30331vf == null) {
            C8826qa.m41125dt("TTBaseVideoActivity", "initAdType failed , finish activity");
            finish();
            return;
        }
        abstractC7295vfM30331vf.getClass();
        if (!C7110s.m28771a(mo35951ww(), this.f37357fj, true)) {
            this.f34676ot = this.f37357fj.m28388sz() == 1;
        }
        this.f34669mp.m30466vf(this.f34672n, this.f34696xj, this.f34682r, this.f34679po, this.f34683s);
        C8324t c8324t = new C8324t(mo35951ww(), this.f37357fj, this.f34696xj, this.f34669mp);
        this.f34666m = c8324t;
        c8324t.m38199a(this.f34642dg);
        this.f34669mp.m30468vf(this.f34691vf, this.f34676ot, mo35951ww(), this.f34666m);
        this.f34669mp.mo30358y();
    }

    /* JADX INFO: renamed from: dh */
    private void m35825dh() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || this.f34687td == null) {
            return;
        }
        String strMo28352qa = c7088k.mo28352qa();
        if (TextUtils.isEmpty(strMo28352qa)) {
            return;
        }
        try {
            int iOptInt = new JSONObject(strMo28352qa).optInt("auth_reward_gold");
            if (iOptInt > 0) {
                this.f34687td.addView(new RewardAuthToastLayout(this.f34647f, iOptInt));
            }
        } catch (JSONException e) {
            C8826qa.m41123a("TTBaseVideoActivity", e);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void mo35879dt() {
        this.f34687td.m40122vf(this.f34669mp);
        m35825dh();
        this.f34702yz = this.f34669mp.mo30351vf(mo35951ww());
        this.f34667mg = this.f34669mp.m30449l();
        this.f34651gn = this.f34669mp.m30448ju();
        this.f34702yz.mo40138vf();
        m35909mj();
        this.f34702yz.mo40141vf(this.f34646em, this.f34700yf);
        this.f34702yz.mo40139vf(this.f34683s.m32596mj());
        this.f34672n.m32550vf(this.f37357fj, this.f34682r, mo35951ww(), this.f34646em);
        this.f34672n.m32540dt(this.f34676ot);
        if (this.f34683s.m32597t()) {
            ((C9957vf) this.f34646em.m48344vf(C9957vf.class)).m48087vf(this.f34683s.m32593a());
            this.f34683s.m32602vf(this.f34675or);
        }
        this.f34683s.m32601vf(this.f34639d);
        this.f34683s.m32603vf(this.f34648fc);
        this.f34682r.m32502vf(this.f34672n, this.f34683s, mo35951ww(), this.f34691vf, this.f34655hz, this.f34653gt);
        this.f34682r.m32501vf(this.f37357fj, this.f34646em, this.f34648fc.getVideoModel(), this.f34651gn);
        this.f34679po.m32529vf(this.f34682r, this.f37357fj, this.f34691vf, this.f34672n);
        this.f34632ab.m32571vf(this.f37357fj, this.f34691vf, this.f34702yz.m40132ju());
        this.f34696xj.m32657vf(this.f37357fj);
        this.f34693wh = new C8073vf();
        this.f34657if = new C8720i(this.f37357fj, this.f34689u);
        this.f34659jr = new C9041a(this.f34691vf);
        this.f34634b = new C8906vf(this.f37357fj, this.f34647f);
    }

    /* JADX INFO: renamed from: i */
    public void m35894i() {
        C7587a c7587a;
        JSONObject jSONObject = new JSONObject();
        try {
            AbstractC7295vf abstractC7295vf = this.f34669mp;
            if (abstractC7295vf != null) {
                jSONObject.put("reward_full_scene_type", abstractC7295vf.mo30347n());
            }
        } catch (Exception unused) {
        }
        C10944h.m53426vf().m53475vf(this.f37357fj, "stats_reward_full_show_endcard", jSONObject);
        if (isDestroyed() || isFinishing() || (c7587a = this.f34682r) == null || c7587a.m32513xj()) {
            return;
        }
        if (!C7115tn.m28849dt(this.f37357fj)) {
            this.f34682r.m32468dt(true);
        }
        this.f34669mp.mo30349pw();
        if (this.f34669mp instanceof C7289fo) {
            this.f34633au.mo47276a(true);
            this.f34633au.mo47290w();
        }
        if (!(this.f34669mp instanceof C7293mj) || !this.f34682r.m32464c() || (this.f34669mp instanceof C7297y)) {
            this.f34682r.m32465cp();
        }
        this.f34672n.m32555vf(true);
        this.f34679po.m32530vf(this.f34676ot);
        this.f34682r.m32480l();
        if ((this.f34669mp instanceof C7293mj) && this.f34682r.m32482mg()) {
            this.f34682r.m32473g();
            return;
        }
        this.f34672n.m32548vf(2);
        C7555a c7555a = this.f34684sh;
        if (c7555a != null) {
            c7555a.resetDislikeStatus();
        }
        AbstractC10133a.vf vfVar = this.f34671my;
        if (vfVar != null) {
            vfVar.m49479i();
        }
        C8673a c8673a = this.f34702yz;
        if (c8673a != null) {
            c8673a.m40131i(8);
        }
        this.f34682r.m32494t(false);
        if (this.f34682r.m32466cz()) {
            if (!C7104ox.m28728z(this.f37357fj) && !C11134ot.m54447a(this.f37357fj)) {
                this.f34682r.m32509vf(true, 0, (String) null);
            }
            this.f34682r.m32475h();
            this.f34631a.sendEmptyMessageDelayed(500, 100L);
            return;
        }
        if (!C7104ox.m28728z(this.f37357fj)) {
            this.f34682r.m32509vf(false, 408, "end_card_timeout");
        }
        this.f34682r.m32477i(true);
        this.f34696xj.m32670y();
    }

    /* JADX INFO: renamed from: w */
    public void m35949w() {
        if (!this.f34669mp.mo30327xp()) {
            if (C11134ot.m54450mj(this.f37357fj)) {
                return;
            }
            m35867a(true, true);
        } else {
            if (m35868a(this.f34696xj.m32667w(), false)) {
                return;
            }
            m35945vf(true, true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35946vf(long j, boolean z) {
        if (!this.f34696xj.m32623cp()) {
            return false;
        }
        if (!z || !this.f34696xj.m32642p()) {
            m35842my();
        }
        boolean zM32666vf = this.f34696xj.m32666vf(j, this.f34676ot, this.f34669mp.m30440e());
        if (zM32666vf && !z) {
            if (C11134ot.m54450mj(this.f37357fj)) {
                return true;
            }
            m35867a(true, true);
        }
        return zM32666vf;
    }

    /* JADX INFO: renamed from: mj */
    public void m35909mj() {
        AbstractC10010i abstractC10010i = new AbstractC10010i(this.f34647f, this.f37357fj, this.f34691vf, mo35951ww() ? 7 : 5) { // from class: com.byazt.go.TTBaseVideoActivity.20
            @Override // com.byazt.sto.AbstractC10010i, com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                if (TTBaseVideoActivity.this.f37357fj != null && TTBaseVideoActivity.this.f37357fj.m28362qw() == 1 && TTBaseVideoActivity.this.f34667mg != null) {
                    if (c7076fo == null) {
                        c7076fo = new C7076fo();
                    }
                    c7076fo.m27853a(TTBaseVideoActivity.this.f34667mg.m40194w() ? TTBaseVideoActivity.this.f34667mg.m40173fo() : (byte) 0);
                }
                super.mo30494vf(view, c7076fo);
                C10214a c10214a = (C10214a) this.f45088y.m49867vf(C10214a.class);
                if (c10214a == null || !c10214a.m49861a(view)) {
                    return;
                }
                TTBaseVideoActivity.this.mo31124vf(2);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.f34683s.m32599vf(view, tTBaseVideoActivity.f34675or, c7076fo);
            }
        };
        this.f34646em = abstractC10010i;
        if (this.f34643dh != 100.0f) {
            ((C9957vf) abstractC10010i.m48344vf(C9957vf.class)).m48090vf(this.f34648fc);
        }
        m35942vf((C8153t) this.f34646em.m48344vf(C8153t.class));
        this.f34646em.m48341vf(this.f34702yz.m40132ju());
        ((C8154vf) this.f34646em.m48344vf(C8154vf.class)).m36853vf(m35901k());
        C10008a c10008a = new C10008a(this.f34647f, this.f37357fj, this.f34691vf, mo35951ww() ? 7 : 5) { // from class: com.byazt.go.TTBaseVideoActivity.21
            @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                TTBaseVideoActivity.this.f34632ab.m32570vf(view, c7076fo);
            }
        };
        this.f34700yf = c10008a;
        m35942vf((C8153t) c10008a.m48344vf(C8153t.class));
        this.f34675or = new C7591vf.vf() { // from class: com.byazt.go.TTBaseVideoActivity.22
            @Override // com.byazt.p339dz.C7591vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo32615vf(String str, JSONObject jSONObject) {
                TTBaseVideoActivity.this.f34632ab.m32573vf(str, jSONObject);
            }

            @Override // com.byazt.p339dz.C7591vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo32614vf(View view, C7076fo c7076fo) {
                TTBaseVideoActivity.this.f34632ab.m32570vf(view, c7076fo);
            }
        };
        this.f34639d = new C7591vf.a() { // from class: com.byazt.go.TTBaseVideoActivity.2
            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: vf */
            public void mo32609vf(boolean z) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32498vf(1, 0);
                }
                TTBaseVideoActivity.this.m35943vf("点击开始下载");
            }

            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: vf */
            public void mo32610vf(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32499vf(j2, j, 3);
                }
                if (j > 0) {
                    int i = (int) ((j2 * 100) / j);
                    TTBaseVideoActivity.this.m35943vf("已下载" + i + "%");
                }
            }

            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: a */
            public void mo32607a(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32499vf(j2, j, 2);
                }
                TTBaseVideoActivity.this.m35943vf("下载暂停");
            }

            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: t */
            public void mo32608t(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32499vf(j2, j, 4);
                }
                TTBaseVideoActivity.this.m35943vf("下载失败");
            }

            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: vf */
            public void mo32611vf(boolean z, long j, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32498vf(5, 100);
                }
                TTBaseVideoActivity.this.m35943vf("点击安装");
            }

            @Override // com.byazt.p339dz.C7591vf.a
            /* JADX INFO: renamed from: vf */
            public void mo32612vf(boolean z, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.f34682r.m32498vf(6, 100);
                }
                TTBaseVideoActivity.this.m35943vf("点击打开");
            }
        };
        this.f34669mp.m30467vf(this.f34646em);
    }

    /* JADX INFO: renamed from: vf */
    public void m35942vf(final C8153t c8153t) {
        c8153t.m36837vf(new C8153t.vf() { // from class: com.byazt.go.TTBaseVideoActivity.3
            @Override // com.byazt.p419hr.C8153t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo34598vf() {
                c8153t.m36841vf(TTBaseVideoActivity.this.m35955y());
                c8153t.m36840vf(TTBaseVideoActivity.this.f34691vf);
                c8153t.m36839vf(TTBaseVideoActivity.this.f34652gq);
                return TTBaseVideoActivity.this.f34697xp.get();
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public Map<String, Object> m35955y() {
        C8677i c8677i;
        Map<String, Object> mapM35901k = m35901k();
        if (this.f34645e > 0) {
            mapM35901k.put("object_media_holder_time", Long.valueOf((System.currentTimeMillis() - this.f34645e) / 1000));
        }
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null && abstractC7295vf.mo30356w() && (c8677i = this.f34667mg) != null) {
            C7843ww.m34633vf(mapM35901k, this.f37357fj, c8677i.m40177ju());
        }
        return mapM35901k;
    }

    /* JADX INFO: renamed from: vf */
    public void m35943vf(String str) {
        this.f34682r.m32505vf(str);
    }

    /* JADX INFO: renamed from: kn */
    private void m35837kn() {
        C8567dt.m39481vf(this.f37357fj, getClass().getName());
        this.f34661k = C11136po.m54514l(this.f37357fj);
        this.f34643dh = this.f37357fj.m28183ej();
        this.f34662kn = this.f37357fj.m28362qw();
        C7116u.m28898vf(this.f37357fj, false);
        C7116u.m28869a(this.f37357fj, false);
        C7389w.f31117t = false;
        C7389w.f31114a = 0;
        C7389w.f31118vf = 0;
        C7389w.f31115dt = false;
    }

    /* JADX INFO: renamed from: g */
    public void m35888g() {
        float[] fArrM38192vf = C8322a.m38192vf(this.f34647f.getApplicationContext(), this.f34643dh, this.f34662kn);
        float f = fArrM38192vf[0];
        float f2 = fArrM38192vf[1];
        if (this.f34643dh == 100.0f) {
            this.f34655hz = (int) f;
            this.f34653gt = (int) f2;
            return;
        }
        int[] iArrM38193vf = C8322a.m38193vf(this.f34647f.getApplicationContext(), this.f34643dh, this.f37357fj.m28334oy(), this.f34662kn);
        int i = iArrM38193vf[0];
        int i2 = iArrM38193vf[1];
        int i3 = iArrM38193vf[2];
        int i4 = iArrM38193vf[3];
        float f3 = i;
        float f4 = i3;
        this.f34655hz = (int) ((f - f3) - f4);
        float f5 = i2;
        float f6 = i4;
        this.f34653gt = (int) ((f2 - f5) - f6);
        if (!C7094mg.m28579vf(this.f37357fj) || C9503dt.m45455vf(String.valueOf(this.f34661k))) {
            try {
                this.f34687td.m40120vf(C11112ab.m54256t(this.f34647f, f3), C11112ab.m54256t(this.f34647f, f5), C11112ab.m54256t(this.f34647f, f4), C11112ab.m54256t(this.f34647f, f6));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (mo35951ww() && this.f34641dd.mo36124a()) {
            mo35861a();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f34682r.m32479ju();
        C8073vf c8073vf = this.f34693wh;
        if (c8073vf != null) {
            c8073vf.m36186vf();
        }
        C7646t.m33134vf().m33148vf(this, this.f37357fj, this.f34676ot);
    }

    @Override // android.app.Activity
    public void onResume() {
        Bundle bundleM41558vf;
        super.onResume();
        this.f34665ls = System.currentTimeMillis();
        if (this.f34633au.mo47279i()) {
            mo35861a();
            return;
        }
        C8906vf c8906vf = this.f34634b;
        if (c8906vf != null && c8906vf.m41579dt() && (bundleM41558vf = C8903a.m41556vf().m41558vf(this.f34661k)) != null) {
            m35938vf(Math.round((bundleM41558vf.getLong("foreground_time", 0L) / 1000) * C7116u.m28902ww(this.f37357fj)), true);
            C8903a.m41556vf().m41557a(this.f34661k);
            this.f34634b.m41577a(false);
        }
        C8323dt c8323dt = this.f34677ox;
        if (c8323dt != null) {
            c8323dt.m38194a();
            int iM38196vf = (int) this.f34677ox.m38196vf(TimeUnit.SECONDS);
            m35938vf(iM38196vf, false);
            this.f34677ox.m38195t();
            if (this.f34667mg != null && !C7116u.m28873cz(this.f37357fj)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", iM38196vf);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                this.f34667mg.m40192vf("reduceTime", jSONObject);
            }
        }
        this.f34637cp = true;
        this.f34682r.m32493t();
        this.f34683s.m32594dt();
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null) {
            abstractC7295vf.mo30337a(this.f34644dt.containsKey(0));
            m35907m();
            this.f34679po.m32526vf();
            m35841mq();
        }
        C9840dt c9840dt = new C9840dt();
        c9840dt.f44184vf = C7110s.m28788vf(mo35951ww()) > 0;
        c9840dt.f44181a = C7110s.m28788vf(mo35951ww());
        m35937vf(1, c9840dt);
        this.f34631a.sendEmptyMessageDelayed(SecExceptionCode.SEC_ERROR_MALDETECT, this.f34666m.m38201g());
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f34665ls > 0) {
            this.f34695x += System.currentTimeMillis() - this.f34665ls;
            this.f34665ls = 0L;
        }
        C8906vf c8906vf = this.f34634b;
        if (c8906vf != null && c8906vf.m41581t()) {
            Bundle bundle = new Bundle();
            bundle.putLong("foreground_time", this.f34695x);
            C8903a.m41556vf().m41559vf(this.f34661k, bundle);
        }
        m35884f();
        this.f34637cp = false;
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null) {
            abstractC7295vf.mo30340h();
        }
        this.f34683s.m32595i();
        this.f34682r.m32476i();
        C8323dt c8323dt = this.f34677ox;
        if (c8323dt != null) {
            c8323dt.m38197vf();
        }
        this.f34631a.removeMessages(SecExceptionCode.SEC_ERROR_MALDETECT);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null) {
            abstractC7295vf.mo30460t(this.f34692w.get());
        }
        this.f34682r.m32510w();
        C8073vf c8073vf = this.f34693wh;
        if (c8073vf != null) {
            c8073vf.m36185a();
        }
        C7646t.m33134vf().m33140a((Context) this, this.f37357fj, false);
    }

    @Override // com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null) {
            abstractC7295vf.mo30350qa();
        }
        if (!m35833hz()) {
            this.f34632ab.m32565i().m39585vf(16);
        }
        C7555a c7555a = this.f34684sh;
        if (c7555a != null) {
            c7555a.resetDislikeStatus();
        }
        m35831gt();
    }

    /* JADX INFO: renamed from: hz */
    private boolean m35833hz() {
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf instanceof C7289fo) {
            return true;
        }
        return abstractC7295vf instanceof C7294t;
    }

    /* JADX INFO: renamed from: gt */
    private void m35831gt() {
        JSONObject jSONObject = new JSONObject();
        try {
            AbstractC7295vf abstractC7295vf = this.f34669mp;
            if (abstractC7295vf != null) {
                jSONObject.put("reward_full_scene_type", abstractC7295vf.mo30347n());
            }
        } catch (Exception unused) {
        }
        C10944h.m53426vf().m53475vf(this.f37357fj, "stats_reward_full_destroy", jSONObject);
        C7389w.f31117t = false;
        C7389w.f31114a = 0;
        C7389w.f31118vf = 0;
        C7389w.f31115dt = false;
        this.f34631a.removeCallbacksAndMessages(null);
        this.f34696xj.m32626e();
        this.f34683s.m32605w();
        this.f34682r.m32483mj();
        C8720i c8720i = this.f34657if;
        if (c8720i != null) {
            c8720i.m40411a();
        }
        mo35927t(true);
        mo35929td();
        mo35944vf("recycleRes", (Bundle) null);
        C7088k c7088k = this.f37357fj;
        if (c7088k != null) {
            C9141vf.m42909vf(c7088k.mo28330ot());
            C9407ot.m44699vf(this.f37357fj.mo28330ot());
            C9407ot.m44699vf(this.f37357fj.m28480vp());
            C11147xj.m54689a(this.f37357fj.m28315n());
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("multi_process_key", this.f34635bp);
            bundle.putBoolean("is_preload", this.f34678p);
            bundle.putLong("object_create_ts", this.f34645e);
            bundle.putBoolean("is_adm", this.f34680pw);
            bundle.putInt("key_video_cache_callback", this.f34694ww);
            bundle.putLong("video_current", this.f34696xj.m32645qa());
            bundle.putBoolean("is_mute", this.f34676ot);
            bundle.putString("rit_scene", this.f34674oi);
            Double d = this.f34652gq;
            bundle.putString("_client_bidding_aution_price", d == null ? "" : String.valueOf(d));
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C9041a c9041a = this.f34659jr;
        if (c9041a != null) {
            c9041a.m42517vf(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null) {
            return;
        }
        if (C7088k.m28103dt(c7088k) || this.f37357fj.m28326om() == 1 || (this.f34669mp instanceof C7297y)) {
            this.f34682r.m32490qa();
        }
        C9041a c9041a = this.f34659jr;
        if ((c9041a == null || !c9041a.m42515a(this.f34647f, this.f37357fj)) && C7115tn.m28855ju(this.f37357fj)) {
            m35886fo();
        }
    }

    /* JADX INFO: renamed from: fo */
    public void m35886fo() {
        if (this.f34682r.m32481lg()) {
            this.f34682r.m32490qa();
            return;
        }
        if (!this.f34682r.m32512ww() && !C9488fo.m45368i(this.f37357fj) && !C9488fo.m45366dt(this.f37357fj)) {
            mo35861a();
            return;
        }
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.go.TTBaseVideoActivity.4
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                if (C7115tn.m28855ju(TTBaseVideoActivity.this.f37357fj)) {
                    new C8573vf.vf().m39622i(TTBaseVideoActivity.this.f37357fj.mo28171dt()).m39625vf("rewarded_video").m39620a("popup_play").m39621dt(TTBaseVideoActivity.this.f37357fj.mo28488w_()).m39627vf((InterfaceC10342vf) null);
                    if (C9488fo.m45368i(TTBaseVideoActivity.this.f37357fj) || C9488fo.m45366dt(TTBaseVideoActivity.this.f37357fj)) {
                        return;
                    }
                    TTBaseVideoActivity.this.m35865a("onClickModalCallback");
                }
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                if (C7115tn.m28855ju(TTBaseVideoActivity.this.f37357fj)) {
                    new C8573vf.vf().m39622i(TTBaseVideoActivity.this.f37357fj.mo28171dt()).m39625vf("rewarded_video").m39620a("popup_cancel").m39621dt(TTBaseVideoActivity.this.f37357fj.mo28488w_()).m39627vf((InterfaceC10342vf) null);
                    TTBaseVideoActivity.this.m35891h();
                    TTBaseVideoActivity.this.mo35861a();
                }
            }
        };
        if (C9488fo.m45368i(this.f37357fj) || C9488fo.m45366dt(this.f37357fj)) {
            m35853vf(abstractC10135fo);
        } else {
            m35819a(abstractC10135fo);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (m35833hz()) {
            return;
        }
        this.f34632ab.m32565i().m39584vf(1.0f, z ? 12 : 13);
    }

    /* JADX INFO: renamed from: vf */
    private void m35853vf(AbstractC10135fo abstractC10135fo) {
        int iM30435ab = this.f34669mp.m30435ab();
        TTBaseVideoActivity tTBaseVideoActivity = this.f34647f;
        if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
            this.f34647f.getIntent().putExtra("remainTime", iM30435ab);
        }
        if (iM30435ab > 0) {
            if (m35948vf(this.f37357fj, abstractC10135fo)) {
                return;
            }
            abstractC10135fo.mo30359a();
            return;
        }
        mo35861a();
    }

    /* JADX INFO: renamed from: a */
    private void m35819a(final AbstractC10135fo abstractC10135fo) {
        final boolean[] zArr = {false};
        C9682a.m46231vf(new C9682a.vf() { // from class: com.byazt.go.TTBaseVideoActivity.5
            @Override // com.byazt.p619qz.C9682a.vf
            /* JADX INFO: renamed from: vf */
            public void mo35981vf() {
                zArr[0] = true;
                abstractC10135fo.mo30359a();
            }

            @Override // com.byazt.p619qz.C9682a.vf
            /* JADX INFO: renamed from: vf */
            public void mo35982vf(int i) {
                zArr[0] = true;
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this.f34647f;
                if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
                    TTBaseVideoActivity.this.f34647f.getIntent().putExtra("remainTime", i);
                }
                if (i > 0) {
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    if (tTBaseVideoActivity2.m35948vf(tTBaseVideoActivity2.f37357fj, abstractC10135fo)) {
                        return;
                    }
                }
                abstractC10135fo.mo30359a();
            }
        });
        m35865a("onClickBrowseClose");
        new CountDownTimer(1000L, 1000L) { // from class: com.byazt.go.TTBaseVideoActivity.6
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (zArr[0]) {
                    return;
                }
                TTBaseVideoActivity.this.mo35861a();
            }
        }.start();
    }

    /* JADX INFO: renamed from: a */
    public void m35865a(String str) {
        C9397gn c9397gnM32495td = this.f34682r.m32495td();
        if (c9397gnM32495td == null || isFinishing()) {
            mo35861a();
            return;
        }
        try {
            c9397gnM32495td.m44574t(str, null);
        } catch (Exception e) {
            mo35861a();
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35948vf(C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        if (!mo35951ww() || !this.f37357fj.m28511xq() || this.f34644dt.containsKey(0) || isFinishing()) {
            return false;
        }
        if (System.currentTimeMillis() - this.f34670mq < 1000) {
            return true;
        }
        this.f34670mq = System.currentTimeMillis();
        AbstractC10133a.vf vfVarMo30352vf = this.f34669mp.mo30352vf(c7088k, new AbstractC10135fo() { // from class: com.byazt.go.TTBaseVideoActivity.7
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: t */
            public void mo30360t() {
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.f34632ab.m32572vf("reward_retain_dialog_cancel", tTBaseVideoActivity.f34671my.m49481vf(), TTBaseVideoActivity.this.f34671my.m49477a());
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                TTBaseVideoActivity.this.f34660ju.set(true);
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30359a();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.f34632ab.m32572vf("reward_retain_dialog_skip", tTBaseVideoActivity.f34671my.m49481vf(), TTBaseVideoActivity.this.f34671my.m49477a());
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30499vf(int i) {
                TTBaseVideoActivity.this.m35938vf(i, true);
                TTBaseVideoActivity.this.f34672n.m32537a("恭喜您，可提前" + i + "s获得奖励～");
            }
        });
        this.f34671my = vfVarMo30352vf;
        this.f34632ab.m32572vf("reward_retain_dialog_show", vfVarMo30352vf.m49481vf(), this.f34671my.m49477a());
        return this.f34671my.m49480t();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C11112ab.m54227a((Activity) this.f34647f);
        try {
            getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.byazt.go.TTBaseVideoActivity.8
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        C9041a c9041a = TTBaseVideoActivity.this.f34659jr;
                        if (c9041a != null) {
                            c9041a.m42516vf();
                        }
                        try {
                            if (TTBaseVideoActivity.this.isFinishing()) {
                                return;
                            }
                            if (TTBaseVideoActivity.this.f34662kn == 2) {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.8.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C11112ab.m54266vf((Activity) TTBaseVideoActivity.this.f34647f);
                                    }
                                }, 2500L);
                            } else {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.8.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C11112ab.m54227a((Activity) TTBaseVideoActivity.this.f34647f);
                                    }
                                }, 500L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: gq */
    private void m35830gq() {
        final View decorView;
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || !c7088k.m28222gn()) {
            final int iM52262fm = C9390c.m44357a().m52262fm();
            try {
                requestWindowFeature(1);
                getWindow().addFlags(16777216);
                getWindow().addFlags(128);
                C9390c.m44360vf(this.f34647f);
                if (!this.f34669mp.m30454oi()) {
                    getWindow().addFlags(1024);
                    if (iM52262fm == 1) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            getWindow().setDecorFitsSystemWindows(true);
                        }
                        getWindow().getDecorView().setFitsSystemWindows(true);
                    }
                }
            } catch (Throwable unused) {
            }
            if (iM52262fm == 1) {
                return;
            }
            try {
                decorView = getWindow().getDecorView();
            } catch (Throwable unused2) {
                decorView = null;
            }
            if (decorView == null) {
                return;
            }
            decorView.post(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C11112ab.m54230a() && TTBaseVideoActivity.this.f34662kn == 1 && TTBaseVideoActivity.this.f34647f.getResources().getConfiguration().orientation == 1) {
                            int height = TTBaseVideoActivity.this.getWindow().getDecorView().getHeight();
                            if (iM52262fm == 1) {
                                Rect rect = new Rect();
                                TTBaseVideoActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                                height = rect.bottom - rect.top;
                            }
                            if (Math.abs(C11112ab.m54292y((Context) TTBaseVideoActivity.this.f34647f) - height) == 0 && decorView.isAttachedToWindow()) {
                                View view = decorView;
                                view.setPadding(view.getPaddingLeft(), (int) (decorView.getPaddingTop() + C11112ab.m54239fo((Context) TTBaseVideoActivity.this.f34647f)), decorView.getPaddingRight(), decorView.getPaddingBottom());
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            });
        }
    }

    @Override // com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void finish() {
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if (abstractC7295vf != null) {
            abstractC7295vf.m30450lg();
        }
        Map<String, Object> mapM35901k = m35901k();
        C7587a c7587a = this.f34682r;
        if (c7587a != null) {
            c7587a.m32506vf(mapM35901k);
            this.f34682r.m32476i();
        }
        AbstractC7295vf abstractC7295vf2 = this.f34669mp;
        if (abstractC7295vf2 != null) {
            abstractC7295vf2.mo30336a(mapM35901k);
        }
        C8567dt.m39515w(this.f37357fj, this.f34691vf, "click_close", mapM35901k);
        mo35929td();
        super.finish();
    }

    /* JADX INFO: renamed from: z */
    public void m35959z() {
        if (this.f34669mp.mo30327xp()) {
            this.f34696xj.m32653vf(3);
            this.f34696xj.m32651tn();
            this.f34696xj.m32648t(true);
            m35945vf(false, false);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 300) {
            m35959z();
            return;
        }
        if (i == 400) {
            this.f34696xj.m32629g();
            if (this.f34669mp.mo30356w()) {
                this.f34667mg.m40193vf(true);
            }
            m35945vf(false, true);
            return;
        }
        if (i == 500) {
            this.f34682r.m32514y();
            this.f34696xj.m32670y();
            this.f34702yz.m40137t(false);
            this.f34667mg.m40181t(false);
            this.f34667mg.m40171dt();
            return;
        }
        if (i == 600) {
            this.f34672n.m32556vf(false, null, null, true, true);
            return;
        }
        if (i == 700) {
            this.f34682r.m32491r();
            return;
        }
        if (i == 1200) {
            if (C7116u.m28873cz(this.f37357fj)) {
                return;
            }
            if (this.f34682r.m32474gn()) {
                m35938vf(1, false);
                this.f34679po.m32527vf(m35869ab(), this.f34669mp.m30435ab());
                mo35925t(0);
            }
            this.f34631a.sendEmptyMessageDelayed(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, 1000L);
            return;
        }
        if (i != 1300) {
            return;
        }
        this.f34631a.sendEmptyMessageDelayed(SecExceptionCode.SEC_ERROR_MALDETECT, this.f34666m.m38201g());
        if (mo35882e()) {
            return;
        }
        this.f34666m.m38209y();
        if (!m35931u()) {
            this.f34666m.m38203mj();
            if (m35871b().mo30328y(true)) {
                this.f34696xj.m32617a(((long) this.f34666m.m38202i()) * 1000);
                this.f34667mg.m40191vf(String.valueOf(Math.max(0, (int) (this.f34696xj.m32650td() - ((double) this.f34666m.m38202i())))), this.f34666m.m38202i(), 0, false);
            }
        }
        C9840dt c9840dt = new C9840dt();
        if (C7110s.m28766a(mo35951ww()) > 0) {
            int iM28779i = C7110s.m28779i(this.f37357fj) / 1000;
            int iM28766a = C7110s.m28766a(mo35951ww());
            if (iM28779i < iM28766a) {
                iM28766a = iM28779i;
            }
            if (iM28779i - iM28766a <= this.f34669mp.m30472yz()) {
                c9840dt.f44184vf = true;
                c9840dt.f44181a = iM28766a;
            }
        }
        m35937vf(2, c9840dt);
        C9840dt c9840dt2 = new C9840dt();
        c9840dt2.f44184vf = true;
        m35937vf(3, c9840dt2);
        this.f34633au.mo47280mj();
        this.f34669mp.m30453o();
    }

    /* JADX INFO: renamed from: a */
    public void m35862a(int i) {
        if (i <= 0) {
            this.f34672n.m32556vf(false, null, null, true, true);
        } else {
            this.f34631a.sendEmptyMessageDelayed(600, i);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m35902l() {
        C10944h.m53426vf().m53475vf(this.f37357fj, "stats_reward_full_completed", this.f34632ab.m32567vf(new JSONObject()));
        if (this.f34649fo.getAndSet(true)) {
            return;
        }
        mo35944vf("onVideoComplete", (Bundle) null);
    }

    /* JADX INFO: renamed from: ju */
    public void m35899ju() {
        if (this.f34650g.getAndSet(true)) {
            return;
        }
        mo35944vf("onVideoError", (Bundle) null);
    }

    /* JADX INFO: renamed from: h */
    public void m35891h() {
        if (this.f34649fo.get() || this.f34699y.getAndSet(true)) {
            return;
        }
        mo35944vf("onSkippedVideo", (Bundle) null);
    }

    /* JADX INFO: renamed from: lg */
    public void m35904lg() {
        this.f34631a.removeMessages(700);
        this.f34631a.removeMessages(600);
    }

    /* JADX INFO: renamed from: vf */
    public void m35939vf(long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 700;
        this.f34631a.sendMessageDelayed(messageObtain, j);
    }

    @Override // com.byazt.ckr.InterfaceC7384a
    /* JADX INFO: renamed from: vf */
    public void mo31125vf(boolean z) {
        if (z) {
            if (this.f34667mg.m40194w()) {
                return;
            }
            this.f34669mp.m30439dt(true);
            return;
        }
        if (this.f34667mg.m40194w() && this.f34696xj.m32646r() != null) {
            this.f34696xj.m32646r().mo39427vf(8);
        }
        this.f34669mp.m30439dt(false);
        if (this.f34667mg.m40194w() || this.f34662kn == 2 || !C10554vf.m51549vf(this.f37357fj)) {
            return;
        }
        this.f34702yz.m40142w(8);
    }

    /* JADX INFO: renamed from: a */
    public void m35866a(boolean z) {
        Message message = new Message();
        message.what = 400;
        this.f34631a.sendMessageDelayed(message, z ? 2000L : 0L);
    }

    /* JADX INFO: renamed from: qa */
    public void m35919qa() {
        this.f34631a.removeMessages(400);
    }

    /* JADX INFO: renamed from: my */
    private void m35842my() {
        if (this.f34682r.m32513xj() || !this.f34637cp || m35931u() || !this.f34669mp.mo30327xp() || this.f34696xj.m32643po()) {
            return;
        }
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if ((abstractC7295vf instanceof C7294t) || (abstractC7295vf instanceof C7289fo)) {
            return;
        }
        this.f34631a.removeMessages(300);
        this.f34631a.sendEmptyMessageDelayed(300, 5000L);
    }

    /* JADX INFO: renamed from: i */
    public int m35893i(int i) {
        boolean z = i == 2;
        int iM28169dl = this.f37357fj.m28169dl();
        if (iM28169dl == 1) {
            return 1;
        }
        if (iM28169dl != 3) {
            if (iM28169dl == 4 || iM28169dl == 5) {
                return z ? 1 : 3;
            }
            if (iM28169dl == 6) {
                return z ? 1 : 4;
            }
            if (iM28169dl == 7 && z && this.f34660ju.get()) {
                return 1;
            }
        } else if (z) {
            return 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: w */
    public void m35950w(int i) {
        int iM35893i = m35893i(i);
        if (i != 2) {
            if (this.f34679po.m32523dt()) {
                return;
            }
            if (this.f34696xj.m32635l()) {
                this.f34696xj.m32628fo();
                return;
            }
            if (C7116u.m28873cz(this.f37357fj)) {
                if (this.f34703z.get() && !this.f34663l.get()) {
                    if (iM35893i == 1 && !this.f34644dt.containsKey(0) && mo35951ww()) {
                        this.f34672n.m32537a((this.f37357fj.mo28209g() == 3 && C7116u.m28880jq(this.f37357fj)) ? "奖励就快来了\n去详情页看看也累计时长哦～" : "奖励还在路上狂奔\n再等一下下哦～");
                    }
                    this.f34696xj.m32621ab();
                }
                if (!this.f34703z.get() && this.f34663l.get()) {
                    return;
                }
                if (iM35893i == 1 && (!this.f34703z.get() || !this.f34663l.get())) {
                    return;
                }
            }
        }
        if (iM35893i == 1) {
            mo35861a();
            return;
        }
        if (iM35893i == 2) {
            if (this.f34668mj.get()) {
                this.f34682r.m32465cp();
            }
            m35894i();
        } else if (iM35893i == 3) {
            this.f34696xj.m32621ab();
        } else if (iM35893i == 4 && i != 3) {
            m35875cz();
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m35875cz() {
        this.f34696xj.m32628fo();
    }

    /* JADX INFO: renamed from: vf */
    public void m35945vf(boolean z, boolean z2) {
        this.f34696xj.m32619a(z2);
        m35899ju();
        if (z) {
            this.f34654h.set(true);
            if (C7116u.m28873cz(this.f37357fj)) {
                this.f34669mp.m30444gn();
            }
            this.f34672n.m32556vf(false, null, null, true, true);
            m35894i();
            return;
        }
        if (C7116u.m28886ot(this.f37357fj)) {
            this.f34682r.m32463ab();
        } else {
            this.f34672n.m32556vf(false, null, null, true, true);
            mo35880dt(0);
        }
        if (this.f34696xj.m32643po()) {
            return;
        }
        if (C7116u.m28873cz(this.f37357fj)) {
            this.f34669mp.m30444gn();
        }
        m35894i();
    }

    /* JADX INFO: renamed from: jq */
    public void m35896jq() {
        m35894i();
    }

    /* JADX INFO: renamed from: tn */
    public byte m35930tn() {
        C8677i c8677i = this.f34667mg;
        if (c8677i != null) {
            return c8677i.m40173fo();
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: c */
    public void mo35873c() {
        C8677i c8677i;
        if (this.f34657if == null || (c8677i = this.f34667mg) == null || c8677i.m40177ju() == null) {
            return;
        }
        this.f34667mg.m40177ju().setEasyPlayableSender(this.f34657if.m40412vf());
        this.f34657if.m40413vf(this.f34667mg.m40177ju().getEasyPlayableLayout(), null);
    }

    /* JADX INFO: renamed from: mj */
    public void m35910mj(int i) {
        this.f34687td.m40119vf(i);
    }

    /* JADX INFO: renamed from: ot */
    public boolean m35915ot() {
        C7555a c7555a = this.f34684sh;
        if (c7555a != null) {
            return c7555a.isShow();
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public void m35926t(String str) {
        if (isFinishing()) {
            return;
        }
        if (this.f34684sh == null) {
            C7555a c7555a = new C7555a(this.f34647f, this.f37357fj.m28319nn(), this.f34691vf, true, C8661a.m40081vf());
            this.f34684sh = c7555a;
            C7887t.m34887vf(this.f34647f, this.f37357fj, c7555a);
            this.f34684sh.setDislikeInteractionCallback(new C7555a.vf() { // from class: com.byazt.go.TTBaseVideoActivity.10
                @Override // com.byazt.p334dt.C7555a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32271vf() {
                    TTBaseVideoActivity.this.m35884f();
                }

                @Override // com.byazt.p334dt.C7555a.vf
                /* JADX INFO: renamed from: vf */
                public void mo32272vf(int i, String str2, boolean z) {
                    TTBaseVideoActivity.this.f34631a.post(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TTBaseVideoActivity.this.m35907m();
                        }
                    });
                }

                @Override // com.byazt.p334dt.C7555a.vf
                /* JADX INFO: renamed from: a */
                public void mo32270a() {
                    TTBaseVideoActivity.this.m35907m();
                }
            });
        }
        this.f34684sh.setDislikeSource(str);
        this.f34684sh.showDislikeDialog();
    }

    /* JADX INFO: renamed from: cp */
    public void m35874cp() {
        this.f34672n.m32548vf(1);
        if (!C7116u.m28873cz(this.f37357fj)) {
            this.f34672n.m32556vf(false, null, null, true, true);
        }
        this.f34672n.m32555vf(true);
        this.f34672n.m32541i(true);
        this.f34672n.m32558w(false);
        this.f34672n.m32538a(this.f37357fj.m28492wj());
        this.f34679po.m32531vf(this.f34676ot, this.f34644dt.containsKey(0));
        this.f34631a.sendEmptyMessage(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", 1);
            this.f34667mg.m40192vf("playableStateChange", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m35916p() {
        this.f34679po.m32525t();
        this.f34682r.m32471fj();
        this.f34672n.m32548vf(1);
        this.f34631a.removeMessages(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", 0);
            if (mo35951ww()) {
                jSONObject.put("reduce_duration", this.f34669mp.m30471yq());
            }
            this.f34667mg.m40192vf("playableStateChange", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (!this.f34633au.mo47289vf(1)) {
            this.f34664lg.set(true);
        }
        m35937vf(1, (C9840dt) null);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo35882e() {
        return m35852vc() || m35915ot() || this.f34669mp.mo30457r() || this.f34690vc;
    }

    /* JADX INFO: renamed from: g */
    public void m35889g(int i) {
        if (this.f34634b == null) {
            return;
        }
        C7762a c7762aM49885vf = C10219vf.m49880vf().m49885vf(this.f37357fj, C11136po.m54554vf(this.f37357fj, ""));
        this.f34634b.m41577a(true);
        this.f34634b.m41583vf(i, c7762aM49885vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m35937vf(int i, C9840dt c9840dt) {
        if (C11134ot.m54451t(this.f37357fj) || this.f34660ju.get() || this.f34650g.get()) {
            return;
        }
        int iM28775fo = 0;
        if (i == 1) {
            if (!this.f34664lg.get()) {
                return;
            }
            if (c9840dt == null || !c9840dt.f44184vf) {
                this.f34664lg.set(false);
            }
        }
        int iMo47283vf = this.f34633au.mo47283vf(i, c9840dt != null && c9840dt.f44182dt);
        if (iMo47283vf == 0) {
            return;
        }
        if (iMo47283vf == 3 && c9840dt != null && c9840dt.f44183t) {
            iM28775fo = C7110s.m28775fo();
        }
        this.f34633au.mo47287vf(new C9841t.vf().m47310vf(this.f34635bp).m47308vf(this.f34669mp.m30435ab()).m47303a(iM28775fo).m47312vf(this.f34649fo.get()).m47311vf(this.f34644dt.keySet()).m47304a(this.f34676ot).m47309vf(this.f34641dd).m47306t(iMo47283vf).m47305dt(this.f34669mp.m30472yz()).m47307t(this.f34633au.mo47277dt() ? this.f34686tc : C7088k.m28108t(this.f37357fj)).m47313vf(), iMo47283vf, c9840dt);
    }

    /* JADX INFO: renamed from: pw */
    public boolean m35918pw() {
        if (mo35882e() || this.f34696xj.m32643po()) {
            return false;
        }
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if ((abstractC7295vf != null && !abstractC7295vf.mo30327xp()) || this.f34679po.m32523dt() || this.f34682r.m32513xj()) {
            return false;
        }
        if (this.f34696xj.m32623cp()) {
            if ((!this.f34696xj.m32649t() && !this.f34696xj.m32620a()) || this.f34696xj.m32620a()) {
                return false;
            }
            this.f34696xj.m32649t();
        }
        return true;
    }

    /* JADX INFO: renamed from: mq */
    private void m35841mq() {
        final View decorView;
        try {
            decorView = getWindow().getDecorView();
        } catch (Throwable unused) {
            decorView = null;
        }
        if (decorView == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    decorView.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        });
        decorView.postDelayed(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    decorView.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        }, 300L);
    }

    @Override // com.byazt.ckr.InterfaceC7384a
    /* JADX INFO: renamed from: vf */
    public void mo31124vf(int i) {
        this.f34688tn.set(true);
        if (System.currentTimeMillis() - this.f34640da > 50) {
            this.f34640da = System.currentTimeMillis();
            mo35944vf("onAdVideoBarClick", (Bundle) null);
        }
        if (!isFinishing()) {
            C7844y.m34651vf(this.f34667mg.m40177ju());
        }
        if (!this.f34692w.get()) {
            this.f34692w.set(true);
        }
        if (!this.f34633au.mo47289vf(1)) {
            this.f34664lg.set(true);
        }
        mo35925t(0);
        m35887fo(i);
    }

    /* JADX INFO: renamed from: fo */
    public void m35887fo(int i) {
        InterfaceC7747a interfaceC7747aMo30443fj;
        C8677i c8677i;
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        if ((abstractC7295vf instanceof C7297y) && (interfaceC7747aMo30443fj = abstractC7295vf.mo30443fj()) != null && interfaceC7747aMo30443fj.mo30541z() == 1 && i == 1) {
            if (this.f34698xz.getAndSet(false)) {
                int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
                float fM54288w = C11112ab.m54288w(C9390c.getContext());
                float fM54251mj = C11112ab.m54251mj(C9390c.getContext());
                Map<String, Object> mapM35901k = m35901k();
                mapM35901k.putAll(interfaceC7747aMo30443fj.mo30535mj());
                C7077g.vf vfVarM27930a = new C7077g.vf().m27957w(-1.0f).m27940i(-1.0f).m27935dt(-1.0f).m27944t(-1.0f).m27932a(-1L).m27951vf(-1L).m27936dt(-1).m27941i(-1).m27958w(-1024).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27931a(displayDpi).m27949vf(fM54288w).m27930a(fM54251mj);
                C7088k c7088k = this.f37357fj;
                if (c7088k != null && c7088k.m28362qw() == 1 && (c8677i = this.f34667mg) != null) {
                    vfVarM27930a.m27948vf(c8677i.m40194w() ? this.f34667mg.m40173fo() : (byte) 0);
                }
                vfVarM27930a.m27950vf(C10635y.m51835a(this.f37357fj));
                C8567dt.m39506vf("click", this.f37357fj, vfVarM27930a.m27956vf(), this.f34691vf, true, mapM35901k, -1, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35867a(boolean z, boolean z2) {
        if (z) {
            Map<String, Object> mapM35955y = m35955y();
            this.f34697xp.set(true);
            mapM35955y.put("is_adm", Boolean.valueOf(this.f34680pw));
            mapM35955y.put("is_play_again", Boolean.valueOf(mo35958yz()));
            mapM35955y.put("if_cache_callback", Integer.valueOf(this.f34694ww == 1 ? 1 : 0));
            mapM35955y.put("src_req_id", this.f37357fj.m28358qm());
            mapM35955y.put("is_map", Boolean.valueOf(this.f37357fj.m28320nx()));
            mapM35955y.put("is_repeat", Boolean.valueOf(this.f34658jq.getAndSet(true)));
            C8567dt.m39500vf(this.f37357fj, this.f34691vf, mapM35955y, this.f34652gq);
            this.f34632ab.m32565i().m39584vf(1.0f, 11);
            C8391vf.m38418vf().m38421dt();
            C11147xj.m54692vf(this.f37357fj.m28315n());
        }
        if (z2) {
            if (!C7110s.m28771a(mo35951ww(), this.f37357fj, true)) {
                boolean zM52298j = C9390c.m44357a().m52298j();
                if (!this.f34638cz.getAndSet(true) || zM52298j) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("has_show_event", this.f34697xp.get());
                    mo35944vf("onAdShow", bundle);
                } else {
                    C10944h.m53426vf().m53445dt(this.f37357fj, "stats_callback_repeat");
                }
            }
            if (this.f34669mp.mo30356w()) {
                this.f34667mg.m40180mj();
            }
            C8720i c8720i = this.f34657if;
            if (c8720i != null && c8720i.m40412vf() != null) {
                this.f34657if.m40412vf().mo38863dt();
            }
            if (this.f37357fj.m28497ww() && this.f37357fj.mo28227h() != null) {
                C10478vf.m51089vf().m51090vf(getApplicationContext(), this.f37357fj.mo28227h().m27665a());
            }
        }
        mo35927t(false);
    }

    /* JADX INFO: renamed from: vc */
    private boolean m35852vc() {
        AbstractC10133a.vf vfVar = this.f34671my;
        return vfVar != null && vfVar.m49478dt();
    }

    /* JADX INFO: renamed from: a */
    public boolean m35868a(long j, boolean z) {
        this.f34696xj.m32661vf(this.f34646em);
        this.f34696xj.m32656vf(this.f34669mp.m30462tn(), this.f34691vf, mo35951ww());
        this.f34696xj.m32618a(m35955y());
        if (this.f34669mp.mo30356w()) {
            this.f34667mg.m40190vf(this.f34696xj.m32669xj());
        }
        this.f34696xj.m32659vf(this.f34673o);
        boolean zM35946vf = m35946vf(j, z);
        if (zM35946vf && !z) {
            this.f34701yq = (int) (System.currentTimeMillis() / 1000);
        }
        return zM35946vf;
    }

    /* JADX INFO: renamed from: gn */
    public String mo35890gn() {
        return "";
    }

    /* JADX INFO: renamed from: n */
    public String mo35912n() {
        return "";
    }

    /* JADX INFO: renamed from: r */
    public String mo35921r() {
        return "";
    }

    /* JADX INFO: renamed from: s */
    public RewardFullBaseLayout m35922s() {
        return this.f34687td;
    }

    /* JADX INFO: renamed from: vf */
    public void mo35940vf(Intent intent) {
        if (intent != null) {
            this.f34674oi = intent.getStringExtra("rit_scene");
            this.f34678p = intent.getBooleanExtra("is_preload", false);
            this.f34645e = intent.getLongExtra("object_create_ts", 0L);
            this.f34680pw = intent.getBooleanExtra("is_adm", false);
            this.f34635bp = intent.getStringExtra("multi_process_key");
            this.f34694ww = intent.getIntExtra("key_video_cache_callback", -1);
            String stringExtra = intent.getStringExtra("_client_bidding_aution_price");
            this.f34652gq = TextUtils.isEmpty(stringExtra) ? null : Double.valueOf(Double.parseDouble(stringExtra));
            C8906vf c8906vf = this.f34634b;
            if (c8906vf != null) {
                c8906vf.m41586vf(intent.getBooleanExtra("is_second_page", false));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35864a(Bundle bundle) {
        if (bundle != null) {
            this.f34635bp = bundle.getString("multi_process_key");
            this.f34678p = bundle.getBoolean("is_preload");
            this.f34645e = bundle.getLong("object_create_ts");
            this.f34680pw = bundle.getBoolean("is_adm");
            this.f34694ww = bundle.getInt("key_video_cache_callback", -1);
            this.f34674oi = bundle.getString("rit_scene");
            String string = bundle.getString("_client_bidding_aution_price");
            this.f34652gq = TextUtils.isEmpty(string) ? null : Double.valueOf(Double.parseDouble(string));
            this.f34676ot = bundle.getBoolean("is_mute");
            long j = bundle.getLong("video_current");
            if (j > 0) {
                this.f34696xj.m32654vf(j);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35863a(Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getStringExtra("insert_ad_bundle"))) {
            return;
        }
        C9841t c9841t = new C9841t(intent.getStringExtra("insert_ad_bundle"));
        this.f34635bp = c9841t.m47299vf();
        if (C7110s.m28787vf(this.f37357fj) == 1) {
            this.f34642dg = c9841t.m47294fo();
        }
        this.f34686tc = c9841t.m47302z();
        this.f34649fo.set(c9841t.m47293dt());
        this.f34644dt.putAll(c9841t.m47301y());
        this.f34633au.mo47286vf(c9841t);
        this.f34676ot = c9841t.m47296i();
        this.f34641dd.mo36129t(c9841t.m47300w());
    }

    /* JADX INFO: renamed from: xj */
    public void m35953xj() {
        boolean z = !this.f34676ot;
        this.f34676ot = z;
        this.f34669mp.mo30342i(z);
    }

    /* JADX INFO: renamed from: fj */
    public void m35885fj() {
        this.f34679po.m32521a();
    }

    /* JADX INFO: renamed from: po */
    public HandlerC8813gn m35917po() {
        return this.f34631a;
    }

    /* JADX INFO: renamed from: vf */
    public void m35938vf(int i, boolean z) {
        m35903l(i);
        if (z) {
            m35960z(i);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m35960z(int i) {
        if (this.f34667mg != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", i);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            this.f34667mg.m40192vf("reduceTime", jSONObject);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m35903l(int i) {
        this.f34669mp.m30459t(i);
        mo35925t(0);
    }

    /* JADX INFO: renamed from: ab */
    public int m35869ab() {
        return Math.max(this.f34669mp.m30441em() - (((int) (this.f34696xj.m32637mg() / 1000)) + this.f34669mp.m30471yq()), 0);
    }

    /* JADX INFO: renamed from: ju */
    public void m35900ju(int i) {
        this.f34702yz.m40131i(i);
    }

    /* JADX INFO: renamed from: mp */
    public void m35911mp() {
        this.f34631a.removeMessages(600);
    }

    /* JADX INFO: renamed from: vf */
    public void m35934vf(float f, float f2, float f3, float f4, int i) {
        C8677i c8677i = this.f34667mg;
        if (c8677i == null || c8677i.m40183vf() == null) {
            return;
        }
        int measuredWidth = this.f34667mg.m40183vf().getMeasuredWidth();
        int measuredHeight = this.f34667mg.m40183vf().getMeasuredHeight();
        if ((this.f34696xj.m32669xj() instanceof AbstractC7748vf) && ((AbstractC7748vf) this.f34696xj.m32669xj()).m34004bp()) {
            this.f34667mg.m40183vf().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
        } else {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(i);
            this.f34667mg.m40183vf().startAnimation(scaleAnimation);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m35892h(int i) {
        AbstractC7295vf abstractC7295vf;
        C8677i c8677i;
        if (this.f34696xj.m32620a()) {
            HashMap map = new HashMap();
            map.put("pause_from", Integer.valueOf(i));
            this.f34696xj.m32662vf(map);
        }
        this.f34631a.removeMessages(300);
        this.f34631a.removeMessages(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
        m35920qa(i);
        if ((m35931u() && C7116u.m28873cz(this.f37357fj) && this.f34679po.m32523dt()) || (abstractC7295vf = this.f34669mp) == null) {
            return;
        }
        abstractC7295vf.mo30338cp();
        this.f34682r.m32462a(m35931u());
        if (i == 1 || (c8677i = this.f34667mg) == null) {
            return;
        }
        c8677i.m40172dt(mo35882e());
    }

    /* JADX INFO: renamed from: f */
    public void m35884f() {
        m35892h(0);
    }

    /* JADX INFO: renamed from: m */
    public void m35907m() {
        m35905lg(0);
    }

    /* JADX INFO: renamed from: lg */
    public void m35905lg(int i) {
        C8677i c8677i;
        m35876cz(i);
        if (this.f34669mp instanceof C7297y) {
            this.f34631a.postDelayed(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.14
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity.this.m35824da();
                }
            }, 500L);
        } else {
            m35824da();
        }
        if (!mo35882e()) {
            if (this.f34682r.m32474gn()) {
                this.f34631a.sendEmptyMessageDelayed(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, 1000L);
            }
            if (!m35931u() || this.f34682r.m32513xj() || this.f34682r.m32474gn()) {
                this.f34669mp.mo30348p();
            }
            this.f34682r.m32467dt();
        }
        if (i == 1 || (c8677i = this.f34667mg) == null) {
            return;
        }
        c8677i.m40172dt(mo35882e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: da */
    public void m35824da() {
        if (m35918pw()) {
            m35842my();
            this.f34696xj.m32664vf(false, this);
        }
    }

    /* JADX INFO: renamed from: k */
    public Map<String, Object> m35901k() {
        return m35933vf(this.f37357fj);
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m35933vf(C7088k c7088k) {
        HashMap map = new HashMap();
        String str = this.f34674oi;
        if (str != null) {
            map.put("rit_scene", str);
        }
        map.put("insert_ad_control", Integer.valueOf(C7110s.m28787vf(c7088k)));
        map.put("carousel_pos", Integer.valueOf(C7110s.m28772dt(c7088k)));
        map.put("refresh_ad_control", Integer.valueOf(C7110s.m28765a(c7088k)));
        if (this.f34633au.mo47275a() != 0) {
            map.put("carousel_type", Integer.valueOf(this.f34633au.mo47275a()));
        } else if (C7086jr.m28093y(c7088k)) {
            map.put("carousel_type", 4);
        }
        C7590t c7590t = this.f34632ab;
        if (c7590t != null) {
            c7590t.m32574vf(map);
        }
        return map;
    }

    /* JADX INFO: renamed from: bp */
    public Double m35872bp() {
        return this.f34652gq;
    }

    /* JADX INFO: renamed from: vf */
    public void m35941vf(C7088k c7088k, C10008a c10008a) {
        this.f34682r.m32500vf(c7088k, c10008a);
        this.f34679po.m32528vf(c7088k);
    }

    /* JADX INFO: renamed from: sh */
    public void m35923sh() {
        if (this.f34703z.getAndSet(true)) {
            return;
        }
        m35950w(1);
    }

    /* JADX INFO: renamed from: yq */
    public void m35957yq() {
        if (this.f34663l.getAndSet(true)) {
            return;
        }
        m35950w(3);
    }

    /* JADX INFO: renamed from: em */
    public boolean m35883em() {
        return this.f34679po.m32523dt() || this.f34682r.m32513xj() || !C7116u.m28892t(this.f37357fj, this.f34669mp.m30452mj());
    }

    /* JADX INFO: renamed from: if */
    public C7592w m35895if() {
        return this.f34696xj;
    }

    /* JADX INFO: renamed from: jr */
    public C7590t m35898jr() {
        return this.f34632ab;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC7295vf m35871b() {
        return this.f34669mp;
    }

    /* JADX INFO: renamed from: o */
    public boolean m35913o() {
        return this.f34644dt.containsKey(0);
    }

    /* JADX INFO: renamed from: u */
    public boolean m35931u() {
        AbstractC7295vf abstractC7295vf = this.f34669mp;
        return (abstractC7295vf != null && abstractC7295vf.mo30321dh()) || !this.f34656i.isEmpty();
    }

    /* JADX INFO: renamed from: qa */
    public void m35920qa(int i) {
        if (i == 0) {
            return;
        }
        this.f34656i.put(Integer.valueOf(i), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: cz */
    public void m35876cz(int i) {
        if (i == 0) {
            return;
        }
        this.f34656i.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: au */
    public void m35870au() {
        this.f34672n.m32557w();
    }

    /* JADX INFO: renamed from: dd */
    public void m35877dd() {
        this.f34688tn.set(true);
    }

    /* JADX INFO: renamed from: jq */
    public void m35897jq(final int i) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.go.TTBaseVideoActivity.15
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    TTBaseVideoActivity.this.f34633au.mo47281t();
                } else if (i2 == 1) {
                    TTBaseVideoActivity.this.m35902l();
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    TTBaseVideoActivity.this.m35950w(1);
                }
            }
        });
    }

    /* JADX INFO: renamed from: xp */
    public void m35954xp() {
        if (!this.f34696xj.m32640n() && !this.f34696xj.m32635l()) {
            m35845ox();
        }
        m35950w(1);
    }

    /* JADX INFO: renamed from: ox */
    private void m35845ox() {
        if (C7115tn.m28849dt(this.f37357fj)) {
            this.f34696xj.m32621ab();
            return;
        }
        m35902l();
        if (!C7116u.m28873cz(this.f37357fj) && !this.f34669mp.mo30328y(false)) {
            mo35925t(0);
            this.f34672n.m32556vf(false, null, null, true, true);
        } else {
            m35923sh();
        }
        if (C7116u.m28885mj(this.f37357fj) && this.f34696xj.m32622c() >= C7116u.m28876fo(this.f37357fj)) {
            mo35925t(2);
        }
        this.f34669mp.mo30357xj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wh */
    public boolean m35856wh() {
        return (this.f37357fj.m28539zc() == 180 && C7116u.m28873cz(this.f37357fj) && C8070l.m36175vf(this.f37357fj) && this.f34667mg.m40174g() == 7) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m35935vf(int i, int i2) {
        this.f34633au.mo47284vf(i, i2, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m35936vf(int i, int i2, int i3) {
        this.f34633au.mo47284vf(i, i2, i3);
    }

    /* JADX INFO: renamed from: tc */
    public void m35928tc() {
        this.f34633au.mo47276a(false);
    }

    /* JADX INFO: renamed from: dg */
    public void m35878dg() {
        this.f34669mp.mo30411jr();
    }

    /* JADX INFO: renamed from: ls */
    public void m35906ls() {
        this.f34633au.mo47285vf(this.f34687td);
    }

    /* JADX INFO: renamed from: x */
    public boolean m35952x() {
        return this.f34649fo.get();
    }

    /* JADX INFO: renamed from: dt */
    public void m35881dt(boolean z) {
        this.f34690vc = z;
    }
}
