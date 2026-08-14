package com.alibaba.analytics.core.sip;

import com.alibaba.analytics.core.sync.ITnetHostPortStrategy;

/* JADX INFO: loaded from: classes2.dex */
public class TnetSipManager {
    public static TnetSipManager instance;
    public TnetAmdcSipHostPortStrategy amdcSipStrategy;
    public TnetDefaultSipHostPortStrategy sipStrategy;
    public ITnetHostPortStrategy tnetHostPortStrategy;
    public int sipSampleType = 0;
    public int sipCount = -1;

    public static synchronized TnetSipManager getInstance() {
        try {
            if (instance == null) {
                instance = new TnetSipManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void init() {
        SampleSipListener.getInstance().init();
    }

    public ITnetHostPortStrategy getTnetHostPortStrategy() {
        if (SampleSipListener.getInstance().isAmdcSipEnable()) {
            if (this.amdcSipStrategy == null) {
                this.amdcSipStrategy = new TnetAmdcSipHostPortStrategy();
            }
            this.sipSampleType = 2;
            TnetAmdcSipHostPortStrategy tnetAmdcSipHostPortStrategy = this.amdcSipStrategy;
            this.tnetHostPortStrategy = tnetAmdcSipHostPortStrategy;
            return tnetAmdcSipHostPortStrategy;
        }
        if (SampleSipListener.getInstance().isSipEnable()) {
            if (this.sipStrategy == null) {
                this.sipStrategy = new TnetDefaultSipHostPortStrategy();
            }
            this.sipSampleType = 1;
            TnetDefaultSipHostPortStrategy tnetDefaultSipHostPortStrategy = this.sipStrategy;
            this.tnetHostPortStrategy = tnetDefaultSipHostPortStrategy;
            return tnetDefaultSipHostPortStrategy;
        }
        this.sipSampleType = 0;
        this.tnetHostPortStrategy = null;
        return null;
    }

    public int getSipSampleType() {
        return this.sipSampleType;
    }

    public int getSipCount() {
        return this.sipCount;
    }

    public void setSipCount(int i) {
        this.sipCount = i;
    }

    public int getAmdcSipNumber() {
        TnetAmdcSipHostPortStrategy tnetAmdcSipHostPortStrategy = this.amdcSipStrategy;
        if (tnetAmdcSipHostPortStrategy != null) {
            return tnetAmdcSipHostPortStrategy.getAmdcSipNumber();
        }
        return 0;
    }
}
