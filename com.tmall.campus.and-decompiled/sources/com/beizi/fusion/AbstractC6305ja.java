package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;

/* JADX INFO: renamed from: com.beizi.fusion.ja */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6305ja extends AbstractC6110ca {
    @Override // com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20514a(View view, int i) {
        this.f23357a.mo23767a(InterfaceC6812z9.a.AD_CLICK, view, Integer.valueOf(i));
        NativeModel nativeModel = this.f23358b;
        LinkModel link = nativeModel != null ? nativeModel.getLink() : null;
        if (link != null) {
            mo21284a(link, view, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo21284a(LinkModel linkModel, View view, int i);
}
