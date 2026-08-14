package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SlideOptimizeFrame extends BaseOptimizeFrame {
    public SlideOptimizeFrame(@NonNull Context context, OptimizeModel optimizeModel) {
        super(context, optimizeModel);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame
    public void addToWindow() {
        onViewReappear();
        if (this.f22883c instanceof ViewGroup) {
            ((ViewGroup) this.f22883c).addView(this, new ViewGroup.LayoutParams(1, 1));
        }
    }
}
