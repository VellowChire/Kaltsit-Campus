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
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p821zr.C11180vf;
import com.byazt.qrv.C9655a;
import com.byazt.swg.C10068vf;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.jn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 15})
public class C8537t {
    /* JADX INFO: renamed from: vf */
    public void m39223vf(final boolean z, C9404mg c9404mg, C7762a c7762a, final AbstractC7546a abstractC7546a) {
        if (c9404mg == null || abstractC7546a == null) {
            return;
        }
        c9404mg.loadDrawFeedAd(c7762a, new C9655a(null) { // from class: com.byazt.jn.t.1
            @Override // com.byazt.qrv.C9655a
            /* JADX INFO: renamed from: vf */
            public void mo39224vf(int i, String str) {
                abstractC7546a.notifyLoadFail(new C7303vf(i, str));
            }

            @Override // com.byazt.qrv.C9655a
            /* JADX INFO: renamed from: vf */
            public void mo39225vf(List<AbstractC9898g> list) {
                if (list == null || list.isEmpty()) {
                    abstractC7546a.notifyLoadFail(new C7303vf(80001, "load成功但返回广告是空"));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<AbstractC9898g> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new vf(it.next(), z));
                }
                abstractC7546a.notifyLoadSuccess(arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.jn.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 76, 77})
    public static class vf extends AbstractC10288t {

        /* JADX INFO: renamed from: fo */
        public AbstractC9898g f37597fo;

        /* JADX INFO: renamed from: z */
        public int f37600z;

        /* JADX INFO: renamed from: y */
        public C11180vf f37599y = new C11180vf(0 == true ? 1 : 0) { // from class: com.byazt.jn.t.vf.3
            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46782w != null) {
                    vf.this.f46782w.mo33336vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: a */
            public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46782w != null) {
                    vf.this.f46782w.mo33336vf(view);
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32411vf(AbstractC9901ju abstractC9901ju) {
                if (vf.this.f46782w != null) {
                    vf.this.f46782w.mo33334vf();
                }
            }
        };

        /* JADX INFO: renamed from: g */
        public C7523vf f37598g = new C7523vf(0 == true ? 1 : 0) { // from class: com.byazt.jn.t.vf.4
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

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDislike() {
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public vf(AbstractC9898g abstractC9898g, boolean z) {
            Map<String, Object> mediaExtraInfo;
            this.f37597fo = abstractC9898g;
            AbstractC9905t complianceInfo = abstractC9898g.getComplianceInfo();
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
            setTitle(abstractC9898g.getTitle());
            setAdDescription(abstractC9898g.getDescription());
            setActionText(abstractC9898g.getButtonText());
            setIconUrl(abstractC9898g.getIcon() != null ? abstractC9898g.getIcon().getImageUrl() : null);
            setImageMode(abstractC9898g.getImageMode());
            setInteractionType(abstractC9898g.getInteractionType());
            setSource(abstractC9898g.getSource());
            setRating(abstractC9898g.getAppScore());
            setIsAppDownload(abstractC9898g.getInteractionType() == 4);
            setExpressAd(false);
            if (abstractC9898g.getImageMode() == 16 || abstractC9898g.getImageMode() == 3 || abstractC9898g.getImageMode() == 2 || abstractC9898g.getImageMode() == 131) {
                if (abstractC9898g.getImageList() != null && !abstractC9898g.getImageList().isEmpty() && abstractC9898g.getImageList().get(0) != null) {
                    AbstractC9902l abstractC9902l = abstractC9898g.getImageList().get(0);
                    setImageUrl(abstractC9902l.getImageUrl());
                    setImageHeight(abstractC9902l.getHeight());
                    setImageWidth(abstractC9902l.getWidth());
                }
            } else if (abstractC9898g.getImageMode() == 4) {
                if (abstractC9898g.getImageList() != null && abstractC9898g.getImageList().size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC9902l> it = abstractC9898g.getImageList().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getImageUrl());
                    }
                    setImages(arrayList);
                }
            } else {
                AbstractC9902l videoCoverImage = abstractC9898g.getVideoCoverImage();
                if (videoCoverImage == null && abstractC9898g.getImageList() != null && !abstractC9898g.getImageList().isEmpty() && abstractC9898g.getImageList().get(0) != null) {
                    videoCoverImage = abstractC9898g.getImageList().get(0);
                }
                if (videoCoverImage != null) {
                    setImageUrl(videoCoverImage.getImageUrl());
                    setImageHeight(videoCoverImage.getHeight());
                    setImageWidth(videoCoverImage.getWidth());
                }
            }
            if (z && (mediaExtraInfo = abstractC9898g.getMediaExtraInfo()) != null) {
                double dM30002vf = C7253a.m30002vf(mediaExtraInfo.get(C5255e.a.f18114h));
                C8651a.m40009vf("TTMediationSDK_ECMP", "pangle draw 返回的 cpm价格：".concat(String.valueOf(dM30002vf)));
                setCpm(dM30002vf <= 0.0d ? 0.0d : dM30002vf);
            }
            this.f37597fo.setVideoAdListener(this.f37598g);
            putExtraMsg(MediationConstant.EXTRA_ADID, Long.valueOf(getAdId()));
            putExtraMsg("c_id", Long.valueOf(getCreativeId()));
            putExtraMsg("duration", Double.valueOf(this.f37597fo.getVideoDuration()));
            Map<String, Object> mediaExtraInfo2 = this.f37597fo.getMediaExtraInfo();
            if (mediaExtraInfo2 != null) {
                putExtraMsg(mediaExtraInfo2);
                putExtraMsg("log_extra", mediaExtraInfo2.toString());
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Map<String, Object> getMediaExtraInfo() {
            Map<String, Object> mediaExtraInfo;
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g == null || (mediaExtraInfo = abstractC9898g.getMediaExtraInfo()) == null) {
                return null;
            }
            setMediaExtraInfo(mediaExtraInfo);
            return super.getMediaExtraInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void registerView(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            super.registerView(viewGroup, list, list2, list3, list4, view);
            m39246vf(viewGroup, list, list2, list3, list4, view);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
            FrameLayout frameLayout;
            AbstractC9898g abstractC9898g;
            View adView;
            AbstractC9898g abstractC9898g2;
            View viewFindViewById;
            super.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, list4);
            m39246vf(viewGroup, null, list, list2, list3, null);
            AbstractC9898g abstractC9898g3 = this.f37597fo;
            if (abstractC9898g3 != null && abstractC9898g3.getAdLogo() != null && c7494fo != null && (viewFindViewById = viewGroup.findViewById(c7494fo.f31795l)) != null) {
                viewFindViewById.setVisibility(0);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageBitmap(this.f37597fo.getAdLogo());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = C8656w.m40040a(viewGroup.getContext(), 38.0f);
                    layoutParams.height = C8656w.m40040a(viewGroup.getContext(), 38.0f);
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (viewFindViewById instanceof ImageView) {
                    ((ImageView) viewFindViewById).setImageBitmap(this.f37597fo.getAdLogo());
                }
            }
            if ((isUseCustomVideo() && (abstractC9898g2 = this.f37597fo) != null && abstractC9898g2.getCustomVideo() != null && !TextUtils.isEmpty(this.f37597fo.getCustomVideo().getVideoUrl())) || c7494fo == null || (frameLayout = (FrameLayout) viewGroup.findViewById(c7494fo.f31796mj)) == null || (abstractC9898g = this.f37597fo) == null || (adView = abstractC9898g.getAdView()) == null) {
                return;
            }
            removeSelfFromParent(adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView, -1, -1);
        }

        /* JADX INFO: renamed from: vf */
        private void m39246vf(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                try {
                    abstractC9898g.setVideoRewardListener(new C7522a(null) { // from class: com.byazt.jn.t.vf.1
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
                this.f37597fo.registerViewForInteraction(viewGroup, list, list2, list3, list4, view, this.f37599y);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoWidth() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                return abstractC9898g.getAdViewWidth();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getVideoHeight() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                return abstractC9898g.getAdViewHeight();
            }
            return 0;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getVideoUrl() {
            AbstractC9898g abstractC9898g;
            if (!isUseCustomVideo() || (abstractC9898g = this.f37597fo) == null || abstractC9898g.getCustomVideo() == null) {
                return null;
            }
            return this.f37597fo.getCustomVideo().getVideoUrl();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public C7496i getGMNativeCustomVideoReporter() {
            if (isUseCustomVideo()) {
                return new C7496i() { // from class: com.byazt.jn.t.vf.2
                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32063vf(long j) {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoPause(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: a */
                    public void mo32059a(long j) {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoContinue(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32061vf() {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoFinish();
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: t */
                    public void mo32060t(long j) {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoBreak(j);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: a */
                    public void mo32058a() {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoAutoStart();
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32062vf(int i, int i2) {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoStartError(i, i2);
                    }

                    @Override // com.byazt.p321de.C7496i
                    /* JADX INFO: renamed from: vf */
                    public void mo32064vf(long j, int i, int i2) {
                        if (vf.this.f37597fo == null || vf.this.f37597fo.getCustomVideo() == null) {
                            return;
                        }
                        vf.this.f37597fo.getCustomVideo().reportVideoError(j, i, i2);
                    }
                };
            }
            return null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void onDestroy() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setVideoAdListener(null);
                this.f37597fo = null;
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public boolean hasDestroyed() {
            return this.f37597fo == null;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public String getReqId() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                return C7253a.m30000t(abstractC9898g.getMediaExtraInfo());
            }
            return "";
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void pauseAppDownload() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g == null || abstractC9898g.getDownloadStatusController() == null || this.f37600z != 2) {
                return;
            }
            this.f37597fo.getDownloadStatusController().changeDownloadStatus();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void resumeAppDownload() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g == null || abstractC9898g.getDownloadStatusController() == null || this.f37600z != 3) {
                return;
            }
            this.f37597fo.getDownloadStatusController().changeDownloadStatus();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void cancelDownload() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g == null || abstractC9898g.getDownloadStatusController() == null) {
                return;
            }
            this.f37597fo.getDownloadStatusController().cancelDownload();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getDownloadStatus() {
            return this.f37600z;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getCreativeId() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                return C7253a.m30003vf(abstractC9898g.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public long getAdId() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                return C7253a.m29995a(abstractC9898g.getMediaExtraInfo());
            }
            return 0L;
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw :  activity = " + activity + " pluginDislikeInteractionCallback:" + c8151vf);
                this.f37597fo.setDislikeCallback(activity, c8151vf);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.f37597fo.setDislikeDialog(dialog, numArr);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Activity activity) {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getDislikeDialog = ".concat(String.valueOf(activity)));
                return this.f37597fo.getDislikeDialog(activity);
            }
            return super.getDislikeDialog(activity);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
            if (this.f37597fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.f37597fo.getDislikeDialog(dialog, numArr);
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9896dt getDislikeInfo() {
            if (this.f37597fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : getDislikeInfo");
            return this.f37597fo.getDislikeInfo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void uploadDislikeEvent(String str) {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.f37597fo.uploadDislikeEvent(str);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public View getVideoView() {
            if (this.f37597fo == null) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : getVideoView = " + this.f37597fo.getAdView());
            return this.f37597fo.getAdView();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setCanInterruptVideoPlay(boolean z) {
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : setCanInterruptVideoPlay b = ".concat(String.valueOf(z)));
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setCanInterruptVideoPlay(z);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setPauseIcon(Bitmap bitmap, int i) {
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : setPauseIcon bitmap = " + bitmap + " i = " + i);
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setPauseIcon(bitmap, i);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDrawVideoListener(C10068vf c10068vf) {
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : setDrawVideoListener pluginDrawVideoListener = ".concat(String.valueOf(c10068vf)));
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setDrawVideoListener(c10068vf);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public double getVideoDuration() {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getVideoDuration = " + this.f37597fo.getVideoDuration());
                return this.f37597fo.getVideoDuration();
            }
            return super.getVideoDuration();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9902l getVideoCoverImage() {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getVideoCoverImage = " + this.f37597fo.getVideoCoverImage());
                return this.f37597fo.getVideoCoverImage();
            }
            return super.getVideoCoverImage();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public Bitmap getAdLogo() {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getAdLogo = " + this.f37597fo.getAdLogo());
                return this.f37597fo.getAdLogo();
            }
            return super.getAdLogo();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public int getAppCommentNum() {
            if (this.f37597fo != null) {
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getAppCommentNum = " + this.f37597fo.getAppCommentNum());
                return this.f37597fo.getAppCommentNum();
            }
            return super.getAppCommentNum();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public AbstractC9900i getDownloadStatusController() {
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                AbstractC9900i downloadStatusController = abstractC9898g.getDownloadStatusController();
                C8651a.m40000a(MediationConstant.TAG, "pangle draw : getDownloadStatusController = ".concat(String.valueOf(downloadStatusController)));
                return downloadStatusController;
            }
            return super.getDownloadStatusController();
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setDownloadListener(C11075t c11075t) {
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(c11075t)));
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setDownloadListener(c11075t);
            }
        }

        @Override // com.byazt.p709ux.AbstractC10288t
        public void setActivityForDownloadApp(Activity activity) {
            C8651a.m40000a(MediationConstant.TAG, "pangle draw : setActivityForDownloadApp  activity = ".concat(String.valueOf(activity)));
            AbstractC9898g abstractC9898g = this.f37597fo;
            if (abstractC9898g != null) {
                abstractC9898g.setActivityForDownloadApp(activity);
            }
        }
    }
}
