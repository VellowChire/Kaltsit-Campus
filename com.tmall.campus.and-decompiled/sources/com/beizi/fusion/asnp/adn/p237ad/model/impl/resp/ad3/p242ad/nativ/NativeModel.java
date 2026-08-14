package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.IncomeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.tmall.campus.bill.bean.BillItem;
import io.unicorn.embedding.android.FlutterActivityLaunchConfigs;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeModel extends ASNPJsonResponseModel {
    public static final String JSON_KEY_SCHEME = "scheme";

    @InterfaceC6439ng(key = FlutterActivityLaunchConfigs.EXTRA_RENDER_TYPE_ASSET)
    private List<AssetModel> asset;

    @InterfaceC6439ng(key = "dwinfo")
    private DownloadInfoModel downloadInfo;

    @InterfaceC6439ng(key = BillItem.TYPE_INCOME)
    private IncomeModel income;

    @InterfaceC6439ng(key = "interactionId")
    private String interactionId;

    @InterfaceC6439ng(key = "link")
    private LinkModel link;

    @InterfaceC6439ng(key = JSON_KEY_SCHEME)
    private List<RenderModel> render;

    @InterfaceC6439ng(key = "schemeId")
    private String renderId;

    @InterfaceC6439ng(key = "rotationUpdate")
    private int rotation;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class NativeModelWrapper extends NativeModel {
        public NativeModelWrapper(JSONObject jSONObject) {
            super(jSONObject);
        }

        public void updateWrapperScheme(List<RenderModel> list) {
            ((NativeModel) this).render = list;
        }
    }

    public NativeModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public List<AssetModel> getAsset() {
        return this.asset;
    }

    public DownloadInfoModel getDownloadInfo() {
        return this.downloadInfo;
    }

    public IncomeModel getIncome() {
        return this.income;
    }

    public String getInteractionId() {
        return this.interactionId;
    }

    public LinkModel getLink() {
        return this.link;
    }

    public List<RenderModel> getRender() {
        return this.render;
    }

    public String getRenderId() {
        return this.renderId;
    }

    public int getRotation() {
        return this.rotation;
    }
}
