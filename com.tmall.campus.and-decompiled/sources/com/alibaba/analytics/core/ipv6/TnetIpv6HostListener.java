package com.alibaba.analytics.core.ipv6;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.sync.TnetHostPort;
import com.alibaba.analytics.core.sync.TnetHostPortMgr;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.SpSetting;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TnetIpv6HostListener {
    public TnetHostPort mTnetIpv6HostPort;
    public boolean mUseOuterTnetIpv6Host;

    public TnetIpv6HostListener() {
        this.mUseOuterTnetIpv6Host = false;
        TnetHostPort tnetHostPort = new TnetHostPort();
        this.mTnetIpv6HostPort = tnetHostPort;
        tnetHostPort.setHost("v6-adashx.ut.taobao.com");
        this.mTnetIpv6HostPort.setType(1);
        try {
            Context context = Variables.getInstance().getContext();
            String string = AppInfoUtil.getString(context, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(string)) {
                this.mUseOuterTnetIpv6Host = true;
            }
            parseConfig(string);
            String str = SpSetting.get(context, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(str)) {
                this.mUseOuterTnetIpv6Host = true;
            }
            parseConfig(str);
        } catch (Throwable unused) {
        }
    }

    public TnetHostPort getHostPortEntity() {
        if (this.mUseOuterTnetIpv6Host) {
            return this.mTnetIpv6HostPort;
        }
        if (TnetHostPortMgr.getInstance().isUseOuterTnetHost()) {
            return null;
        }
        return this.mTnetIpv6HostPort;
    }

    public final synchronized void parseConfig(String str) {
        String strTrim;
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = (strTrim = str.trim()).indexOf(SymbolExpUtil.SYMBOL_COLON)) != -1) {
            String strSubstring = strTrim.substring(0, iIndexOf);
            int i = Integer.parseInt(strTrim.substring(iIndexOf + 1, strTrim.length()));
            if (!TextUtils.isEmpty(strSubstring) && i > 0) {
                this.mTnetIpv6HostPort.setHost(strSubstring);
                this.mTnetIpv6HostPort.setPort(i);
            }
        }
    }
}
