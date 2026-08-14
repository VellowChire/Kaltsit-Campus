package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeMuteView;

/* JADX INFO: renamed from: com.beizi.fusion.k1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6324k1 extends AbstractC6110ca {
    @Override // com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20514a(View view, int i) {
        if (view instanceof ScopeMuteView) {
            ((ScopeMuteView) view).switchVideoVoice();
        }
    }
}
