package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AMPSExtraAdInfoLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AMPSExtraLog extends AnalyseAdEventLog {

    @InterfaceC6439ng(key = "ad_info")
    private List<AMPSExtraAdInfoLog> adInfoList;

    @InterfaceC6439ng(key = "ad_view_request_id")
    private String adViewRequestID;

    @InterfaceC6439ng(key = "browse_time")
    private String browseTime;

    @InterfaceC6439ng(key = "s_custom_data")
    private String customData;

    @InterfaceC6439ng(key = "ecpm")
    private String ecpm;

    @InterfaceC6439ng(key = "entry_price")
    private String entryPrice;

    @InterfaceC6439ng(key = "floor_price")
    private String floorPrice;

    @InterfaceC6439ng(key = "first_order_price")
    private String fop;

    @InterfaceC6439ng(key = "is_peak")
    private String isPeak;

    @InterfaceC6439ng(key = "bid_seat_id")
    private String mBidSeatID;

    @InterfaceC6439ng(key = "bid_space_id")
    private String mBidSpaceID;

    @InterfaceC6439ng(key = "bid_type")
    private String mBidType;

    @InterfaceC6439ng(key = "s_app_id")
    private String mChannelAppID;

    @InterfaceC6439ng(key = "s_space_id")
    private String mChannelSpaceID;

    @InterfaceC6439ng(key = "is_hit_auction")
    private String mHitAuction;

    @InterfaceC6439ng(key = "is_last_look")
    private String mLastLook;

    @InterfaceC6439ng(key = "load_type")
    private String mLoadType;

    @InterfaceC6439ng(key = "loss_reason")
    private String mLossReason;

    @InterfaceC6439ng(key = "minor")
    private String mMinor;

    @InterfaceC6439ng(key = "notice_price")
    private String mNoticePrice;

    @InterfaceC6439ng(key = "real_price")
    private String mRealPrice;

    @InterfaceC6439ng(key = "seat_id")
    private String mSeatID;

    @InterfaceC6439ng(key = "s_time_out")
    private String mTimeout;

    @InterfaceC6439ng(key = "peak_space_id")
    private String peakSpaceID;

    @InterfaceC6439ng(key = "request_uuid")
    private String requestUUID;

    @InterfaceC6439ng(key = "second_order_price")
    private String sop;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AMPSAnalyseAdEventLogWrapper extends AnalyseSimpleLog.AnalyseSimpleLogWrapper implements InterfaceC6325k2.a {

        @InterfaceC6439ng(key = "ad_info")
        private List<AMPSExtraAdInfoLog.AMPSExtraAdInfoLogWrapper> adInfoList;

        @InterfaceC6439ng(key = "ad_view_request_id")
        private String adViewRequestID;

        @InterfaceC6439ng(key = "browse_time")
        private String browseTime;

        @InterfaceC6439ng(key = "s_custom_data")
        private String customData;

        @InterfaceC6439ng(key = "ecpm")
        private String ecpm;

        @InterfaceC6439ng(key = "entry_price")
        private String entryPrice;

        @InterfaceC6439ng(key = "floor_price")
        private String floorPrice;

        @InterfaceC6439ng(key = "first_order_price")
        private String fop;

        @InterfaceC6439ng(key = "is_peak")
        private String isPeak;

        @InterfaceC6439ng(key = "bid_seat_id")
        private String mBidSeatID;

        @InterfaceC6439ng(key = "bid_space_id")
        private String mBidSpaceID;

        @InterfaceC6439ng(key = "bid_type")
        private String mBidType;

        @InterfaceC6439ng(key = "s_app_id")
        private String mChannelAppID;

        @InterfaceC6439ng(key = "s_space_id")
        private String mChannelSpaceID;

        @InterfaceC6439ng(key = "is_hit_auction")
        private String mHitAuction;

        @InterfaceC6439ng(key = "is_last_look")
        private String mLastLook;

        @InterfaceC6439ng(key = "load_type")
        private String mLoadType;

        @InterfaceC6439ng(key = "loss_reason")
        private String mLossReason;

        @InterfaceC6439ng(key = "minor")
        private String mMinor;

        @InterfaceC6439ng(key = "notice_price")
        private String mNoticePrice;

        @InterfaceC6439ng(key = "real_price")
        private String mRealPrice;

        @InterfaceC6439ng(key = "seat_id")
        private String mSeatID;

        @InterfaceC6439ng(key = "s_time_out")
        private String mTimeout;

        @InterfaceC6439ng(key = "peak_space_id")
        private String peakSpaceID;

        @InterfaceC6439ng(key = "request_uuid")
        private String requestUUID;

        @InterfaceC6439ng(key = "second_order_price")
        private String sop;

        public AMPSAnalyseAdEventLogWrapper(AMPSExtraLog aMPSExtraLog) {
            super(aMPSExtraLog);
            this.mChannelAppID = aMPSExtraLog.mChannelAppID;
            this.mChannelSpaceID = aMPSExtraLog.mChannelSpaceID;
            this.mSeatID = aMPSExtraLog.mSeatID;
            this.mTimeout = aMPSExtraLog.mTimeout;
            this.mBidType = aMPSExtraLog.mBidType;
            this.mLoadType = aMPSExtraLog.mLoadType;
            this.mHitAuction = aMPSExtraLog.mHitAuction;
            this.mLastLook = aMPSExtraLog.mLastLook;
            this.mNoticePrice = aMPSExtraLog.mNoticePrice;
            this.mLossReason = aMPSExtraLog.mLossReason;
            this.mRealPrice = aMPSExtraLog.mRealPrice;
            this.mBidSeatID = aMPSExtraLog.mBidSeatID;
            this.mBidSpaceID = aMPSExtraLog.mBidSpaceID;
            this.mMinor = aMPSExtraLog.mMinor;
            this.ecpm = aMPSExtraLog.ecpm;
            this.fop = aMPSExtraLog.fop;
            this.sop = aMPSExtraLog.sop;
            this.floorPrice = aMPSExtraLog.floorPrice;
            this.customData = aMPSExtraLog.customData;
            this.isPeak = aMPSExtraLog.isPeak;
            this.peakSpaceID = aMPSExtraLog.peakSpaceID;
            this.browseTime = aMPSExtraLog.browseTime;
            this.entryPrice = aMPSExtraLog.entryPrice;
            this.requestUUID = aMPSExtraLog.requestUUID;
            this.adViewRequestID = aMPSExtraLog.adViewRequestID;
            if (aMPSExtraLog.adInfoList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = aMPSExtraLog.adInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AMPSExtraAdInfoLog) it.next()).m19954a());
                }
                this.adInfoList = arrayList;
            }
        }
    }

    public AMPSExtraLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    @Override // com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdEventLog
    /* JADX INFO: renamed from: c */
    public InterfaceC6325k2.a mo19981c() {
        return new AMPSAnalyseAdEventLogWrapper(this);
    }
}
