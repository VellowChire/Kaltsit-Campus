package com.alibaba.analytics.core.sip;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.sync.UploadLogFromDB;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.p1580ut.device.UTDevice;

/* JADX INFO: loaded from: classes2.dex */
public class SampleSipListener implements SystemConfigMgr.IKVChangeListener {
    public static SampleSipListener instance;
    public int uploadCount = 3;
    public int sipSample = 0;
    public int amdcSipSample = 0;
    public int sipRandomNumber = 10000;
    public int sipFailCount = 2;
    public int amdcSipFailCount = 2;
    public int amdcSipFailCountAll = 2;

    public static synchronized SampleSipListener getInstance() {
        try {
            if (instance == null) {
                instance = new SampleSipListener();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void init() {
        String utdid = UTDevice.getUtdid(Variables.getInstance().getContext());
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            this.sipRandomNumber = 0;
        } else {
            this.sipRandomNumber = Math.abs(StringUtils.hashCode(utdid)) % 10000;
        }
        Logger.m1865d("SampleSipListener", "sipRandomNumber", Integer.valueOf(this.sipRandomNumber));
        parseAmdcSipSample(SystemConfigMgr.getInstance().get("amdc_sip_sample"));
        this.sipFailCount = getConfigValue(SystemConfigMgr.getInstance().get("sip_fail_count"), 2);
        this.amdcSipFailCount = getConfigValue(SystemConfigMgr.getInstance().get("amdc_sip_fail_count"), 2);
        this.amdcSipFailCountAll = getConfigValue(SystemConfigMgr.getInstance().get("amdc_sip_fail_count_all"), 2);
        this.uploadCount = getConfigValue(SystemConfigMgr.getInstance().get(DBHelpTool.RecordEntry.COLUMN_UPLOAD_COUNT), 3);
        UploadLogFromDB.getInstance().setUploadTimes(this.uploadCount);
        SystemConfigMgr.getInstance().register("amdc_sip_sample", this);
        SystemConfigMgr.getInstance().register("sip_fail_count", this);
        SystemConfigMgr.getInstance().register("amdc_sip_fail_count", this);
        SystemConfigMgr.getInstance().register("amdc_sip_fail_count_all", this);
        SystemConfigMgr.getInstance().register(DBHelpTool.RecordEntry.COLUMN_UPLOAD_COUNT, this);
    }

    public boolean isSipEnable() {
        return this.sipRandomNumber < this.sipSample;
    }

    public boolean isAmdcSipEnable() {
        return this.sipRandomNumber < this.amdcSipSample;
    }

    public int getSipFailCount() {
        return this.sipFailCount;
    }

    public int getAmdcSipFailCount() {
        return this.amdcSipFailCount;
    }

    public int getAmdcSipFailCountAll() {
        return this.amdcSipFailCountAll;
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        Logger.m1865d("TnetSipHostPortMgr", "key", str, "value", str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ("amdc_sip_sample".equalsIgnoreCase(str)) {
            parseAmdcSipSample(str2);
        }
        if ("sip_fail_count".equalsIgnoreCase(str)) {
            this.sipFailCount = getConfigValue(str2, 2);
        }
        if ("amdc_sip_fail_count".equalsIgnoreCase(str)) {
            this.amdcSipFailCount = getConfigValue(str2, 2);
        }
        if ("amdc_sip_fail_count_all".equalsIgnoreCase(str)) {
            this.amdcSipFailCountAll = getConfigValue(str2, 2);
        }
        if (DBHelpTool.RecordEntry.COLUMN_UPLOAD_COUNT.equalsIgnoreCase(str)) {
            this.uploadCount = getConfigValue(str2, 3);
            UploadLogFromDB.getInstance().setUploadTimes(this.uploadCount);
        }
    }

    public final int getConfigValue(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public final void parseAmdcSipSample(String str) {
        if (TextUtils.isEmpty(str)) {
            this.sipSample = 0;
            this.amdcSipSample = 0;
            return;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length < 2) {
            this.sipSample = 0;
            this.amdcSipSample = 0;
        } else {
            this.sipSample = getConfigValue(strArrSplit[0], 0);
            this.amdcSipSample = getConfigValue(strArrSplit[1], 0);
        }
    }
}
