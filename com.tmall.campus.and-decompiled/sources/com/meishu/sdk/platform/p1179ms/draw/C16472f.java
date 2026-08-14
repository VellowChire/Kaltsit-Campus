package com.meishu.sdk.platform.p1179ms.draw;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.draw.MeishuDrawRootView;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.C16466d;
import com.meishu.sdk.platform.p1179ms.recycler.C16485b;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.f */
/* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16472f implements C16063a0.i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16473g f61178a;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.f$a */
    /* JADX INFO: compiled from: MeishuDrawAdWrapper.java */
    public class a implements InterfaceC16228a {
        public a() {
        }

        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onADExposure() {
            C16473g c16473g = C16472f.this.f61178a;
            if (c16473g.f61181c) {
                return;
            }
            C16127v0.m71994a(((C16233f) c16473g.f61198a).getPosId(), 3);
            String[] strArrM71916b = C16088i0.m71916b(((C16233f) C16472f.this.f61178a.f61198a).getMonitorUrl(), C16472f.this.f61178a.m72223b());
            C16088i0.m71911a(strArrM71916b, C16472f.this.f61178a.f61183e.getAdView(), (View) null);
            if (strArrM71916b != null) {
                LogUtil.m71801d("MeishuDrawAdWrapper", "send onADExposure");
                for (String str : strArrM71916b) {
                    if (!TextUtils.isEmpty(str)) {
                        C15973a.m71710a(C16472f.this.f61178a.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, ((C16233f) C16472f.this.f61178a.f61198a).getAct_type(), AdType.DRAW)));
                    }
                }
            }
            C16467a c16467a = C16472f.this.f61178a.f61183e;
            if (c16467a != null && c16467a.getInteractionListener() != null) {
                C16472f.this.f61178a.f61183e.getInteractionListener().onAdExposure();
            }
            if (C16472f.this.f61178a.getLoaderListener() != 0) {
                ((InterfaceC15908a) C16472f.this.f61178a.getLoaderListener()).onAdExposure();
            }
            C16472f.this.f61178a.f61181c = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onADLoaded(List<InterfaceC16229b> list) {
            List<InterfaceC16229b> list2 = list;
            if ((list2 == null || list2.isEmpty()) && ((DrawAdLoader) C16472f.this.f61178a.getAdLoader()).getLoaderListener() != null) {
                ((DrawAdLoader) C16472f.this.f61178a.getAdLoader()).getLoaderListener().onAdError();
            }
            InterfaceC16229b interfaceC16229b = list2.get(0);
            if (!(interfaceC16229b.getMediaView() instanceof NormalMediaView) && ((DrawAdLoader) C16472f.this.f61178a.getAdLoader()).getLoaderListener() != null) {
                ((DrawAdLoader) C16472f.this.f61178a.getAdLoader()).getLoaderListener().onAdError();
            }
            C16472f.this.f61178a.f61185g = System.currentTimeMillis();
            View adView = interfaceC16229b.getAdView();
            MeishuDrawRootView meishuDrawRootView = (MeishuDrawRootView) LayoutInflater.from(C16472f.this.f61178a.context).inflate(C15841R.layout.ms_draw_ad_layout, (ViewGroup) null).findViewById(C15841R.id.ms_draw_rootView);
            new DownloadView().handleDownloadView(meishuDrawRootView, (BaseAdSlot) C16472f.this.f61178a.f61198a);
            FrameLayout frameLayout = (FrameLayout) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_video);
            C15950i c15950i = new C15950i(meishuDrawRootView);
            TextView textView = (TextView) meishuDrawRootView.findViewById(C15841R.id.draw_ad_detail_title);
            TextView textView2 = (TextView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_detail_desc);
            TextView textView3 = (TextView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_ad_detail_btn);
            ImageView imageView = (ImageView) meishuDrawRootView.findViewById(C15841R.id.ms_draw_close_button);
            if (!TextUtils.isEmpty(((C16233f) C16472f.this.f61178a.f61198a).getVideo_cover())) {
                c15950i.m71670b(C15841R.id.ms_draw_ad_detail_logo).m71668a(((C16233f) C16472f.this.f61178a.f61198a).iconUrl, false);
            }
            if (AdSdk.adConfig() != null && !AdSdk.adConfig().showLogo()) {
                c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
            } else if (!TextUtils.isEmpty(((C16233f) C16472f.this.f61178a.f61198a).getFromLogo())) {
                c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(((C16233f) C16472f.this.f61178a.f61198a).getFromLogo(), false);
            }
            textView.setText(((C16233f) C16472f.this.f61178a.f61198a).title);
            textView2.setText(((C16233f) C16472f.this.f61178a.f61198a).f60689c);
            C16473g c16473g = C16472f.this.f61178a;
            c16473g.f61183e = new C16467a(c16473g.f61198a, adView);
            TouchAdContainer touchAdContainer = new TouchAdContainer(C16472f.this.f61178a.context);
            touchAdContainer.setTouchPositionListener(new TouchPositionListener(interfaceC16229b));
            touchAdContainer.addView(meishuDrawRootView);
            if (adView != null) {
                C16472f.this.f61178a.getContext();
                C16473g c16473g2 = C16472f.this.f61178a;
                interfaceC16229b.mo72102a(frameLayout, null, new C16485b((C16233f) c16473g2.f61198a, c16473g2.f61186h));
                if (adView instanceof NormalMediaView) {
                    C16472f.this.f61178a.getContext().getResources().getDisplayMetrics();
                    ((NormalMediaView) adView).setRecycler(true);
                }
                meishuDrawRootView.setOnVisibilityChangeListener(new C16468b(this, adView));
                C16472f.this.f61178a.f61183e.setAdView(touchAdContainer);
                imageView.setOnClickListener(new C16469c(this));
                boolean z = (((C16233f) C16472f.this.f61178a.f61198a).getAct_type() & 1) == 1;
                if (!z && (((C16233f) C16472f.this.f61178a.f61198a).getAct_type() & 2) == 2) {
                    textView3.setOnClickListener(new C16470d(this, interfaceC16229b));
                }
                if (z) {
                    meishuDrawRootView.setOnClickListener(new C16471e(this, interfaceC16229b));
                }
            }
            if (C16472f.this.f61178a.getLoaderListener() != 0) {
                ((InterfaceC15908a) C16472f.this.f61178a.getLoaderListener()).onAdLoaded(C16472f.this.f61178a.f61183e);
                ((InterfaceC15908a) C16472f.this.f61178a.getLoaderListener()).onAdReady(C16472f.this.f61178a.f61183e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
        public void onAdRenderFail(String str, int i) {
            if (((C16233f) C16472f.this.f61178a.f61198a).getErrorUrl() != null) {
                C16063a0.m71819a(((C16233f) C16472f.this.f61178a.f61198a).getErrorUrl()[0], Integer.valueOf(i), str);
            }
            new C16466d(str, Integer.valueOf(i)).post(((DrawAdLoader) C16472f.this.f61178a.getAdLoader()).getLoaderListener());
        }
    }

    public C16472f(C16473g c16473g) {
        this.f61178a = c16473g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.utils.C16063a0.i
    /* JADX INFO: renamed from: a */
    public void mo71827a() {
        if (((C16233f) this.f61178a.f61198a).getErrorUrl() != null) {
            C16063a0.m71819a(((C16233f) this.f61178a.f61198a).getErrorUrl()[0], (Integer) (-1), "图片加载失败");
        }
        new C16466d("图片加载失败", -1).post(((DrawAdLoader) this.f61178a.getAdLoader()).getLoaderListener());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.utils.C16063a0.i
    public void success() {
        C16473g c16473g = this.f61178a;
        c16473g.f61180b.m72166a((C16233f) c16473g.f61198a, (InterfaceC16228a) new a(), false, false, false, C16099m.m71931b(c16473g.getContext(), ((DrawAdLoader) this.f61178a.getAdLoader()).getAccept_ad_width().intValue()), C16099m.m71931b(this.f61178a.getContext(), ((DrawAdLoader) this.f61178a.getAdLoader()).getAccept_ad_height().intValue()));
    }
}
