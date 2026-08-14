package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6494pf;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6337ke;
import com.beizi.fusion.InterfaceC6519qc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.speed.SpeedModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeRoundImageView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeImageView extends ScopeRoundImageView implements InterfaceC6309je, InterfaceC6337ke {

    /* JADX INFO: renamed from: g */
    private String f22983g;

    /* JADX INFO: renamed from: h */
    protected RenderModel f22984h;

    /* JADX INFO: renamed from: i */
    protected AssetModel f22985i;

    /* JADX INFO: renamed from: j */
    protected SpeedModel f22986j;

    /* JADX INFO: renamed from: k */
    private ScopeExpressContainer f22987k;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeImageView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6042a implements InterfaceC6519qc {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6309je.a f22988a;

        public C6042a(InterfaceC6309je.a aVar) {
            this.f22988a = aVar;
        }

        @Override // com.beizi.fusion.InterfaceC6519qc
        /* JADX INFO: renamed from: a */
        public void mo19796a() {
            ScopeImageView.this.m19791b(this.f22988a);
        }

        @Override // com.beizi.fusion.InterfaceC6519qc
        /* JADX INFO: renamed from: b */
        public void mo19797b() {
            if (ScopeImageView.this.m19795e()) {
                return;
            }
            ScopeImageView.this.m19788a(this.f22988a);
        }
    }

    public ScopeImageView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: c */
    private boolean m19793c() {
        SpeedModel speedModel = this.f22986j;
        return speedModel != null && speedModel.isAnimation();
    }

    /* JADX INFO: renamed from: d */
    private boolean m19794d() {
        SpeedModel speedModel = this.f22986j;
        return speedModel != null && speedModel.isPlaceHolder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public boolean m19795e() {
        SpeedModel speedModel = this.f22986j;
        return speedModel != null && speedModel.isImageSpeed();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindAssetModel(AssetModel assetModel) {
        this.f22985i = assetModel;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        this.f22984h = renderModel;
        ViewModel viewModel = renderModel.getViewModel();
        if (viewModel != null) {
            setBorderColor(viewModel.getBorderColor());
            setRectRadius(AbstractC6531qo.m24044h(viewModel.getBorderRadius()));
            setBorderWidth(AbstractC6531qo.m24045i(viewModel.getBorderSize()));
        }
    }

    @Override // com.beizi.fusion.InterfaceC6337ke
    public void bindRenderSpeedPriority(SpeedModel speedModel) {
        this.f22986j = speedModel;
    }

    public void fillContent(InterfaceC6309je.a aVar) {
        String imageURL;
        String placeHolder;
        ViewModel viewModel = this.f22984h.getViewModel();
        if (viewModel == null) {
            m19791b(aVar);
            return;
        }
        AssetModel assetModel = this.f22985i;
        if (assetModel == null || assetModel.getImage() == null) {
            imageURL = viewModel.getImageURL();
            placeHolder = "";
        } else {
            imageURL = this.f22985i.getImage().getUrl();
            placeHolder = this.f22985i.getImage().getPlaceHolder();
        }
        if (TextUtils.isEmpty(imageURL)) {
            if (TextUtils.isEmpty(viewModel.getAssetsId())) {
                m19788a(aVar);
                return;
            } else {
                m19791b(aVar);
                return;
            }
        }
        AbstractC6494pf.m23768a(getContext()).mo23333b(imageURL).mo23331a(viewModel.useGaussianBlur() && m19792b()).mo23330a(m19794d() ? placeHolder : "").mo23335c(m19793c()).mo23328a(C5985R.drawable.asnp_ad_guarantee).mo23334b(true).mo23329a(new C6042a(aVar)).mo23332a(this);
        if (m19795e()) {
            m19788a(aVar);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public ScopeExpressContainer getExpressRoot() {
        return this.f22987k;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public int getLayer() {
        return this.f22984h.getLayer();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public String getScopeViewID() {
        return this.f22983g;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void onViewDestroy() {
    }

    public void onViewPause(boolean z) {
    }

    public void onViewResume(boolean z) {
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        this.f22987k = scopeExpressContainer;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setScopeViewID(String str) {
        this.f22983g = str;
        setId(AbstractC6531qo.m24045i(str));
    }

    public ScopeImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private boolean m19792b() {
        ViewGroup.LayoutParams layoutParams;
        AssetModel assetModel = this.f22985i;
        if (assetModel == null || assetModel.getImage() == null) {
            return false;
        }
        int imageWidth = this.f22985i.getImage().getImageWidth();
        int imageHeight = this.f22985i.getImage().getImageHeight();
        if (imageWidth <= 0 || imageHeight <= 0 || (layoutParams = getLayoutParams()) == null) {
            return false;
        }
        int i = layoutParams.width;
        int i2 = layoutParams.height;
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        float fAbs = Math.abs((((float) (((double) i) * 1.0d)) / i2) - (((float) (((double) imageWidth) * 1.0d)) / imageHeight));
        if (fAbs > 0.15f) {
            return true;
        }
        if (fAbs > 0.1f) {
            setScaleType(ImageView.ScaleType.CENTER_CROP);
            return false;
        }
        setScaleType(ImageView.ScaleType.FIT_XY);
        return false;
    }

    public ScopeImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19788a(InterfaceC6309je.a aVar) {
        if (aVar != null) {
            aVar.mo20500b(this.f22984h.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19791b(InterfaceC6309je.a aVar) {
        if (aVar != null) {
            aVar.mo20499a(this.f22984h.getId());
        }
    }
}
