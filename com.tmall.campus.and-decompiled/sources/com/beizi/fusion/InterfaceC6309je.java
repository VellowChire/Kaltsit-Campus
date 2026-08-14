package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: renamed from: com.beizi.fusion.je */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6309je {

    /* JADX INFO: renamed from: com.beizi.fusion.je$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo20499a(String str);

        /* JADX INFO: renamed from: b */
        void mo20500b(String str);
    }

    void bindAssetModel(AssetModel assetModel);

    void bindRenderModel(RenderModel renderModel);

    void fillContent(a aVar);

    Context getContext();

    ScopeExpressContainer getExpressRoot();

    int getLayer();

    String getScopeViewID();

    void onViewDestroy();

    void onViewPause(boolean z);

    void onViewResume(boolean z);

    void setExpressRoot(ScopeExpressContainer scopeExpressContainer);

    void setScopeViewID(String str);
}
