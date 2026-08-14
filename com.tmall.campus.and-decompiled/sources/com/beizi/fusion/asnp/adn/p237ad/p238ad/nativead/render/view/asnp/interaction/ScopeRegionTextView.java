package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.InterfaceC6365le;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeRegionTextView extends ScopeInteractionTextView implements InterfaceC6365le {

    /* JADX INFO: renamed from: j */
    private boolean f22851j;

    public ScopeRegionTextView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView
    /* JADX INFO: renamed from: a */
    public void mo19586a() {
        RenderModel renderModel = this.f22997d;
        if (renderModel == null || renderModel.getViewModel() == null) {
            super.mo19586a();
            return;
        }
        StatusTitleModel interactiveTitle = this.f22997d.getViewModel().getInteractiveTitle();
        if (interactiveTitle != null) {
            String normal = "";
            if (this.f22851j) {
                StatusParamModel download = interactiveTitle.getDownload();
                if (download != null) {
                    normal = download.getNormal();
                }
            } else {
                StatusParamModel normal2 = interactiveTitle.getNormal();
                if (normal2 != null) {
                    normal = normal2.getNormal();
                }
            }
            if (TextUtils.isEmpty(normal)) {
                return;
            }
            setText(normal);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void setRenderWithDownload(boolean z) {
        this.f22851j = z;
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void updateByInteractiveStatus(String str) {
    }

    public ScopeRegionTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeRegionTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
