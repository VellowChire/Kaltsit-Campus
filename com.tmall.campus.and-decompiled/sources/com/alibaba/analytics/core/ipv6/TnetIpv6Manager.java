package com.alibaba.analytics.core.ipv6;

import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.sync.BizResponse;
import com.alibaba.analytics.core.sync.ITnetHostPortStrategy;
import com.alibaba.analytics.core.sync.TnetHostPort;

/* JADX INFO: loaded from: classes2.dex */
public class TnetIpv6Manager implements ITnetHostPortStrategy {
    public static TnetIpv6Manager instance;
    public boolean bError = false;
    public boolean bIpv6Connection = false;
    public CloseDetectIpv6Listener mCloseDetectIpv6Listener = new CloseDetectIpv6Listener();
    public SampleIpv6Listener mSampleIpv6Listener = new SampleIpv6Listener();
    public TnetIpv6HostListener mTnetIpv6HostListener = new TnetIpv6HostListener();

    public static synchronized TnetIpv6Manager getInstance() {
        try {
            if (instance == null) {
                instance = new TnetIpv6Manager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void registerConfigListener() {
        SystemConfigMgr.getInstance().register("close_detect_ipv6", this.mCloseDetectIpv6Listener);
        SystemConfigMgr.getInstance().register("sample_ipv6", this.mSampleIpv6Listener);
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public void response(BizResponse bizResponse) {
        if (bizResponse == null) {
            return;
        }
        response(bizResponse.isSuccess(), bizResponse.errCode, bizResponse.f4333rt);
    }

    public final void response(boolean z, int i, long j) {
        Ipv6Monitor.sendIpv6Init(z, i, j);
        if (z || !this.bIpv6Connection) {
            return;
        }
        this.bError = true;
        setIpv6Connection(false);
        Ipv6Monitor.sendIpv6Error(i, j);
    }

    public boolean isEnable() {
        if (this.bError || this.mCloseDetectIpv6Listener.isCloseDetect() || getHostPortEntity() == null) {
            return false;
        }
        int iDetectIpStack = Inet64Util.detectIpStack();
        if (iDetectIpStack == 2) {
            return true;
        }
        if (iDetectIpStack == 3) {
            return this.mSampleIpv6Listener.isEnableBySample();
        }
        return false;
    }

    public boolean isIpv6Connection() {
        return this.bIpv6Connection;
    }

    public void setIpv6Connection(boolean z) {
        this.bIpv6Connection = z;
    }

    public final TnetHostPort getHostPortEntity() {
        return this.mTnetIpv6HostListener.getHostPortEntity();
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public TnetHostPort getTnetHostPort() {
        if (isEnable()) {
            return getHostPortEntity();
        }
        return null;
    }
}
