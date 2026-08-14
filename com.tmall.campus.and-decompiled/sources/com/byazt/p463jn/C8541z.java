package com.byazt.p463jn;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.dif.C7518t;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p420hs.C8155a;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p507lq.InterfaceC8849vf;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p746wm.C10474vf;
import com.byazt.qrv.C9658mj;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jn.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8541z extends AbstractC8530a {
    public static final String TAG = "PgRewardVideoAdapter";
    public static final String VERSION_4400 = "4.4.0.0";

    /* JADX INFO: renamed from: a */
    public C10105a f37681a;

    /* JADX INFO: renamed from: t */
    public C9885a f37682t;

    public C8541z(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        this.f37681a = c10105a;
        this.f37682t = c9885a;
        if (c10105a == null) {
            notifyLoadFailBecauseGMAdSlotIsNull();
        } else {
            new vf(map).m39378vf(context != null ? context.getApplicationContext() : C8155a.getContext());
        }
    }

    public void notifyLoadFailBecauseGMAdSlotIsNull() {
        notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
    }

    /* JADX INFO: renamed from: com.byazt.jn.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public AbstractC9903lg f37683fo;

        /* JADX INFO: renamed from: l */
        public Map<String, Object> f37685l;

        /* JADX INFO: renamed from: y */
        public C9658mj f37686y = new AnonymousClass1(null);

        /* JADX INFO: renamed from: z */
        public boolean f37687z;

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean adnHasAdVideoCachedApi() {
            return true;
        }

        public vf(Map<String, Object> map) {
            this.f37685l = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8849vf m39375vf() {
            return (InterfaceC8849vf) this.f46752mj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m39378vf(Context context) {
            String str;
            C9404mg pluginCSJLoader = C8541z.this.getPluginCSJLoader(context);
            if (pluginCSJLoader == null) {
                return;
            }
            Map<String, Object> mapMo49233xj = C8541z.this.f37681a.mo49233xj();
            if (mapMo49233xj != null) {
                Object obj = mapMo49233xj.get(MediationConstant.ADN_PANGLE);
                if (obj instanceof String) {
                    str = (String) obj;
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                }
            }
            C7762a.vf vfVarM30005vf = C7253a.m30005vf(C8541z.this.f37681a, C8541z.this.f37682t.m47764l(), C8541z.this.f37682t.m47773qa(), C8541z.this.f37682t.m47753cz(), C8541z.this.f37682t.m47772pw(), false);
            vfVarM30005vf.m34143w(C8541z.this.f37681a.mo49202mg()).m34128i(str).m34125fo(C8541z.this.f37681a.mo49232ww()).m34144y(C8541z.this.f37681a.mo49220td()).m34135vf(1080).m34119a(1920).m34122dt(C8541z.this.f37681a.mo49190gn());
            pluginCSJLoader.loadRewardVideoAd(vfVarM30005vf.m34141vf(), this.f37686y);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                abstractC9903lg.setDownloadListener(null);
                this.f37683fo.setRewardAdInteractionListener(null);
                this.f37683fo.setAdInteractionListener(null);
                this.f37683fo = null;
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37683fo == null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean isAdnPreload() {
            return this.f37687z;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                return C7253a.m30000t(abstractC9903lg.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getAdLifecycleId() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg instanceof C7518t) {
                return ((C7518t) abstractC9903lg).getLifecycleId();
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Integer isReadyStatus() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null && abstractC9903lg.getExpirationTimestamp() > System.currentTimeMillis()) {
                return 2;
            }
            return 3;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void showAd(Activity activity, Object obj, String str) {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                if (obj != null) {
                    abstractC9903lg.showRewardVideoAd(activity, obj, str);
                } else {
                    abstractC9903lg.showRewardVideoAd(activity);
                }
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                setMediaExtraInfo(abstractC9903lg.getMediaExtraInfo());
            }
            return super.getMediaExtraInfo();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public boolean m39354a() {
            return !"0.0".equals(C8541z.this.getSdkVersion(MediationConstant.ADN_PANGLE)) && C8541z.VERSION_4400.compareTo(C8541z.this.getSdkVersion(MediationConstant.ADN_PANGLE)) > 0;
        }

        /* JADX INFO: renamed from: com.byazt.jn.z$vf$1, reason: invalid class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 76, 1464})
        public class AnonymousClass1 extends C9658mj {
            public AnonymousClass1(Function function) {
                super(function);
            }

            @Override // com.byazt.qrv.C9658mj
            /* JADX INFO: renamed from: vf */
            public void mo36139vf(int i, String str) {
                C8651a.m40003dt(MediationConstant.TAG, "pangle_reward_onError code:" + i + "  message:" + str);
                C8541z.this.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9658mj
            /* JADX INFO: renamed from: vf */
            public void mo36140vf(AbstractC9903lg abstractC9903lg) {
                C8651a.m40003dt(MediationConstant.TAG, "pangle_reward_onRewardVideoAdLoad");
                if (abstractC9903lg != null) {
                    vf.this.f37683fo = abstractC9903lg;
                    vf.this.setExpressAd(true);
                    vf vfVar = vf.this;
                    vfVar.setInteractionType(vfVar.f37683fo.getInteractionType());
                    Map<String, Object> mediaExtraInfo = vf.this.f37683fo.getMediaExtraInfo();
                    C8651a.m40003dt(MediationConstant.TAG, "PangleRewardLoader WaterfallPangleRewardLoader extraInfo :".concat(String.valueOf(mediaExtraInfo)));
                    if (C8541z.this.f37682t.mo47786vf() && mediaExtraInfo != null) {
                        double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                        C8651a.m40009vf("TTMediationSDK_ECMP", C8652dt.m40011a(C8541z.this.f37682t.mo47746a(), C8541z.this.f37682t.m47764l()) + "pangle reward 返回的 cpm价格：" + dM30002vf);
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
                            vf.this.f37687z = ((Boolean) obj).booleanValue();
                            C8651a.m40009vf(MediationConstant.TAG, "pangle 激励 返回的adnPreload：" + vf.this.f37687z);
                        }
                    }
                    Function function = null;
                    vf.this.f37683fo.setDownloadListener(new C11075t(function) { // from class: com.byazt.jn.z.vf.1.1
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
                    vf.this.f37683fo.setRewardAdInteractionListener(new C10474vf(function) { // from class: com.byazt.jn.z.vf.1.2
                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32172vf(Bundle bundle) {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onAdShow");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31507vf();
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32171vf() {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onAdVideoBarClick");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31505i_();
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: a */
                        public void mo32167a() {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onAdClose");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31506j_();
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: t */
                        public void mo32170t() {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onVideoComplete");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31503dt();
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: dt */
                        public void mo32168dt() {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onVideoError");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31504i();
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        @Deprecated
                        /* JADX INFO: renamed from: vf */
                        public void mo32174vf(final boolean z, final int i, final String str, final int i2, final String str2) {
                            if (vf.this.m39354a()) {
                                C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onRewardVerify-------------2");
                                if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                    vf.this.m39375vf().mo31511vf(new InterfaceC8368vf() { // from class: com.byazt.jn.z.vf.1.2.1
                                        @Override // com.byazt.p438ik.InterfaceC8368vf
                                        /* JADX INFO: renamed from: vf */
                                        public boolean mo31518vf() {
                                            return z;
                                        }

                                        @Override // com.byazt.p438ik.InterfaceC8368vf
                                        /* JADX INFO: renamed from: a */
                                        public float mo31515a() {
                                            int i3 = i;
                                            if (i3 >= 0) {
                                                return i3;
                                            }
                                            if (C8541z.this.f37681a != null) {
                                                return C8541z.this.f37681a.mo49220td();
                                            }
                                            return 0.0f;
                                        }

                                        @Override // com.byazt.p438ik.InterfaceC8368vf
                                        /* JADX INFO: renamed from: t */
                                        public String mo31517t() {
                                            if (TextUtils.isEmpty(str)) {
                                                if (C8541z.this.f37681a != null) {
                                                    return C8541z.this.f37681a.mo49232ww();
                                                }
                                                return "";
                                            }
                                            return str;
                                        }

                                        @Override // com.byazt.p438ik.InterfaceC8368vf
                                        /* JADX INFO: renamed from: dt */
                                        public Map<String, Object> mo31516dt() {
                                            HashMap map = new HashMap();
                                            map.put("errorCode", Integer.valueOf(i2));
                                            map.put(MediationConstant.KEY_ERROR_MSG, str2);
                                            return map;
                                        }
                                    });
                                }
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32173vf(final boolean z, final int i, final Bundle bundle) {
                            if (vf.this.m39354a()) {
                                return;
                            }
                            C8651a.m40003dt("GROMORE_SS_REWARD_VERIFY", "csj-onRewardArrived =".concat(String.valueOf(z)));
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31511vf(new InterfaceC8368vf() { // from class: com.byazt.jn.z.vf.1.2.2
                                    @Override // com.byazt.p438ik.InterfaceC8368vf
                                    /* JADX INFO: renamed from: vf */
                                    public boolean mo31518vf() {
                                        return z;
                                    }

                                    @Override // com.byazt.p438ik.InterfaceC8368vf
                                    /* JADX INFO: renamed from: a */
                                    public float mo31515a() {
                                        float f = bundle != null ? r0.getInt("reward_extra_key_reward_amount") : 0.0f;
                                        if (f >= 0.0f) {
                                            return f;
                                        }
                                        if (C8541z.this.f37681a != null) {
                                            return C8541z.this.f37681a.mo49220td();
                                        }
                                        return 0.0f;
                                    }

                                    @Override // com.byazt.p438ik.InterfaceC8368vf
                                    /* JADX INFO: renamed from: t */
                                    public String mo31517t() {
                                        Bundle bundle2 = bundle;
                                        String string = bundle2 != null ? bundle2.getString("reward_extra_key_reward_name") : "";
                                        return !TextUtils.isEmpty(string) ? string : C8541z.this.f37681a != null ? C8541z.this.f37681a.mo49232ww() : "";
                                    }

                                    @Override // com.byazt.p438ik.InterfaceC8368vf
                                    /* JADX INFO: renamed from: dt */
                                    public Map<String, Object> mo31516dt() {
                                        HashMap map = new HashMap();
                                        map.put(MediationConstant.KEY_EXTRA_INFO, bundle);
                                        map.put(MediationConstant.KEY_REWARD_TYPE, Integer.valueOf(i));
                                        return map;
                                    }
                                });
                            }
                        }

                        @Override // com.byazt.p746wm.C10474vf
                        /* JADX INFO: renamed from: i */
                        public void mo32169i() {
                            C8651a.m40003dt(MediationConstant.TAG, "pangle_reward:onSkippedVideo");
                            if (vf.this.f46752mj instanceof InterfaceC8849vf) {
                                vf.this.m39375vf().mo31514w();
                            }
                        }
                    });
                    vf vfVar3 = vf.this;
                    C8541z.this.notifyLoadSuccess(vfVar3);
                    return;
                }
                C8541z.this.notifyLoadFail(new C7303vf("请求成功，但无广告可用"));
            }

            @Override // com.byazt.qrv.C9658mj
            /* JADX INFO: renamed from: vf */
            public void mo36138vf() {
                C8651a.m40003dt(MediationConstant.TAG, "pangle_reward_onRewardVideoCached");
            }

            @Override // com.byazt.qrv.C9658mj
            /* JADX INFO: renamed from: a */
            public void mo36137a(AbstractC9903lg abstractC9903lg) {
                C8651a.m40003dt(MediationConstant.TAG, "pangle_reward_onRewardVideoCached 2");
                vf vfVar = vf.this;
                C8541z.this.notifyVideoCache(vfVar, (C7303vf) null);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                return C7253a.m30003vf(abstractC9903lg.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                return C7253a.m29995a(abstractC9903lg.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            C8651a.m40003dt(MediationConstant.TAG, "PangleRewardLoader WaterfallPangleRewardLoader setAdInteractionListener pluginTTAdInteractionListener:" + c11074a + "  mTTRewardVideoAd: " + this.f37683fo);
            AbstractC9903lg abstractC9903lg = this.f37683fo;
            if (abstractC9903lg != null) {
                abstractC9903lg.setAdInteractionListener(c11074a);
            }
        }
    }
}
