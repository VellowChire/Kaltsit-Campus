package com.beizi.fusion.asnp.adn.p237ad.model.impl.trace;

import android.net.Uri;
import com.beizi.fusion.AbstractC6138da;
import com.beizi.fusion.AbstractC6530qn;
import com.beizi.fusion.AbstractC6561s;
import com.beizi.fusion.C6215g3;
import com.beizi.fusion.C6645v;
import com.beizi.fusion.EnumC6127d;
import com.beizi.fusion.EnumC6424n1;
import com.beizi.fusion.InterfaceC6366lf;
import com.beizi.fusion.InterfaceC6657vb;
import com.beizi.fusion.InterfaceC6817ze;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BiddingModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.creative.CreativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.CSensorModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.TSensorModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AdTraceModel implements InterfaceC6657vb {
    private boolean byCacheAd;
    private CSensorModel cSensorModel;
    private boolean callbackExposure;
    private boolean callbackShown;
    private String dspID;
    private final EnumC6127d mAdType;
    private String mBidResult;
    private String mCacheSession;
    private int mClickMonitorDelay;
    private String mComplain;
    private String mCreateID;
    private String mCurrency;
    private EnumC6424n1 mError;
    private String mInteractiveID;
    private int mInteractiveType;
    private String mMaterialID;
    private final long mMaxTimeout;
    private String mOrderID;
    private long mRecordExposureTime;
    private long mRecordShownTime;
    private final int mRequestCount;
    private long mRequestStartTs;
    private String mRequestTracSerialID;
    private String mSchemeID;
    private final String mSpaceID;
    private String mStrategyMD5;
    private String mWinPrice;
    private double price;
    private InterfaceC6366lf recorder;
    private List<InterfaceC6817ze> sensorRecorderList;
    private Map<String, Object> switch4VInfo;
    private TSensorModel tSensorModel;
    private long videoDuration;
    private String videoExtCustomData;
    private String videoExtUserID;

    public AdTraceModel(AbstractC6138da abstractC6138da) {
        this.mRequestStartTs = -1L;
        this.mRecordShownTime = 0L;
        this.mRecordExposureTime = 0L;
        this.callbackExposure = false;
        this.callbackShown = false;
        this.mInteractiveType = -1;
        this.sensorRecorderList = new ArrayList();
        this.switch4VInfo = new HashMap();
        this.mAdType = abstractC6138da.m20682b();
        this.mSpaceID = abstractC6138da.m20687g();
        this.mRequestCount = abstractC6138da.m20681a();
        this.mMaxTimeout = abstractC6138da.m20688h();
        this.mRequestTracSerialID = AbstractC6530qn.m24024a();
        Map mapM20683c = abstractC6138da.m20683c();
        if (mapM20683c != null) {
            this.videoExtUserID = AbstractC6561s.m24339a(mapM20683c, "rwUserId");
            this.videoExtCustomData = Uri.encode(C6215g3.m21308c(AbstractC6561s.m24339a(mapM20683c, "rwCustomData")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getSensorRecord$0(InterfaceC6817ze interfaceC6817ze, InterfaceC6817ze interfaceC6817ze2) {
        long jMo23544b = interfaceC6817ze.mo23544b();
        long jMo23544b2 = interfaceC6817ze2.mo23544b();
        if (jMo23544b == 0 && jMo23544b2 == 0) {
            return 0;
        }
        if (jMo23544b == 0) {
            return 1;
        }
        if (jMo23544b2 == 0) {
            return -1;
        }
        return Long.compare(jMo23544b, jMo23544b2);
    }

    private void parseBidInfo(AdItemModel adItemModel) {
        if (adItemModel != null) {
            BiddingModel3 biddingModel = adItemModel.getBiddingModel();
            if (biddingModel != null) {
                this.price = biddingModel.getPrice();
            }
            this.dspID = adItemModel.getDspId();
            this.mCacheSession = adItemModel.getReqId();
            this.mOrderID = adItemModel.getOrderId();
            CreativeModel creativeModel = adItemModel.getCreativeModel();
            if (creativeModel != null) {
                this.mCreateID = creativeModel.getCreativeId();
                this.mMaterialID = creativeModel.getMaterialID();
            }
            NativeModel nativeModel = adItemModel.getNativeModel();
            if (nativeModel != null) {
                this.mSchemeID = nativeModel.getRenderId();
                this.mInteractiveID = nativeModel.getInteractionId();
            }
        }
    }

    public synchronized void addSensorRecorder(InterfaceC6817ze interfaceC6817ze) {
        this.sensorRecorderList.add(interfaceC6817ze);
    }

    public void bindBidModelInfo(AdItemModel adItemModel) {
        parseBidInfo(adItemModel);
    }

    public void bindInitConfigInfo(C6645v c6645v) {
        String string;
        List<String> listM24826i = c6645v.m24826i();
        if (listM24826i != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (String str : listM24826i) {
                sb.append("\"");
                sb.append(str);
                sb.append("\"");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.replace(sb.length() - 1, sb.length(), "]");
            string = sb.toString();
        } else {
            string = "[\"CNY\"]";
        }
        this.mCurrency = string;
    }

    public EnumC6127d getAdType() {
        return this.mAdType;
    }

    public String getBidResult() {
        return this.mBidResult;
    }

    public int getByCacheAd() {
        return this.byCacheAd ? 1 : 0;
    }

    public CSensorModel getCSensorModel() {
        return this.cSensorModel;
    }

    public String getCacheRequestTraceSessionID() {
        return this.mCacheSession;
    }

    public int getClickMonitorDelay() {
        return this.mClickMonitorDelay;
    }

    public String getComplain() {
        return this.mComplain;
    }

    public String getCreateID() {
        return this.mCreateID;
    }

    public String getCurrency() {
        return this.mCurrency;
    }

    public long getCurrentTripTime() {
        if (this.mRequestStartTs != -1) {
            return System.currentTimeMillis() - this.mRequestStartTs;
        }
        return -1L;
    }

    public String getDspID() {
        return this.dspID;
    }

    public int getErrorCode() {
        EnumC6424n1 enumC6424n1 = this.mError;
        if (enumC6424n1 != null) {
            return enumC6424n1.m23155b();
        }
        return -1;
    }

    public String getErrorMessage() {
        EnumC6424n1 enumC6424n1 = this.mError;
        return enumC6424n1 != null ? enumC6424n1.m23156c() : "";
    }

    public long getExposureTimestamp() {
        return this.mRecordExposureTime;
    }

    public String getInteractionID() {
        return this.mInteractiveID;
    }

    public int getInteractiveType() {
        return this.mInteractiveType;
    }

    public String getMaterialID() {
        return this.mMaterialID;
    }

    public long getMaxTimeout() {
        return this.mMaxTimeout;
    }

    public String getOrderID() {
        return this.mOrderID;
    }

    public double getPrice() {
        return this.price;
    }

    public int getRequestCount() {
        return this.mRequestCount;
    }

    public String getRequestTracSessionID() {
        return this.mRequestTracSerialID;
    }

    public String getSchemeID() {
        return this.mSchemeID;
    }

    public synchronized InterfaceC6817ze.c getSensorRecord() {
        List<InterfaceC6817ze> list = this.sensorRecorderList;
        if (list != null && !list.isEmpty()) {
            Collections.sort(this.sensorRecorderList, new Comparator() { // from class: com.beizi.fusion.asnp.adn.ad.model.impl.trace.AdTraceModel$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AdTraceModel.lambda$getSensorRecord$0((InterfaceC6817ze) obj, (InterfaceC6817ze) obj2);
                }
            });
            InterfaceC6817ze interfaceC6817ze = this.sensorRecorderList.get(0);
            if (interfaceC6817ze != null) {
                return interfaceC6817ze.mo23542a();
            }
        }
        return null;
    }

    public long getShownTimestamp() {
        return this.mRecordShownTime;
    }

    public String getSpaceID() {
        return this.mSpaceID;
    }

    public String getStrategyMD5() {
        return this.mStrategyMD5;
    }

    public Map<String, Object> getSwitch4VInfo() {
        return this.switch4VInfo;
    }

    public TSensorModel getTSensorModel() {
        return this.tSensorModel;
    }

    public long getVideoDuration() {
        return this.videoDuration;
    }

    public String getVideoExtCustomData() {
        return this.videoExtCustomData;
    }

    public String getVideoExtUserID() {
        return this.videoExtUserID;
    }

    public InterfaceC6366lf.b getViewRecorder() {
        InterfaceC6366lf interfaceC6366lf = this.recorder;
        if (interfaceC6366lf != null) {
            return interfaceC6366lf.mo20785a();
        }
        return null;
    }

    public String getWinPrice() {
        return this.mWinPrice;
    }

    public boolean isCallbackExposure() {
        return this.callbackExposure;
    }

    public boolean isCallbackShown() {
        return this.callbackShown;
    }

    public void recordExposureTimestamp() {
        if (this.mRecordExposureTime == 0) {
            this.mRecordExposureTime = System.currentTimeMillis();
        }
    }

    public void recordShownTimestamp() {
        if (this.mRecordShownTime == 0) {
            this.mRecordShownTime = System.currentTimeMillis();
        }
    }

    public void setBidResult(String str) {
        this.mBidResult = str;
    }

    public void setByCacheAd(boolean z) {
        this.byCacheAd = z;
    }

    public void setCSensorModel(CSensorModel cSensorModel) {
        this.cSensorModel = cSensorModel;
    }

    public void setCallbackExposure() {
        this.callbackExposure = true;
    }

    public void setCallbackShown() {
        this.callbackShown = true;
    }

    public void setClickDelay(int i) {
        this.mClickMonitorDelay = i;
    }

    public void setComplain(String str) {
        this.mComplain = str;
    }

    public void setInteractiveType(int i) {
        this.mInteractiveType = i;
    }

    public void setRecorder(InterfaceC6366lf interfaceC6366lf) {
        this.recorder = interfaceC6366lf;
    }

    public void setRequestFailInfo(EnumC6424n1 enumC6424n1) {
        this.mError = enumC6424n1;
    }

    public void setRequestStartTs(long j) {
        this.mRequestStartTs = j;
    }

    public void setStrategyMD5(String str) {
        this.mStrategyMD5 = str;
    }

    public void setSwitch4VInfo(int i) {
        this.switch4VInfo.put("rollback4v", Integer.valueOf(i));
    }

    public void setTSensorModel(TSensorModel tSensorModel) {
        this.tSensorModel = tSensorModel;
    }

    public void setVideoDuration(long j) {
        this.videoDuration = j;
    }

    public void setWinPrice(String str) {
        this.mWinPrice = str;
    }

    public void updateS2SRequestSerialID(String str) {
        this.mRequestTracSerialID = str;
    }

    /* JADX INFO: renamed from: deepCopy, reason: merged with bridge method [inline-methods] */
    public AdTraceModel m86978deepCopy() {
        return new AdTraceModel(this);
    }

    private AdTraceModel(AdTraceModel adTraceModel) {
        this.mRequestStartTs = -1L;
        this.mRecordShownTime = 0L;
        this.mRecordExposureTime = 0L;
        this.callbackExposure = false;
        this.callbackShown = false;
        this.mInteractiveType = -1;
        this.sensorRecorderList = new ArrayList();
        this.switch4VInfo = new HashMap();
        this.mAdType = adTraceModel.mAdType;
        this.mMaxTimeout = adTraceModel.mMaxTimeout;
        this.mRequestCount = adTraceModel.mRequestCount;
        this.mSpaceID = adTraceModel.mSpaceID;
        this.mRequestStartTs = adTraceModel.mRequestStartTs;
        this.mRequestTracSerialID = adTraceModel.mRequestTracSerialID;
        this.mRecordShownTime = adTraceModel.mRecordShownTime;
        this.mRecordExposureTime = adTraceModel.mRecordExposureTime;
        this.callbackExposure = adTraceModel.callbackExposure;
        this.callbackShown = adTraceModel.callbackShown;
        this.mMaterialID = adTraceModel.mMaterialID;
        this.mCurrency = adTraceModel.mCurrency;
        this.mComplain = adTraceModel.mComplain;
        this.mCreateID = adTraceModel.mCreateID;
        this.mOrderID = adTraceModel.mOrderID;
        this.mError = adTraceModel.mError;
        this.price = adTraceModel.price;
        this.dspID = adTraceModel.dspID;
        this.mInteractiveType = adTraceModel.mInteractiveType;
        this.mSchemeID = adTraceModel.mSchemeID;
        this.mWinPrice = adTraceModel.mWinPrice;
        this.mBidResult = adTraceModel.mBidResult;
        this.recorder = adTraceModel.recorder;
        this.sensorRecorderList = adTraceModel.sensorRecorderList;
        this.mClickMonitorDelay = adTraceModel.mClickMonitorDelay;
        this.mCacheSession = adTraceModel.mCacheSession;
        this.mStrategyMD5 = adTraceModel.mStrategyMD5;
        this.mInteractiveID = adTraceModel.mInteractiveID;
        this.tSensorModel = adTraceModel.tSensorModel;
        this.cSensorModel = adTraceModel.cSensorModel;
        this.videoExtCustomData = adTraceModel.videoExtCustomData;
        this.videoExtUserID = adTraceModel.videoExtUserID;
        this.byCacheAd = adTraceModel.byCacheAd;
        this.videoDuration = adTraceModel.videoDuration;
        this.switch4VInfo = adTraceModel.switch4VInfo;
    }
}
