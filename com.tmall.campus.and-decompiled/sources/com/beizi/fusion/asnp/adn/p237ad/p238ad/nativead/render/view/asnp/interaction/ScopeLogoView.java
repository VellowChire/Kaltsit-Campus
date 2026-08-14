package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6494pf;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeLogoView extends ScopeInteractionViewGroup {

    /* JADX INFO: renamed from: f */
    private ImageView f22849f;

    public ScopeLogoView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    private void m19614a(ViewModel viewModel) {
        if (viewModel != null) {
            ImageView imageView = new ImageView(getContext());
            this.f22849f = imageView;
            imageView.setId(1843);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(9);
            addView(this.f22849f, layoutParams);
            String title = viewModel.getTitle();
            if (!TextUtils.isEmpty(title)) {
                ScopeTextView scopeTextView = new ScopeTextView(getContext());
                scopeTextView.setTextConfig(viewModel);
                scopeTextView.setText(title);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams2.addRule(1, 1843);
                addView(scopeTextView, layoutParams2);
            }
            setPadding(3, 0, 3, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19615b(ViewModel viewModel) {
        String imageURL = viewModel.getImageURL();
        if (TextUtils.isEmpty(imageURL)) {
            this.f22849f.setImageResource(C5985R.drawable.asnp_ad_logo);
        } else {
            AbstractC6494pf.m23768a(this.f22849f.getContext()).mo23333b(imageURL).mo23334b(false).mo23328a(C5985R.drawable.asnp_ad_logo).mo23332a(this.f22849f);
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            m19614a(this.f23048b.getViewModel());
            m19615b(this.f23048b.getViewModel());
        }
        super.fillContent(aVar);
    }

    public ScopeLogoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeLogoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
