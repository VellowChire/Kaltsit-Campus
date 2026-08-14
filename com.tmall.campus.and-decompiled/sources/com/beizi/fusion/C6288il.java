package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.cache.p239ad.pre.model.PreCacheAdModel;
import com.beizi.fusion.asnp.adn.p237ad.cache.p239ad.pre.model.PreCacheSpaceAdModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.il */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6288il extends AbstractRunnableC6139db {
    public C6288il(Context context, String str) {
        super(context, str);
    }

    @Override // com.beizi.fusion.AbstractRunnableC6139db
    /* JADX INFO: renamed from: a */
    public void mo20709a(String str) {
        JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
        AbstractC6495pg.m23785a(jSONObjectM23789b, "result", AbstractC6495pg.m23788b(str));
        List<PreCacheSpaceAdModel> listM19871a = new PreCacheAdModel(jSONObjectM23789b).m19871a();
        C5986a c5986a = (C5986a) C6071b.m20058a().m25701b(this.f23546b);
        for (PreCacheSpaceAdModel preCacheSpaceAdModel : listM19871a) {
            if (preCacheSpaceAdModel != null) {
                String strM19873b = preCacheSpaceAdModel.m19873b();
                AdResponseModel adResponseModelM19872a = preCacheSpaceAdModel.m19872a();
                if (!TextUtils.isEmpty(strM19873b) && adResponseModelM19872a != null) {
                    c5986a.m19375a(strM19873b, adResponseModelM19872a);
                }
            }
        }
    }
}
