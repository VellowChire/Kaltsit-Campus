package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.SpSetting;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TnetHostPortMgr implements SystemConfigMgr.IKVChangeListener, ITnetHostPortStrategy {
    public static TnetHostPortMgr instance;
    public boolean mUseOuterTnetHost;
    public TnetHostPort tnetHostPort;
    public int mTNetFailTimes = 0;
    public int mTnetDowngradeCount = 10;
    public boolean bTnetDowngradeCount = false;

    public static synchronized TnetHostPortMgr getInstance() {
        try {
            if (instance == null) {
                instance = new TnetHostPortMgr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public TnetHostPortMgr() {
        this.mUseOuterTnetHost = false;
        try {
            TnetHostPort tnetHostPort = new TnetHostPort();
            this.tnetHostPort = tnetHostPort;
            tnetHostPort.setHost("adashx.m.taobao.com");
            String string = AppInfoUtil.getString(Variables.getInstance().getContext(), "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(string)) {
                this.mUseOuterTnetHost = true;
            }
            parseConfig(string);
            String str = SpSetting.get(Variables.getInstance().getContext(), "utanalytics_tnet_host_port");
            if (!TextUtils.isEmpty(str)) {
                this.mUseOuterTnetHost = true;
            }
            parseConfig(str);
            parseConfig(SystemConfigMgr.getInstance().get("utanalytics_tnet_host_port"));
            SystemConfigMgr.getInstance().register("utanalytics_tnet_host_port", this);
        } catch (Throwable unused) {
        }
    }

    public boolean isUseOuterTnetHost() {
        return this.mUseOuterTnetHost;
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public TnetHostPort getTnetHostPort() {
        return this.tnetHostPort;
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConfig(str2);
    }

    private void parseConfig(String str) {
        String strTrim;
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = (strTrim = str.trim()).indexOf(SymbolExpUtil.SYMBOL_COLON)) == -1) {
            return;
        }
        String strSubstring = strTrim.substring(0, iIndexOf);
        int i = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
        if (TextUtils.isEmpty(strSubstring) || i <= 0) {
            return;
        }
        this.tnetHostPort.setHost(strSubstring);
        this.tnetHostPort.setPort(i);
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public void response(BizResponse bizResponse) {
        if (bizResponse == null) {
            return;
        }
        getTnetDowngrade();
        if (bizResponse.isSuccess()) {
            this.mTNetFailTimes = 0;
            return;
        }
        int i = this.mTNetFailTimes + 1;
        this.mTNetFailTimes = i;
        if (i > this.mTnetDowngradeCount) {
            Variables.getInstance().setHttpService(true);
        }
    }

    public final void getTnetDowngrade() {
        initTnetDowngradeByAppInfo();
        getTnetDowngradeBySystemConfig();
    }

    public final void initTnetDowngradeByAppInfo() {
        if (this.bTnetDowngradeCount) {
            return;
        }
        String string = AppInfoUtil.getString(Variables.getInstance().getContext(), "utanalytics_tnet_downgrade");
        if (!TextUtils.isEmpty(string)) {
            try {
                int iIntValue = Integer.valueOf(string).intValue();
                if (iIntValue >= 1 && iIntValue <= 10) {
                    this.mTnetDowngradeCount = iIntValue;
                }
            } catch (Throwable unused) {
            }
        }
        this.bTnetDowngradeCount = true;
    }

    public final void getTnetDowngradeBySystemConfig() {
        int i = SystemConfigMgr.getInstance().getInt("tnet_downgrade");
        if (i < 1 || i > 10) {
            return;
        }
        this.mTnetDowngradeCount = i;
    }
}
