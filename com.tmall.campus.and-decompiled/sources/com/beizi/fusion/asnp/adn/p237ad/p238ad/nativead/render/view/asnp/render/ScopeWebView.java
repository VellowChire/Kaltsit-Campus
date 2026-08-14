package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeWebView extends BasicWebView implements InterfaceC6309je {

    /* JADX INFO: renamed from: b */
    private String f23051b;

    /* JADX INFO: renamed from: c */
    protected RenderModel f23052c;

    /* JADX INFO: renamed from: d */
    protected AssetModel f23053d;

    /* JADX INFO: renamed from: e */
    private ScopeExpressContainer f23054e;

    public ScopeWebView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindAssetModel(AssetModel assetModel) {
        this.f23053d = assetModel;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        this.f23052c = renderModel;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        if (aVar != null) {
            aVar.mo20500b(this.f23052c.getId());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public ScopeExpressContainer getExpressRoot() {
        return this.f23054e;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public int getLayer() {
        return this.f23052c.getLayer();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public String getScopeViewID() {
        return this.f23051b;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void onViewDestroy() {
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        this.f23054e = scopeExpressContainer;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setScopeViewID(String str) {
        this.f23051b = str;
        setId(AbstractC6531qo.m24045i(str));
    }

    public ScopeWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
