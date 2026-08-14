package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;

/* JADX INFO: renamed from: com.beizi.fusion.ha */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6250ha extends AbstractC6083bb {
    public AbstractC6250ha(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public String mo19384a(ConfigResponseModel configResponseModel) {
        if (configResponseModel != null && configResponseModel.getRequestUrl() != null) {
            String adURL = configResponseModel.getRequestUrl().getAdURL();
            if (!TextUtils.isEmpty(adURL)) {
                return adURL;
            }
        }
        return m21807a();
    }

    /* JADX INFO: renamed from: a */
    private String m21807a() {
        String str;
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f23200a);
        if (c6211g == null) {
            return null;
        }
        C6645v c6645vM21260a = c6211g.m21260a();
        if (c6645vM21260a != null && c6645vM21260a.m24842z()) {
            str = "aHR0cHM6Ly9zZGstYXBpLmFkbi1wbHVzLmNvbS5jbi9hcGkvdjMvYWQvZ2V0QWQ=";
        } else {
            str = "aHR0cDovL3Nkay1hcGkuYWRuLXBsdXMuY29tLmNuL2FwaS92My9hZC9nZXRBZA==";
        }
        return C6215g3.m21309c(str.getBytes());
    }
}
