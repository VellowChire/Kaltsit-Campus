package com.smartdigimkt.sdk.core.bridge.entity;

import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1337h3.C18016a;

/* JADX INFO: loaded from: classes6.dex */
public class RequestInfoEntity extends BaseInfoEntity {

    @DataField("adsource_id")
    public String adsourceId;

    @DataField(C4591p.a.f12161c)
    public String bidId;

    @DataField("bid_result_out_date_time")
    public long bidResultOutDateTime;

    @DataField(C4902f.f15179bB)
    public int channelFrom;

    @DataField("format")
    public int format;

    @DataField("group_id")
    public int groupId;

    @DataField("max_exclude_id_size")
    public int maxExcludeIdSize;

    @DataField("max_install_id_size")
    public int maxInstallIdSize;

    @DataField("mtg_mix_format")
    public int mtgMixFormat = -1;

    @DataField("network_firm_id")
    public int networkFirmId;

    @DataField("network_name")
    public String networkName;

    @DataField("origin_request_id")
    public String originRequestId;

    @DataField("placement_id")
    public String placementId;

    @DataField("request_id")
    public String requestId;

    @DataField("request_url")
    public String requestUrl;

    @DataField("tp_bid_id")
    public String tpBidId;

    @DataField("traffic_group_id")
    public int trafficGroupId;

    @DataField("unit_group_content")
    public String unitGroupContent;

    @DataField("x_c")
    public String x_c;

    public C18016a convertToBaseAdRequestInfo() {
        C18016a c18016a = new C18016a();
        c18016a.f66588a = this.placementId;
        c18016a.f66589b = this.format;
        c18016a.f66590c = this.trafficGroupId;
        c18016a.f66591d = this.groupId;
        c18016a.f66592e = this.adsourceId;
        c18016a.f66593f = this.requestId;
        c18016a.f66594g = this.originRequestId;
        c18016a.f66595h = this.x_c;
        c18016a.f66596i = this.bidId;
        c18016a.f66597j = this.networkFirmId;
        c18016a.f66598k = this.tpBidId;
        c18016a.f66599l = this.channelFrom;
        c18016a.f66600m = this.unitGroupContent;
        c18016a.f66601n = this.bidResultOutDateTime;
        c18016a.f66602o = this.requestUrl;
        c18016a.f66603p = this.maxInstallIdSize;
        c18016a.f66604q = this.maxExcludeIdSize;
        return c18016a;
    }
}
