package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.publish.p244ad.unified.view.ASNPUnifiedExpressContainer;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.yc */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6787yc extends InterfaceC6334kb {

    /* JADX INFO: renamed from: com.beizi.fusion.yc$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6787yc m26148a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
            return new C6790yf(context, adItemModel, abstractC6138da, adTraceModel);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo26142a(Activity activity, ASNPUnifiedExpressContainer aSNPUnifiedExpressContainer, List list);

    /* JADX INFO: renamed from: c */
    List mo26143c();

    /* JADX INFO: renamed from: d */
    InterfaceC6170ef mo26144d();

    /* JADX INFO: renamed from: g */
    String mo26145g();

    String getAdLogoUrl();

    String getDesc();

    String getIconUrl();

    String getTitle();

    /* JADX INFO: renamed from: h */
    String mo26146h();

    /* JADX INFO: renamed from: i */
    EnumC6618u0 mo26147i();
}
