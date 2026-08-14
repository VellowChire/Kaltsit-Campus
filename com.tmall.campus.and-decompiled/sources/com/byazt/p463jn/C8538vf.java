package com.byazt.p463jn;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.hqs.C8151vf;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7301i;
import com.byazt.p291bw.C7303vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p364fe.C7762a;
import com.byazt.p392gn.InterfaceC8011vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p559ob.C9274vf;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.p730vw.C10375vf;
import com.byazt.p821zr.C11180vf;
import com.byazt.qrv.C9659t;
import com.byazt.qrv.C9661w;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 16})
public class C8538vf extends AbstractC8530a {

    /* JADX INFO: renamed from: a */
    public C10105a f37605a;

    /* JADX INFO: renamed from: t */
    public C9885a f37606t;

    public C8538vf(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        this.f37605a = c10105a;
        this.f37606t = c9885a;
        if (c10105a == null) {
            notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
            return;
        }
        if (map != null) {
            Object obj = map.get("tt_ad_sub_type");
            if (obj != null && ((Integer) obj).intValue() == 4) {
                Object obj2 = map.get("tt_ad_origin_type");
                if (obj2 != null) {
                    int iIntValue = ((Integer) obj2).intValue();
                    if (iIntValue == 1) {
                        m39253vf(context.getApplicationContext());
                        return;
                    } else if (iIntValue == 2) {
                        m39251a(context.getApplicationContext());
                        return;
                    } else {
                        notifyLoadFail(new C7303vf(80001, "originType is mismatch"));
                        return;
                    }
                }
                return;
            }
            new t().loadAd(context.getApplicationContext());
        }
    }

    public String getAdNetWorkName() {
        return MediationConstant.ADN_PANGLE;
    }

    /* JADX INFO: renamed from: vf */
    private void m39253vf(final Context context) {
        C9404mg pluginCSJLoader = getPluginCSJLoader(context);
        if (pluginCSJLoader == null) {
            return;
        }
        C7762a.vf vfVarM34119a = C7253a.m30005vf(this.f37605a, this.f37606t.m47764l(), this.f37606t.m47773qa(), this.f37606t.m47753cz(), this.f37606t.m47772pw(), false).m34135vf(this.f37605a.mo49179cp()).m34119a(this.f37605a.mo49210p());
        float fMo49197ju = this.f37605a.mo49197ju();
        float fMo49191h = this.f37605a.mo49191h();
        boolean zM30011vf = C7253a.m30011vf(this.f37605a);
        C8651a.m40000a(MediationConstant.TAG, "pangle banner native express autoHeight:" + zM30011vf + " width:" + fMo49197ju + "  height:" + fMo49191h);
        if (fMo49191h > 0.0f && !zM30011vf) {
            vfVarM34119a.m34134vf(fMo49197ju).m34118a(fMo49191h);
        } else {
            vfVarM34119a.m34134vf(fMo49197ju).m34118a(0.0f);
        }
        pluginCSJLoader.loadNativeExpressAd(vfVarM34119a.m34141vf(), new C9661w(null) { // from class: com.byazt.jn.vf.1
            @Override // com.byazt.qrv.C9661w
            /* JADX INFO: renamed from: vf */
            public void mo39118vf(int i, String str) {
                C8538vf.this.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9661w
            /* JADX INFO: renamed from: vf */
            public void mo39119vf(List<AbstractC9899h> list) {
                if (list == null || list.size() == 0) {
                    C8538vf.this.notifyLoadFail(new C7303vf(80001, "load list is null or empty"));
                    return;
                }
                for (AbstractC9899h abstractC9899h : list) {
                    if (abstractC9899h != null) {
                        C8538vf.this.new a(context, abstractC9899h).render();
                        return;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m39251a(final Context context) {
        C9404mg pluginCSJLoader = getPluginCSJLoader(context);
        if (pluginCSJLoader == null) {
            return;
        }
        C7762a.vf vfVarM30005vf = C7253a.m30005vf(this.f37605a, this.f37606t.m47764l(), this.f37606t.m47773qa(), this.f37606t.m47753cz(), this.f37606t.m47772pw(), false);
        vfVarM30005vf.m34135vf(this.f37605a.mo49179cp()).m34119a(this.f37605a.mo49210p());
        pluginCSJLoader.loadFeedAd(vfVarM30005vf.m34141vf(), new C9659t(null) { // from class: com.byazt.jn.vf.2
            @Override // com.byazt.qrv.C9659t
            /* JADX INFO: renamed from: vf */
            public void mo39254vf(int i, String str) {
                C8538vf.this.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9659t
            /* JADX INFO: renamed from: vf */
            public void mo39255vf(List<AbstractC9897fo> list) {
                if (list == null || list.isEmpty()) {
                    C8538vf.this.notifyLoadFail(new C7303vf(80001, "load list is null or empty"));
                    return;
                }
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(C8538vf.this.new vf(context, list.get(0)));
                C8538vf.this.notifyLoadSuccess(arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.jn.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public class a extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public boolean f37611fo;

        /* JADX INFO: renamed from: l */
        public final C10373a f37613l;

        /* JADX INFO: renamed from: y */
        public AbstractC9899h f37614y;

        /* JADX INFO: renamed from: z */
        public volatile boolean f37615z = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8011vf m39260vf() {
            return (InterfaceC8011vf) this.f46752mj;
        }

        public a(Context context, AbstractC9899h abstractC9899h) {
            Map<String, Object> mediaExtraInfo;
            Function function = null;
            C10373a c10373a = new C10373a(function) { // from class: com.byazt.jn.vf.a.3
                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37174vf(View view, int i) {
                    if (a.this.f46752mj instanceof InterfaceC8011vf) {
                        a.this.m39260vf().mo31577vf(view);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: a */
                public void mo37172a(View view, int i) {
                    if (a.this.f46752mj instanceof InterfaceC8011vf) {
                        a.this.m39260vf().mo31565a(view);
                    }
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37175vf(View view, String str, int i) {
                    C8538vf.this.notifyLoadFail(new C7303vf(i, str));
                }

                @Override // com.byazt.p730vw.C10373a
                /* JADX INFO: renamed from: vf */
                public void mo37173vf(View view, float f, float f2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(a.this);
                    C8538vf.this.notifyLoadSuccess(arrayList);
                }
            };
            this.f37613l = c10373a;
            this.f37614y = abstractC9899h;
            setImageMode(abstractC9899h.getImageMode());
            setInteractionType(this.f37614y.getInteractionType());
            setExpressAd(true);
            this.f37614y.setExpressInteractionListener(c10373a);
            if (context instanceof Activity) {
                this.f37614y.setDislikeCallback((Activity) context, new C8151vf(function) { // from class: com.byazt.jn.vf.a.1
                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: a */
                    public void mo31607a() {
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31608vf() {
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31585vf(int i, String str, boolean z) {
                        if (a.this.f37611fo) {
                            return;
                        }
                        a.this.f37611fo = true;
                        if (a.this.f46752mj instanceof InterfaceC8011vf) {
                            C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                            a.this.m39260vf().mo31574vf();
                        }
                    }
                });
            }
            if (!C8538vf.this.f37606t.mo47786vf() || (mediaExtraInfo = this.f37614y.getMediaExtraInfo()) == null) {
                return;
            }
            double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
            C8651a.m40009vf("TTMediationSDK_ECMP", "banner混存 pangle 模板native 返回的 cpm价格：".concat(String.valueOf(dM30002vf)));
            setCpm(dM30002vf <= 0.0d ? 0.0d : dM30002vf);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h == null || (mediaExtraInfo = abstractC9899h.getMediaExtraInfo()) == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "getMediaExtraInfo ".concat(String.valueOf(mediaExtraInfo)));
            setMediaExtraInfo(mediaExtraInfo);
            return super.getMediaExtraInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void render() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                abstractC9899h.render();
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public View getAdView() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return abstractC9899h.getExpressAdView();
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return C7253a.m30000t(abstractC9899h.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            this.f37615z = true;
            C8653i.m40024t(new Runnable() { // from class: com.byazt.jn.vf.a.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9899h abstractC9899h = a.this.f37614y;
                    if (abstractC9899h != null) {
                        abstractC9899h.destroy();
                    }
                }
            });
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37615z;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return C7253a.m30003vf(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return C7253a.m29995a(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, final C8151vf c8151vf) {
            if (this.f37614y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner-native express:  activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37614y.setDislikeCallback(activity, new C8151vf(null) { // from class: com.byazt.jn.vf.a.4
                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31608vf() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31608vf();
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31585vf(int i, String str, boolean z) {
                        if (a.this.f37611fo) {
                            return;
                        }
                        a.this.f37611fo = true;
                        C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31585vf(i, str, z);
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: a */
                    public void mo31607a() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31607a();
                        }
                    }
                });
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37614y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner-native express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37614y.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return abstractC9899h.getDislikeDialog(activity);
            }
            return super.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                return abstractC9899h.getDislikeInfo();
            }
            return super.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                abstractC9899h.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDownloadListener(C11075t c11075t) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner express: setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(c11075t)));
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                abstractC9899h.setDownloadListener(c11075t);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setVideoAdListener(C10374t c10374t) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner express: setVideoAdListener pluginExpressVideoAdListener = ".concat(String.valueOf(c10374t)));
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                abstractC9899h.setVideoAdListener(c10374t);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner express: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(c11074a)));
            AbstractC9899h abstractC9899h = this.f37614y;
            if (abstractC9899h != null) {
                abstractC9899h.setAdInteractionListener(c11074a);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.jn.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, 303})
    public class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public AbstractC9897fo f37637fo;

        /* JADX INFO: renamed from: l */
        public boolean f37640l;

        /* JADX INFO: renamed from: z */
        public Context f37642z;

        /* JADX INFO: renamed from: ju */
        public volatile boolean f37639ju = false;

        /* JADX INFO: renamed from: y */
        public C11180vf f37641y = new C11180vf(0 == true ? 1 : 0) { // from class: com.byazt.jn.vf.vf.3
            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46752mj instanceof InterfaceC8011vf) {
                    vf.this.m39277vf().mo31577vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: a */
            public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46752mj instanceof InterfaceC8011vf) {
                    vf.this.m39277vf().mo31577vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32411vf(AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46752mj instanceof InterfaceC8011vf) {
                    vf.this.m39277vf().mo31565a(null);
                }
            }
        };

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDislike() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public vf(Context context, AbstractC9897fo abstractC9897fo) {
            Map<String, Object> mediaExtraInfo;
            this.f37637fo = abstractC9897fo;
            this.f37642z = context;
            AbstractC9905t complianceInfo = abstractC9897fo.getComplianceInfo();
            if (complianceInfo != null) {
                setAppName(complianceInfo.getAppName());
                setAuthorName(complianceInfo.getDeveloperName());
                setPrivacyAgreement(complianceInfo.getPrivacyUrl());
                setVersionName(complianceInfo.getAppVersion());
                HashMap map = new HashMap();
                Map<String, String> permissionsMap = complianceInfo.getPermissionsMap();
                if (permissionsMap != null && permissionsMap.size() > 0) {
                    map.putAll(permissionsMap);
                }
                setPermissionsMap(map);
                if (C7253a.m30012vf("5.4.0.3")) {
                    setFunctionDescUrl(complianceInfo.getFunctionDescUrl());
                }
                if (C7253a.m30012vf("6.8.1.6")) {
                    setRegUrl(complianceInfo.getRegUrl());
                }
                setRegNumber(complianceInfo.getRegNumber());
            }
            setTitle(abstractC9897fo.getTitle());
            setAdDescription(abstractC9897fo.getDescription());
            setActionText(abstractC9897fo.getButtonText());
            setIconUrl(abstractC9897fo.getIcon() != null ? abstractC9897fo.getIcon().getImageUrl() : null);
            setImageMode(abstractC9897fo.getImageMode());
            setInteractionType(abstractC9897fo.getInteractionType());
            setSource(abstractC9897fo.getSource());
            setRating(abstractC9897fo.getAppScore());
            setIsAppDownload(abstractC9897fo.getInteractionType() == 4);
            setExpressAd(false);
            if (abstractC9897fo.getImageMode() == 16 || abstractC9897fo.getImageMode() == 3 || abstractC9897fo.getImageMode() == 2 || abstractC9897fo.getImageMode() == 131) {
                if (abstractC9897fo.getImageList() != null && !abstractC9897fo.getImageList().isEmpty() && abstractC9897fo.getImageList().get(0) != null) {
                    AbstractC9902l abstractC9902l = abstractC9897fo.getImageList().get(0);
                    setImageUrl(abstractC9902l.getImageUrl());
                    setImageHeight(abstractC9902l.getHeight());
                    setImageWidth(abstractC9902l.getWidth());
                }
            } else if (abstractC9897fo.getImageMode() == 4 && abstractC9897fo.getImageList() != null && abstractC9897fo.getImageList().size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<AbstractC9902l> it = abstractC9897fo.getImageList().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getImageUrl());
                }
                setImages(arrayList);
            }
            setImageMode(abstractC9897fo.getImageMode());
            if (!C8538vf.this.f37606t.mo47786vf() || (mediaExtraInfo = abstractC9897fo.getMediaExtraInfo()) == null) {
                return;
            }
            double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
            C8651a.m40009vf("TTMediationSDK_ECMP", "pangle native 返回的 cpm价格：".concat(String.valueOf(dM30002vf)));
            setCpm(dM30002vf <= 0.0d ? 0.0d : dM30002vf);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo == null || (mediaExtraInfo = abstractC9897fo.getMediaExtraInfo()) == null) {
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
        public void registerViewForInteraction(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
            FrameLayout frameLayout;
            AbstractC9897fo abstractC9897fo;
            View adView;
            View viewFindViewById;
            super.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, list4);
            AbstractC9897fo abstractC9897fo2 = this.f37637fo;
            if (abstractC9897fo2 != null) {
                abstractC9897fo2.registerViewForInteraction(viewGroup, (List<View>) null, list, list2, list3, (View) null, this.f37641y);
                this.f37637fo.setDislikeCallback(activity, new C8151vf(null) { // from class: com.byazt.jn.vf.vf.1
                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: a */
                    public void mo31607a() {
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31608vf() {
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31585vf(int i, String str, boolean z) {
                        if (vf.this.f37640l) {
                            return;
                        }
                        vf.this.f37640l = true;
                        if (vf.this.f46752mj instanceof InterfaceC8011vf) {
                            C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                            vf.this.m39277vf().mo31574vf();
                        }
                    }
                });
            }
            AbstractC9897fo abstractC9897fo3 = this.f37637fo;
            if (abstractC9897fo3 != null && abstractC9897fo3.getAdLogo() != null && c7494fo != null && (viewFindViewById = viewGroup.findViewById(c7494fo.f31795l)) != null) {
                viewFindViewById.setVisibility(0);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(this.f37642z);
                    imageView.setImageBitmap(this.f37637fo.getAdLogo());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = C7301i.m30560t(this.f37642z, 38.0f);
                    layoutParams.height = C7301i.m30560t(this.f37642z, 38.0f);
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (viewFindViewById instanceof ImageView) {
                    ((ImageView) viewFindViewById).setImageBitmap(this.f37637fo.getAdLogo());
                }
            }
            if (c7494fo == null || (frameLayout = (FrameLayout) viewGroup.findViewById(c7494fo.f31796mj)) == null || (abstractC9897fo = this.f37637fo) == null || (adView = abstractC9897fo.getAdView()) == null) {
                return;
            }
            removeSelfFromParent(adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView, -1, -1);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoWidth() {
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdViewWidth();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoHeight() {
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdViewHeight();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            this.f37639ju = true;
            C8653i.m40024t(new Runnable() { // from class: com.byazt.jn.vf.vf.2
                @Override // java.lang.Runnable
                public void run() {
                    if (vf.this.f37637fo != null) {
                        vf.this.f37637fo.setVideoAdListener(null);
                        vf.this.f37637fo.setAdInteractionListener(null);
                        vf.this.f37637fo.destroy();
                    }
                }
            });
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37639ju;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                return C7253a.m30000t(abstractC9897fo.getMediaExtraInfo());
            }
            return "";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8011vf m39277vf() {
            return (InterfaceC8011vf) this.f46752mj;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                return C7253a.m30003vf(abstractC9897fo.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                return C7253a.m29995a(abstractC9897fo.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, final C8151vf c8151vf) {
            if (this.f37637fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner native:  activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37637fo.setDislikeCallback(activity, new C8151vf(null) { // from class: com.byazt.jn.vf.vf.4
                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31608vf() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31608vf();
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31585vf(int i, String str, boolean z) {
                        if (vf.this.f37640l) {
                            return;
                        }
                        vf.this.f37640l = true;
                        C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31585vf(i, str, z);
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: a */
                    public void mo31607a() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31607a();
                        }
                    }
                });
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37637fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner native:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37637fo.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            if (this.f37637fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle banner native: getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.f37637fo.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37637fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle banner native : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.f37637fo.getDislikeDialog(dialog, numArr);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            if (this.f37637fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle banner native : getDislikeInfo");
            return this.f37637fo.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner native: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                abstractC9897fo.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner native: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(c11074a)));
            AbstractC9897fo abstractC9897fo = this.f37637fo;
            if (abstractC9897fo != null) {
                abstractC9897fo.setAdInteractionListener(c11074a);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.jn.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public class t extends AbstractC10288t {

        /* JADX INFO: renamed from: g */
        public SoftReference<FrameLayout> f37623g;

        /* JADX INFO: renamed from: ju */
        public boolean f37625ju;

        /* JADX INFO: renamed from: l */
        public boolean f37626l;

        /* JADX INFO: renamed from: y */
        public AbstractC9899h f37628y;

        /* JADX INFO: renamed from: fo */
        public final Object f37622fo = new Object();

        /* JADX INFO: renamed from: h */
        public volatile boolean f37624h = false;

        /* JADX INFO: renamed from: lg */
        public final C10373a f37627lg = new C10373a(null) { // from class: com.byazt.jn.vf.t.4
            @Override // com.byazt.p730vw.C10373a
            /* JADX INFO: renamed from: vf */
            public void mo37174vf(View view, int i) {
                if (t.this.f46752mj instanceof InterfaceC8011vf) {
                    t.this.m39268vf().mo31577vf(view);
                }
            }

            @Override // com.byazt.p730vw.C10373a
            /* JADX INFO: renamed from: a */
            public void mo37172a(View view, int i) {
                if (t.this.f46752mj instanceof InterfaceC8011vf) {
                    t.this.m39268vf().mo31565a(view);
                }
            }

            @Override // com.byazt.p730vw.C10373a
            /* JADX INFO: renamed from: vf */
            public void mo37175vf(View view, String str, int i) {
                t.this.f37625ju = false;
                C8651a.m40003dt("TTMediationSDK_banner", C8652dt.m40011a(C8538vf.this.f37606t.mo47746a(), C8538vf.this.f37606t.m47764l()) + "TTBannerView onRenderFail -> code=" + i + ",msg=" + str);
            }

            @Override // com.byazt.p730vw.C10373a
            /* JADX INFO: renamed from: vf */
            public void mo37173vf(View view, float f, float f2) {
                C8651a.m40003dt("TTMediationSDK_banner", C8652dt.m40011a(C8538vf.this.f37606t.mo47746a(), C8538vf.this.f37606t.m47764l()) + "TTBannerView onRenderSuccess 渲染成功！！mBannerViewRef = " + t.this.f37623g);
                SoftReference<FrameLayout> softReference = t.this.f37623g;
                if (softReference != null) {
                    FrameLayout frameLayout = softReference.get();
                    if (frameLayout != null) {
                        C7301i.m30562vf(view);
                        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
                    }
                    t.this.f37625ju = true;
                }
            }
        };

        public t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public InterfaceC8011vf m39268vf() {
            return (InterfaceC8011vf) this.f46752mj;
        }

        public void loadAd(final Context context) {
            C9404mg pluginCSJLoader = C8538vf.this.getPluginCSJLoader(context);
            if (pluginCSJLoader == null) {
                return;
            }
            C7762a.vf vfVarM30005vf = C7253a.m30005vf(C8538vf.this.f37605a, C8538vf.this.f37606t.m47764l(), C8538vf.this.f37606t.m47773qa(), C8538vf.this.f37606t.m47753cz(), C8538vf.this.f37606t.m47772pw(), false);
            float fMo49197ju = C8538vf.this.f37605a.mo49197ju();
            vfVarM30005vf.m34134vf(fMo49197ju).m34118a(C8538vf.this.f37605a.mo49191h());
            pluginCSJLoader.loadBannerExpressAd(vfVarM30005vf.m34141vf(), new C9661w(null) { // from class: com.byazt.jn.vf.t.1
                @Override // com.byazt.qrv.C9661w
                /* JADX INFO: renamed from: vf */
                public void mo39118vf(int i, String str) {
                    C8538vf.this.notifyLoadFail(new C7303vf(i, str));
                }

                @Override // com.byazt.qrv.C9661w
                /* JADX INFO: renamed from: vf */
                public void mo39119vf(List<AbstractC9899h> list) {
                    Map<String, Object> mediaExtraInfo;
                    if (list == null || list.size() == 0 || context == null) {
                        C8538vf.this.notifyLoadFail(new C7303vf(80001, "load list is null or empty"));
                        return;
                    }
                    t.this.f37628y = list.get(0);
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        t.this.f37628y.setDislikeCallback((Activity) context2, new C8151vf(null) { // from class: com.byazt.jn.vf.t.1.1
                            @Override // com.byazt.hqs.C8151vf
                            /* JADX INFO: renamed from: a */
                            public void mo31607a() {
                            }

                            @Override // com.byazt.hqs.C8151vf
                            /* JADX INFO: renamed from: vf */
                            public void mo31608vf() {
                            }

                            @Override // com.byazt.hqs.C8151vf
                            /* JADX INFO: renamed from: vf */
                            public void mo31585vf(int i, String str, boolean z) {
                                if (t.this.f37626l) {
                                    return;
                                }
                                t.this.f37626l = true;
                                if (t.this.f46752mj instanceof InterfaceC8011vf) {
                                    C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                                    t.this.m39268vf().mo31574vf();
                                }
                            }
                        });
                    }
                    t.this.setExpressAd(true);
                    t tVar = t.this;
                    tVar.setInteractionType(tVar.f37628y.getInteractionType());
                    t tVar2 = t.this;
                    tVar2.setImageMode(tVar2.f37628y.getImageMode());
                    if (C8538vf.this.f37606t.mo47786vf() && (mediaExtraInfo = t.this.f37628y.getMediaExtraInfo()) != null) {
                        double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                        C8651a.m40009vf("TTMediationSDK_ECMP", C8652dt.m40011a(C8538vf.this.f37606t.mo47746a(), C8538vf.this.f37606t.m47764l()) + "pangle banner 返回的 cpm价格：" + dM30002vf);
                        t tVar3 = t.this;
                        if (dM30002vf <= 0.0d) {
                            dM30002vf = 0.0d;
                        }
                        tVar3.setCpm(dM30002vf);
                    }
                    t tVar4 = t.this;
                    tVar4.f37628y.setExpressInteractionListener(tVar4.f37627lg);
                    t.this.f37623g = new SoftReference<>(new FrameLayout(context));
                    t.this.f37628y.render();
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(t.this);
                    C8538vf.this.notifyLoadSuccess(arrayList);
                }
            });
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h == null || (mediaExtraInfo = abstractC9899h.getMediaExtraInfo()) == null) {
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
        public long getCreativeId() {
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h != null) {
                return C7253a.m30003vf(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h != null) {
                return C7253a.m29995a(abstractC9899h.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h != null) {
                return C7253a.m30000t(abstractC9899h.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public synchronized View getAdView() {
            SoftReference<FrameLayout> softReference = this.f37623g;
            if (softReference == null) {
                return null;
            }
            FrameLayout frameLayout = softReference.get();
            synchronized (this.f37622fo) {
                if (frameLayout == null) {
                    try {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        long j = 2000 + jUptimeMillis;
                        while (!this.f37625ju && jUptimeMillis < j) {
                            this.f37622fo.wait(j - jUptimeMillis);
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                    } catch (InterruptedException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
            return frameLayout;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            this.f37624h = true;
            C8653i.m40024t(new Runnable() { // from class: com.byazt.jn.vf.t.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9899h abstractC9899h = t.this.f37628y;
                    if (abstractC9899h != null) {
                        abstractC9899h.setExpressInteractionListener((C10375vf) null);
                        t.this.f37628y.destroy();
                    }
                }
            });
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37624h;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, final C8151vf c8151vf) {
            if (this.f37628y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner : activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37628y.setDislikeCallback(activity, new C8151vf(null) { // from class: com.byazt.jn.vf.t.3
                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31608vf() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31608vf();
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: vf */
                    public void mo31585vf(int i, String str, boolean z) {
                        if (t.this.f37626l) {
                            return;
                        }
                        t.this.f37626l = true;
                        C9274vf.m43829vf(C8538vf.this.f37606t.mo47746a());
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31585vf(i, str, z);
                        }
                    }

                    @Override // com.byazt.hqs.C8151vf
                    /* JADX INFO: renamed from: a */
                    public void mo31607a() {
                        C8151vf c8151vf2 = c8151vf;
                        if (c8151vf2 != null) {
                            c8151vf2.mo31607a();
                        }
                    }
                });
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37628y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37628y.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            if (this.f37628y == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle banner : getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.f37628y.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            if (this.f37628y == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle banner : getDislikeInfo");
            return this.f37628y.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner : uploadDislikeEvent event = ".concat(String.valueOf(str)));
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h != null) {
                abstractC9899h.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            C8651a.m40000a(MediationConstant.TAG, "pangle banner : setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(c11074a)));
            AbstractC9899h abstractC9899h = this.f37628y;
            if (abstractC9899h != null) {
                abstractC9899h.setAdInteractionListener(c11074a);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setSlideIntervalTime(int i) {
            if (this.f37628y != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle banner : setSlideIntervalTime  intervalTime = ".concat(String.valueOf(i)));
                this.f37628y.setSlideIntervalTime(i);
            }
        }
    }
}
