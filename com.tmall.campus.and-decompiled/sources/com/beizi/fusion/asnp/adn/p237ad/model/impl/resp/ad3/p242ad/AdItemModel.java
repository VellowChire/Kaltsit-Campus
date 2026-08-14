package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad;

import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.AbstractC6607th;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BiddingModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.creative.CreativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.event.EventModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.notify.NotifyPropModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.RewardPropModel;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AdItemModel extends ASNPJsonResponseModel {
    public static final String DEFAULT_EVENT_TAG = "DEFAULT_EVENT";
    private static final String JSON_KEY_EVENT = "event";
    private String adnTraceTag;

    @InterfaceC6439ng(key = C4875g.f14994i)
    private BiddingModel3 bid;

    @InterfaceC6439ng(key = "bidId")
    private String bidId;

    @InterfaceC6439ng(key = "bindId")
    private String bindId;

    @InterfaceC6439ng(key = "category")
    private String category;

    @InterfaceC6439ng(key = "childAds")
    private List<AdItemModel> childAds;

    @InterfaceC6439ng(key = "creative")
    private CreativeModel creativeModel;

    @InterfaceC6439ng(key = "cur")
    private String cur;

    @InterfaceC6439ng(key = "dspId")
    private String dspId;

    @InterfaceC6439ng(key = "event")
    private List<EventModel> eventModels;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_exp)
    private long exp;

    @InterfaceC6439ng(key = "native")
    private NativeModel nativeModel;

    @InterfaceC6439ng(key = AgooConstants.MESSAGE_NOTIFICATION)
    private NotifyPropModel notify;

    @InterfaceC6439ng(key = "orderId")
    private String orderId;

    @InterfaceC6439ng(key = "parseTime")
    private long parseTime;

    @InterfaceC6439ng(key = "renderType")
    private int renderType;

    @InterfaceC6439ng(key = "report")
    private ReportModel3 report;

    @InterfaceC6439ng(key = "reqId")
    private String reqId;

    @InterfaceC6439ng(key = "rw")
    private RewardPropModel rewardPropModel;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AdItemModelWrapper extends AdItemModel {
        public AdItemModelWrapper(JSONObject jSONObject) {
            super(jSONObject);
        }

        public void recoverMonitor(List<EventModel> list) {
            ((AdItemModel) this).eventModels = list;
        }

        public void updateWrapperBasicInfo(String str, String str2) {
            ((AdItemModel) this).bindId = str;
            ((AdItemModel) this).category = str2;
        }

        public void updateWrapperNative(NativeModel nativeModel) {
            ((AdItemModel) this).nativeModel = nativeModel;
        }

        public void updateWrapperNotify(NotifyPropModel notifyPropModel) {
            ((AdItemModel) this).notify = notifyPropModel;
        }
    }

    public AdItemModel(JSONObject jSONObject) {
        super(jSONObject);
        this.parseTime = 0L;
        this.parseTime = System.currentTimeMillis();
    }

    private String generateAdnTraceTag() {
        JSONArray jSONArrayM23780a;
        JSONObject jSONObject = this.mJsonObject;
        return (jSONObject == null || (jSONArrayM23780a = AbstractC6495pg.m23780a(jSONObject, "event")) == null) ? AbstractC6607th.m24641a(DEFAULT_EVENT_TAG) : AbstractC6607th.m24641a(jSONArrayM23780a.toString());
    }

    public String getAdnTraceTag() {
        if (TextUtils.isEmpty(this.adnTraceTag)) {
            this.adnTraceTag = generateAdnTraceTag();
        }
        return this.adnTraceTag;
    }

    public String getBidId() {
        return this.bidId;
    }

    public BiddingModel3 getBiddingModel() {
        return this.bid;
    }

    public String getBindId() {
        return this.bindId;
    }

    public String getCategory() {
        return this.category;
    }

    public List<AdItemModel> getChildAds() {
        return this.childAds;
    }

    public CreativeModel getCreativeModel() {
        return this.creativeModel;
    }

    public String getCur() {
        return this.cur;
    }

    public String getDspId() {
        return this.dspId;
    }

    public List<EventModel> getEventModels() {
        return this.eventModels;
    }

    public long getExpired() {
        return this.exp + this.parseTime;
    }

    public NativeModel getNativeModel() {
        return this.nativeModel;
    }

    public NotifyPropModel getNotifyProp() {
        return this.notify;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public int getRenderType() {
        return this.renderType;
    }

    public ReportModel3 getReport() {
        return this.report;
    }

    public String getReqId() {
        return this.reqId;
    }

    public RewardPropModel getRewardPropModel() {
        return this.rewardPropModel;
    }

    public boolean isIndependentAd() {
        NativeModel nativeModel = this.nativeModel;
        return (nativeModel == null || nativeModel.getAsset() == null || this.nativeModel.getAsset().isEmpty()) ? false : true;
    }
}
