package com.alibaba.analytics.core.ipv6;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.p1450ta.utdid2.device.UTDevice;

/* JADX INFO: loaded from: classes2.dex */
public class SampleIpv6Listener implements SystemConfigMgr.IKVChangeListener {
    public int mSample = 0;

    public SampleIpv6Listener() {
        parseConfig(SystemConfigMgr.getInstance().get("sample_ipv6"));
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        Logger.m1865d("SampleIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.mSample = Integer.parseInt(str);
        } catch (Exception unused) {
            this.mSample = 0;
        }
    }

    public boolean isEnableBySample() {
        String utdid = UTDevice.getUtdid(Variables.getInstance().getContext());
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            return false;
        }
        int iAbs = Math.abs(StringUtils.hashCode(utdid));
        Logger.m1865d("SampleIpv6Listener", "hashcode", Integer.valueOf(iAbs), "sample", Integer.valueOf(this.mSample));
        return iAbs % 10000 < this.mSample;
    }
}
