package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.geo;

import androidx.annotation.NonNull;
import com.anythink.core.common.p157m.C4902f;
import com.beizi.fusion.InterfaceC6364ld;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.geo.ext.GeoExtModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ReqDeviceGeoModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "ext")
    private GeoExtModel ext;

    @InterfaceC6439ng(key = "lat")
    private float latitude;

    @InterfaceC6439ng(key = C4902f.f15101D)
    private float longitude;

    public ReqDeviceGeoModel(@NonNull InterfaceC6364ld interfaceC6364ld) {
        this.latitude = (float) interfaceC6364ld.mo22727a();
        this.longitude = (float) interfaceC6364ld.mo22728b();
        this.ext = new GeoExtModel(interfaceC6364ld.mo22730d(), interfaceC6364ld.mo22729c().m22732b());
    }
}
