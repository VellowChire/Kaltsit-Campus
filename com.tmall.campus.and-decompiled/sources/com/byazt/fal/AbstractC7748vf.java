package com.byazt.fal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byazt.bsp.C7270dt;
import com.byazt.ckr.InterfaceC7384a;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.enx.C7659vf;
import com.byazt.ogx.C9285a;
import com.byazt.opg.C9341a;
import com.byazt.opg.C9342vf;
import com.byazt.opg.UpieVideoView;
import com.byazt.p256af.C6968t;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7115tn;
import com.byazt.p289bu.C7279dt;
import com.byazt.p309cr.C7414a;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p391gm.LayoutVideoPlayLayoutForLive;
import com.byazt.p399gv.C8070l;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p465jp.InterfaceC8552vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10246lg;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p749wp.C10498w;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10012vf;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.bytedance.android.metrics.LiveMetrics;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fal.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1483, 16})
public abstract class AbstractC7748vf extends AbstractC7655vf {

    /* JADX INFO: renamed from: au */
    public int f33049au;

    /* JADX INFO: renamed from: f */
    public InterfaceC8551t.vf f33056f;

    /* JADX INFO: renamed from: if */
    public long f33059if;

    /* JADX INFO: renamed from: jr */
    public final String f33060jr;

    /* JADX INFO: renamed from: k */
    public vf f33061k;

    /* JADX INFO: renamed from: ls */
    public long f33062ls;

    /* JADX INFO: renamed from: o */
    public int f33067o;

    /* JADX INFO: renamed from: oi */
    public WeakReference<InterfaceC8551t.a> f33068oi;

    /* JADX INFO: renamed from: s */
    public C10012vf f33071s;

    /* JADX INFO: renamed from: sh */
    public final int f33072sh;

    /* JADX INFO: renamed from: td */
    public long f33074td;

    /* JADX INFO: renamed from: u */
    public int f33075u;

    /* JADX INFO: renamed from: x */
    public int f33076x;

    /* JADX INFO: renamed from: yz */
    public ViewGroup f33081yz;

    /* JADX INFO: renamed from: mg */
    public long f33064mg = 0;

    /* JADX INFO: renamed from: gn */
    public boolean f33058gn = false;

    /* JADX INFO: renamed from: n */
    public boolean f33066n = false;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f33070r = null;

    /* JADX INFO: renamed from: fj */
    public final AtomicInteger f33057fj = new AtomicInteger(0);

    /* JADX INFO: renamed from: po */
    public final AtomicInteger f33069po = new AtomicInteger(0);

    /* JADX INFO: renamed from: ab */
    public long f33048ab = 0;

    /* JADX INFO: renamed from: mp */
    public long f33065mp = 0;

    /* JADX INFO: renamed from: m */
    public final Runnable f33063m = new Runnable() { // from class: com.byazt.fal.vf.1
        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC7748vf.this.f33056f != null) {
                AbstractC7748vf.this.f33056f.mo39433vf();
            }
            if (AbstractC7748vf.this.f33061k != null) {
                AbstractC7748vf.this.f33061k.mo34049a();
            }
        }
    };

    /* JADX INFO: renamed from: bp */
    public boolean f33051bp = false;

    /* JADX INFO: renamed from: yq */
    public boolean f33080yq = false;

    /* JADX INFO: renamed from: em */
    public boolean f33055em = true;

    /* JADX INFO: renamed from: b */
    public boolean f33050b = false;

    /* JADX INFO: renamed from: dd */
    public boolean f33053dd = false;

    /* JADX INFO: renamed from: xp */
    public boolean f33078xp = false;

    /* JADX INFO: renamed from: tc */
    public boolean f33073tc = false;

    /* JADX INFO: renamed from: dg */
    public boolean f33054dg = false;

    /* JADX INFO: renamed from: xj */
    public InterfaceC9641mj.vf f33077xj = new InterfaceC9641mj.vf() { // from class: com.byazt.fal.vf.2
        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onStart(InterfaceC9641mj interfaceC9641mj) {
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onCompletion: ");
            C6968t.m26628w(AbstractC7748vf.this.m33900au());
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC7748vf.this.mo34046w(false);
                }
            });
            AbstractC7748vf.this.mo34030vf(4);
            AbstractC7748vf.this.m33174a(4);
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onRenderStart: ");
            if (!AbstractC7748vf.this.f33053dd) {
                AbstractC7748vf.this.f33053dd = true;
                C6968t.m26619a(AbstractC7748vf.this.m33900au(), 1);
            }
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC7748vf.this.f32604i != null) {
                        AbstractC7748vf.this.m34013i(0);
                        AbstractC7748vf.this.f32604i.mo39424a();
                        AbstractC7748vf.this.f32617vf.removeCallbacks(AbstractC7748vf.this.f33063m);
                        AbstractC7748vf.this.f33080yq = false;
                    }
                }
            });
            AbstractC7748vf.this.m34032vf(j, false);
            AbstractC7748vf.this.f33059if = System.currentTimeMillis();
            AbstractC7748vf.this.m34048yq();
            if (AbstractC7748vf.this.f33061k != null) {
                AbstractC7748vf.this.f33061k.mo34050t();
            }
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
            if (!AbstractC7748vf.this.f33078xp) {
                AbstractC7748vf.this.f33078xp = true;
                C6968t.m26622t(AbstractC7748vf.this.m33900au());
            }
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onPrepared: ");
            if (C10554vf.m51549vf(AbstractC7748vf.this.f32618w)) {
                AbstractC7748vf.this.f32618w.m28393t(interfaceC9641mj.getCodec());
            }
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.3
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC7748vf.this.f32617vf.removeCallbacks(AbstractC7748vf.this.f33063m);
                    if (AbstractC7748vf.this.f32604i != null) {
                        AbstractC7748vf.this.m34013i(0);
                        AbstractC7748vf.this.f32604i.mo39424a();
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onError(final InterfaceC9641mj interfaceC9641mj, final InterfaceC9642t interfaceC9642t) {
            if (interfaceC9642t == null) {
                return;
            }
            C6968t.m26623t(AbstractC7748vf.this.m33900au(), 1);
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback video_pip_big_error onError: code:" + interfaceC9642t.getCode() + " msg:" + interfaceC9642t.getMsg());
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.4
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9641mj interfaceC9641mj2;
                    InterfaceC9641mj interfaceC9641mj3;
                    int iM30184vf;
                    int code = interfaceC9642t.getCode();
                    if (code != 308 || (interfaceC9641mj2 = AbstractC7748vf.this.f32599dt) == null || interfaceC9641mj2 == (interfaceC9641mj3 = interfaceC9641mj) || !(interfaceC9641mj3 instanceof C7270dt) || ((iM30184vf = ((C7270dt) interfaceC9641mj3).m30184vf()) != 200 && iM30184vf != 203)) {
                        AbstractC7748vf.this.m33208vf(code, interfaceC9642t.getExtraCode(), interfaceC9642t.getMsg(), (JSONArray) null);
                        AbstractC7748vf.this.f32617vf.removeCallbacks(AbstractC7748vf.this.f33063m);
                        if (AbstractC7748vf.this.f32604i != null) {
                            AbstractC7748vf.this.m34013i(0);
                            AbstractC7748vf.this.f32604i.mo39424a();
                        }
                        if (AbstractC7748vf.this.f33056f != null) {
                            AbstractC7748vf.this.f33056f.mo39432a(AbstractC7748vf.this.f33065mp, C7659vf.m33245vf(AbstractC7748vf.this.f32609mj, AbstractC7748vf.this.f33074td));
                        }
                        if (AbstractC7748vf.this.f33061k != null) {
                            AbstractC7748vf.this.f33061k.mo34052vf(code, interfaceC9642t.getMsg());
                            return;
                        }
                        return;
                    }
                    C8826qa.m41125dt("BaseVideoController", "ignore errorCode:" + code + " state:" + iM30184vf);
                }
            });
            AbstractC7748vf.this.m33976vf(interfaceC9642t.getCode(), interfaceC9642t.getMsg());
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onSeekCompletion: ");
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.5
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC7748vf.this.f32617vf.removeCallbacks(AbstractC7748vf.this.f33063m);
                    if (AbstractC7748vf.this.f32604i != null) {
                        AbstractC7748vf.this.m34013i(0);
                        AbstractC7748vf.this.f32604i.mo39424a();
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onRelease(InterfaceC9641mj interfaceC9641mj) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onRelease: ");
            C6968t.m26623t(AbstractC7748vf.this.m33900au(), 2);
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onVideoSizeChanged: ");
            AbstractC7748vf.this.f33067o = i;
            AbstractC7748vf.this.f33075u = i2;
            AbstractC7748vf.this.m34009em();
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onBufferStart: ");
            C6968t.m26620dt(AbstractC7748vf.this.m33900au());
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.6
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC7748vf.this.f32604i != null) {
                        AbstractC7748vf.this.m34013i(8);
                        AbstractC7748vf.this.f32604i.m51385p();
                        AbstractC7748vf.this.m34019m();
                        AbstractC7748vf.this.f33080yq = true;
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onBufferEnd: ");
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.7
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC7748vf.this.f32604i != null) {
                        AbstractC7748vf.this.m34013i(0);
                        AbstractC7748vf.this.f32604i.mo39424a();
                        AbstractC7748vf.this.f32617vf.removeCallbacks(AbstractC7748vf.this.f33063m);
                        AbstractC7748vf.this.f33080yq = false;
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
            C8826qa.m41136vf("BaseVideoController", "IVideoPlayerCallback onBufferingUpdate: ");
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPlayPositionUpdate(final InterfaceC9641mj interfaceC9641mj, final long j, final long j2) {
            if (AbstractC7748vf.this.f33073tc && AbstractC7748vf.this.f33054dg) {
                AbstractC7748vf.this.f33073tc = false;
                AbstractC7748vf.this.f33054dg = false;
                C6968t.m26619a(AbstractC7748vf.this.m33900au(), 2);
            }
            if (Math.abs(j - AbstractC7748vf.this.f32609mj) < 50) {
                return;
            }
            C8826qa.m41138vf("BaseVideoController", "IVideoPlayerCallback onPlayPositionUpdate: current = ", Long.valueOf(j), "; duration=", Long.valueOf(j2));
            AbstractC7748vf.this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.2.8
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC7748vf.this.f32611p != null) {
                        AbstractC7748vf.this.f32611p.mo33220vf(j, j2);
                    }
                    AbstractC7748vf.this.m33892a(j, j2);
                    AbstractC7748vf.this.m33209vf(j, j2);
                    if (AbstractC7748vf.this.f32618w.m28371rl() <= 0 || j2 <= ((long) AbstractC7748vf.this.f32618w.m28371rl()) * 1000 || j < ((long) AbstractC7748vf.this.f32618w.m28371rl()) * 1000 || AbstractC7748vf.this.f32603h) {
                        return;
                    }
                    AbstractC7748vf.this.f32603h = true;
                    interfaceC9641mj.stop();
                    AbstractC7748vf.this.mo34046w(false);
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str) {
            if (C9420y.m44864qa().m44877bp()) {
                jSONObject.optString("start");
                jSONObject.optString("sdk_dns_analysis_end");
                jSONObject.optString("player_dns_analysis_end");
                jSONObject.optString("tcp_connect_end");
                jSONObject.optString("tcp_first_package_end");
                jSONObject.optString("first_video_package_end");
                jSONObject.optString("first_frame_video_decode_end");
                jSONObject.optString("first_frame_render_end");
                jSONObject.optLong("first_frame_render_end");
                jSONObject.optLong("start");
            }
            C8567dt.m39478vf((Context) AbstractC7748vf.this.f32602g.get(), AbstractC7748vf.this.f32618w, AbstractC7748vf.this.f33060jr, "pangle_live_sdk_monitor", jSONObject);
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPause(InterfaceC9641mj interfaceC9641mj) {
            AbstractC7748vf.this.f33073tc = true;
            C6968t.m26621i(AbstractC7748vf.this.m33900au());
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onResume(InterfaceC9641mj interfaceC9641mj) {
            AbstractC7748vf.this.f33054dg = true;
        }
    };

    /* JADX INFO: renamed from: yf */
    public final InterfaceC7652t f33079yf = new InterfaceC7652t() { // from class: com.byazt.fal.vf.3
        @Override // com.byazt.p350em.InterfaceC7652t
        public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
            AbstractC7748vf.this.m33978vf(context, i);
        }
    };

    /* JADX INFO: renamed from: d */
    public boolean f33052d = false;

    /* JADX INFO: renamed from: com.byazt.fal.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo34049a();

        /* JADX INFO: renamed from: t */
        void mo34050t();

        /* JADX INFO: renamed from: vf */
        void mo34051vf();

        /* JADX INFO: renamed from: vf */
        void mo34052vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo34053vf(long j, long j2);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public void mo34008dt(boolean z) {
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: i */
    public void mo34014i(InterfaceC8550a interfaceC8550a, View view) {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: ot */
    public boolean mo34023ot() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo34024p();

    @Override // com.byazt.enb.AbstractC7655vf
    /* JADX INFO: renamed from: td */
    public boolean mo33205td() {
        return true;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34039vf(InterfaceC8551t.dt dtVar) {
    }

    public AbstractC7748vf(Context context, ViewGroup viewGroup, C7088k c7088k, C10012vf c10012vf) {
        this.f33076x = 1;
        this.f33076x = C8816jq.m41020t(context);
        this.f33081yz = viewGroup;
        this.f32602g = new WeakReference<>(context);
        this.f32618w = c7088k;
        this.f33071s = c10012vf;
        m33977vf(context);
        this.f33072sh = C11136po.m54514l(this.f32618w);
        this.f33060jr = C11136po.m54473a(this.f32618w);
    }

    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: vf */
    private void m33977vf(Context context) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(InterfaceC8550a.vf.class);
        enumSetNoneOf.add(InterfaceC8550a.vf.hideCloseBtn);
        enumSetNoneOf.add(InterfaceC8550a.vf.hideBackBtn);
        C10498w c10498w = new C10498w(context.getApplicationContext(), new LayoutVideoPlayLayoutForLive(context), true, enumSetNoneOf, this.f32618w, this, this.f33071s);
        this.f32604i = c10498w;
        c10498w.m51397vf((InterfaceC8552vf) this);
    }

    /* JADX INFO: renamed from: vf */
    public void m34032vf(long j, boolean z) {
        if (this.f32610ot.m30263vf(2)) {
            return;
        }
        this.f33064mg = j;
        m33187fo(z);
        this.f33066n = true;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public boolean mo34044vf(C8196w c8196w) {
        if (c8196w == null) {
            m33179a("model is null");
            return false;
        }
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null && interfaceC9641mj.isPaused()) {
            this.f32599dt.play();
            return true;
        }
        this.f32597cp = c8196w;
        c8196w.getUrl();
        if (TextUtils.isEmpty(c8196w.getUrl())) {
            C8826qa.m41125dt("BaseVideoController", "No video info");
            m33179a("url is null");
            return false;
        }
        this.f33058gn = (c8196w.getUrl().startsWith("http") || C10554vf.m51549vf(this.f32618w)) ? false : true;
        this.f32598cz = c8196w.isQuiet();
        if (c8196w.getCurrent() > 0) {
            long current = c8196w.getCurrent();
            this.f32609mj = current;
            long j = this.f32620y;
            if (j > current) {
                current = j;
            }
            this.f32620y = current;
        }
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
            m34013i(8);
            this.f32604i.mo51332mj();
            this.f32604i.m51388t(c8196w.getWidth(), c8196w.getHeight());
            this.f32604i.m51389t(this.f33081yz);
        }
        try {
            if (this.f32599dt == null) {
                if (!m33917e()) {
                    m33179a("create video error");
                    return false;
                }
                this.f32599dt.addIVideoPlayerCallback(this.f33077xj);
            }
            m33215ww();
            this.f33065mp = 0L;
            m33964t(c8196w);
            return true;
        } catch (Throwable th) {
            m33179a(th.getMessage());
            C8826qa.m41125dt("BaseVideoController", "create video error:" + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m33917e() {
        int i;
        InterfaceC9641mj c7270dt;
        C7088k c7088k = this.f32618w;
        if (C10582vf.m51629a(c7088k)) {
            InterfaceC10317a interfaceC10317aM33949o = m33949o();
            if (interfaceC10317aM33949o != null) {
                int iM54586z = C11136po.m54586z(this.f32618w);
                this.f32612pw = m33207vf("ad");
                this.f32599dt = new C9342vf(interfaceC10317aM33949o, C10582vf.m51632g(c7088k), new C7270dt(String.valueOf(iM54586z), this.f32612pw), C7104ox.m28716jq(c7088k), m33207vf("assist"));
                i = 1;
            } else {
                if (this.f33077xj != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.f32604i == null);
                    this.f33077xj.onError(null, new C8194t(60008, 10005, sb.toString()));
                }
                C8826qa.m41125dt("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
        } else if (C10582vf.m51637t(c7088k)) {
            InterfaceC10317a interfaceC10317aM33949o2 = m33949o();
            if (interfaceC10317aM33949o2 != null) {
                int iM54586z2 = C11136po.m54586z(this.f32618w);
                if (C9414td.m44756i() && this.f32597cp.getPlayerType() == 1) {
                    c7270dt = C7414a.m31205vf().createTTVideoPlayer(C9390c.getContext(), String.valueOf(iM54586z2));
                } else {
                    this.f32612pw = m33207vf("ad");
                    c7270dt = new C7270dt(String.valueOf(iM54586z2), this.f32612pw);
                }
                this.f32599dt = new C9341a(c7270dt, C10582vf.m51632g(c7088k), m33207vf("assist"), interfaceC10317aM33949o2);
                i = 2;
            } else {
                if (this.f33077xj != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.f32604i == null);
                    this.f33077xj.onError(null, new C8194t(60008, 10005, sb2.toString()));
                }
                C8826qa.m41125dt("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
        } else {
            int iM54586z3 = C11136po.m54586z(this.f32618w);
            if (C10554vf.m51549vf(this.f32618w)) {
                this.f32599dt = C7414a.m31205vf().createTTLiveVideoPlayer(C9390c.getContext(), mo33205td(), (long) C7104ox.m28720mj(this.f32618w), C9390c.m44357a().m52381sx(), null);
                i = 3;
            } else if (C9414td.m44756i() && this.f32597cp.getPlayerType() == 1) {
                this.f32599dt = C7414a.m31205vf().createTTVideoPlayer(C9390c.getContext(), String.valueOf(iM54586z3));
                i = 4;
            } else {
                this.f32612pw = m33207vf("ad");
                this.f32599dt = new C7270dt(String.valueOf(iM54586z3), this.f32612pw);
                i = 5;
            }
        }
        if (c7088k != null) {
            C6968t.m26625vf(c7088k, String.valueOf(C11136po.m54514l(this.f32618w)), C11136po.m54586z(this.f32618w), i, this.f32618w.m28347pw());
        }
        return true;
    }

    /* JADX INFO: renamed from: mp */
    public void m34021mp() {
        C7088k c7088k = this.f32618w;
        if (c7088k != null) {
            new C8573vf.vf().m39620a("auto_replay").m39625vf(C11136po.m54473a(c7088k)).m39622i(this.f32618w.mo28171dt()).m39621dt(this.f32618w.mo28488w_()).m39627vf(new InterfaceC10342vf() { // from class: com.byazt.fal.vf.4
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject) throws JSONException {
                    InterfaceC9638i currentVideoInfo;
                    JSONObject jSONObject2 = new JSONObject();
                    if (C8070l.m36175vf(AbstractC7748vf.this.f32618w)) {
                        jSONObject2.put("is_audio", 1);
                    }
                    if (AbstractC7748vf.this.f32597cp != null && (currentVideoInfo = AbstractC7748vf.this.f32597cp.getCurrentVideoInfo()) != null && currentVideoInfo.getStart() > 0.0d) {
                        jSONObject2.put("start", currentVideoInfo.getStart());
                    }
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33998a() {
        if (this.f32599dt != null) {
            if (!mo33191i()) {
                this.f33057fj.getAndAdd(1);
                m34021mp();
            }
            this.f33069po.getAndAdd(1);
            this.f32610ot.m30262vf();
            mo33196po();
            m34032vf(0L, true);
            mo33204t(false);
            this.f33049au = 2;
            this.f33053dd = false;
            this.f32599dt.restart();
        }
    }

    /* JADX INFO: renamed from: f */
    public int m34010f() {
        if (C8070l.m36175vf(this.f32618w)) {
            return this.f33069po.get();
        }
        return this.f33057fj.get();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: t */
    public boolean mo34028t() {
        return this.f33057fj.get() > 0;
    }

    @Override // com.byazt.enb.AbstractC7655vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public boolean mo33185dt() {
        if (C8070l.m36175vf(this.f32618w)) {
            return ((double) this.f33069po.get()) <= ((double) C7104ox.m28710cz(this.f32618w).m37223mj());
        }
        return super.mo33185dt();
    }

    @Override // com.byazt.enb.AbstractC7655vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: i */
    public boolean mo33191i() {
        if (C8070l.m36175vf(this.f32618w)) {
            return ((double) this.f33069po.get()) < ((double) C7104ox.m28710cz(this.f32618w).m37223mj());
        }
        return super.mo33185dt();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: cp */
    public boolean mo34005cp() {
        return this.f33080yq;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: i */
    public void mo34015i(boolean z) {
        this.f33055em = z;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: lg */
    public int mo34018lg() {
        return C7659vf.m33245vf(this.f32620y, this.f33074td);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo34003a(Map<String, Object> map) {
        this.f33070r = map;
    }

    /* JADX INFO: renamed from: t */
    private void m33964t(C8196w c8196w) throws Exception {
        if (c8196w == null) {
            m33179a("model is null");
            return;
        }
        this.f32597cp = c8196w;
        if (this.f32599dt != null) {
            C7088k c7088k = this.f32618w;
            if (c7088k != null) {
                c8196w.setCodeId(String.valueOf(C11136po.m54514l(c7088k)));
            }
            c8196w.setScene(1);
            C6968t.m26618a(m33900au());
            this.f32599dt.setDataSource(c8196w);
        }
        this.f33048ab = System.currentTimeMillis();
        if (!TextUtils.isEmpty(c8196w.getUrl())) {
            this.f32604i.m51381i(8);
            this.f32604i.m51381i(0);
            m33213vf(new Runnable() { // from class: com.byazt.fal.vf.5
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC7748vf.this.f32599dt == null) {
                        AbstractC7748vf.this.m33179a("play video error proxy empty");
                        return;
                    }
                    if (AbstractC7748vf.this.f32610ot.m30260dt(1)) {
                        AbstractC7748vf.this.m33179a("multi play_start");
                        return;
                    }
                    AbstractC7748vf.this.f32610ot.m30262vf();
                    AbstractC7748vf.this.mo33196po();
                    AbstractC7748vf.this.f33048ab = System.currentTimeMillis();
                    AbstractC7748vf.this.f32604i.mo51328dt(0);
                    AbstractC7748vf.this.f33049au = 1;
                    AbstractC7748vf.this.f33053dd = false;
                    AbstractC7748vf.this.f33078xp = false;
                    C6968t.m26627vf(AbstractC7748vf.this.m33900au(), AbstractC7748vf.this.f33049au);
                    AbstractC7748vf.this.f32599dt.start(true, AbstractC7748vf.this.f32609mj, AbstractC7748vf.this.f32598cz);
                }
            });
            return;
        }
        m33179a("url is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m34019m() {
        int iM52432yr;
        int iMo34024p = mo34024p();
        if (iMo34024p == 2 || iMo34024p == 1) {
            iM52432yr = C9390c.m44357a().m52432yr() * 1000;
        } else {
            iM52432yr = 5;
            if (iMo34024p != 5) {
                if (iMo34024p == 3) {
                    iM52432yr = C9390c.m44357a().m52427y(String.valueOf(this.f33072sh));
                }
            }
        }
        this.f32617vf.removeCallbacks(this.f33063m);
        this.f32617vf.postDelayed(this.f33063m, iM52432yr);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34038vf(InterfaceC8551t.a aVar) {
        this.f33068oi = new WeakReference<>(aVar);
    }

    /* JADX INFO: renamed from: w */
    public void mo34046w(boolean z) {
        if (m33218yz() && this.f32604i != null) {
            this.f32617vf.removeCallbacks(this.f33063m);
            m34013i(0);
            this.f32604i.mo39424a();
            this.f33065mp = System.currentTimeMillis() - this.f33048ab;
            this.f32604i.m51382i(true);
            if (C11136po.m54583y(this.f32618w)) {
                this.f32604i.mo51339vf(this.f32618w, this.f32602g, true);
            } else {
                this.f32604i.m51403ww();
            }
            m33931if();
            InterfaceC8551t.vf vfVar = this.f33056f;
            if (vfVar != null) {
                vfVar.mo39434vf(this.f33065mp, C7659vf.m33245vf(this.f32609mj, this.f33074td));
            }
            m33934jr();
            this.f32616tn = true;
        }
    }

    /* JADX INFO: renamed from: if */
    private void m33931if() {
        if (!this.f32610ot.m30263vf(64) || mo34028t() || mo33185dt()) {
            this.f32610ot.m30261t(64);
            long j = this.f33074td;
            m33892a(j, j);
            long j2 = this.f33074td;
            this.f32609mj = j2;
            this.f32620y = j2;
            m33216xj();
        }
    }

    /* JADX INFO: renamed from: jr */
    private void m33934jr() {
        vf vfVar = this.f33061k;
        if (vfVar != null) {
            vfVar.mo34051vf();
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34040vf(InterfaceC8551t.vf vfVar) {
        this.f33056f = vfVar;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: w */
    public void mo34045w() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.pause();
        }
        if (!this.f32610ot.m30263vf(64) || mo34028t() || mo33185dt()) {
            if (this.f32610ot.m30263vf(2) || C8070l.m36175vf(this.f32618w)) {
                m33203t((Map<String, Object>) null);
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34042vf(Map<String, Object> map) {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.pause();
        }
        if (!this.f32610ot.m30263vf(64) || mo34028t() || mo33185dt()) {
            if (this.f32610ot.m30263vf(2) || C8070l.m36175vf(this.f32618w)) {
                m33203t(map);
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: mj */
    public void mo34020mj() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.pause();
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: y */
    public void mo34047y() {
        C8196w c8196w;
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
            this.f32604i.m51376c();
            this.f32604i.m51380e();
        }
        C8826qa.m41138vf("BaseVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f32601fo));
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            if (interfaceC9641mj.isPaused()) {
                if (this.f32601fo || (((c8196w = this.f32597cp) != null && c8196w.isAudio()) || C10582vf.m51629a(this.f32618w))) {
                    m33195n();
                } else {
                    m33178a(this.f32619ww);
                }
                C8826qa.m41138vf("BaseVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f32601fo));
            } else {
                this.f33049au = 1;
                this.f33053dd = false;
                this.f32599dt.start(false, this.f32609mj, this.f32598cz);
            }
        }
        if (!this.f32610ot.m30263vf(64) || mo34028t() || mo33185dt()) {
            if (this.f32610ot.m30263vf(2) || C8070l.m36175vf(this.f32618w)) {
                m33186fj();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m34017k() {
        if (!this.f32610ot.m30263vf(64) || mo34028t() || mo33185dt()) {
            if (this.f32610ot.m30263vf(2) || C8070l.m36175vf(this.f32618w)) {
                m33186fj();
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34031vf(long j) {
        this.f32609mj = Math.max(j, mo33183cz().getCurrentPosition());
        this.f32620y = Math.max(this.f32620y, mo33219z());
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
        }
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            this.f33049au = 1;
            this.f33053dd = false;
            interfaceC9641mj.start(false, this.f32609mj, this.f32598cz);
            this.f32599dt.seekTo(this.f32609mj);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: g */
    public void mo34012g() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.release();
            this.f32599dt = null;
        }
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51329g();
        }
        this.f32617vf.removeCallbacks(this.f33063m);
        this.f32617vf.removeCallbacksAndMessages(null);
        this.f33056f = null;
        this.f33061k = null;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34043vf(boolean z, int i) {
        m33174a(i);
        mo34012g();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: fo */
    public void mo34011fo() {
        m33174a(-1);
        mo34012g();
    }

    /* JADX INFO: renamed from: p_ */
    public boolean mo34025p_() {
        C7088k c7088k = this.f32618w;
        return c7088k == null || c7088k.m28183ej() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33975vf(int i, int i2) {
        ViewGroup viewGroup;
        try {
            if (m33949o() != null && this.f32599dt != null && (viewGroup = this.f33081yz) != null) {
                float f = i;
                float f2 = i2;
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.f33081yz.getHeight();
                if (f3 <= f2 / (height * 1.0f)) {
                    width = f * (height / (f2 * 1.0f));
                } else {
                    height = f2 * (width / (f * 1.0f));
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                Object objM33949o = m33949o();
                if (objM33949o instanceof TextureView) {
                    ((TextureView) objM33949o).setLayoutParams(layoutParams);
                } else if (objM33949o instanceof UpieVideoView) {
                    ((UpieVideoView) objM33949o).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41128t("changeVideoSize", "changeVideoSizeSupportInteraction error", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m33902b() throws Throwable {
        C7088k c7088k;
        WeakReference<Context> weakReference = this.f32602g;
        return weakReference == null || weakReference.get() == null || m33949o() == null || this.f32599dt == null || (c7088k = this.f32618w) == null || C7084if.m28068w(c7088k) != null || C7084if.m28058mj(this.f32618w) != null || this.f32618w.m28219gm() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33891a(int i, int i2) {
        try {
            WeakReference<Context> weakReference = this.f32602g;
            if (weakReference != null && weakReference.get() != null && m33949o() != null && this.f32599dt != null && this.f32618w != null) {
                int[] iArrM54232a = C11112ab.m54232a(C9390c.getContext());
                boolean z = this.f32618w.m28362qw() == 1;
                float f = iArrM54232a[0];
                float f2 = iArrM54232a[1];
                float f3 = i;
                float f4 = i2;
                if (z) {
                    if (f3 > f4) {
                        m33974vf(f, f2, f3, f4, true);
                        return;
                    }
                    f2 = (f4 * f) / f3;
                } else {
                    if (f3 < f4) {
                        m33974vf(f, f2, f3, f4, false);
                        return;
                    }
                    f = (f3 * f2) / f4;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (this.f33081yz != null) {
                    Object objM33949o = m33949o();
                    if (objM33949o instanceof TextureView) {
                        ((TextureView) objM33949o).setLayoutParams(layoutParams);
                    } else if (objM33949o instanceof UpieVideoView) {
                        ((UpieVideoView) objM33949o).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41128t("changeVideoSize", "changeVideoSizeByWidth error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m33962t(int i, int i2) {
        try {
            C8826qa.m41136vf("changeVideoSize", "changeVideoSize start.......mMaterialMeta.getAdSlot()=" + this.f32618w.m28208fy());
            if (m33902b()) {
                return;
            }
            C8826qa.m41136vf("changeVideoSize", "changeVideoSize start check condition complete ... go ..");
            int[] iArrM54232a = C11112ab.m54232a(C9390c.getContext());
            boolean z = false;
            boolean z2 = this.f32618w.m28362qw() == 1;
            float f = iArrM54232a[0];
            float f2 = iArrM54232a[1];
            float f3 = i;
            float f4 = i2;
            if (z2) {
                if (f3 > f4) {
                    m33974vf(f, f2, f3, f4, true);
                    return;
                }
            } else if (f3 < f4) {
                m33974vf(f, f2, f3, f4, false);
                return;
            }
            float f5 = f3 / f4;
            float f6 = f / f2;
            if (z2) {
                if (f6 < 0.5625f && f5 == 0.5625f) {
                    f3 = (9.0f * f2) / 16.0f;
                    z = true;
                    f4 = f2;
                }
            } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                f4 = (9.0f * f) / 16.0f;
                z = true;
                f3 = f;
            }
            C8826qa.m41136vf("changeVideoSize", "适配后宽高：videoHeight=" + f4 + ",videoWidth=" + f3);
            if (z) {
                f = f3;
                f2 = f4;
            } else {
                C8826qa.m41136vf("changeVideoSize", " 屏幕比例和视频比例相同，以及其他情况都按照屏幕宽高播放，videoHeight=" + f2 + "，videoWidth=" + f);
            }
            int i3 = (int) f;
            int i4 = (int) f2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i4);
            layoutParams.addRule(13);
            Object objM33949o = m33949o();
            if ((objM33949o instanceof TextureView) || (objM33949o instanceof UpieVideoView)) {
                if (objM33949o instanceof TextureView) {
                    ((TextureView) objM33949o).setLayoutParams(layoutParams);
                } else {
                    ((UpieVideoView) objM33949o).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.f33081yz.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i4;
                    layoutParams2.width = i3;
                    this.f33081yz.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41128t("changeVideoSize", "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m33912dt(int i, int i2) {
        C7088k c7088k;
        try {
            WeakReference<Context> weakReference = this.f32602g;
            if (weakReference != null && weakReference.get() != null && m33949o() != null && this.f32599dt != null && (c7088k = this.f32618w) != null) {
                boolean z = c7088k.m28362qw() == 1;
                int[] iArrM54232a = C11112ab.m54232a(C9390c.getContext());
                m33974vf(iArrM54232a[0], iArrM54232a[1], i, i2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33974vf(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = C7104ox.m28711dt(this.f32618w);
                f4 = C7104ox.m28722t(this.f32618w);
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            Object objM33949o = m33949o();
            if (objM33949o instanceof TextureView) {
                ((TextureView) objM33949o).setLayoutParams(layoutParams);
            } else if (objM33949o instanceof UpieVideoView) {
                ((UpieVideoView) objM33949o).setLayoutParams(layoutParams);
            }
            this.f33050b = true;
        }
    }

    /* JADX INFO: renamed from: bp */
    public boolean m34004bp() {
        return this.f33050b;
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34036vf(InterfaceC8550a interfaceC8550a, View view) {
        if (this.f32599dt == null || !m33218yz()) {
            return;
        }
        if (this.f32599dt.isPlaying()) {
            mo34045w();
            this.f32604i.m51375a(true, false);
            this.f32604i.mo51343w();
            return;
        }
        if (!this.f32599dt.isPaused()) {
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.m51389t(this.f33081yz);
            }
            mo34031vf(this.f32609mj);
            C10498w c10498w2 = this.f32604i;
            if (c10498w2 != null) {
                c10498w2.m51375a(false, false);
                return;
            }
            return;
        }
        mo34047y();
        C10498w c10498w3 = this.f32604i;
        if (c10498w3 != null) {
            c10498w3.m51375a(false, false);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34034vf(InterfaceC8550a interfaceC8550a, int i) {
        if (this.f32599dt == null) {
            return;
        }
        m33893a(this.f33062ls, m33987w(i));
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: a */
    public void mo34000a(InterfaceC8550a interfaceC8550a, int i) {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51343w();
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34035vf(InterfaceC8550a interfaceC8550a, int i, boolean z) {
        if (m33218yz()) {
            long j = (long) (((((long) i) * r0) * 1.0f) / 100.0f);
            if (this.f33074td > 0) {
                this.f33062ls = (int) j;
            } else {
                this.f33062ls = 0L;
            }
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.mo51335vf(this.f33062ls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33892a(long j, long j2) {
        this.f32609mj = j;
        this.f33074td = j2;
        this.f32604i.mo51336vf(j, j2);
        int iM33245vf = C7659vf.m33245vf(j, j2);
        if (mo34028t() || mo33185dt()) {
            this.f32604i.mo51324a(100);
        } else {
            this.f32604i.mo51324a(iM33245vf);
        }
        try {
            InterfaceC8551t.vf vfVar = this.f33056f;
            if (vfVar != null) {
                vfVar.mo39435vf(j, j2);
            }
            vf vfVar2 = this.f33061k;
            if (vfVar2 != null) {
                vfVar2.mo34053vf(j, j2);
            }
        } catch (Throwable th) {
            C8826qa.m41128t("BaseVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: a */
    public void mo34001a(InterfaceC8550a interfaceC8550a, View view) {
        m34002a(interfaceC8550a, view, false, false);
    }

    /* JADX INFO: renamed from: a */
    public void m34002a(InterfaceC8550a interfaceC8550a, View view, boolean z, boolean z2) {
        if (m33218yz()) {
            m33188g(!this.f32596c);
            if (this.f32602g.get() instanceof Activity) {
                if (this.f32596c) {
                    m34006dt(z ? 8 : 0);
                    C10498w c10498w = this.f32604i;
                    if (c10498w != null) {
                        c10498w.mo51338vf(this.f33081yz);
                        this.f32604i.mo51333t(false);
                    }
                } else {
                    m34006dt(1);
                    C10498w c10498w2 = this.f32604i;
                    if (c10498w2 != null) {
                        c10498w2.mo51325a(this.f33081yz);
                        this.f32604i.mo51333t(false);
                    }
                }
                WeakReference<InterfaceC8551t.a> weakReference = this.f33068oi;
                InterfaceC8551t.a aVar = weakReference != null ? weakReference.get() : null;
                if (aVar != null) {
                    aVar.mo39431vf(this.f32596c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m34006dt(int i) {
        if (m33218yz()) {
            boolean z = i == 0 || i == 8;
            Context context = this.f32602g.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: t */
    public void mo34027t(InterfaceC8550a interfaceC8550a, View view) {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51329g();
        }
        mo34030vf(1);
        mo34043vf(true, 3);
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34037vf(InterfaceC8550a interfaceC8550a, View view, boolean z, boolean z2) {
        if (this.f32607l) {
            mo34045w();
        }
        if (z && !this.f32607l && !m34022oi()) {
            this.f32604i.m51375a(!m34026sh(), false);
            this.f32604i.mo51342vf(z2, true, false);
        }
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null && interfaceC9641mj.isPlaying()) {
            this.f32604i.mo51343w();
            this.f32604i.mo51330i();
        } else {
            this.f32604i.mo51343w();
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: dt */
    public void mo34007dt(InterfaceC8550a interfaceC8550a, View view) {
        if (this.f32596c) {
            m33188g(false);
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.mo51325a(this.f33081yz);
            }
            m34006dt(1);
            return;
        }
        mo34030vf(1);
        mo34043vf(true, 3);
    }

    /* JADX INFO: renamed from: o */
    private InterfaceC10317a m33949o() {
        C10498w c10498w;
        WeakReference<Context> weakReference = this.f32602g;
        if (weakReference == null || weakReference.get() == null || (c10498w = this.f32604i) == null) {
            return null;
        }
        return c10498w.m51378cz();
    }

    /* JADX INFO: renamed from: oi */
    public boolean m34022oi() {
        return this.f32599dt.isCompleted();
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34029vf() {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51330i();
            this.f32604i.mo39426vf();
        }
        C10498w c10498w2 = this.f32604i;
        if (c10498w2 != null) {
            c10498w2.m51380e();
        }
        mo34031vf(-1L);
    }

    /* JADX INFO: renamed from: sh */
    public boolean m34026sh() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        return interfaceC9641mj != null && interfaceC9641mj.isPlaying();
    }

    /* JADX INFO: renamed from: a */
    private void m33893a(long j, boolean z) {
        if (this.f32599dt == null) {
            return;
        }
        if (z) {
            m33970u();
        }
        this.f32599dt.seekTo(j);
    }

    /* JADX INFO: renamed from: w */
    private boolean m33987w(int i) {
        return this.f32604i.mo51334t(i);
    }

    /* JADX INFO: renamed from: u */
    private void m33970u() {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51328dt(0);
            this.f32604i.mo51341vf(false, false);
            this.f32604i.mo51333t(false);
            this.f32604i.mo51330i();
            m34013i(8);
            this.f32604i.mo51332mj();
        }
    }

    /* JADX INFO: renamed from: com.byazt.fal.vf$8, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1483, 40})
    public static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f33102vf;

        static {
            int[] iArr = new int[C10246lg.vf.values().length];
            f33102vf = iArr;
            try {
                iArr[C10246lg.vf.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33102vf[C10246lg.vf.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33102vf[C10246lg.vf.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.byazt.p749wp.InterfaceC10492a
    /* JADX INFO: renamed from: vf */
    public void mo34041vf(C10246lg.vf vfVar, String str) {
        int i = AnonymousClass8.f33102vf[vfVar.ordinal()];
        if (i == 1) {
            mo34045w();
            return;
        }
        if (i == 2) {
            mo34043vf(true, 3);
        } else {
            if (i != 3) {
                return;
            }
            mo34047y();
            this.f32608lg = false;
            this.f33051bp = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public boolean m33944mj(int i) {
        C7088k c7088k;
        int iM41020t = C8816jq.m41020t(C9390c.getContext());
        if (iM41020t != 4 && iM41020t != 0) {
            mo34045w();
            this.f32608lg = true;
            this.f33051bp = false;
            C10498w c10498w = this.f32604i;
            if (c10498w != null && (c7088k = this.f32618w) != null) {
                return c10498w.m51401vf(i, C7104ox.m28719lg(c7088k), true);
            }
        } else if (iM41020t == 4) {
            this.f32608lg = false;
            C10498w c10498w2 = this.f32604i;
            if (c10498w2 != null) {
                c10498w2.m51376c();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33978vf(Context context, int i) {
        if (m33218yz() && this.f33076x != i) {
            if (!this.f33051bp) {
                C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.fal.vf.6
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC7748vf.this.m33944mj(2);
                    }
                });
            }
            this.f33076x = i;
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34030vf(int i) {
        if (C10554vf.m51549vf(this.f32618w)) {
            int iMo34024p = mo34024p();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f33059if;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("close_reason", Integer.valueOf(i));
                jSONObject.putOpt("buffer_count", Integer.valueOf(mo34016ju()));
                jSONObject.putOpt("buffer_time", Long.valueOf(mo33193l()));
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (!this.f32610ot.m30263vf(512)) {
                this.f32610ot.m30261t(512);
                if (iMo34024p == 1) {
                    C8567dt.m39488vf(this.f32618w, "rewarded_video", jCurrentTimeMillis, jSONObject, C7279dt.m30243vf(this.f32604i));
                } else if (iMo34024p == 2) {
                    C8567dt.m39488vf(this.f32618w, "fullscreen_interstitial_ad", jCurrentTimeMillis, jSONObject, C7279dt.m30243vf(this.f32604i));
                }
            }
            if (C10554vf.m51549vf(this.f32618w)) {
                if (C9285a.m43852vf().m43873vf(this.f32618w)) {
                    C9285a.m43852vf().m43870vf(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.f32618w, jCurrentTimeMillis);
                } else {
                    C10554vf.m51548vf(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.f32618w, jCurrentTimeMillis);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m34013i(int i) {
        Object obj;
        if (this.f32602g == null || !C10554vf.m51549vf(this.f32618w) || this.f32602g.get() == null || (obj = (Context) this.f32602g.get()) == null || !(obj instanceof InterfaceC7384a)) {
            return;
        }
        ((InterfaceC7384a) obj).mo31125vf(i == 0);
    }

    /* JADX INFO: renamed from: yq */
    public void m34048yq() {
        if (C10554vf.m51549vf(this.f32618w)) {
            int iMo34024p = mo34024p();
            boolean zM30263vf = this.f32610ot.m30263vf(1024);
            long jLongValue = this.f32610ot.m30259a(1).longValue();
            if (zM30263vf) {
                return;
            }
            this.f32610ot.m30261t(1024);
            if (iMo34024p == 1) {
                C8567dt.m39487vf(this.f32618w, "rewarded_video", System.currentTimeMillis() - jLongValue, C7279dt.m30243vf(this.f32604i));
            } else if (iMo34024p == 2) {
                C8567dt.m39487vf(this.f32618w, "fullscreen_interstitial_ad", System.currentTimeMillis() - jLongValue, C7279dt.m30243vf(this.f32604i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33976vf(int i, String str) {
        if (C10554vf.m51549vf(this.f32618w)) {
            int iMo34024p = mo34024p();
            if (iMo34024p == 1) {
                C8567dt.m39485vf(this.f32618w, "rewarded_video", i, str, C7279dt.m30243vf(this.f32604i));
            } else if (iMo34024p == 2) {
                C8567dt.m39485vf(this.f32618w, "fullscreen_interstitial_ad", i, str, C7279dt.m30243vf(this.f32604i));
            }
        }
    }

    /* JADX INFO: renamed from: em */
    public void m34009em() {
        this.f32617vf.post(new Runnable() { // from class: com.byazt.fal.vf.7
            @Override // java.lang.Runnable
            public void run() {
                if (!C7115tn.m28849dt(AbstractC7748vf.this.f32618w) && AbstractC7748vf.this.mo34025p_()) {
                    if (C10554vf.m51549vf(AbstractC7748vf.this.f32618w) && AbstractC7748vf.this.f32618w.m28362qw() == 2 && AbstractC7748vf.this.mo34025p_()) {
                        return;
                    }
                    if (AbstractC7748vf.this.mo34025p_()) {
                        if (AbstractC7748vf.this.f32618w == null || AbstractC7748vf.this.f32618w.m28415ud() != 0) {
                            if (AbstractC7748vf.this.f32618w != null && AbstractC7748vf.this.f32618w.m28415ud() == 2) {
                                AbstractC7748vf abstractC7748vf = AbstractC7748vf.this;
                                abstractC7748vf.m33891a(abstractC7748vf.f33067o, AbstractC7748vf.this.f33075u);
                                return;
                            } else {
                                AbstractC7748vf abstractC7748vf2 = AbstractC7748vf.this;
                                abstractC7748vf2.m33962t(abstractC7748vf2.f33067o, AbstractC7748vf.this.f33075u);
                                return;
                            }
                        }
                        AbstractC7748vf abstractC7748vf3 = AbstractC7748vf.this;
                        abstractC7748vf3.m33912dt(abstractC7748vf3.f33067o, AbstractC7748vf.this.f33075u);
                        return;
                    }
                    AbstractC7748vf abstractC7748vf4 = AbstractC7748vf.this;
                    abstractC7748vf4.m33975vf(abstractC7748vf4.f33067o, AbstractC7748vf.this.f33075u);
                    return;
                }
                AbstractC7748vf abstractC7748vf5 = AbstractC7748vf.this;
                abstractC7748vf5.m33975vf(abstractC7748vf5.f33067o, AbstractC7748vf.this.f33075u);
            }
        });
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: ju */
    public int mo34016ju() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj == null) {
            return 0;
        }
        return interfaceC9641mj.getBufferCount();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33999a(C8196w c8196w) {
        this.f32597cp = c8196w;
    }

    @Override // com.byazt.enb.AbstractC7655vf
    /* JADX INFO: renamed from: ab */
    public Map<String, Object> mo33181ab() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.f33070r;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, Object> entry2 : C11136po.m54561vf(this.f33064mg, this.f32618w, mo33183cz()).entrySet()) {
            map.put(entry2.getKey(), entry2.getValue());
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public void m34033vf(vf vfVar) {
        this.f33061k = vfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: au */
    public String m33900au() {
        C7088k c7088k = this.f32618w;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6968t.m26623t(m33900au(), 3);
    }
}
