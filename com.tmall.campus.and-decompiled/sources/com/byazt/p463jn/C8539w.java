package com.byazt.p463jn;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p364fe.C7762a;
import com.byazt.p392gn.InterfaceC8007a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.qrv.C9656dt;
import com.byazt.ygc.C10905vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jn.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 80})
public class C8539w extends AbstractC8530a {
    public static final String TAG = "PangleFullVideoAdapter";

    public C8539w(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        if (c10105a == null) {
            notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
        } else {
            new vf().loadAd(context.getApplicationContext(), c10105a, c9885a, this);
        }
    }

    /* JADX INFO: renamed from: com.byazt.jn.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, 480})
    public class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public AbstractC9909z f37648fo;

        /* JADX INFO: renamed from: h */
        public AbstractC7546a f37650h;

        /* JADX INFO: renamed from: ju */
        public C9885a f37651ju;

        /* JADX INFO: renamed from: l */
        public boolean f37652l;

        /* JADX INFO: renamed from: lg */
        public C10105a f37653lg;

        /* JADX INFO: renamed from: y */
        public C9656dt f37654y = new C9656dt(null) { // from class: com.byazt.jn.w.vf.1
            @Override // com.byazt.qrv.C9656dt
            /* JADX INFO: renamed from: vf */
            public void mo39309vf(int i, String str) {
                vf.this.f37655z = false;
                vf.this.f37650h.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9656dt
            /* JADX INFO: renamed from: vf */
            public void mo39310vf(AbstractC9909z abstractC9909z) {
                if (abstractC9909z == null) {
                    vf.this.f37650h.notifyLoadFail(new C7303vf(80001, "请求成功，但无广告可用"));
                    return;
                }
                vf.this.f37648fo = abstractC9909z;
                vf.this.setExpressAd(true);
                vf vfVar = vf.this;
                vfVar.setInteractionType(vfVar.f37648fo.getInteractionType());
                Map<String, Object> mediaExtraInfo = vf.this.f37648fo.getMediaExtraInfo();
                C8651a.m40003dt(MediationConstant.TAG, "PangleFullVideoLoader WaterfallPangleFullVideoLoader extraInfo :".concat(String.valueOf(mediaExtraInfo)));
                if (vf.this.f37651ju.mo47786vf() && mediaExtraInfo != null) {
                    double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                    C8651a.m40009vf("TTMediationSDK_ECMP", C8652dt.m40011a(vf.this.f37651ju.mo47746a(), vf.this.f37651ju.m47764l()) + "pangle 全屏 返回的 cpm价格：" + dM30002vf);
                    vf vfVar2 = vf.this;
                    if (dM30002vf <= 0.0d) {
                        dM30002vf = 0.0d;
                    }
                    vfVar2.setCpm(dM30002vf);
                }
                if (mediaExtraInfo != null) {
                    vf.this.putExtraMsg(mediaExtraInfo);
                    Object obj = mediaExtraInfo.get("materialMetaIsFromPreload");
                    if (obj instanceof Boolean) {
                        vf.this.f37652l = ((Boolean) obj).booleanValue();
                        C8651a.m40009vf(MediationConstant.TAG, "pangle 全屏 返回的adnPreload：" + vf.this.f37652l);
                    }
                }
                Function function = null;
                vf.this.f37648fo.setDownloadListener(new C11075t(function) { // from class: com.byazt.jn.w.vf.1.1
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
                vf.this.f37648fo.setFullScreenVideoAdInteractionListener(new C10905vf(function) { // from class: com.byazt.jn.w.vf.1.2
                    @Override // com.byazt.ygc.C10905vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32158vf(Bundle bundle) {
                        if (vf.this.f46752mj instanceof InterfaceC8007a) {
                            vf.this.m39301vf().mo31534vf();
                        }
                    }

                    @Override // com.byazt.ygc.C10905vf
                    /* JADX INFO: renamed from: vf */
                    public void mo32157vf() {
                        if (vf.this.f46752mj instanceof InterfaceC8007a) {
                            vf.this.m39301vf().mo31530g_();
                        }
                    }

                    @Override // com.byazt.ygc.C10905vf
                    /* JADX INFO: renamed from: a */
                    public void mo32154a() {
                        if (vf.this.f46752mj instanceof InterfaceC8007a) {
                            vf.this.m39301vf().mo31531h_();
                        }
                    }

                    @Override // com.byazt.ygc.C10905vf
                    /* JADX INFO: renamed from: t */
                    public void mo32156t() {
                        if (vf.this.f46752mj instanceof InterfaceC8007a) {
                            vf.this.m39301vf().mo31529dt();
                        }
                    }

                    @Override // com.byazt.ygc.C10905vf
                    /* JADX INFO: renamed from: dt */
                    public void mo32155dt() {
                        if (vf.this.f46752mj instanceof InterfaceC8007a) {
                            vf.this.m39301vf().mo31537w();
                        }
                    }
                });
                vf.this.f37655z = true;
                vf.this.f37650h.notifyLoadSuccess(vf.this);
            }

            @Override // com.byazt.qrv.C9656dt
            /* JADX INFO: renamed from: vf */
            public void mo39308vf() {
                C8651a.m40009vf("TMe", "pangle full cached");
            }

            @Override // com.byazt.qrv.C9656dt
            /* JADX INFO: renamed from: a */
            public void mo39307a(AbstractC9909z abstractC9909z) {
                C8651a.m40009vf("TMe", "pangle full cached 2");
                vf.this.f37655z = true;
                vf.this.f37650h.notifyVideoCache(vf.this, (C7303vf) null);
            }
        };

        /* JADX INFO: renamed from: z */
        public boolean f37655z;

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean adnHasAdVideoCachedApi() {
            return true;
        }

        public vf() {
        }

        public void loadAd(Context context, C10105a c10105a, C9885a c9885a, AbstractC7546a abstractC7546a) {
            this.f37651ju = c9885a;
            this.f37650h = abstractC7546a;
            this.f37653lg = c10105a;
            C9404mg pluginCSJLoader = C8539w.this.getPluginCSJLoader(context);
            if (pluginCSJLoader == null) {
                return;
            }
            C7762a.vf vfVarM30004vf = C7253a.m30004vf(this.f37653lg, this.f37651ju, false);
            vfVarM30004vf.m34135vf(1080).m34119a(1920).m34122dt(this.f37653lg.mo49190gn());
            pluginCSJLoader.loadFullScreenVideoAd(vfVarM30004vf.m34141vf(), this.f37654y);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void showAd(Activity activity, Object obj, String str) {
            C8651a.m40003dt(MediationConstant.TAG, "PangleFullVideoLoader WaterfallPangleFullVideoLoader showAd ritScenes:" + obj + "  ritScenesContent: " + str + "  mTTFullScreenVideoAd:" + this.f37648fo + "  activity:" + activity);
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                if (obj != null) {
                    abstractC9909z.showFullScreenVideoAd(activity, obj, str);
                } else {
                    abstractC9909z.showFullScreenVideoAd(activity);
                }
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z == null || (mediaExtraInfo = abstractC9909z.getMediaExtraInfo()) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("coupon", mediaExtraInfo.get("coupon"));
            map.put("live_room", mediaExtraInfo.get("live_room"));
            map.put(InnoMain.INNO_KEY_PRODUCT, mediaExtraInfo.get(InnoMain.INNO_KEY_PRODUCT));
            setMediaExtraInfo(map);
            return super.getMediaExtraInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Integer isReadyStatus() {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null && abstractC9909z.getExpirationTimestamp() > System.currentTimeMillis()) {
                return 2;
            }
            return 3;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean isAdnPreload() {
            return this.f37652l;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                abstractC9909z.setFullScreenVideoAdInteractionListener(null);
                this.f37648fo.setDownloadListener(null);
                this.f37648fo.setAdInteractionListener(null);
                this.f37648fo = null;
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37648fo == null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8007a m39301vf() {
            return (InterfaceC8007a) this.f46752mj;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                return C7253a.m30003vf(abstractC9909z.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                return C7253a.m29995a(abstractC9909z.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                return C7253a.m30000t(abstractC9909z.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            AbstractC9909z abstractC9909z = this.f37648fo;
            if (abstractC9909z != null) {
                abstractC9909z.setAdInteractionListener(c11074a);
            }
        }
    }
}
