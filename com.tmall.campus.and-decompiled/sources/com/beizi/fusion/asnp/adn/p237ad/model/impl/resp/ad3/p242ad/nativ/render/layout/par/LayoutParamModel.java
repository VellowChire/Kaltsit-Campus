package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.par;

import android.text.TextUtils;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.taobao.android.dinamic.DinamicConstant;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LayoutParamModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = DinamicConstant.DEFAULT_TEMPLATE_TYPE)
    private String layout;

    @InterfaceC6439ng(key = "reference")
    private String reference;

    @InterfaceC6439ng(key = "size")
    private String size;

    public LayoutParamModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getLayout() {
        return this.layout;
    }

    public String getReference() {
        return this.reference;
    }

    public String getSize() {
        return this.size;
    }

    public float getSizeDp() {
        return AbstractC6531qo.m24044h(this.size);
    }

    public float getSizePercent() {
        return AbstractC6531qo.m24047k(this.size);
    }

    public boolean usePercent() {
        if (TextUtils.isEmpty(this.size)) {
            return false;
        }
        return this.size.contains("%");
    }
}
