package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.geo.ext;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class GeoExtModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "coordinate")
    private String coordinateType;

    @InterfaceC6439ng(key = "timestamp")
    private long timestamp;

    public GeoExtModel(long j, String str) {
        this.coordinateType = str;
        this.timestamp = j;
    }
}
