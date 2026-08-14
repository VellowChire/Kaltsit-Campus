package com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev;

import com.amap.api.services.district.DistrictSearchQuery;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.beizi.fusion.InterfaceC5999ac;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.ASNPJsonRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.ext.ReqDeviceExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.geo.ReqDeviceGeoModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReqDeviceModel extends ASNPJsonRequestModel {

    @InterfaceC6439ng(key = "brand")
    private String brand;

    @InterfaceC6439ng(key = "carrier")
    private String carrier;

    @InterfaceC6439ng(key = "contype")
    private String connectType;

    @InterfaceC6439ng(key = DistrictSearchQuery.KEYWORDS_COUNTRY)
    private String country;

    @InterfaceC6439ng(key = IAdInterListener.AdReqParam.HEIGHT)
    private int deviceHeight;

    @InterfaceC6439ng(key = "w")
    private int deviceWidth;

    @InterfaceC6439ng(key = "ext")
    private ReqDeviceExtModel ext;

    @InterfaceC6439ng(key = "geo")
    private ReqDeviceGeoModel geo;

    @InterfaceC6439ng(key = "lang")
    private String language;

    @InterfaceC6439ng(key = "lmt")
    private int lmt;

    @InterfaceC6439ng(key = "make")
    private String make;

    @InterfaceC6439ng(key = "model")
    private String model;

    /* JADX INFO: renamed from: os */
    @InterfaceC6439ng(key = "os")
    private int f23075os;

    @InterfaceC6439ng(key = "osv")
    private String osVersion;

    @InterfaceC6439ng(key = "ppi")
    private float ppi;

    @InterfaceC6439ng(key = "pxratio")
    private float pxRatio;

    @InterfaceC6439ng(key = "tzone")
    private String timezone;

    @InterfaceC6439ng(key = "type")
    private int type;

    /* JADX INFO: renamed from: ua */
    @InterfaceC6439ng(key = "ua")
    private String f23076ua;

    public ReqDeviceModel(InterfaceC5999ac interfaceC5999ac) {
        if (interfaceC5999ac != null) {
            this.type = interfaceC5999ac.mo19512y();
            this.f23076ua = interfaceC5999ac.mo19491d();
            this.make = interfaceC5999ac.mo19492e();
            this.brand = interfaceC5999ac.mo19495h();
            this.model = interfaceC5999ac.mo19494g();
            this.f23075os = interfaceC5999ac.mo19481B();
            this.osVersion = interfaceC5999ac.mo19497j();
            this.deviceWidth = interfaceC5999ac.mo19482C();
            this.deviceHeight = interfaceC5999ac.mo19508u();
            this.ppi = interfaceC5999ac.mo19498k();
            this.pxRatio = interfaceC5999ac.mo19496i();
            this.language = interfaceC5999ac.mo19483D();
            this.carrier = interfaceC5999ac.mo19504q();
            this.connectType = String.valueOf(interfaceC5999ac.mo19486a());
            this.timezone = interfaceC5999ac.mo19485F();
            this.country = interfaceC5999ac.mo19506s();
        }
    }

    public void setExtModel(ReqDeviceExtModel reqDeviceExtModel) {
        this.ext = reqDeviceExtModel;
    }

    public void setGeoModel(ReqDeviceGeoModel reqDeviceGeoModel) {
        this.geo = reqDeviceGeoModel;
    }

    public void setLmt(int i) {
        this.lmt = i;
    }
}
