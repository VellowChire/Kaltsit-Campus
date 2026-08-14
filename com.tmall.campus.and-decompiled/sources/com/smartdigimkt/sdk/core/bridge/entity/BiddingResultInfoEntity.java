package com.smartdigimkt.sdk.core.bridge.entity;

import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.p212d.p214b.C5255e;
import com.smartdigimkt.p1355k3.C18147b;

/* JADX INFO: loaded from: classes6.dex */
public class BiddingResultInfoEntity extends BaseInfoEntity {

    @DataField("ad_source_id")
    public String adSourceId;

    @DataField("adx_mtg_mix_type")
    public int adxMTGMixType;

    @DataField("a_r")
    public double adxRecoverRate;

    @DataField("cny_ecpm_api")
    public double cnyEcpmApi;

    @DataField("cur")
    public String curreny;

    @DataField("cur_rate")
    public double currenyRate;

    @DataField("burl")
    public String displayNoticeUrl;

    @DataField("burl_win")
    public String displayWinNoticeUrl;

    @DataField("ecpm_api")
    public double ecpmApi;

    @DataField(C4813k.f14665aT)
    public String ecpmEncInfo;

    @DataField("e_c_id")
    public int ecpmEncPvtKeyServerId;

    @DataField("err_code")
    public int errorCode;

    @DataField("err_msg")
    public String errorMsg;

    @DataField("expire")
    public long expireTime;

    @DataField("is_send_winurl")
    public boolean hasSendWinOrLossUrl;

    @DataField(UTConstant.Args.UT_PROPERTY_SUCCESS)
    public boolean isSuccess;

    @DataField("lurl")
    public String loseNoticeUrl;

    @DataField("nw_firm_id")
    public int networkFirmId;

    @DataField("unit_id")
    public String networkUnitId;

    @DataField(C4591p.a.f12165g)
    public String offerData;

    @DataField("origin_price")
    public double originPrice;

    @DataField("origin_request_id")
    public String originRequestId;

    @DataField("out_data_time")
    public long outDateTime;

    @DataField("deal_id")
    public String pmpOrderId;

    @DataField("deal_pri")
    public int pmpPriority;

    @DataField("deal_type_int")
    public int pmpType;

    @DataField("deal_type")
    public String pmpTypeString;

    @DataField(C4813k.f14638T)
    public String precision;

    @DataField(C5255e.a.f18114h)
    public Double price;

    @DataField("request_id")
    public String requestId;

    @DataField("req_url")
    public String requestUrl;

    @DataField("cny_e_c")
    public String rmbEcpmEncInfo;

    @DataField("cny_price")
    public double rmbPrice;

    @DataField(C4813k.f14687ap)
    public double sortPrice;

    @DataField(C4591p.a.f12161c)
    public String token;

    @DataField("tp_bid_id")
    public String tpBidId;

    @DataField("bd_type")
    public int useType;

    @DataField("nurl")
    public String winNoticeUrl;

    @DataField("x_c")
    public String x_c;

    public C18147b converToBiddingResult() {
        C18147b c18147b = new C18147b(this.isSuccess, this.sortPrice, this.price.doubleValue(), this.tpBidId, this.winNoticeUrl, this.loseNoticeUrl, this.displayNoticeUrl, this.errorMsg);
        c18147b.f67437e = this.token;
        c18147b.f67439g = this.winNoticeUrl;
        c18147b.f67440h = this.loseNoticeUrl;
        c18147b.f67438f = this.errorMsg;
        c18147b.f67463n = this.curreny;
        c18147b.f67464o = this.networkUnitId;
        c18147b.f67465p = this.networkFirmId;
        c18147b.f67462m = this.errorCode;
        c18147b.f67466q = this.expireTime;
        c18147b.f67467r = this.outDateTime;
        c18147b.f67473x = this.offerData;
        c18147b.f67468s = this.tpBidId;
        c18147b.f67474y = this.displayWinNoticeUrl;
        c18147b.f67475z = this.adSourceId;
        c18147b.f67445A = this.currenyRate;
        c18147b.f67446B = this.ecpmApi;
        c18147b.f67447C = this.cnyEcpmApi;
        c18147b.f67448D = this.precision;
        c18147b.f67469t = this.requestUrl;
        c18147b.f67443k = this.useType;
        c18147b.f67434b = this.originPrice;
        c18147b.f67444l = this.rmbPrice;
        c18147b.f67450F = this.adxRecoverRate;
        c18147b.f67449E = this.requestId;
        c18147b.f67455K = this.adxMTGMixType;
        c18147b.f67456L = this.pmpTypeString;
        c18147b.f67457M = this.pmpType;
        c18147b.f67458N = this.pmpOrderId;
        c18147b.f67459O = this.pmpPriority;
        c18147b.f67442j = this.originRequestId;
        c18147b.f67460P = this.x_c;
        c18147b.f67452H = this.ecpmEncInfo;
        c18147b.f67454J = this.rmbEcpmEncInfo;
        c18147b.f67453I = this.ecpmEncPvtKeyServerId;
        return c18147b;
    }
}
