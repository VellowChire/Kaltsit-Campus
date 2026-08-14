package com.kwad.components.p890ad.reward.widget.tailframe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TailFrameView extends KSFrameLayout {

    /* JADX INFO: renamed from: Gg */
    private AbstractC13481a f57793Gg;

    /* JADX INFO: renamed from: uj */
    private C13290g f57794uj;

    public TailFrameView(@NonNull Context context) {
        super(context);
    }

    public TailFrameView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TailFrameView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TailFrameView(@NonNull Context context, View view) {
        super(context, view);
    }

    public void setCallerContext(C13290g c13290g) {
        this.f57794uj = c13290g;
    }

    /* JADX INFO: renamed from: a */
    public final void m62224a(InterfaceC13482b interfaceC13482b) {
        this.f57793Gg.setCallerContext(this.f57794uj);
        AbstractC13481a abstractC13481a = this.f57793Gg;
        C13290g c13290g = this.f57794uj;
        abstractC13481a.mo62226a(c13290g.mAdTemplate, c13290g.mReportExtData, interfaceC13482b);
    }

    /* JADX INFO: renamed from: a */
    public final void m62223a(Context context, boolean z, boolean z2) {
        m62222g(z, z2);
        this.f57793Gg.mo62228B(context);
        this.f57793Gg.m62236g(z, z2);
        addView(this.f57793Gg.m62237lO(), -1, -1);
    }

    /* JADX INFO: renamed from: lw */
    public final void m62225lw() {
        this.f57793Gg.m62238lw();
    }

    public final void destroy() {
        AbstractC13481a abstractC13481a = this.f57793Gg;
        if (abstractC13481a != null) {
            abstractC13481a.destroy();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m62222g(boolean z, boolean z2) {
        if (this.f57793Gg != null) {
            return;
        }
        if (z) {
            if (z2) {
                this.f57793Gg = new C13480d();
                return;
            } else {
                this.f57793Gg = new C13479c();
                return;
            }
        }
        if (z2) {
            this.f57793Gg = new C13478b();
        } else {
            this.f57793Gg = new C13477a();
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.tailframe.TailFrameView$d */
    public static class C13480d extends AbstractC13481a {
        public C13480d() {
            super(C14385R.layout.ksad_video_tf_view_portrait_vertical);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: a */
        public final void mo62226a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, InterfaceC13482b interfaceC13482b) {
            super.mo62226a(adTemplate, jSONObject, interfaceC13482b);
            if (C15136e.m69156S(this.mAdTemplate)) {
                this.f57799FW.setBackground(null);
                this.f57800FX.setVisibility(8);
                this.mLogoView.setVisibility(8);
            }
            KSImageLoader.loadImage(this.f57800FX, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.tailframe.TailFrameView$c */
    public static class C13479c extends AbstractC13481a implements InterfaceC15645d {

        /* JADX INFO: renamed from: Gk */
        private View f57798Gk;

        public C13479c() {
            super(C14385R.layout.ksad_video_tf_view_portrait_horizontal);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: B */
        public final void mo62228B(Context context) {
            super.mo62228B(context);
            this.f57798Gk = this.f57799FW.findViewById(C14385R.id.video_cover);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: a */
        public final void mo62226a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, InterfaceC13482b interfaceC13482b) {
            super.mo62226a(adTemplate, jSONObject, interfaceC13482b);
            if (C15136e.m69156S(this.mAdTemplate)) {
                this.f57798Gk.setVisibility(8);
                this.mLogoView.setVisibility(8);
                this.f57799FW.setBackground(null);
            }
            m62229lS();
        }

        /* JADX INFO: renamed from: lS */
        private void m62229lS() {
            AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68874bd = C15132a.m68874bd(this.mAdInfo);
            int i = materialFeatureM68874bd.width;
            int i2 = materialFeatureM68874bd.height;
            int screenWidth = C14445a.getScreenWidth(this.f57799FW.getContext());
            int i3 = (int) (screenWidth * (i2 / i));
            ViewGroup.LayoutParams layoutParams = this.f57800FX.getLayoutParams();
            layoutParams.width = screenWidth;
            layoutParams.height = i3;
            KSImageLoader.loadImage(this.f57800FX, materialFeatureM68874bd.coverUrl, this.mAdTemplate);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.tailframe.TailFrameView$b */
    public static class C13478b extends AbstractC13481a implements InterfaceC15645d {

        /* JADX INFO: renamed from: Gh */
        private ImageView f57795Gh;

        /* JADX INFO: renamed from: Gi */
        private ImageView f57796Gi;

        /* JADX INFO: renamed from: Gj */
        private ImageView f57797Gj;

        public C13478b() {
            super(C14385R.layout.ksad_video_tf_view_landscape_vertical);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: B */
        public final void mo62228B(Context context) {
            super.mo62228B(context);
            this.f57795Gh = (ImageView) this.f57799FW.findViewById(C14385R.id.ksad_video_thumb_left);
            this.f57796Gi = (ImageView) this.f57799FW.findViewById(C14385R.id.ksad_video_thumb_mid);
            this.f57797Gj = (ImageView) this.f57799FW.findViewById(C14385R.id.ksad_video_thumb_right);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: a */
        public final void mo62226a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, InterfaceC13482b interfaceC13482b) {
            super.mo62226a(adTemplate, jSONObject, interfaceC13482b);
            m62227lS();
        }

        /* JADX INFO: renamed from: lS */
        private void m62227lS() {
            KSImageLoader.loadImage(this.f57795Gh, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
            KSImageLoader.loadImage(this.f57796Gi, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
            KSImageLoader.loadImage(this.f57797Gj, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.tailframe.TailFrameView$a */
    public static class C13477a extends AbstractC13481a implements InterfaceC15645d {
        public C13477a() {
            super(C14385R.layout.ksad_video_tf_view_landscape_horizontal);
        }

        @Override // com.kwad.components.p890ad.reward.widget.tailframe.AbstractC13481a
        /* JADX INFO: renamed from: a */
        public final void mo62226a(@NonNull AdTemplate adTemplate, JSONObject jSONObject, InterfaceC13482b interfaceC13482b) {
            super.mo62226a(adTemplate, jSONObject, interfaceC13482b);
            KSImageLoader.loadImage(this.f57800FX, C15132a.m68817aa(this.mAdInfo), this.mAdTemplate);
        }
    }
}
