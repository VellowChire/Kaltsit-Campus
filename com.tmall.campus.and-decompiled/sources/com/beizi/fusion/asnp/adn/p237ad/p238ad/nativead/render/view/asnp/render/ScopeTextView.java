package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6770xn;
import com.beizi.fusion.InterfaceC6227gf;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6604te;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTextModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeTextView extends TextView implements InterfaceC6309je, InterfaceC6604te, InterfaceC6227gf {

    /* JADX INFO: renamed from: a */
    private final String f22994a;

    /* JADX INFO: renamed from: b */
    private final String f22995b;

    /* JADX INFO: renamed from: c */
    private String f22996c;

    /* JADX INFO: renamed from: d */
    protected RenderModel f22997d;

    /* JADX INFO: renamed from: e */
    protected AssetModel f22998e;

    /* JADX INFO: renamed from: f */
    private ScopeExpressContainer f22999f;

    /* JADX INFO: renamed from: g */
    private StatusTextModel f23000g;

    /* JADX INFO: renamed from: h */
    private String f23001h;

    public ScopeTextView(@NonNull Context context) {
        super(context);
        this.f22994a = "left";
        this.f22995b = "right";
    }

    /* JADX INFO: renamed from: a */
    public void mo19586a() {
        AssetModel assetModel = this.f22998e;
        String title = (assetModel == null || assetModel.getTitle() == null) ? this.f22997d.getViewModel() != null ? this.f22997d.getViewModel().getTitle() : null : this.f22998e.getTitle().getText();
        if (TextUtils.isEmpty(this.f23001h) && !TextUtils.isEmpty(title)) {
            setText(title);
        }
        updateTextWithStatus(InterfaceC6604te.a.NORMAL);
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindAssetModel(AssetModel assetModel) {
        this.f22998e = assetModel;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        this.f22997d = renderModel;
        if (renderModel == null || renderModel.getViewModel() == null) {
            return;
        }
        StatusTextModel titleInfo = renderModel.getViewModel().getTitleInfo();
        this.f23000g = titleInfo;
        if (titleInfo != null) {
            this.f23001h = titleInfo.getNormal();
        }
    }

    public void fillContent(InterfaceC6309je.a aVar) {
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getViewModel() == null) {
            return;
        }
        ViewModel viewModel = this.f22997d.getViewModel();
        AbstractC6770xn.m25743a(getContext(), this, viewModel.getBgColor(), AbstractC6531qo.m24045i(viewModel.getBorderSize()), viewModel.getBorderColor(), AbstractC6770xn.m25741a(viewModel.getBorderRadius(), getLayoutParams().height));
        setTextConfig(viewModel);
        mo19586a();
        aVar.mo20500b(this.f22997d.getId());
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public ScopeExpressContainer getExpressRoot() {
        return this.f22999f;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public int getLayer() {
        return this.f22997d.getLayer();
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public String getScopeViewID() {
        return this.f22996c;
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void onViewDestroy() {
    }

    public void onViewPause(boolean z) {
    }

    public void onViewResume(boolean z) {
    }

    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        this.f22999f = scopeExpressContainer;
        ScopeExpressContainer.C6040d.m19753a(scopeExpressContainer, (InterfaceC6227gf) this);
        ScopeExpressContainer.C6040d.m19755a(scopeExpressContainer, (InterfaceC6604te) this);
    }

    @Override // com.beizi.fusion.InterfaceC6309je
    public void setScopeViewID(String str) {
        this.f22996c = str;
        setId(AbstractC6531qo.m24045i(str));
    }

    public void setTextConfig(ViewModel viewModel) {
        int lineCount = viewModel.getLineCount();
        if (lineCount > 0) {
            setLines(lineCount);
        }
        setTextSize(2, viewModel.getFontSize());
        if (AbstractC6531qo.m24040d(viewModel.getTextColor())) {
            setTextColor(Color.parseColor(viewModel.getTextColor()));
        }
        String textAlign = viewModel.getTextAlign();
        if (TextUtils.isEmpty(textAlign)) {
            return;
        }
        textAlign.getClass();
        if (textAlign.equals("left")) {
            setGravity(19);
        } else if (textAlign.equals("right")) {
            setGravity(21);
        } else {
            setGravity(17);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6604te
    public void updateTextWithStatus(final InterfaceC6604te.a aVar) {
        post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeTextView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m19799a(aVar);
            }
        });
    }

    @Override // com.beizi.fusion.InterfaceC6227gf
    public void updateTextWithTimer(final String str, final String str2) {
        post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeTextView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m19800a(str, str2);
            }
        });
    }

    public ScopeTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22994a = "left";
        this.f22995b = "right";
    }

    public ScopeTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22994a = "left";
        this.f22995b = "right";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19799a(InterfaceC6604te.a aVar) {
        StatusTextModel statusTextModel = this.f23000g;
        if (statusTextModel != null) {
            if (aVar == InterfaceC6604te.a.NORMAL) {
                this.f23001h = statusTextModel.getNormal();
            } else if (aVar == InterfaceC6604te.a.SELECTED) {
                this.f23001h = statusTextModel.getSelected();
            } else {
                this.f23001h = statusTextModel.getFinalText();
            }
            if (TextUtils.isEmpty(this.f23001h) || this.f23001h.contains("__")) {
                return;
            }
            setText(this.f23001h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19800a(String str, String str2) {
        if (TextUtils.isEmpty(this.f23001h) || !this.f23001h.contains(str)) {
            return;
        }
        setText(m19798a(this.f23001h, str, str2));
    }

    /* JADX INFO: renamed from: a */
    private String m19798a(String str, String str2, String str3) {
        return str.replace(str2, str3);
    }
}
