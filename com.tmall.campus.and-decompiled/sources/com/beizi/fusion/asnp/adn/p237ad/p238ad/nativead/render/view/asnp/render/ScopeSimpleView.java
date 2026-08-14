package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6770xn;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeSimpleView extends View implements InterfaceC6309je {

    /* JADX INFO: renamed from: a */
    private String f22990a;

    /* JADX INFO: renamed from: b */
    protected RenderModel f22991b;

    /* JADX INFO: renamed from: c */
    protected AssetModel f22992c;

    /* JADX INFO: renamed from: d */
    private ScopeExpressContainer f22993d;

    public ScopeSimpleView(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindAssetModel(AssetModel assetModel) {
        this.f22992c = assetModel;
    }

    public void bindRenderModel(RenderModel renderModel) {
        this.f22991b = renderModel;
    }

    public void fillContent(InterfaceC6309je.a aVar) {
        RenderModel renderModel = this.f22991b;
        if (renderModel == null || renderModel.getViewModel() == null) {
            return;
        }
        ViewModel viewModel = this.f22991b.getViewModel();
        AbstractC6770xn.m25743a(getContext(), this, viewModel.getBgColor(), AbstractC6531qo.m24045i(viewModel.getBorderSize()), viewModel.getBorderColor(), AbstractC6770xn.m25741a(viewModel.getBorderRadius(), getLayoutParams().height));
        aVar.mo20500b(this.f22991b.getId());
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public ScopeExpressContainer getExpressRoot() {
        return this.f22993d;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public int getLayer() {
        return this.f22991b.getLayer();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public String getScopeViewID() {
        return this.f22990a;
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
        this.f22993d = scopeExpressContainer;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setScopeViewID(String str) {
        this.f22990a = str;
        setId(AbstractC6531qo.m24045i(str));
    }

    public ScopeSimpleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeSimpleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeSimpleView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
