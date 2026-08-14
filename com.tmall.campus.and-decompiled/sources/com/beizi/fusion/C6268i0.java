package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.i0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6268i0 implements InterfaceC6655v9 {

    /* JADX INFO: renamed from: a */
    private final Context f24521a;

    /* JADX INFO: renamed from: b */
    private final Map f24522b = new HashMap();

    public C6268i0(Context context) {
        this.f24521a = context.getApplicationContext();
    }

    @Override // com.beizi.fusion.InterfaceC6655v9
    /* JADX INFO: renamed from: a */
    public void mo21974a(AdItemModel adItemModel) {
        if (adItemModel != null) {
            String adnTraceTag = adItemModel.getAdnTraceTag();
            if (TextUtils.isEmpty(adnTraceTag) || this.f24522b.containsKey(adnTraceTag)) {
                return;
            }
            C6173ei c6173ei = new C6173ei(this.f24521a);
            c6173ei.m21069a(adItemModel);
            this.f24522b.put(adnTraceTag, c6173ei);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6655v9
    /* JADX INFO: renamed from: a */
    public void mo21975a(InterfaceC6813za interfaceC6813za, AdTraceModel adTraceModel, String str) {
        C6173ei c6173ei;
        if (this.f24522b.get(str) == null || (c6173ei = (C6173ei) this.f24522b.get(str)) == null || !c6173ei.m21071a()) {
            return;
        }
        c6173ei.m21070a(interfaceC6813za, adTraceModel);
    }
}
