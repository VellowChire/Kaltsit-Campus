package com.kwad.components.p890ad.reward.p954n;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.kwad.components.core.widget.KsConvertButton;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.model.C13343a;
import com.kwad.components.p890ad.widget.KsAppTagsView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.h */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnClickListenerC13360h extends AbstractC13371s implements View.OnClickListener {

    /* JADX INFO: renamed from: CW */
    protected ImageView f56994CW;

    /* JADX INFO: renamed from: Da */
    @Nullable
    protected KsAppTagsView f56995Da;

    /* JADX INFO: renamed from: Dr */
    protected KsConvertButton f56996Dr;

    /* JADX INFO: renamed from: Ds */
    protected TextView f56997Ds;

    /* JADX INFO: renamed from: Dt */
    @Nullable
    protected TextView f56998Dt;

    /* JADX INFO: renamed from: Du */
    @Nullable
    protected TextView f56999Du;

    /* JADX INFO: renamed from: Dv */
    protected a f57000Dv;

    /* JADX INFO: renamed from: Dw */
    @LayoutRes
    protected int f57001Dw = C14385R.layout.ksad_reward_apk_info_card_tag_item;

    /* JADX INFO: renamed from: Dx */
    protected boolean f57002Dx = true;

    @Nullable
    protected KsLogoView mLogoView;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.h$a */
    public interface a {
        /* JADX INFO: renamed from: jA */
        void mo61438jA();

        /* JADX INFO: renamed from: jB */
        void mo61439jB();

        /* JADX INFO: renamed from: jw */
        void mo61440jw();

        /* JADX INFO: renamed from: jx */
        void mo61441jx();

        /* JADX INFO: renamed from: jy */
        void mo61442jy();

        /* JADX INFO: renamed from: jz */
        void mo61443jz();
    }

    /* JADX INFO: renamed from: h */
    public final void m61436h(ViewGroup viewGroup) {
        super.m61503a(viewGroup, mo61437jv(), m61434lA());
        m61433i(this.f57118wT);
        ViewGroup viewGroup2 = this.f57118wT;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
            this.f56996Dr.setOnClickListener(this);
            this.f56994CW.setOnClickListener(this);
            this.f56997Ds.setOnClickListener(this);
            TextView textView = this.f56998Dt;
            if (textView != null) {
                textView.setOnClickListener(this);
            }
            TextView textView2 = this.f56999Du;
            if (textView2 != null) {
                textView2.setOnClickListener(this);
            }
            KsAppTagsView ksAppTagsView = this.f56995Da;
            if (ksAppTagsView != null) {
                ksAppTagsView.setOnClickListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: jv */
    public int mo61437jv() {
        return C14385R.id.ksad_common_app_card_stub;
    }

    /* JADX INFO: renamed from: lA */
    private static int m61434lA() {
        return C14385R.id.ksad_common_app_card_root;
    }

    /* JADX INFO: renamed from: i */
    private void m61433i(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.mLogoView = (KsLogoView) viewGroup.findViewById(C14385R.id.ksad_common_app_logo);
        this.f56994CW = (ImageView) viewGroup.findViewById(C14385R.id.ksad_common_app_icon);
        this.f56997Ds = (TextView) viewGroup.findViewById(C14385R.id.ksad_common_app_name);
        this.f56995Da = (KsAppTagsView) viewGroup.findViewById(C14385R.id.ksad_common_app_tags);
        this.f56998Dt = (TextView) viewGroup.findViewById(C14385R.id.ksad_common_app_desc);
        this.f56999Du = (TextView) viewGroup.findViewById(C14385R.id.ksad_common_app_desc2);
        this.f56996Dr = (KsConvertButton) viewGroup.findViewById(C14385R.id.ksad_common_app_action);
    }

    /* JADX INFO: renamed from: a */
    public final void m61435a(a aVar) {
        this.f57000Dv = aVar;
    }

    public final void show() {
        ViewGroup viewGroup = this.f57118wT;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m61431a(C13343a.m61294a(c13370r, this.f57002Dx));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m61431a(C13343a c13343a) {
        TextView textView;
        int i;
        KsAppTagsView ksAppTagsView;
        KsConvertButton ksConvertButton;
        int i2;
        if (c13343a == null) {
            return;
        }
        m61432as(c13343a.m61307iy());
        KsLogoView ksLogoView = this.mLogoView;
        if (ksLogoView != null) {
            ksLogoView.m65454bl(c13343a.m61303iu());
        }
        this.f56997Ds.setText(c13343a.getTitle());
        TextView textView2 = this.f56998Dt;
        if (textView2 != null) {
            textView2.setText(c13343a.m61296hB());
        }
        TextView textView3 = this.f56999Du;
        if (textView3 != null) {
            textView3.setText(c13343a.m61296hB());
            if (TextUtils.isEmpty(c13343a.m61296hB())) {
                i2 = 8;
                i = 8;
            } else if (c13343a.m61306ix()) {
                i = 0;
                i2 = 8;
            } else {
                i2 = 0;
                i = 8;
            }
            TextView textView4 = this.f56998Dt;
            if (textView4 != null) {
                textView4.setVisibility(i2);
            }
            textView = this.f56999Du;
        } else {
            textView = this.f56998Dt;
            if (textView != null) {
                i = TextUtils.isEmpty(c13343a.m61296hB()) ? 8 : 0;
            }
            ksAppTagsView = this.f56995Da;
            if (ksAppTagsView != null) {
                ksAppTagsView.m62937a(c13343a.m61305iw(), this.f57001Dw);
                this.f56995Da.setVisibility(c13343a.m61306ix() ? 8 : 0);
            }
            ksConvertButton = this.f56996Dr;
            if (ksConvertButton != null) {
                ksConvertButton.m65449a(c13343a.m61304iv(), c13343a.m61303iu());
            }
            KSImageLoader.loadAppIcon(this.f56994CW, c13343a.m61295hA(), c13343a.m61303iu(), 12);
        }
        textView.setVisibility(i);
        ksAppTagsView = this.f56995Da;
        if (ksAppTagsView != null) {
        }
        ksConvertButton = this.f56996Dr;
        if (ksConvertButton != null) {
        }
        KSImageLoader.loadAppIcon(this.f56994CW, c13343a.m61295hA(), c13343a.m61303iu(), 12);
    }

    /* JADX INFO: renamed from: as */
    private void m61432as(int i) {
        KsConvertButton ksConvertButton = this.f56996Dr;
        if (ksConvertButton == null) {
            return;
        }
        if (i == 1) {
            ksConvertButton.getCornerConf().setAllCorner(true);
        } else if (i == 2) {
            ksConvertButton.getCornerConf().m71528cH(false).m71531cK(false).m71530cJ(true).m71529cI(true);
        }
        this.f56996Dr.postInvalidate();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (view.equals(this.f56996Dr)) {
            a aVar2 = this.f57000Dv;
            if (aVar2 != null) {
                aVar2.mo61440jw();
                return;
            }
            return;
        }
        if (view.equals(this.f56994CW)) {
            a aVar3 = this.f57000Dv;
            if (aVar3 != null) {
                aVar3.mo61441jx();
                return;
            }
            return;
        }
        if (view.equals(this.f56997Ds)) {
            a aVar4 = this.f57000Dv;
            if (aVar4 != null) {
                aVar4.mo61442jy();
                return;
            }
            return;
        }
        if (view.equals(this.f56998Dt) || view.equals(this.f56999Du)) {
            a aVar5 = this.f57000Dv;
            if (aVar5 != null) {
                aVar5.mo61443jz();
                return;
            }
            return;
        }
        if (view.equals(this.f56995Da)) {
            a aVar6 = this.f57000Dv;
            if (aVar6 != null) {
                aVar6.mo61438jA();
                return;
            }
            return;
        }
        if (!view.equals(this.f57118wT) || (aVar = this.f57000Dv) == null) {
            return;
        }
        aVar.mo61439jB();
    }
}
