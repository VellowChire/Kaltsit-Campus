package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.p1580ut.device.UTDevice;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdConfigListener implements SystemConfigMgr.IKVChangeListener {
    public static ZstdConfigListener instance;
    public int optionsLengthSample;
    public int zstdLogSample;
    public int zstdRandomNumber;
    public int zstdSample;
    public boolean enableZstd = false;
    public boolean enableZstdLog = false;
    public boolean enableOptionsLength = false;

    public static synchronized ZstdConfigListener getInstance() {
        try {
            if (instance == null) {
                instance = new ZstdConfigListener();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public ZstdConfigListener() {
        this.zstdRandomNumber = 0;
        this.zstdSample = 0;
        this.zstdLogSample = 0;
        this.optionsLengthSample = 0;
        String utdid = UTDevice.getUtdid(Variables.getInstance().getContext());
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            this.zstdRandomNumber = 0;
        } else {
            this.zstdRandomNumber = Math.abs(StringUtils.hashCode(utdid)) % 10000;
        }
        Logger.m1865d("SampleSipListener", "zstdRandomNumber", Integer.valueOf(this.zstdRandomNumber));
        this.zstdSample = getConfigValue(SystemConfigMgr.getInstance().get("zstd"), 0);
        this.zstdLogSample = getConfigValue(SystemConfigMgr.getInstance().get("ut_sample_zstd"), 0);
        this.optionsLengthSample = getConfigValue(SystemConfigMgr.getInstance().get("ut_options_len"), 0);
        SystemConfigMgr.getInstance().register("zstd", this);
        SystemConfigMgr.getInstance().register("ut_sample_zstd", this);
        SystemConfigMgr.getInstance().register("ut_options_len", this);
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        Logger.m1865d("TnetSipHostPortMgr", "key", str, "value", str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ("zstd".equalsIgnoreCase(str)) {
            this.zstdSample = getConfigValue(SystemConfigMgr.getInstance().get("zstd"), 0);
        }
        if ("ut_sample_zstd".equalsIgnoreCase(str)) {
            this.zstdLogSample = getConfigValue(SystemConfigMgr.getInstance().get("ut_sample_zstd"), 0);
        }
        if ("ut_options_len".equalsIgnoreCase(str)) {
            this.optionsLengthSample = getConfigValue(SystemConfigMgr.getInstance().get("ut_options_len"), 0);
        }
    }

    private int getConfigValue(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public boolean isEnableZstd() {
        Logger.m1865d("", "zstdRandomNumber", Integer.valueOf(this.zstdRandomNumber), "zstdSample", Integer.valueOf(this.zstdSample));
        return this.zstdRandomNumber < this.zstdSample;
    }

    public boolean isEnableZstdLog() {
        return this.zstdRandomNumber < this.zstdLogSample;
    }

    public boolean isEnableOptionsLength() {
        return this.zstdRandomNumber < this.optionsLengthSample;
    }
}
