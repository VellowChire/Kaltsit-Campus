package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class TouchOptimizeFrame extends BaseOptimizeFrame {

    /* JADX INFO: renamed from: d */
    private final boolean f22884d;

    /* JADX INFO: renamed from: e */
    private final boolean f22885e;

    public TouchOptimizeFrame(@NonNull Context context, OptimizeModel optimizeModel, boolean z, boolean z2) {
        super(context, optimizeModel);
        this.f22884d = z;
        this.f22885e = z2;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame
    public void addToWindow() {
        onViewReappear();
        if (this.f22883c instanceof ViewGroup) {
            ((ViewGroup) this.f22883c).addView(this, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public boolean isParentUp() {
        return this.f22885e;
    }

    public boolean isQuickTouch() {
        return this.f22884d;
    }
}
