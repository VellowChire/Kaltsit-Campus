package com.byazt.p463jn;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p364fe.C7762a;
import com.byazt.p392gn.InterfaceC8009i;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p649se.AbstractC9906vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.qrv.C9660vf;
import com.byazt.szf.C10078a;
import com.byazt.szf.C10079vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jn.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8535l extends AbstractC8530a {
    public static final String VERSION_00 = "0.0";

    /* JADX INFO: renamed from: a */
    public int f37583a;

    public C8535l(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
        this.f37583a = 3000;
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        if (c10105a == null) {
            notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
        } else {
            new vf(map).m39206vf(context != null ? context.getApplicationContext() : C8155a.getContext(), c10105a, c9885a, this);
        }
    }

    /* JADX INFO: renamed from: com.byazt.jn.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, 846})
    public class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public Map<String, Object> f37584fo;

        /* JADX INFO: renamed from: g */
        public AbstractC9895a f37585g;

        /* JADX INFO: renamed from: ju */
        public C10105a f37586ju;

        /* JADX INFO: renamed from: l */
        public AbstractC7546a f37587l;

        /* JADX INFO: renamed from: z */
        public C9885a f37589z;

        public vf(Map<String, Object> map) {
            this.f37584fo = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8009i m39200vf() {
            return (InterfaceC8009i) this.f46752mj;
        }

        /* JADX INFO: renamed from: vf */
        public void m39206vf(Context context, C10105a c10105a, C9885a c9885a, AbstractC7546a abstractC7546a) {
            this.f37589z = c9885a;
            this.f37587l = abstractC7546a;
            this.f37586ju = c10105a;
            C9404mg pluginCSJLoader = C8535l.this.getPluginCSJLoader(context);
            if (pluginCSJLoader == null) {
                return;
            }
            Map<String, Object> map = this.f37584fo;
            if (map == null) {
                C8535l.this.f37583a = 3000;
            } else {
                C8535l.this.f37583a = map.get("ad_load_timeout") != null ? ((Integer) this.f37584fo.get("ad_load_timeout")).intValue() : 3000;
            }
            C7762a.vf vfVarM30004vf = C7253a.m30004vf(this.f37586ju, this.f37589z, false);
            vfVarM30004vf.m34135vf(this.f37586ju.mo49179cp()).m34119a(this.f37586ju.mo49210p()).m34134vf(this.f37586ju.mo49197ju()).m34118a(this.f37586ju.mo49191h());
            m39202vf(pluginCSJLoader, vfVarM30004vf.m34141vf());
        }

        /* JADX INFO: renamed from: vf */
        private void m39202vf(C9404mg c9404mg, C7762a c7762a) {
            C9660vf c9660vf = new C9660vf(null) { // from class: com.byazt.jn.l.vf.1
                @Override // com.byazt.qrv.C9660vf
                /* JADX INFO: renamed from: vf */
                public void mo39208vf(AbstractC9895a abstractC9895a) {
                    C8651a.m40003dt(MediationConstant.TAG, "new api onSplashLoadSuccess 111");
                    if (abstractC9895a == null) {
                        vf.this.f37587l.notifyLoadFail(new C7303vf(80001, "渲染成功但广告是空"));
                        return;
                    }
                    vf.this.f37585g = abstractC9895a;
                    vf.this.setExpressAd(true);
                    vf vfVar = vf.this;
                    vfVar.setInteractionType(vfVar.f37585g.getInteractionType());
                    Map<String, Object> mediaExtraInfo = vf.this.f37585g.getMediaExtraInfo();
                    C8651a.m40003dt(MediationConstant.TAG, "PangleSplashLoader WaterfallPangleSplashLoader extraInfo :".concat(String.valueOf(mediaExtraInfo)));
                    if (mediaExtraInfo != null) {
                        vf.this.putExtraMsg(mediaExtraInfo);
                    }
                    if (vf.this.f37589z.mo47786vf() && mediaExtraInfo != null) {
                        double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                        C8651a.m40009vf("TTMediationSDK_ECMP", C8652dt.m40011a(vf.this.f37589z.mo47746a(), vf.this.f37589z.m47764l()) + "pangle Splash 返回的 cpm价格：" + dM30002vf);
                        vf vfVar2 = vf.this;
                        if (dM30002vf <= 0.0d) {
                            dM30002vf = 0.0d;
                        }
                        vfVar2.setCpm(dM30002vf);
                    }
                    Function function = null;
                    vf.this.f37585g.setDownloadListener(new C11075t(function) { // from class: com.byazt.jn.l.vf.1.1
                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: vf */
                        public void mo39213vf() {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27523vf();
                            }
                        }

                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: vf */
                        public void mo39214vf(long j, long j2, String str, String str2) {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27524vf(j, j2, (int) (j != 0 ? j2 / j : 0L), -1, str, str2);
                            }
                        }

                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: a */
                        public void mo39211a(long j, long j2, String str, String str2) {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27525vf(j, j2, str, str2);
                            }
                        }

                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: t */
                        public void mo39212t(long j, long j2, String str, String str2) {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27522a(j, j2, str, str2);
                            }
                        }

                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: vf */
                        public void mo39215vf(long j, String str, String str2) {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27526vf(j, str, str2);
                            }
                        }

                        @Override // com.byazt.zjs.C11075t
                        /* JADX INFO: renamed from: vf */
                        public void mo39216vf(String str, String str2) {
                            if (vf.this.f46771t != null) {
                                vf.this.f46771t.mo27527vf(str, str2);
                            }
                        }
                    });
                    vf.this.f37585g.setSplashAdListener(new C10079vf(function) { // from class: com.byazt.jn.l.vf.1.2
                        @Override // com.byazt.szf.C10079vf
                        /* JADX INFO: renamed from: vf */
                        public void mo39218vf(AbstractC9895a abstractC9895a2) {
                            C8651a.m40003dt(MediationConstant.TAG, "new api onSplashAdShow");
                            if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf().mo27515i();
                            }
                        }

                        @Override // com.byazt.szf.C10079vf
                        /* JADX INFO: renamed from: a */
                        public void mo39217a(AbstractC9895a abstractC9895a2) {
                            C8651a.m40003dt(MediationConstant.TAG, "new api onSplashAdClick");
                            if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf().mo27514dt();
                            }
                        }

                        @Override // com.byazt.szf.C10079vf
                        /* JADX INFO: renamed from: vf */
                        public void mo39219vf(AbstractC9895a abstractC9895a2, int i) {
                            C8651a.m40003dt(MediationConstant.TAG, "new api onSplashAdClose closeType = ".concat(String.valueOf(i)));
                            if (i == 1 || i == 3) {
                                if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                    vf.this.m39200vf().mo27516vf(i);
                                }
                            } else if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf().mo27513a(i);
                            }
                        }
                    });
                    vf.this.f37585g.setSplashCardListener(new C10078a(function) { // from class: com.byazt.jn.l.vf.1.3
                        @Override // com.byazt.szf.C10078a
                        /* JADX INFO: renamed from: vf */
                        public void mo39222vf(AbstractC9895a abstractC9895a2) {
                            if (abstractC9895a2 != null) {
                                C8651a.m40003dt(MediationConstant.TAG, "new api onSplashCardReadyToShow csjSplashAd.getSplashCardView()" + abstractC9895a2.getSplashCardView());
                            }
                            if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf();
                            }
                            if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf().mo31486vf();
                            }
                        }

                        @Override // com.byazt.szf.C10078a
                        /* JADX INFO: renamed from: vf */
                        public void mo39221vf() {
                            C8651a.m40003dt(MediationConstant.TAG, "new api onSplashCardClick");
                            try {
                                if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                    vf.this.m39200vf().mo31483l_();
                                }
                            } catch (Throwable th) {
                                C8826qa.m41139vf(th);
                            }
                        }

                        @Override // com.byazt.szf.C10078a
                        /* JADX INFO: renamed from: a */
                        public void mo39220a() {
                            C8651a.m40003dt(MediationConstant.TAG, "new api onSplashCardClose");
                            if (vf.this.f46752mj instanceof InterfaceC8009i) {
                                vf.this.m39200vf().mo31482k_();
                            }
                        }
                    });
                    vf.this.f37587l.notifyLoadSuccess(vf.this);
                }

                @Override // com.byazt.qrv.C9660vf
                @MainThread
                /* JADX INFO: renamed from: vf */
                public void mo39210vf(AbstractC9906vf abstractC9906vf) {
                    C8651a.m40003dt(MediationConstant.TAG, "new api onSplashLoadFail");
                    if (abstractC9906vf != null) {
                        vf.this.f37587l.notifyLoadFail(new C7303vf(abstractC9906vf.getCode(), abstractC9906vf.getMsg()));
                    } else {
                        vf.this.f37587l.notifyLoadFail(new C7303vf(80001, "csjAdError is null"));
                    }
                }

                @Override // com.byazt.qrv.C9660vf
                @MainThread
                /* JADX INFO: renamed from: a */
                public void mo39207a(AbstractC9895a abstractC9895a) {
                    C8651a.m40003dt(MediationConstant.TAG, "new api onSplashRenderSuccess");
                }

                @Override // com.byazt.qrv.C9660vf
                @MainThread
                /* JADX INFO: renamed from: vf */
                public void mo39209vf(AbstractC9895a abstractC9895a, AbstractC9906vf abstractC9906vf) {
                    C8651a.m40003dt(MediationConstant.TAG, "new api onSplashRenderFail");
                    if (abstractC9906vf != null) {
                        vf.this.f37587l.notifyLoadFail(new C7303vf(abstractC9906vf.getCode(), abstractC9906vf.getMsg()));
                    } else {
                        vf.this.f37587l.notifyLoadFail(new C7303vf(80001, "csjAdError is null"));
                    }
                }
            };
            if (c9404mg != null) {
                c9404mg.loadSplashAd(c7762a, c9660vf, C8535l.this.f37583a);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void showSplashAd(ViewGroup viewGroup) {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a == null || viewGroup == null) {
                return;
            }
            abstractC9895a.showSplashView(viewGroup);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void showSplashCardView(ViewGroup viewGroup, Activity activity) {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                abstractC9895a.showSplashCardView(viewGroup, activity);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void hideSkipBtn() {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                abstractC9895a.hideSkipButton();
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null && (mediaExtraInfo = abstractC9895a.getMediaExtraInfo()) != null) {
                HashMap map = new HashMap();
                map.put("coupon", mediaExtraInfo.get("coupon"));
                map.put("live_room", mediaExtraInfo.get("live_room"));
                map.put(InnoMain.INNO_KEY_PRODUCT, mediaExtraInfo.get(InnoMain.INNO_KEY_PRODUCT));
                setMediaExtraInfo(map);
            }
            return super.getMediaExtraInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                abstractC9895a.setSplashAdListener(null);
                this.f37585g.setDownloadListener(null);
                this.f37585g.setSplashCardListener(null);
                this.f37585g = null;
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37585g == null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                return C7253a.m30003vf(abstractC9895a.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                return C7253a.m29995a(abstractC9895a.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                return C7253a.m30000t(abstractC9895a.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                abstractC9895a.setAdInteractionListener(c11074a);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void hideSkipButton() {
            C8651a.m40003dt(MediationConstant.TAG, "PangleSplashLoader hideSkipButton   WaterfallPangleSplashLoader  mCSJSplashAd:" + this.f37585g);
            AbstractC9895a abstractC9895a = this.f37585g;
            if (abstractC9895a != null) {
                abstractC9895a.hideSkipButton();
            }
        }
    }
}
