package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.RelativeLayout;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6770xn;
import com.beizi.fusion.C6292ip;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeViewGroup extends RelativeLayout implements InterfaceC6309je {

    /* JADX INFO: renamed from: a */
    private String f23047a;

    /* JADX INFO: renamed from: b */
    protected RenderModel f23048b;

    /* JADX INFO: renamed from: c */
    protected AssetModel f23049c;

    /* JADX INFO: renamed from: d */
    private ScopeExpressContainer f23050d;

    public ScopeViewGroup(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    private void m19869a(boolean z) {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewPause(z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19870b(boolean z) {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewResume(z);
                }
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindAssetModel(AssetModel assetModel) {
        this.f23049c = assetModel;
    }

    public void bindRenderModel(RenderModel renderModel) {
        this.f23048b = renderModel;
    }

    public void fillContent(InterfaceC6309je.a aVar) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null) {
            ViewModel viewModel = renderModel.getViewModel();
            if (viewModel != null) {
                AbstractC6770xn.m25743a(getContext(), this, C6292ip.m22165a().m22170a(viewModel.getBgColor()), AbstractC6531qo.m24045i(viewModel.getBorderSize()), viewModel.getBorderColor(), AbstractC6770xn.m25741a(viewModel.getBorderRadius(), getLayoutParams().height));
            }
            aVar.mo20500b(this.f23048b.getId());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public ScopeExpressContainer getExpressRoot() {
        return this.f23050d;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public int getLayer() {
        return this.f23048b.getLayer();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public String getScopeViewID() {
        return this.f23047a;
    }

    public void onViewDestroy() {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                KeyEvent.Callback childAt = getChildAt(i);
                if (childAt instanceof InterfaceC6309je) {
                    ((InterfaceC6309je) childAt).onViewDestroy();
                }
            }
        }
    }

    public void onViewPause(boolean z) {
        m19869a(z);
    }

    public void onViewResume(boolean z) {
        m19870b(z);
    }

    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        this.f23050d = scopeExpressContainer;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setScopeViewID(String str) {
        this.f23047a = str;
        setId(AbstractC6531qo.m24045i(str));
    }

    public ScopeViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScopeViewGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
