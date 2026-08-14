package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.alibaba.motu.crashreporter.Propertys;
import com.alibaba.motu.tbrest.utils.DeviceUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;

/* JADX INFO: loaded from: classes2.dex */
public class ReporterContext {
    public Context mContext;
    public Propertys mPropertys = new Propertys();

    public ReporterContext(Context context) {
        this.mContext = context;
    }

    public void setProperty(Propertys.Property property) {
        this.mPropertys.add(property);
    }

    public String getProperty(String str) {
        return this.mPropertys.getString(str, "");
    }

    public String getPropertyAndSet(String str) {
        if (StringUtils.isBlank(this.mPropertys.getValue(str)) && ("UTDID".equals(str) || SecureSignatureDefine.SG_KEY_SIGN_IMEI.equals(str) || SecureSignatureDefine.SG_KEY_SIGN_IMSI.equals(str) || "DEVICE_ID".equals(str))) {
            String utdid = DeviceUtils.getUtdid(this.mContext);
            String imei = DeviceUtils.getImei(this.mContext);
            String imsi = DeviceUtils.getImsi(this.mContext);
            this.mPropertys.add(new Propertys.Property("UTDID", utdid, true));
            this.mPropertys.add(new Propertys.Property(SecureSignatureDefine.SG_KEY_SIGN_IMEI, imei, true));
            this.mPropertys.add(new Propertys.Property(SecureSignatureDefine.SG_KEY_SIGN_IMSI, imsi, true));
            this.mPropertys.add(new Propertys.Property("DEVICE_ID", imei, true));
        }
        return this.mPropertys.getValue(str);
    }
}
