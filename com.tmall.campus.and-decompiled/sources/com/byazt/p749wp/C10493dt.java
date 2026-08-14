package com.byazt.p749wp;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.bsp.C7270dt;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.enx.C7659vf;
import com.byazt.ivl.C8456i;
import com.byazt.ogx.C9285a;
import com.byazt.opg.C9341a;
import com.byazt.opg.C9342vf;
import com.byazt.opg.UpieVideoView;
import com.byazt.p256af.C6968t;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7089kn;
import com.byazt.p271az.C7104ox;
import com.byazt.p289bu.C7279dt;
import com.byazt.p309cr.C7414a;
import com.byazt.p334dt.C7555a;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p386gf.C7966vf;
import com.byazt.p391gm.C7991a;
import com.byazt.p391gm.C7992dt;
import com.byazt.p391gm.C7994mj;
import com.byazt.p391gm.C7997w;
import com.byazt.p391gm.LayoutVideoDetail;
import com.byazt.p399gv.C8070l;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p465jp.InterfaceC8552vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9411r;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10246lg;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p818zo.C11152cz;
import com.byazt.swg.C10068vf;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.byazt.xtd.TTViewStub;
import com.bytedance.android.metrics.LiveMetrics;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wp.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 82, 71})
public class C10493dt extends AbstractC7655vf {

    /* JADX INFO: renamed from: b */
    public int f47770b;

    /* JADX INFO: renamed from: bp */
    public WeakReference<vf> f47771bp;

    /* JADX INFO: renamed from: d */
    public int f47772d;

    /* JADX INFO: renamed from: fj */
    public boolean f47777fj;

    /* JADX INFO: renamed from: jr */
    public long f47780jr;

    /* JADX INFO: renamed from: k */
    public WeakReference<InterfaceC8551t.dt> f47781k;

    /* JADX INFO: renamed from: n */
    public InterfaceC8551t.vf f47786n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f47787o;

    /* JADX INFO: renamed from: oi */
    public int f47788oi;

    /* JADX INFO: renamed from: po */
    public WeakReference<InterfaceC8551t.a> f47790po;

    /* JADX INFO: renamed from: r */
    public final boolean f47791r;

    /* JADX INFO: renamed from: s */
    public String f47792s;

    /* JADX INFO: renamed from: sh */
    public int f47793sh;

    /* JADX INFO: renamed from: u */
    public int f47796u;

    /* JADX INFO: renamed from: x */
    public long f47797x;

    /* JADX INFO: renamed from: xj */
    public boolean f47798xj;

    /* JADX INFO: renamed from: yz */
    public ViewGroup f47802yz;

    /* JADX INFO: renamed from: mg */
    public long f47784mg = 0;

    /* JADX INFO: renamed from: gn */
    public long f47778gn = 0;

    /* JADX INFO: renamed from: ab */
    public boolean f47768ab = false;

    /* JADX INFO: renamed from: mp */
    public boolean f47785mp = false;

    /* JADX INFO: renamed from: f */
    public boolean f47776f = true;

    /* JADX INFO: renamed from: m */
    public volatile boolean f47783m = false;

    /* JADX INFO: renamed from: yq */
    public int f47801yq = 0;

    /* JADX INFO: renamed from: em */
    public boolean f47775em = false;

    /* JADX INFO: renamed from: if */
    public boolean f47779if = true;

    /* JADX INFO: renamed from: au */
    public boolean f47769au = false;

    /* JADX INFO: renamed from: dd */
    public boolean f47773dd = false;

    /* JADX INFO: renamed from: xp */
    public boolean f47799xp = false;

    /* JADX INFO: renamed from: tc */
    public boolean f47794tc = false;

    /* JADX INFO: renamed from: dg */
    public InterfaceC9641mj.vf f47774dg = new InterfaceC9641mj.vf() { // from class: com.byazt.wp.dt.1
        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onStart(InterfaceC9641mj interfaceC9641mj) {
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
            C6968t.m26628w(C10493dt.this.m51254tc());
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.1
                @Override // java.lang.Runnable
                public void run() {
                    C10493dt.this.m51177bp();
                }
            });
            C10493dt.this.mo34030vf(4);
            C10493dt.this.m33174a(4);
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j) {
            if (!C10493dt.this.f47769au) {
                C10493dt.this.f47769au = true;
                C6968t.m26619a(C10493dt.this.m51254tc(), 1);
            }
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f32604i != null) {
                        if (!C10493dt.this.m51215jr() || !C9390c.m44357a().m52347pb()) {
                            C10493dt.this.f32604i.mo39424a();
                        } else {
                            C10493dt.this.f32604i.m51390td();
                        }
                        C10493dt.this.f32617vf.removeCallbacks(C10493dt.this.f47795td);
                        C10493dt.this.f47775em = false;
                    }
                    if (C10493dt.this.f47771bp != null && C10493dt.this.f47771bp.get() != null) {
                        ((vf) C10493dt.this.f47771bp.get()).mo50399I_();
                    }
                    C10493dt.this.f32617vf.removeCallbacks(C10493dt.this.f47795td);
                }
            });
            C10493dt.this.m51212if();
            C10493dt.this.f47780jr = System.currentTimeMillis();
            C10493dt.this.m51286xp();
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
            if (!C10493dt.this.f47773dd) {
                C10493dt.this.f47773dd = true;
                C6968t.m26622t(C10493dt.this.m51254tc());
            }
            if (C10554vf.m51549vf(C10493dt.this.f32618w)) {
                C10493dt.this.f32618w.m28393t(interfaceC9641mj.getCodec());
            }
            if (!C10493dt.this.f47791r || C8070l.m36175vf(C10493dt.this.f32618w)) {
                C10493dt.this.m51212if();
            }
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f47781k != null && C10493dt.this.f47781k.get() != null) {
                        ((InterfaceC8551t.dt) C10493dt.this.f47781k.get()).onVideoLoad();
                    }
                    if (C10493dt.this.f32604i != null && (!C10493dt.this.m51215jr() || !C9390c.m44357a().m52347pb())) {
                        C10493dt.this.f32604i.mo39424a();
                    }
                    C10493dt.this.f32617vf.removeCallbacks(C10493dt.this.f47795td);
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onError(InterfaceC9641mj interfaceC9641mj, final InterfaceC9642t interfaceC9642t) {
            C6968t.m26623t(C10493dt.this.m51254tc(), 1);
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.4
                /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    int code = interfaceC9642t.getCode();
                    int extraCode = interfaceC9642t.getExtraCode();
                    C10493dt.this.m33208vf(code, extraCode, interfaceC9642t.getMsg(), (JSONArray) null);
                    C8826qa.m41125dt("NativeVideoController", "CALLBACK_ON_ERROR、、before isVideoPlaying、、、、、");
                    if (!C10493dt.this.m51304mp() || extraCode == -1004) {
                        C8826qa.m41125dt("NativeVideoController", "出错后 errorcode,extra、、、、、、、" + code + SymbolExpUtil.SYMBOL_COMMA + extraCode);
                        if (!C10493dt.this.m51189dt(code, extraCode) && !C10554vf.m51549vf(C10493dt.this.f32618w)) {
                            if (code == 1 && (extraCode == -19 || extraCode == -38)) {
                                if (C10493dt.this.f32604i != null) {
                                    C10493dt.this.f32604i.mo51339vf(C10493dt.this.f32618w, C10493dt.this.f32602g, false);
                                }
                            }
                            if (C10493dt.this.f32604i != null) {
                                C10493dt.this.f32604i.mo39424a();
                            }
                            if (C10493dt.this.f47786n != null) {
                                C10493dt.this.f47786n.mo39432a(C10493dt.this.f47778gn, C7659vf.m33245vf(C10493dt.this.f32609mj, C10493dt.this.f32613qa));
                            }
                            if (C10493dt.this.f47781k != null || C10493dt.this.f47781k.get() == null || C10493dt.this.m51304mp()) {
                                return;
                            }
                            ((InterfaceC8551t.dt) C10493dt.this.f47781k.get()).onVideoError(code, extraCode);
                            return;
                        }
                        C8826qa.m41125dt("NativeVideoController", "出错后展示结果页、、、、、、、");
                        if (C10493dt.this.f32604i != null) {
                            C10493dt.this.f32604i.mo51339vf(C10493dt.this.f32618w, C10493dt.this.f32602g, false);
                        }
                        C10493dt.this.mo33204t(true);
                        C10493dt.this.mo34011fo();
                        if (C10493dt.this.f32604i != null) {
                        }
                        if (C10493dt.this.f47786n != null) {
                        }
                        if (C10493dt.this.f47781k != null) {
                        }
                    }
                }
            });
            C10493dt.this.m51270vf(interfaceC9642t.getCode(), interfaceC9642t.getMsg());
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f32604i != null) {
                        C10493dt.this.f32604i.mo39424a();
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onRelease(InterfaceC9641mj interfaceC9641mj) {
            C6968t.m26623t(C10493dt.this.m51254tc(), 2);
            C10493dt.this.m51173au();
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, final int i, final int i2) {
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.6
                @Override // java.lang.Runnable
                public void run() {
                    C10493dt.this.m51296a(i, i2);
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
            C6968t.m26620dt(C10493dt.this.m51254tc());
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f32604i != null) {
                        C10493dt.this.f32604i.m51385p();
                        C10493dt.this.f32617vf.postDelayed(C10493dt.this.f47795td, 8000L);
                        C10493dt.this.f47775em = true;
                    }
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f32604i != null) {
                        C10493dt.this.f32604i.mo39424a();
                    }
                    C10493dt.this.f32617vf.removeCallbacks(C10493dt.this.f47795td);
                    C10493dt.this.f47775em = false;
                }
            });
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, final long j, final long j2) {
            if (C10493dt.this.f47799xp && C10493dt.this.f47794tc) {
                C10493dt.this.f47799xp = false;
                C10493dt.this.f47794tc = false;
                C6968t.m26619a(C10493dt.this.m51254tc(), 2);
            }
            if (Math.abs(j - C10493dt.this.f32609mj) < 50) {
                return;
            }
            C10493dt.this.f32617vf.post(new Runnable() { // from class: com.byazt.wp.dt.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (C10493dt.this.f32611p != null) {
                        C10493dt.this.f32611p.mo33220vf(j, j2);
                    }
                    C10493dt.this.m33209vf(j, j2);
                    C10493dt.this.m51164a(j, j2);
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
            C8567dt.m39478vf((Context) C10493dt.this.f32602g.get(), C10493dt.this.f32618w, C10493dt.this.f47792s, "pangle_live_sdk_monitor", jSONObject);
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onPause(InterfaceC9641mj interfaceC9641mj) {
            C10493dt.this.f47799xp = true;
            C6968t.m26621i(C10493dt.this.m51254tc());
        }

        @Override // com.byazt.p611qp.InterfaceC9641mj.vf
        public void onResume(InterfaceC9641mj interfaceC9641mj) {
            C10493dt.this.f47794tc = true;
        }
    };

    /* JADX INFO: renamed from: ls */
    public int f47782ls = 0;

    /* JADX INFO: renamed from: td */
    public Runnable f47795td = new Runnable() { // from class: com.byazt.wp.dt.6
        @Override // java.lang.Runnable
        public void run() {
            if (C10493dt.this.f32604i != null) {
                C10493dt.this.f32604i.mo51339vf(C10493dt.this.f32618w, C10493dt.this.f32602g, false);
                C10493dt.this.f32604i.mo39424a();
                C10493dt.this.mo33204t(true);
                C8826qa.m41125dt("NativeVideoController", "出错后展示结果页、、、、、、、showAdCard");
            }
        }
    };

    /* JADX INFO: renamed from: yf */
    public final InterfaceC7652t f47800yf = new InterfaceC7652t() { // from class: com.byazt.wp.dt.8
        @Override // com.byazt.p350em.InterfaceC7652t
        public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
            C10493dt.this.m51250t(context, i);
        }
    };

    /* JADX INFO: renamed from: or */
    public boolean f47789or = false;

    /* JADX INFO: renamed from: com.byazt.wp.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: I_ */
        void mo50399I_();

        /* JADX INFO: renamed from: g */
        void mo51137g();

        /* JADX INFO: renamed from: vf */
        void mo51146vf(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public boolean m51189dt(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200 || i == 60008;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.byazt.enb.AbstractC7655vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public boolean mo33185dt() {
        return false;
    }

    @Override // com.byazt.enb.AbstractC7655vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: i */
    public boolean mo33191i() {
        return false;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: t */
    public boolean mo34028t() {
        return false;
    }

    @Override // com.byazt.enb.AbstractC7655vf
    /* JADX INFO: renamed from: td */
    public boolean mo33205td() {
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public void m51299dt(int i) {
        this.f47770b = i;
    }

    /* JADX INFO: renamed from: a */
    public void m51297a(C7088k c7088k) {
        this.f32618w = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void m51311vf(C10068vf c10068vf) {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.m51399vf(c10068vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51312vf(final NativeVideoTsView.InterfaceC10491vf interfaceC10491vf) {
        C10498w c10498w;
        if (!this.f32607l || (c10498w = this.f32604i) == null) {
            return;
        }
        c10498w.m51400vf(new NativeVideoTsView.InterfaceC10491vf() { // from class: com.byazt.wp.dt.3
            @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10491vf
            /* JADX INFO: renamed from: vf */
            public void mo32407vf(View view, int i) {
                NativeVideoTsView.InterfaceC10491vf interfaceC10491vf2 = interfaceC10491vf;
                if (interfaceC10491vf2 != null) {
                    interfaceC10491vf2.mo32407vf(view, i);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m51310vf(AbstractC9901ju abstractC9901ju) {
        C10498w c10498w;
        if (!this.f32607l || (c10498w = this.f32604i) == null) {
            return;
        }
        c10498w.m51398vf(abstractC9901ju);
    }

    /* JADX INFO: renamed from: vf */
    public void mo51307vf(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.f47788oi = i;
        this.f47793sh = i2;
    }

    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: vf */
    private void m51272vf(Context context) {
        EnumSet<InterfaceC8550a.vf> enumSetNoneOf = EnumSet.noneOf(InterfaceC8550a.vf.class);
        enumSetNoneOf.add(InterfaceC8550a.vf.hideCloseBtn);
        enumSetNoneOf.add(InterfaceC8550a.vf.hideBackBtn);
        try {
            C10498w c10498wMo50427vf = mo50427vf(context, enumSetNoneOf);
            this.f32604i = c10498wMo50427vf;
            if (c10498wMo50427vf != null) {
                c10498wMo50427vf.m51397vf((InterfaceC8552vf) this);
                this.f32604i.m51396vf((C7966vf.vf) this);
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("NativeVideoController", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public C10498w mo50427vf(Context context, EnumSet<InterfaceC8550a.vf> enumSet) {
        View layoutVideoDetail;
        if (this.f32607l) {
            layoutVideoDetail = m51163a(context);
        } else {
            layoutVideoDetail = new LayoutVideoDetail(context);
        }
        View view = layoutVideoDetail;
        if (view == null) {
            return null;
        }
        if (this.f32607l) {
            return new C10498w(context, view, true, enumSet, this.f32618w, this, m33199s(), null);
        }
        return new C10494i(context, view, true, enumSet, this.f32618w, this, false);
    }

    /* JADX INFO: renamed from: a */
    private View m51163a(final Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387714);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(2114387900);
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(2114387651);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        final TTProgressBar tTProgressBar = new TTProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        tTProgressBar.setId(2114387631);
        layoutParams3.addRule(13, -1);
        tTProgressBar.setLayoutParams(layoutParams3);
        C8819lg.m41043vf(context, "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.wp.dt.4
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                tTProgressBar.setIndeterminateDrawable(C8456i.m38669vf(context, new BitmapDrawable(context.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
            }
        }, 320);
        relativeLayout2.addView(tTProgressBar);
        View viewInflate = new C7992dt().inflate(context);
        viewInflate.setId(2114387688);
        viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(viewInflate);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(2114387626);
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        C8819lg.m41042vf(context, "tt_new_play_video", imageView2, 320);
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        TTProgressBar tTProgressBar2 = new TTProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        tTProgressBar2.setIndeterminate(false);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        tTProgressBar2.setMax(100);
        tTProgressBar2.setId(2114387653);
        tTProgressBar2.setBackgroundColor(0);
        tTProgressBar2.setIndeterminateDrawable(null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#A5FFFFFF"));
        float fM54256t = C11112ab.m54256t(context, 1.0f);
        gradientDrawable.setCornerRadius(fM54256t);
        int iM54256t = C11112ab.m54256t(context, 2.0f);
        gradientDrawable.setSize(-1, iM54256t);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable2.setCornerRadius(fM54256t);
        gradientDrawable2.setSize(-1, iM54256t);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 3, 1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#FFF85959"));
        gradientDrawable3.setCornerRadius(fM54256t);
        gradientDrawable3.setSize(-1, iM54256t);
        tTProgressBar2.setProgressDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, clipDrawable, new ClipDrawable(gradientDrawable3, 3, 1)}));
        tTProgressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        tTProgressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(tTProgressBar2);
        View tTViewStub = new TTViewStub(context, new C7997w());
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387744);
        tTViewStub.setLayoutParams(layoutParams6);
        relativeLayout.addView(tTViewStub);
        View tTViewStub2 = new TTViewStub(context, new C7991a());
        ViewGroup.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub2.setId(2114387666);
        tTViewStub2.setLayoutParams(layoutParams7);
        relativeLayout.addView(tTViewStub2);
        View tTViewStub3 = new TTViewStub(context, new C7994mj());
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(13, -1);
        tTViewStub3.setId(2114387828);
        tTViewStub3.setLayoutParams(layoutParams8);
        relativeLayout.addView(tTViewStub3);
        return relativeLayout;
    }

    public C10493dt(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        this.f47792s = C7555a.AD_TAG_FEED;
        this.f47798xj = false;
        this.f47777fj = true;
        this.f47788oi = 0;
        this.f47793sh = 0;
        this.f47772d = 1;
        this.f47772d = C8816jq.m41020t(context);
        mo33214vf(z);
        this.f47792s = str;
        try {
            this.f47788oi = viewGroup.getWidth();
            this.f47793sh = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.f47802yz = viewGroup;
        this.f32602g = new WeakReference<>(context);
        this.f32618w = c7088k;
        m51272vf(context);
        this.f47791r = true;
        this.f47798xj = z2;
        this.f47777fj = z3;
    }

    public C10493dt(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2) {
        this.f47792s = C7555a.AD_TAG_FEED;
        this.f47798xj = false;
        this.f47777fj = true;
        this.f47788oi = 0;
        this.f47793sh = 0;
        this.f47772d = 1;
        this.f47772d = C8816jq.m41020t(context);
        try {
            this.f47788oi = viewGroup.getWidth();
            this.f47793sh = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.f47802yz = viewGroup;
        this.f47792s = str;
        this.f32602g = new WeakReference<>(context);
        this.f32618w = c7088k;
        m51272vf(context);
        this.f47791r = true;
        this.f47798xj = z;
        this.f47777fj = z2;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34039vf(InterfaceC8551t.dt dtVar) {
        this.f47781k = new WeakReference<>(dtVar);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public boolean mo34044vf(C8196w c8196w) {
        c8196w.getUrl();
        if (TextUtils.isEmpty(c8196w.getUrl())) {
            m33179a("url is null");
            C8826qa.m41125dt("tag_video_play", "[video] play video stop , because no video info");
            return false;
        }
        this.f32597cp = c8196w;
        this.f32598cz = c8196w.isQuiet();
        this.f32609mj = c8196w.getCurrent();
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
            if (this.f47782ls == 0) {
                this.f32604i.mo51332mj();
            }
            this.f32604i.m51388t(c8196w.getWidth(), c8196w.getHeight());
            this.f32604i.m51389t(this.f47802yz);
            this.f32604i.m51392vf(c8196w.getWidth(), c8196w.getHeight());
        }
        try {
            if (this.f32599dt == null) {
                if (!m51218k()) {
                    m33179a("create video error");
                    return false;
                }
                this.f32599dt.addIVideoPlayerCallback(this.f47774dg);
            }
            m33215ww();
            this.f47778gn = 0L;
            m51251t(c8196w);
            return true;
        } catch (Throwable th) {
            m33179a(th.getMessage());
            C8826qa.m41125dt("tag_video_play", "[video] invoke NativeVideoController#playVideo cause exception :" + th.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m51218k() {
        int i;
        InterfaceC9641mj c7270dt;
        C7088k c7088k = this.f32618w;
        if (C10582vf.m51629a(c7088k)) {
            InterfaceC10317a interfaceC10317aMo51305p = mo51305p();
            if (interfaceC10317aMo51305p != null) {
                int iM54586z = C11136po.m54586z(this.f32618w);
                this.f32612pw = m33207vf("ad");
                this.f32599dt = new C9342vf(interfaceC10317aMo51305p, C10582vf.m51632g(c7088k), new C7270dt(String.valueOf(iM54586z), this.f32612pw), C7104ox.m28716jq(c7088k), m33207vf("assist"));
                i = 1;
            } else {
                if (this.f47774dg != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.f32604i == null);
                    this.f47774dg.onError(null, new C8194t(60008, 10005, sb.toString()));
                }
                C8826qa.m41125dt("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
        } else if (C10582vf.m51637t(c7088k)) {
            InterfaceC10317a interfaceC10317aMo51305p2 = mo51305p();
            if (interfaceC10317aMo51305p2 != null) {
                int iM54586z2 = C11136po.m54586z(this.f32618w);
                if (C9414td.m44756i() && this.f32597cp.getPlayerType() == 1) {
                    c7270dt = C7414a.m31205vf().createTTVideoPlayer(C9390c.getContext(), String.valueOf(iM54586z2));
                } else {
                    this.f32612pw = m33207vf("ad");
                    c7270dt = new C7270dt(String.valueOf(iM54586z2), this.f32612pw);
                }
                this.f32599dt = new C9341a(c7270dt, C10582vf.m51632g(c7088k), m33207vf("assist"), interfaceC10317aMo51305p2);
                i = 2;
            } else {
                if (this.f47774dg != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.f32604i == null);
                    this.f47774dg.onError(null, new C8194t(60008, 10005, sb2.toString()));
                }
                C8826qa.m41125dt("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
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

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: lg */
    public int mo34018lg() {
        return C7659vf.m33245vf(this.f32620y, this.f32613qa);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo34003a(Map<String, Object> map) {
        this.f47787o = map;
    }

    @Override // com.byazt.enb.AbstractC7655vf
    /* JADX INFO: renamed from: ab */
    public Map<String, Object> mo33181ab() {
        return this.f47787o;
    }

    /* JADX INFO: renamed from: t */
    private void m51251t(C8196w c8196w) {
        if (c8196w == null) {
            m33179a("model is null");
            return;
        }
        if (this.f32599dt != null) {
            C7088k c7088k = this.f32618w;
            if (c7088k != null) {
                c8196w.setCodeId(String.valueOf(C11136po.m54514l(c7088k)));
            }
            c8196w.setScene(0);
            C6968t.m26618a(m51254tc());
            this.f32599dt.setDataSource(c8196w);
        }
        this.f47784mg = System.currentTimeMillis();
        if (!TextUtils.isEmpty(c8196w.getUrl())) {
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.m51381i(8);
                this.f32604i.m51381i(0);
            }
            boolean zM54540t = C11136po.m54540t(this.f32618w);
            C10498w c10498w2 = this.f32604i;
            boolean zM44710a = c10498w2 != null ? C9411r.m44710a(c10498w2.f47933vf, 50, 9) : true;
            Runnable runnable = new Runnable() { // from class: com.byazt.wp.dt.5
                @Override // java.lang.Runnable
                public void run() {
                    C10493dt.this.f32610ot.m30262vf();
                    C10493dt.this.mo33196po();
                    C10493dt.this.f47784mg = System.currentTimeMillis();
                    if (C10493dt.this.f32604i != null) {
                        C10493dt.this.f32604i.mo51328dt(0);
                    }
                    C10493dt.this.f47796u = 1;
                    C10493dt.this.f47769au = false;
                    C10493dt.this.f47773dd = false;
                    C6968t.m26627vf(C10493dt.this.m51254tc(), C10493dt.this.f47796u);
                    C10493dt.this.f32599dt.start(true, C10493dt.this.f32609mj, C10493dt.this.f32598cz);
                }
            };
            if (zM54540t && !zM44710a) {
                m33178a(runnable);
                m33217y(true);
                WeakReference<vf> weakReference = this.f47771bp;
                if (weakReference != null && weakReference.get() != null) {
                    this.f47771bp.get().mo51137g();
                }
            } else {
                m33213vf(runnable);
            }
        } else {
            m33179a("url is null");
        }
        if (this.f32607l) {
            m51301f();
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34038vf(InterfaceC8551t.a aVar) {
        this.f47790po = new WeakReference<>(aVar);
    }

    @Override // com.byazt.enb.AbstractC7655vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: l */
    public long mo33193l() {
        if (mo33183cz() == null) {
            return 0L;
        }
        return mo33183cz().getTotalBufferTime();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: ju */
    public int mo34016ju() {
        if (mo33183cz() == null) {
            return 0;
        }
        return mo33183cz().getBufferCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bp */
    public void m51177bp() {
        C10498w c10498w;
        this.f47782ls++;
        if (m33218yz() && (c10498w = this.f32604i) != null) {
            c10498w.mo39424a();
            InterfaceC8551t.vf vfVar = this.f47786n;
            if (vfVar != null) {
                vfVar.mo39434vf(this.f47778gn, C7659vf.m33245vf(this.f32609mj, this.f32613qa));
            }
            this.f47778gn = System.currentTimeMillis() - this.f47784mg;
            this.f32604i.m51382i(true);
            boolean zM51549vf = C10554vf.m51549vf(this.f32618w);
            int iM28416uh = this.f32618w.m28416uh();
            boolean z = iM28416uh <= 0;
            boolean z2 = !z && this.f47782ls >= iM28416uh;
            boolean zM54540t = C11136po.m54540t(this.f32618w);
            if (!zM54540t || z2 || zM51549vf) {
                this.f32604i.mo51339vf(this.f32618w, this.f32602g, true);
            }
            if (!this.f32610ot.m30263vf(64) || m51235oi() || m51246sh()) {
                this.f32610ot.m30261t(64);
                long j = this.f32613qa;
                m51164a(j, j);
                long j2 = this.f32613qa;
                this.f32609mj = j2;
                this.f32620y = j2;
                C11152cz.vf vfVar2 = new C11152cz.vf();
                vfVar2.m54757vf(mo33219z());
                vfVar2.m54753t(mo33190h());
                vfVar2.m54737a(mo33193l());
                vfVar2.m54762w(mo34016ju());
                C7279dt.m30233dt(this.f32604i, vfVar2);
            }
            if (!this.f32607l && this.f32596c) {
                mo34014i(this.f32604i, (View) null);
            }
            this.f32616tn = true;
            if (zM51549vf) {
                return;
            }
            if (zM54540t && (z || this.f47782ls < iM28416uh)) {
                m51306pw();
                return;
            }
            boolean z3 = mo33190h() / 1000 < 10;
            if (C8070l.m36175vf(this.f32618w) && z3 && this.f47782ls < 2) {
                m51306pw();
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34040vf(InterfaceC8551t.vf vfVar) {
        this.f47786n = vfVar;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: w */
    public void mo34045w() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.pause();
        }
        if ((!this.f32610ot.m30263vf(64) || m51235oi()) && this.f32610ot.m30263vf(2)) {
            C11152cz.vf vfVar = new C11152cz.vf();
            vfVar.m54757vf(mo33219z());
            vfVar.m54753t(mo33190h());
            vfVar.m54737a(mo33193l());
            m33210vf(this.f32604i, vfVar);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34042vf(Map<String, Object> map) {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.pause();
        }
        if ((!this.f32610ot.m30263vf(64) || m51235oi()) && this.f32610ot.m30263vf(2)) {
            C11152cz.vf vfVar = new C11152cz.vf();
            vfVar.m54757vf(mo33219z());
            vfVar.m54753t(mo33190h());
            vfVar.m54737a(mo33193l());
            if (map != null) {
                vfVar.m54758vf(map);
            }
            m33210vf(this.f32604i, vfVar);
        }
    }

    /* JADX INFO: renamed from: oi */
    private boolean m51235oi() {
        return this.f47782ls > 0 && C11136po.m54540t(this.f32618w);
    }

    /* JADX INFO: renamed from: sh */
    private boolean m51246sh() {
        return this.f47782ls > 0 && C8070l.m36175vf(this.f32618w);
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
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
        }
        C10498w c10498w2 = this.f32604i;
        if (c10498w2 != null) {
            c10498w2.m51380e();
        }
        m51195em();
    }

    /* JADX INFO: renamed from: w */
    public void m51314w(boolean z) {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
        }
        C10498w c10498w2 = this.f32604i;
        if (c10498w2 != null && z) {
            c10498w2.m51380e();
        }
        m51195em();
    }

    /* JADX INFO: renamed from: yq */
    private boolean m51293yq() {
        return this.f32607l && C9420y.m44864qa().m44875au() > 0;
    }

    /* JADX INFO: renamed from: em */
    private void m51195em() {
        C8196w c8196w;
        C8826qa.m41138vf("NativeVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.f32601fo));
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            if (interfaceC9641mj.isPaused() && !m51293yq()) {
                if (this.f32601fo || (((c8196w = this.f32597cp) != null && c8196w.isAudio()) || C10582vf.m51629a(this.f32618w))) {
                    m33195n();
                } else {
                    m33178a(this.f32619ww);
                }
                C8826qa.m41138vf("NativeVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.f32601fo));
            } else if (m51293yq()) {
                this.f32609mj = C9420y.m44864qa().m44875au();
                C9420y.m44864qa().m44942vf(-1L);
                this.f32599dt.seekTo(this.f32609mj);
                this.f32599dt.play();
            } else {
                this.f47796u = 1;
                this.f47769au = false;
                this.f32599dt.start(false, this.f32609mj, this.f32598cz);
            }
        }
        if (this.f32610ot.m30263vf(2)) {
            C11152cz.vf vfVar = new C11152cz.vf();
            vfVar.m54757vf(mo33219z());
            vfVar.m54753t(mo33190h());
            vfVar.m54737a(mo33193l());
            m33176a(mo33192jq(), vfVar);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34031vf(long j) {
        this.f32609mj = j;
        long j2 = this.f32620y;
        if (j2 > j) {
            j = j2;
        }
        this.f32620y = j;
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
        }
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            this.f47796u = 1;
            this.f47769au = false;
            interfaceC9641mj.start(true, this.f32609mj, this.f32598cz);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: g */
    public void mo34012g() {
        mo34043vf(true, 3);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34043vf(boolean z, int i) {
        if (this.f32607l) {
            mo34030vf(1);
        }
        long jMo33190h = mo33190h();
        if ((!this.f32610ot.m30263vf(64) || m51235oi()) && this.f32610ot.m30263vf(1) && jMo33190h > 0) {
            if (z) {
                C11152cz.vf vfVar = new C11152cz.vf();
                vfVar.m54757vf(mo33219z());
                vfVar.m54753t(jMo33190h);
                vfVar.m54737a(mo33193l());
                vfVar.m54745i(i);
                vfVar.m54762w(mo34016ju());
                this.f32610ot.m30261t(32);
                C7279dt.m30249vf(this.f32604i, vfVar, this.f47787o, !this.f32610ot.m30263vf(2) ? 1 : 0);
            } else {
                C11152cz.vf vfVar2 = new C11152cz.vf();
                vfVar2.m54757vf(mo33219z());
                vfVar2.m54753t(jMo33190h);
                vfVar2.m54737a(mo33193l());
                m33210vf(this.f32604i, vfVar2);
            }
        }
        mo34011fo();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: fo */
    public void mo34011fo() {
        m33174a(mo33190h() == 0 ? -2 : -1);
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.release();
            this.f32599dt = null;
        }
        C7088k c7088k = this.f32618w;
        int iM28416uh = c7088k == null ? 2 : c7088k.m28416uh();
        boolean z = iM28416uh > 0 && this.f47782ls == iM28416uh;
        if (!C11136po.m54540t(this.f32618w) || z) {
            try {
                this.f32604i.mo51339vf(this.f32618w, this.f32602g, true);
            } catch (Exception e) {
                C8826qa.m41125dt("NativeVideoController", e.getMessage());
            }
        }
        HandlerC8813gn handlerC8813gn = this.f32617vf;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeCallbacksAndMessages(null);
        }
        List<Runnable> list = this.f32621z;
        if (list != null) {
            list.clear();
        }
        m51303m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: if */
    public void m51212if() {
        if (!this.f32610ot.m30263vf(2) || m51235oi()) {
            C11152cz.vf vfVar = new C11152cz.vf();
            if (m51215jr()) {
                this.f47776f = true;
            }
            vfVar.m54738a(this.f47776f);
            vfVar.m54753t(mo33190h());
            this.f32610ot.m30261t(2);
            C7279dt.m30246vf(this.f32604i, vfVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000a, B:8:0x0010, B:10:0x0014, B:16:0x0020, B:17:0x002a, B:38:0x007c, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x009f, B:54:0x00b8, B:56:0x00be, B:58:0x00c6, B:60:0x00d3, B:61:0x00da, B:48:0x00a5, B:50:0x00a9, B:51:0x00af, B:53:0x00b3, B:30:0x004d, B:31:0x005e, B:33:0x0064, B:63:0x00e2, B:65:0x00e6, B:66:0x00e9), top: B:69:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000a, B:8:0x0010, B:10:0x0014, B:16:0x0020, B:17:0x002a, B:38:0x007c, B:41:0x0083, B:43:0x0089, B:45:0x008d, B:47:0x009f, B:54:0x00b8, B:56:0x00be, B:58:0x00c6, B:60:0x00d3, B:61:0x00da, B:48:0x00a5, B:50:0x00a9, B:51:0x00af, B:53:0x00b3, B:30:0x004d, B:31:0x005e, B:33:0x0064, B:63:0x00e2, B:65:0x00e6, B:66:0x00e9), top: B:69:0x0000 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m51296a(int i, int i2) {
        InterfaceC9641mj interfaceC9641mj;
        ViewGroup viewGroup;
        int iRound;
        int iRound2;
        ViewGroup.LayoutParams layoutParams;
        try {
            WeakReference<Context> weakReference = this.f32602g;
            if (weakReference != null && weakReference.get() != null && mo51305p() != null && (interfaceC9641mj = this.f32599dt) != null && (viewGroup = this.f47802yz) != null && viewGroup != null) {
                if (i < 0 && i2 < 0) {
                    i = interfaceC9641mj.getVideoWidth();
                    i2 = this.f32599dt.getVideoHeight();
                }
                int width = this.f47802yz.getWidth();
                int height = this.f47802yz.getHeight();
                if (width > 0 && height > 0 && i2 > 0 && i > 0) {
                    if (i != i2) {
                        if (i > i2) {
                            iRound = (int) Math.round((((double) width) * 1.0d) / ((double) ((i * 1.0f) / i2)));
                            iRound2 = width;
                        } else if (m51175b()) {
                            iRound = 0;
                        } else {
                            iRound2 = (int) Math.round(((double) (height * 1.0f)) / ((double) ((i2 * 1.0f) / i)));
                            iRound = height;
                        }
                        if (iRound <= height || iRound <= 0) {
                            iRound = height;
                        }
                        if (m51168a(i, i2, iRound2, width)) {
                            iRound2 = width;
                        }
                        if (!m51175b()) {
                            m51269vf(i, i2, width, height);
                            return;
                        }
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iRound2, iRound);
                        layoutParams2.addRule(13);
                        Object objMo51305p = mo51305p();
                        if (objMo51305p instanceof TextureView) {
                            ((TextureView) objMo51305p).setLayoutParams(layoutParams2);
                        } else if (objMo51305p instanceof UpieVideoView) {
                            ((UpieVideoView) objMo51305p).setLayoutParams(layoutParams2);
                        } else if (objMo51305p instanceof SurfaceView) {
                            ((SurfaceView) objMo51305p).setLayoutParams(layoutParams2);
                        }
                        if (m51252t(i, i2) && (layoutParams = this.f47802yz.getLayoutParams()) != null) {
                            layoutParams.height = iRound;
                            layoutParams.width = iRound2;
                            this.f47802yz.setLayoutParams(layoutParams);
                            C10498w c10498w = this.f32604i;
                            if (c10498w != null) {
                                c10498w.m51392vf(layoutParams.width, layoutParams.height);
                            }
                        }
                        m51268vf(width, height, iRound2, iRound);
                        return;
                    }
                    iRound = width > height ? height : width;
                    iRound2 = iRound;
                    if (iRound <= height) {
                        iRound = height;
                    }
                    if (m51168a(i, i2, iRound2, width)) {
                    }
                    if (!m51175b()) {
                    }
                }
                return;
            }
            WeakReference<Context> weakReference2 = this.f32602g;
            if (weakReference2 != null) {
                weakReference2.get();
            }
            mo51305p();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51268vf(float f, float f2, float f3, float f4) {
        boolean zM51136fo;
        if (C9390c.m44357a().m52283h()) {
            WeakReference<vf> weakReference = this.f47771bp;
            View view = null;
            vf vfVar = weakReference != null ? weakReference.get() : null;
            if (vfVar instanceof NativeVideoTsView) {
                NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) vfVar;
                zM51136fo = nativeVideoTsView.m51136fo();
                Object parent = nativeVideoTsView.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
            } else {
                zM51136fo = true;
            }
            View view2 = view;
            if (zM51136fo) {
                C10944h.m53426vf().m53468vf(this.f32618w, f, f2, f3, f4, view2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51269vf(int i, int i2, int i3, int i4) {
        Matrix matrix;
        if (i3 == 0 || i4 == 0) {
            return;
        }
        float f = i3;
        float f2 = i;
        float f3 = f / f2;
        float f4 = i4;
        float f5 = i2;
        float f6 = f4 / f5;
        try {
            Object objMo51305p = mo51305p();
            if (objMo51305p instanceof TextureView) {
                matrix = ((TextureView) objMo51305p).getMatrix();
            } else if (objMo51305p instanceof UpieVideoView) {
                matrix = ((UpieVideoView) objMo51305p).getMatrix();
            } else {
                matrix = objMo51305p instanceof SurfaceView ? ((SurfaceView) objMo51305p).getMatrix() : null;
            }
            float fMax = Math.max(f3, f6);
            if (matrix == null) {
                matrix = new Matrix();
            } else {
                matrix.reset();
            }
            matrix.preTranslate((i3 - i) / 2, (i4 - i2) / 2);
            matrix.preScale(f2 / f, f5 / f4);
            matrix.postScale(fMax, fMax, i3 / 2, i4 / 2);
            if (objMo51305p instanceof TextureView) {
                ((TextureView) objMo51305p).setTransform(matrix);
                ((TextureView) objMo51305p).postInvalidate();
                return;
            }
            if (objMo51305p instanceof UpieVideoView) {
                LottieAnimationView lottieAnimationViewM51266vf = m51266vf((View) objMo51305p);
                if (lottieAnimationViewM51266vf != null) {
                    lottieAnimationViewM51266vf.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    return;
                }
                return;
            }
            if (objMo51305p instanceof SurfaceView) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ((SurfaceView) objMo51305p).setAnimationMatrix(matrix);
                }
                ((SurfaceView) objMo51305p).postInvalidate();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private LottieAnimationView m51266vf(View view) {
        LottieAnimationView lottieAnimationViewM51266vf;
        if (view instanceof LottieAnimationView) {
            return (LottieAnimationView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof LottieAnimationView) {
                return (LottieAnimationView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (lottieAnimationViewM51266vf = m51266vf(childAt)) != null) {
                return lottieAnimationViewM51266vf;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jr */
    public boolean m51215jr() {
        return TextUtils.equals(this.f47792s, "splash_ad") || TextUtils.equals(this.f47792s, "cache_splash_ad");
    }

    /* JADX INFO: renamed from: b */
    private boolean m51175b() {
        C7089kn c7089knM28339pd;
        if (!m51215jr()) {
            return false;
        }
        C7088k c7088k = this.f32618w;
        return c7088k == null || (c7089knM28339pd = c7088k.m28339pd()) == null || c7089knM28339pd.m28546vf() != 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m51168a(int i, int i2, int i3, int i4) {
        return (i3 > i4 && !m51252t(i, i2)) || i3 <= 0;
    }

    /* JADX INFO: renamed from: t */
    private boolean m51252t(int i, int i2) {
        return i < i2 && m51233o();
    }

    /* JADX INFO: renamed from: o */
    private boolean m51233o() {
        C7088k c7088k = this.f32618w;
        return c7088k != null && c7088k.m28415ud() == 1 && "draw_ad".equals(this.f47792s) && this.f47802yz != null;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC10317a mo51305p() {
        C10498w c10498w;
        WeakReference<Context> weakReference = this.f32602g;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        if ((this.f32602g.get().getResources().getConfiguration().orientation == 1 || C10582vf.m51642vf(this.f32618w)) && (c10498w = this.f32604i) != null) {
            return c10498w.m51378cz();
        }
        return null;
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34036vf(InterfaceC8550a interfaceC8550a, View view) {
        if (this.f32599dt == null || !m33218yz()) {
            return;
        }
        if (this.f32599dt.isPlaying()) {
            mo34045w();
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.m51375a(true, false);
                this.f32604i.mo51343w();
                return;
            }
            return;
        }
        if (!this.f32599dt.isPaused()) {
            C10498w c10498w2 = this.f32604i;
            if (c10498w2 != null) {
                c10498w2.m51389t(this.f47802yz);
            }
            mo34031vf(this.f32609mj);
            C10498w c10498w3 = this.f32604i;
            if (c10498w3 != null) {
                c10498w3.m51375a(false, false);
                return;
            }
            return;
        }
        m51314w(false);
        C10498w c10498w4 = this.f32604i;
        if (c10498w4 != null) {
            c10498w4.m51375a(false, false);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34034vf(InterfaceC8550a interfaceC8550a, int i) {
        if (this.f32599dt == null) {
            return;
        }
        m51271vf(this.f47797x, m51279w(i));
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
            if (this.f32613qa > 0) {
                this.f47797x = (int) j;
            } else {
                this.f47797x = 0L;
            }
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.mo51335vf(this.f47797x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51164a(long j, long j2) {
        this.f32609mj = j;
        this.f32613qa = j2;
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51336vf(j, j2);
            this.f32604i.mo51324a(C7659vf.m33245vf(j, j2));
        }
        try {
            InterfaceC8551t.vf vfVar = this.f47786n;
            if (vfVar != null) {
                vfVar.mo39435vf(j, j2);
            }
        } catch (Throwable th) {
            C8826qa.m41128t("NativeVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: a */
    public void mo34001a(InterfaceC8550a interfaceC8550a, View view) {
        m51298a(interfaceC8550a, view, false, false);
    }

    /* JADX INFO: renamed from: a */
    public void m51298a(InterfaceC8550a interfaceC8550a, View view, boolean z, boolean z2) {
        if (m33218yz()) {
            m33188g(!this.f32596c);
            if (this.f32602g.get() instanceof Activity) {
                if (this.f32596c) {
                    m51302i(z ? 8 : 0);
                    C10498w c10498w = this.f32604i;
                    if (c10498w != null) {
                        c10498w.mo51338vf(this.f47802yz);
                        this.f32604i.mo51333t(false);
                    }
                } else {
                    m51302i(1);
                    C10498w c10498w2 = this.f32604i;
                    if (c10498w2 != null) {
                        c10498w2.mo51325a(this.f47802yz);
                        this.f32604i.mo51333t(false);
                    }
                }
                WeakReference<InterfaceC8551t.a> weakReference = this.f47790po;
                InterfaceC8551t.a aVar = weakReference != null ? weakReference.get() : null;
                if (aVar != null) {
                    aVar.mo39431vf(this.f32596c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m51302i(int i) {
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
        if (this.f32604i == null) {
            return;
        }
        if (z && !this.f32607l && !m51300e()) {
            this.f32604i.m51375a(!m51304mp(), false);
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
                c10498w.mo51325a(this.f47802yz);
            }
            m51302i(1);
            return;
        }
        mo34030vf(1);
        mo34043vf(true, 3);
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: i */
    public void mo34014i(InterfaceC8550a interfaceC8550a, View view) {
        m51309vf(interfaceC8550a, view, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m51309vf(InterfaceC8550a interfaceC8550a, View view, boolean z) {
        m51260u();
    }

    /* JADX INFO: renamed from: u */
    private void m51260u() {
        if (m33218yz()) {
            m33188g(!this.f32596c);
            if (this.f32602g.get() instanceof Activity) {
                C10498w c10498w = this.f32604i;
                if (c10498w != null) {
                    c10498w.mo51325a(this.f47802yz);
                    this.f32604i.mo51333t(false);
                }
                m51302i(1);
                WeakReference<InterfaceC8551t.a> weakReference = this.f47790po;
                InterfaceC8551t.a aVar = weakReference != null ? weakReference.get() : null;
                if (aVar != null) {
                    aVar.mo39431vf(this.f32596c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m51300e() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        return interfaceC9641mj == null || interfaceC9641mj.isCompleted();
    }

    /* JADX INFO: renamed from: pw */
    public void m51306pw() {
        if (C8816jq.m41020t(C9390c.getContext()) == 0) {
            return;
        }
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo39426vf();
        }
        mo33204t(false);
        if (this.f32599dt != null) {
            this.f32610ot.m30262vf();
            mo33196po();
            this.f47796u = 2;
            this.f47769au = false;
            this.f32599dt.restart();
            m51212if();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: au */
    public void m51173au() {
        C10498w c10498w;
        if (!this.f47783m || (c10498w = this.f32604i) == null || c10498w.mo39425t() == null) {
            return;
        }
        this.f47783m = false;
        this.f32604i.mo39425t().post(new Runnable() { // from class: com.byazt.wp.dt.7
            @Override // java.lang.Runnable
            public void run() {
                if (C10493dt.this.f32597cp == null) {
                    return;
                }
                C10493dt.this.f32597cp.setCid(C10493dt.this.f32618w.mo28171dt());
                C10493dt.this.f32597cp.setWidth(C10493dt.this.f47788oi);
                C10493dt.this.f32597cp.setHeight(C10493dt.this.f47793sh);
                C10493dt.this.f32597cp.setPlayTrackUrls(null);
                C10493dt.this.f32597cp.setLogExtra(C10493dt.this.f32618w.mo28488w_());
                C10493dt.this.f32597cp.setCurrent(0L);
                C10493dt.this.f32597cp.setQuiet(C10493dt.this.mo33206tn());
                C10493dt.this.f32597cp.setCacheParentDir(C10493dt.this.f32597cp.getCacheParentDir());
                C10493dt c10493dt = C10493dt.this;
                c10493dt.mo34044vf(c10493dt.f32597cp);
                C10493dt.this.mo33204t(false);
            }
        });
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo34029vf() {
        if (C8816jq.m41020t(C9390c.getContext()) == 0) {
            return;
        }
        this.f47783m = true;
        if (this.f32599dt == null) {
            mo34011fo();
            m51173au();
        } else {
            mo34011fo();
        }
    }

    /* JADX INFO: renamed from: mp */
    public boolean m51304mp() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        return interfaceC9641mj != null && interfaceC9641mj.isPlaying();
    }

    /* JADX INFO: renamed from: vf */
    private void m51271vf(long j, boolean z) {
        if (this.f32599dt == null) {
            return;
        }
        if (z) {
            m51186dd();
        }
        this.f32599dt.seekTo(j);
    }

    /* JADX INFO: renamed from: w */
    private boolean m51279w(int i) {
        C10498w c10498w = this.f32604i;
        return c10498w != null && c10498w.mo51334t(i);
    }

    /* JADX INFO: renamed from: dd */
    private void m51186dd() {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.mo51328dt(0);
            this.f32604i.mo51341vf(false, false);
            this.f32604i.mo51333t(false);
            this.f32604i.mo51330i();
            this.f32604i.mo51332mj();
        }
    }

    /* JADX INFO: renamed from: com.byazt.wp.dt$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 82, 102})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f47819vf;

        static {
            int[] iArr = new int[C10246lg.vf.values().length];
            f47819vf = iArr;
            try {
                iArr[C10246lg.vf.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47819vf[C10246lg.vf.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47819vf[C10246lg.vf.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.byazt.p749wp.InterfaceC10492a
    /* JADX INFO: renamed from: vf */
    public void mo34041vf(C10246lg.vf vfVar, String str) {
        int i = AnonymousClass2.f47819vf[vfVar.ordinal()];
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
            this.f47768ab = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public boolean m51227mj(int i) {
        C7088k c7088k;
        int iM41020t = C8816jq.m41020t(C9390c.getContext());
        if (iM41020t == 0) {
            mo34045w();
            this.f32608lg = true;
            C10498w c10498w = this.f32604i;
            if (c10498w != null) {
                c10498w.mo51339vf(this.f32618w, this.f32602g, false);
            }
        }
        if (iM41020t != 4 && iM41020t != 0) {
            C10498w c10498w2 = this.f32604i;
            if (c10498w2 != null) {
                c10498w2.mo39426vf();
            }
            mo34045w();
            this.f32608lg = true;
            this.f47768ab = false;
            C10498w c10498w3 = this.f32604i;
            if (c10498w3 != null && (c7088k = this.f32618w) != null) {
                return c10498w3.m51401vf(i, C7104ox.m28719lg(c7088k), this.f47777fj);
            }
        } else if (iM41020t == 4) {
            this.f32608lg = false;
            C10498w c10498w4 = this.f32604i;
            if (c10498w4 != null) {
                c10498w4.m51376c();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m51165a(Context context, int i) {
        if (!m33218yz() || context == null || this.f47772d == i) {
            return;
        }
        this.f47772d = i;
        if (i != 4 && i != 0) {
            this.f47768ab = false;
        }
        if (!this.f47768ab && !mo33182c() && this.f47798xj) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.wp.dt.9
                @Override // java.lang.Runnable
                public void run() {
                    C10493dt.this.m51227mj(2);
                }
            });
        }
        WeakReference<vf> weakReference = this.f47771bp;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f47771bp.get().mo51146vf(this.f47772d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m51250t(Context context, int i) {
        m51165a(context, i);
        if (i == 4) {
            this.f32608lg = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51308vf(Context context, int i) {
        m51165a(context, i);
        if (i == 4) {
            this.f32608lg = false;
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.wp.dt.10
                @Override // java.lang.Runnable
                public void run() {
                    C10493dt.this.mo34047y();
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public void m51301f() {
        if (this.f47789or || !this.f47779if) {
            return;
        }
        this.f47789or = true;
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).registerNetworkMonitor(this.f47800yf);
    }

    /* JADX INFO: renamed from: m */
    public void m51303m() {
        if (this.f47789or) {
            this.f47789or = false;
            try {
                ((InterfaceC9811ju) C9619dt.getService("device_info_new")).removeNetworkMonitor(this.f47800yf);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51313vf(vf vfVar) {
        this.f47771bp = new WeakReference<>(vfVar);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: ot */
    public boolean mo34023ot() {
        return this.f47776f;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public void mo34008dt(boolean z) {
        this.f47776f = z;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: cp */
    public boolean mo34005cp() {
        return this.f47775em;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: i */
    public void mo34015i(boolean z) {
        this.f47779if = z;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33999a(C8196w c8196w) {
        this.f32597cp = c8196w;
    }

    @Override // com.byazt.enb.AbstractC7655vf
    /* JADX INFO: renamed from: po */
    public void mo33196po() {
        if (this.f32602g == null) {
            return;
        }
        this.f32600e = C7279dt.m30242vf();
        InterfaceC8191a interfaceC8191a = this.f32612pw;
        if (interfaceC8191a != null) {
            interfaceC8191a.mo37185a(this.f32600e);
        }
        this.f32610ot.m30261t(1);
        C7279dt.m30250vf(this.f32618w, this.f32604i, this.f32597cp, this.f47776f, this.f32600e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xp */
    public void m51286xp() {
        if (C10554vf.m51549vf(this.f32618w) && !TextUtils.isEmpty(this.f47792s)) {
            boolean zM30263vf = this.f32610ot.m30263vf(1024);
            long jLongValue = this.f32610ot.m30259a(1).longValue();
            if (zM30263vf) {
                return;
            }
            this.f32610ot.m30261t(1024);
            if (this.f47792s.equals(C7555a.AD_TAG_FEED)) {
                C8567dt.m39487vf(this.f32618w, C7555a.AD_TAG_FEED, System.currentTimeMillis() - jLongValue, C7279dt.m30243vf(this.f32604i));
            } else if (this.f47792s.equals("draw_ad")) {
                C8567dt.m39487vf(this.f32618w, "draw_ad", System.currentTimeMillis() - jLongValue, C7279dt.m30243vf(this.f32604i));
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo34030vf(int i) {
        if (C10554vf.m51549vf(this.f32618w)) {
            if (this.f47780jr <= 0) {
                this.f47780jr = System.currentTimeMillis();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f47780jr;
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
                if (this.f47792s.equals(C7555a.AD_TAG_FEED)) {
                    C8567dt.m39488vf(this.f32618w, C7555a.AD_TAG_FEED, jCurrentTimeMillis, jSONObject, C7279dt.m30243vf(this.f32604i));
                } else if (this.f47792s.equals("draw_ad")) {
                    C8567dt.m39488vf(this.f32618w, "draw_ad", jCurrentTimeMillis, jSONObject, C7279dt.m30243vf(this.f32604i));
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

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33998a() {
        if (this.f32599dt != null) {
            mo33204t(false);
            this.f47796u = 2;
            this.f47769au = false;
            this.f32599dt.restart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51270vf(int i, String str) {
        if (C10554vf.m51549vf(this.f32618w)) {
            if (this.f47792s.equals(C7555a.AD_TAG_FEED)) {
                C8567dt.m39485vf(this.f32618w, C7555a.AD_TAG_FEED, i, str, C7279dt.m30243vf(this.f32604i));
            } else if (this.f47792s.equals("draw_ad")) {
                C8567dt.m39485vf(this.f32618w, "draw_ad", i, str, C7279dt.m30243vf(this.f32604i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tc */
    public String m51254tc() {
        C7088k c7088k = this.f32618w;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6968t.m26623t(m51254tc(), 3);
    }
}
