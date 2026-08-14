package com.meishu.sdk.platform.p1179ms.paster;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.paster.C15924a;
import com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;
import com.meishu.sdk.platform.p1179ms.C16466d;
import com.meishu.sdk.platform.p1179ms.recycler.C16485b;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.d */
/* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16483d extends AbstractC16477g<C16233f, PasterAdLoader, InterfaceC15925b> {

    /* JADX INFO: renamed from: b */
    public C16276v f61207b;

    /* JADX INFO: renamed from: c */
    public ViewGroup f61208c;

    /* JADX INFO: renamed from: d */
    public boolean f61209d;

    /* JADX INFO: renamed from: e */
    public boolean f61210e;

    /* JADX INFO: renamed from: f */
    public C15924a f61211f;

    /* JADX INFO: renamed from: g */
    public int f61212g;

    /* JADX INFO: renamed from: h */
    public int f61213h;

    /* JADX INFO: renamed from: i */
    public int f61214i;

    /* JADX INFO: renamed from: j */
    public int f61215j;

    /* JADX INFO: renamed from: k */
    public long f61216k;

    /* JADX INFO: renamed from: l */
    public InterfaceC16228a f61217l;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.d$a */
    /* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
    public class a implements InterfaceC16228a {

        /* JADX INFO: renamed from: a */
        public RecyclerAdMediaListener f61218a = new C26195a();

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
        public class C26195a implements RecyclerAdMediaListener {
            public C26195a() {
            }

            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onProgressUpdate(long j, long j2) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoCompleted() {
                C16483d.this.f61208c.setOnClickListener(null);
                if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                    ((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener().onVideoComplete();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoError() {
                C16483d.this.f61208c.setOnClickListener(null);
                if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                    ((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener().onVideoError();
                }
            }

            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoLoaded() {
                C16483d c16483d = C16483d.this;
                if (c16483d.f61210e) {
                    return;
                }
                c16483d.f61210e = true;
                if (C16483d.this.getLoaderListener() != 0) {
                    ((InterfaceC15925b) C16483d.this.getLoaderListener()).onVideoLoaded();
                }
            }

            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoPause() {
            }

            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoResume() {
            }

            @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
            public void onVideoStart() {
            }
        }

        public a() {
        }

        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onADExposure() {
            C16483d c16483d = C16483d.this;
            if (c16483d.f61209d) {
                return;
            }
            C16127v0.m71994a(((C16233f) c16483d.f61198a).getPosId(), 3);
            String[] monitorUrl = ((C16233f) C16483d.this.f61198a).getMonitorUrl();
            C16088i0.m71911a(monitorUrl, C16483d.this.f61211f.getAdView(), (View) null);
            if (monitorUrl != null) {
                LogUtil.m71801d("MeishuPasterAdWrapper", "send onADExposure");
                for (String str : monitorUrl) {
                    if (!TextUtils.isEmpty(str)) {
                        C15973a.m71710a(C16483d.this.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, ((C16233f) C16483d.this.f61198a).getAct_type(), AdType.PASTER)));
                    }
                }
            }
            if (C16483d.this.getLoaderListener() != 0) {
                ((InterfaceC15925b) C16483d.this.getLoaderListener()).onAdExposure();
            }
            C15924a c15924a = C16483d.this.f61211f;
            if (c15924a != null && c15924a.getInteractionListener() != null) {
                C16483d.this.f61211f.getInteractionListener().onAdExposure();
            }
            C16483d.this.f61209d = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onADLoaded(List<InterfaceC16229b> list) {
            List<InterfaceC16229b> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                    ((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener().onAdError();
                    return;
                }
                return;
            }
            InterfaceC16229b interfaceC16229b = list2.get(0);
            if (!(interfaceC16229b.getMediaView() instanceof NormalMediaView)) {
                if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                    ((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener().onAdError();
                    return;
                }
                return;
            }
            T t = C16483d.this.f61198a;
            if (t == 0 || TextUtils.isEmpty(((C16233f) t).f60693g)) {
                if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                    ((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener().onAdError();
                    return;
                }
                return;
            }
            ((NormalMediaView) interfaceC16229b.getMediaView()).setAutoStart(false);
            C16483d c16483d = C16483d.this;
            c16483d.f61211f = new C15924a((C16233f) c16483d.f61198a);
            C16483d.this.f61211f.getClass();
            C16483d.this.f61211f.setAdView(interfaceC16229b.getAdView());
            C16483d.this.f61208c.setOnClickListener(new C16480a(this, interfaceC16229b));
            TouchAdContainer touchAdContainer = new TouchAdContainer(C16483d.this.getContext());
            touchAdContainer.setTouchPositionListener(new TouchPositionListener(interfaceC16229b));
            touchAdContainer.setOnTouchListener(new ViewOnTouchListenerC16481b(this));
            C16483d.this.getContext();
            interfaceC16229b.mo72102a(touchAdContainer, null, new C16485b((C16233f) C16483d.this.f61198a, this.f61218a));
            touchAdContainer.setOnClickListener(new C16482c(this, interfaceC16229b));
            C16483d.this.f61208c.removeAllViews();
            C16483d.this.f61208c.addView(touchAdContainer);
            if (C16483d.this.getLoaderListener() != 0) {
                ((InterfaceC15925b) C16483d.this.getLoaderListener()).onAdLoaded(C16483d.this.f61211f);
                ((InterfaceC15925b) C16483d.this.getLoaderListener()).onAdReady(C16483d.this.f61211f);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onAdRenderFail(String str, int i) {
            if (((C16233f) C16483d.this.f61198a).getErrorUrl() != null) {
                C16063a0.m71819a(((C16233f) C16483d.this.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
            }
            if (((PasterAdLoader) C16483d.this.getAdLoader()).getLoaderListener() != null) {
                ((InterfaceC15925b) C16483d.this.getLoaderListener()).onAdPlatformError(new C16466d(str, Integer.valueOf(i)));
                ((InterfaceC15925b) C16483d.this.getLoaderListener()).onAdRenderFail(str, i);
            }
        }
    }

    public C16483d(PasterAdLoader pasterAdLoader, C16233f c16233f, ViewGroup viewGroup) {
        super(pasterAdLoader, c16233f);
        this.f61209d = false;
        this.f61210e = false;
        this.f61217l = new a();
        this.f61207b = new C16276v(pasterAdLoader.getContext());
        this.f61208c = viewGroup;
    }

    @Override // com.meishu.sdk.platform.p1179ms.AbstractC16477g, com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        LogUtil.m71802e("MeishuPasterAdWrapper", "MeishuPasterAdWrapper.destroy");
        this.f61208c.setOnClickListener(null);
        this.f61208c.removeAllViews();
        this.f61208c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        this.f61207b.m72166a((C16233f) this.f61198a, this.f61217l, false, false, false, C16099m.m71931b(getContext(), ((PasterAdLoader) getAdLoader()).getAccept_ad_width().intValue()), C16099m.m71931b(getContext(), ((PasterAdLoader) getAdLoader()).getAccept_ad_height().intValue()));
    }
}
