package p007cj.mobile.p015wm.common.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class SdkThirdPlatformAdslotConfig {
    public static final int BIDDING = 2;
    public static final int SORT_TYPE_FLOOR = 1;
    public static final int SORT_TYPE_PRICE = 2;
    public static final int TARGET_PRICE = 1;
    public int biddingType;
    public int cacheTime;
    public double dspBidPrice;
    public boolean enableRotate;
    public boolean enableShake;
    public boolean enableSlide;
    public double gapRatio;
    public double mediaBidPrice;
    public double priceRatio;
    public int sortType;
    public String thirdAppId;
    public String thirdSlotAppKey;

    @Deprecated
    public String thirdSlotConfig;
    public String thirdSlotId;
    public int thirdSlotIdKey;
    public int thirdSlotType;

    /* JADX INFO: renamed from: v */
    public String f4276v;

    @Deprecated
    public int weight;
    public int weightRatio;

    public int getBiddingType() {
        return this.biddingType;
    }

    public int getCacheTime() {
        return this.cacheTime;
    }

    public double getDspBidPrice() {
        return this.dspBidPrice;
    }

    public double getGapRatio() {
        return this.gapRatio;
    }

    public double getMediaBidPrice() {
        return this.mediaBidPrice;
    }

    public double getPriceRatio() {
        return this.priceRatio;
    }

    public int getSortType() {
        return this.sortType;
    }

    public String getThirdAppId() {
        return this.thirdAppId;
    }

    public String getThirdSlotAppKey() {
        return this.thirdSlotAppKey;
    }

    @Deprecated
    public String getThirdSlotConfig() {
        return this.thirdSlotConfig;
    }

    public String getThirdSlotId() {
        return this.thirdSlotId;
    }

    public int getThirdSlotIdKey() {
        return this.thirdSlotIdKey;
    }

    public int getThirdSlotType() {
        return this.thirdSlotType;
    }

    public String getV() {
        return this.f4276v;
    }

    @Deprecated
    public int getWeight() {
        return this.weight;
    }

    public int getWeightRatio() {
        return this.weightRatio;
    }

    public boolean isEnableRotate() {
        return this.enableRotate;
    }

    public boolean isEnableShake() {
        return this.enableShake;
    }

    public boolean isEnableSlide() {
        return this.enableSlide;
    }

    public void setBiddingType(int i) {
        this.biddingType = i;
    }

    public void setCacheTime(int i) {
        this.cacheTime = i;
    }

    public void setDspBidPrice(double d) {
        this.dspBidPrice = d;
    }

    public void setEnableRotate(boolean z) {
        this.enableRotate = z;
    }

    public void setEnableShake(boolean z) {
        this.enableShake = z;
    }

    public void setEnableSlide(boolean z) {
        this.enableSlide = z;
    }

    public void setGapRatio(double d) {
        this.gapRatio = d;
    }

    public void setMediaBidPrice(double d) {
        this.mediaBidPrice = d;
    }

    public void setPriceRatio(double d) {
        this.priceRatio = d;
    }

    public void setSortType(int i) {
        this.sortType = i;
    }

    public void setThirdAppId(String str) {
        this.thirdAppId = str;
    }

    public void setThirdSlotAppKey(String str) {
        this.thirdSlotAppKey = str;
    }

    @Deprecated
    public void setThirdSlotConfig(String str) {
        this.thirdSlotConfig = str;
    }

    public void setThirdSlotId(String str) {
        this.thirdSlotId = str;
    }

    public void setThirdSlotIdKey(int i) {
        this.thirdSlotIdKey = i;
    }

    public void setThirdSlotType(int i) {
        this.thirdSlotType = i;
    }

    public void setV(String str) {
        this.f4276v = str;
    }

    @Deprecated
    public void setWeight(int i) {
        this.weight = i;
    }

    public void setWeightRatio(int i) {
        this.weightRatio = i;
    }

    public String toString() {
        return dexc.dexa("TelUijseQmbugpsnBetmpuDpogjh|uijseTmpuJe>(") + this.thirdSlotId + DinamicTokenizer.TokenSQ + dexc.dexa("-!uijseTmpuUzqf>") + this.thirdSlotType + dexc.dexa("-!uijseTmpuDpogjh>(") + this.thirdSlotConfig + DinamicTokenizer.TokenSQ + dexc.dexa("-!uijseTmpuJeLfz>") + this.thirdSlotIdKey + dexc.dexa("-!dbdifUjnf>") + this.cacheTime + dexc.dexa("-!fobcmfTiblf>") + this.enableShake + dexc.dexa("-!fobcmfSpubuf>") + this.enableRotate + dexc.dexa("-!fobcmfTmjef>") + this.enableSlide + dexc.dexa("-!hbqSbujp>") + this.gapRatio + dexc.dexa("-!qsjdfSbujp>") + this.priceRatio + dexc.dexa("-!xfjhiuSbujp>") + this.weightRatio + dexc.dexa("-!tpsuUzqf>") + this.sortType + dexc.dexa("-!xfjhiu>") + this.weight + dexc.dexa("-!w>(") + this.f4276v + DinamicTokenizer.TokenSQ + dexc.dexa("-!etqCjeQsjdf>") + this.dspBidPrice + dexc.dexa("-!nfejbCjeQsjdf>") + this.mediaBidPrice + dexc.dexa("-!cjeejohUzqf>") + this.biddingType + dexc.dexa("-!uijseBqqJe>(") + this.thirdAppId + DinamicTokenizer.TokenSQ + dexc.dexa("-!uijseTmpuBqqLfz>(") + this.thirdSlotAppKey + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
