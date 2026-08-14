package com.byazt.p463jn;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.dku.C7522a;
import com.byazt.dku.C7523vf;
import com.byazt.hqs.C8151vf;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7496i;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p364fe.C7762a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8656w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9404mg;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.qrv.C9659t;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.jn.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8540y {
    /* JADX INFO: renamed from: vf */
    public void m39313vf(final boolean z, C9404mg c9404mg, final C7762a c7762a, final AbstractC7546a abstractC7546a) {
        if (c9404mg == null || abstractC7546a == null || c7762a == null) {
            return;
        }
        c9404mg.loadFeedAd(c7762a, new C9659t(null) { // from class: com.byazt.jn.y.1
            @Override // com.byazt.qrv.C9659t
            /* JADX INFO: renamed from: vf */
            public void mo39254vf(int i, String str) {
                abstractC7546a.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9659t
            /* JADX INFO: renamed from: vf */
            public void mo39255vf(List<AbstractC9897fo> list) {
                C8651a.m40000a(MediationConstant.TAG, "PangleNativeAd_onFeedAdLoad_SupportRenderControl:" + c7762a.mo28831z());
                if (list == null || list.isEmpty()) {
                    abstractC7546a.notifyLoadFail(new C7303vf(80001, "load成功但返回广告是空"));
                    return;
                }
                if (c7762a.mo28831z()) {
                    C8540y.this.m39312vf(list, abstractC7546a, z);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<AbstractC9897fo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new vf(it.next(), z, false));
                }
                abstractC7546a.notifyLoadSuccess(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39312vf(List<AbstractC9897fo> list, final AbstractC7546a abstractC7546a, final boolean z) {
        int size = list.size();
        C8651a.m40000a(MediationConstant.TAG, "PangleNativeAd_nativeSupportRenderControl_adNum:".concat(String.valueOf(size)));
        final AtomicInteger atomicInteger = new AtomicInteger();
        final ArrayList arrayList = new ArrayList();
        for (final AbstractC9897fo abstractC9897fo : list) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final int i = size;
            abstractC9897fo.setExpressRenderListener(new C11179t(null) { // from class: com.byazt.jn.y.2
                @Override // com.byazt.p821zr.C11179t
                /* JADX INFO: renamed from: vf */
                public void mo39314vf(View view, float f, float f2, boolean z2) {
                    C8651a.m40000a(MediationConstant.TAG, "PangleNativeAd_nativeSupportRenderControl_onRenderSuccess:" + z2 + " duration:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    arrayList.add(new vf(abstractC9897fo, z, z2));
                    if (atomicInteger.incrementAndGet() != i || abstractC7546a == null) {
                        return;
                    }
                    C8651a.m40000a(MediationConstant.TAG, "PangleNativeAd_nativeSupportRenderControl_notifyAdSuccess!!!!!");
                    abstractC7546a.notifyLoadSuccess(arrayList);
                }
            });
            abstractC9897fo.render();
            size = size;
        }
    }

    /* JADX INFO: renamed from: com.byazt.jn.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: l */
        public int f37673l;

        /* JADX INFO: renamed from: z */
        public AbstractC9897fo f37675z;

        /* JADX INFO: renamed from: y */
        public C11180vf f37674y = new C11180vf(0 == true ? 1 : 0) { // from class: com.byazt.jn.y.vf.2
            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46780vf != null) {
                    vf.this.f46780vf.mo32039vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: a */
            public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46780vf != null) {
                    vf.this.f46780vf.mo32039vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32411vf(AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46780vf != null) {
                    vf.this.f46780vf.mo32038vf();
                }
            }
        };

        /* JADX INFO: renamed from: g */
        public C7523vf f37672g = new C7523vf(0 == true ? 1 : 0) { // from class: com.byazt.jn.y.vf.3
            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: vf */
            public void mo32198vf(AbstractC9897fo abstractC9897fo) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32092vf();
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: vf */
            public void mo32196vf(int i, int i2) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32094vf(new C7303vf(i, "Android MediaPlay Error Code :".concat(String.valueOf(i2))));
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: a */
            public void mo32192a(AbstractC9897fo abstractC9897fo) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32088a();
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: t */
            public void mo32195t(AbstractC9897fo abstractC9897fo) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32091t();
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: dt */
            public void mo32193dt(AbstractC9897fo abstractC9897fo) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32089dt();
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: vf */
            public void mo32197vf(long j, long j2) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32093vf(j, j2);
                }
            }

            @Override // com.byazt.dku.C7523vf
            /* JADX INFO: renamed from: i */
            public void mo32194i(AbstractC9897fo abstractC9897fo) {
                if (vf.this.f46707a != null) {
                    vf.this.f46707a.mo32090i();
                }
            }
        };

        /* JADX INFO: renamed from: fo */
        public C11075t f37671fo = new C11075t(0 == true ? 1 : 0) { // from class: com.byazt.jn.y.vf.4
            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: vf */
            public void mo39213vf() {
                vf.this.f37673l = 0;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27523vf();
                }
            }

            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: vf */
            public void mo39214vf(long j, long j2, String str, String str2) {
                vf.this.f37673l = 2;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27524vf(j, j2, (int) (j != 0 ? j2 / j : 0L), -1, str, str2);
                }
            }

            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: a */
            public void mo39211a(long j, long j2, String str, String str2) {
                vf.this.f37673l = 3;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27525vf(j, j2, str, str2);
                }
            }

            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: t */
            public void mo39212t(long j, long j2, String str, String str2) {
                vf.this.f37673l = 4;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27522a(j, j2, str, str2);
                }
            }

            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: vf */
            public void mo39215vf(long j, String str, String str2) {
                vf.this.f37673l = 5;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27526vf(j, str, str2);
                }
            }

            @Override // com.byazt.zjs.C11075t
            /* JADX INFO: renamed from: vf */
            public void mo39216vf(String str, String str2) {
                vf.this.f37673l = 6;
                if (vf.this.f46771t != null) {
                    vf.this.f46771t.mo27527vf(str, str2);
                }
            }
        };

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDislike() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public vf(AbstractC9897fo abstractC9897fo, boolean z, boolean z2) {
            Map<String, Object> mediaExtraInfo;
            List<AbstractC9902l> imageList;
            this.f37675z = abstractC9897fo;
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
                if (C7253a.m30012vf("5.1.0.0")) {
                    setPermissionsUrl(complianceInfo.getPermissionUrl());
                }
                if (C7253a.m30012vf("5.4.0.3")) {
                    setFunctionDescUrl(complianceInfo.getFunctionDescUrl());
                }
                if (C7253a.m30012vf("6.8.1.6")) {
                    setRegUrl(complianceInfo.getRegUrl());
                }
                setRegNumber(complianceInfo.getRegNumber());
            }
            setSupportRender(z2 ? 1 : 0);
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
                List<AbstractC9902l> imageList2 = abstractC9897fo.getImageList();
                if (imageList2 != null && !imageList2.isEmpty() && imageList2.get(0) != null) {
                    AbstractC9902l abstractC9902l = imageList2.get(0);
                    setImageUrl(abstractC9902l.getImageUrl());
                    setImageHeight(abstractC9902l.getHeight());
                    setImageWidth(abstractC9902l.getWidth());
                }
            } else if (abstractC9897fo.getImageMode() == 4) {
                List<AbstractC9902l> imageList3 = abstractC9897fo.getImageList();
                if (imageList3 != null && imageList3.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC9902l> it = imageList3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getImageUrl());
                    }
                    setImages(arrayList);
                }
            } else {
                AbstractC9902l videoCoverImage = abstractC9897fo.getVideoCoverImage();
                if ((videoCoverImage == null || TextUtils.isEmpty(videoCoverImage.getImageUrl())) && (imageList = abstractC9897fo.getImageList()) != null && !imageList.isEmpty() && imageList.get(0) != null) {
                    videoCoverImage = imageList.get(0);
                }
                if (videoCoverImage != null) {
                    setImageUrl(videoCoverImage.getImageUrl());
                    setImageHeight(videoCoverImage.getHeight());
                    setImageWidth(videoCoverImage.getWidth());
                }
            }
            if (z && (mediaExtraInfo = abstractC9897fo.getMediaExtraInfo()) != null) {
                double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                C8651a.m40009vf("TTMediationSDK_ECMP", "pangle native 返回的 cpm价格：".concat(String.valueOf(dM30002vf)));
                setCpm(dM30002vf <= 0.0d ? 0.0d : dM30002vf);
            }
            this.f37675z.setVideoAdListener(this.f37672g);
            this.f37675z.setDownloadListener(this.f37671fo);
            new HashMap();
            putExtraMsg(MediationConstant.EXTRA_ADID, Long.valueOf(getAdId()));
            putExtraMsg("c_id", Long.valueOf(getCreativeId()));
            putExtraMsg("duration", Double.valueOf(this.f37675z.getVideoDuration()));
            Map<String, Object> mediaExtraInfo2 = this.f37675z.getMediaExtraInfo();
            if (mediaExtraInfo2 != null) {
                putExtraMsg(mediaExtraInfo2);
                putExtraMsg("log_extra", mediaExtraInfo2.toString());
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9897fo abstractC9897fo = this.f37675z;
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

        /* JADX INFO: renamed from: vf */
        private void m39345vf(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                abstractC9897fo.setDownloadListener(this.f37671fo);
                try {
                    this.f37675z.setVideoRewardListener(new C7522a(null) { // from class: com.byazt.jn.y.vf.1
                        @Override // com.byazt.dku.C7522a
                        /* JADX INFO: renamed from: vf */
                        public void mo32191vf(int i) {
                            if (vf.this.f46739i != null) {
                                vf.this.f46739i.mo32057vf(i);
                            }
                        }
                    });
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                this.f37675z.registerViewForInteraction(viewGroup, list, list2, list3, list4, view, this.f37674y);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void registerView(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            super.registerView(viewGroup, list, list2, list3, list4, view);
            m39345vf(viewGroup, list, list2, list3, list4, view);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setAdInteractionListener(C11074a c11074a) {
            this.f37675z.setAdInteractionListener(c11074a);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
            FrameLayout frameLayout;
            AbstractC9897fo abstractC9897fo;
            View adView;
            AbstractC9897fo abstractC9897fo2;
            View viewFindViewById;
            super.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, list4);
            m39345vf(viewGroup, null, list, list2, list3, null);
            AbstractC9897fo abstractC9897fo3 = this.f37675z;
            if (abstractC9897fo3 != null && abstractC9897fo3.getAdLogo() != null && c7494fo != null && (viewFindViewById = viewGroup.findViewById(c7494fo.f31795l)) != null) {
                viewFindViewById.setVisibility(0);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageBitmap(this.f37675z.getAdLogo());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = C8656w.m40040a(viewGroup.getContext(), 38.0f);
                    layoutParams.height = C8656w.m40040a(viewGroup.getContext(), 38.0f);
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (viewFindViewById instanceof ImageView) {
                    ((ImageView) viewFindViewById).setImageBitmap(this.f37675z.getAdLogo());
                }
            }
            if ((isUseCustomVideo() && (abstractC9897fo2 = this.f37675z) != null && abstractC9897fo2.getCustomVideo() != null && !TextUtils.isEmpty(this.f37675z.getCustomVideo().getVideoUrl())) || c7494fo == null || (frameLayout = (FrameLayout) viewGroup.findViewById(c7494fo.f31796mj)) == null || (abstractC9897fo = this.f37675z) == null || (adView = abstractC9897fo.getAdView()) == null) {
                return;
            }
            removeSelfFromParent(adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView, -1, -1);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoWidth() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdViewWidth();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoHeight() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdViewHeight();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public View getVideoView() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdView();
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getVideoUrl() {
            AbstractC9897fo abstractC9897fo;
            if (!isUseCustomVideo() || (abstractC9897fo = this.f37675z) == null || abstractC9897fo.getCustomVideo() == null) {
                return null;
            }
            return this.f37675z.getCustomVideo().getVideoUrl();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Bitmap getAdLogo() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAdLogo();
            }
            return super.getAdLogo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public double getVideoDuration() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getVideoDuration();
            }
            return super.getVideoDuration();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9902l getVideoCoverImage() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getVideoCoverImage();
            }
            return super.getVideoCoverImage();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getAppCommentNum() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return abstractC9897fo.getAppCommentNum();
            }
            return super.getAppCommentNum();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setActivityForDownloadApp(Activity activity) {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                abstractC9897fo.setActivityForDownloadApp(activity);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                abstractC9897fo.setVideoAdListener(null);
                this.f37675z.destroy();
                this.f37675z = null;
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37675z == null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return C7253a.m30000t(abstractC9897fo.getMediaExtraInfo());
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void pauseAppDownload() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo == null || abstractC9897fo.getDownloadStatusController() == null || this.f37673l != 2) {
                return;
            }
            this.f37675z.getDownloadStatusController().changeDownloadStatus();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void resumeAppDownload() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo == null || abstractC9897fo.getDownloadStatusController() == null || this.f37673l != 3) {
                return;
            }
            this.f37675z.getDownloadStatusController().changeDownloadStatus();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void cancelDownload() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo == null || abstractC9897fo.getDownloadStatusController() == null) {
                return;
            }
            this.f37675z.getDownloadStatusController().cancelDownload();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getDownloadStatus() {
            return this.f37673l;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return C7253a.m30003vf(abstractC9897fo.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9897fo abstractC9897fo = this.f37675z;
            if (abstractC9897fo != null) {
                return C7253a.m29995a(abstractC9897fo.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
            if (this.f37675z != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native:  activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37675z.setDislikeCallback(activity, c8151vf);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37675z != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37675z.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            if (this.f37675z == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle native : getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.f37675z.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37675z == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle native : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.f37675z.getDislikeDialog(dialog, numArr);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            if (this.f37675z == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle native : getDislikeInfo");
            return this.f37675z.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            if (this.f37675z != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle native : uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.f37675z.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public C7496i getGMNativeCustomVideoReporter() {
            if (isUseCustomVideo()) {
                return new C7496i() { // from class: com.byazt.jn.y.vf.5
                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32063vf(long j) {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoPause(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: a */
                    public void mo32059a(long j) {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoContinue(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32061vf() {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoFinish();
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: t */
                    public void mo32060t(long j) {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoBreak(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: a */
                    public void mo32058a() {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoAutoStart();
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32062vf(int i, int i2) {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoStartError(i, i2);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32064vf(long j, int i, int i2) {
                        if (vf.this.f37675z == null || vf.this.f37675z.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37675z.getCustomVideo().reportVideoError(j, i, i2);
                    }
                };
            }
            return null;
        }
    }
}
