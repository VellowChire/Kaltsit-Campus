package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.spec.ReqSpecModel;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqItemModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "dlvy")
    private int dlvy;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_exp)
    private long exp;

    @InterfaceC6439ng(key = "ext")
    private JSONObject ext;

    @InterfaceC6439ng(key = "qty")
    private int qty;

    @InterfaceC6439ng(key = DXMsgConstant.DX_MSG_SPEC)
    private ReqSpecModel spec;

    public void setDlvy(int i) {
        this.dlvy = i;
    }

    public void setExp(long j) {
        this.exp = j;
    }

    public void setExt(JSONObject jSONObject) {
        this.ext = jSONObject;
    }

    public void setQty(int i) {
        this.qty = i;
    }

    public void setSpec(ReqSpecModel reqSpecModel) {
        this.spec = reqSpecModel;
    }
}
