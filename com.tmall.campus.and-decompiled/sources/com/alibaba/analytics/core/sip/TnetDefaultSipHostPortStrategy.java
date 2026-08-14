package com.alibaba.analytics.core.sip;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.sync.BizResponse;
import com.alibaba.analytics.core.sync.ITnetHostPortStrategy;
import com.alibaba.analytics.core.sync.TnetHostPort;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.SpSetting;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TnetDefaultSipHostPortStrategy implements ITnetHostPortStrategy {
    public int failCount = 0;
    public TnetHostPort tnetHostPort;

    public TnetDefaultSipHostPortStrategy() {
        try {
            TnetHostPort tnetHostPort = new TnetHostPort();
            this.tnetHostPort = tnetHostPort;
            tnetHostPort.setHost("s-adashx.ut.taobao.com");
            this.tnetHostPort.setType(2);
            parseConfig(AppInfoUtil.getString(Variables.getInstance().getContext(), "utanalytics_static_tnet_host_port"));
            parseConfig(SpSetting.get(Variables.getInstance().getContext(), "utanalytics_static_tnet_host_port"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public TnetHostPort getTnetHostPort() {
        if (this.failCount >= SampleSipListener.getInstance().getSipFailCount()) {
            return null;
        }
        return this.tnetHostPort;
    }

    @Override // com.alibaba.analytics.core.sync.ITnetHostPortStrategy
    public void response(BizResponse bizResponse) {
        if (bizResponse.isSuccess()) {
            this.failCount = 0;
        } else {
            this.failCount++;
        }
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
}
