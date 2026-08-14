package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.LayoutModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RenderModel extends ASNPJsonResponseModel {

    /* JADX INFO: renamed from: id */
    @InterfaceC6439ng(key = "uid")
    private String f23080id;

    @InterfaceC6439ng(key = "")
    private InteractionModel interactionModel;

    @InterfaceC6439ng(key = "layer")
    private int layer;

    @InterfaceC6439ng(key = "")
    private LayoutModel layoutModel;

    @InterfaceC6439ng(key = "superView")
    private String superView;

    @InterfaceC6439ng(key = "")
    private ViewModel viewModel;

    public RenderModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getId() {
        return this.f23080id;
    }

    public InteractionModel getInteractionModel() {
        return this.interactionModel;
    }

    public int getLayer() {
        return this.layer;
    }

    public LayoutModel getLayoutModel() {
        return this.layoutModel;
    }

    public String getSuperView() {
        return this.superView;
    }

    public ViewModel getViewModel() {
        return this.viewModel;
    }
}
