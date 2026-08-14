package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.UTBaseConfMgr;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.utils.Logger;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UploadLog {
    public int mMaxUploadTimes = 3;
    public IUploadExcuted mIUploadExcuted = null;
    public NetworkStatus mAllowedNetworkStatus = NetworkStatus.ALL;

    public enum NetworkStatus {
        ALL,
        WIFI,
        TWO_GENERATION,
        THRID_GENERATION,
        FOUR_GENERATION,
        NONE
    }

    public void setUploadTimes(int i) {
        if (i < 1 || i > 10) {
            this.mMaxUploadTimes = 3;
        } else {
            this.mMaxUploadTimes = i;
        }
    }

    public void setAllowedNetworkStatus(NetworkStatus networkStatus) {
        this.mAllowedNetworkStatus = networkStatus;
    }

    public void setIUploadExcuted(IUploadExcuted iUploadExcuted) {
        this.mIUploadExcuted = iUploadExcuted;
    }

    public NetworkStatus getNetworkStatus() {
        String networkType = NetworkUtil.getNetworkType();
        if ("2G".equalsIgnoreCase(networkType)) {
            return NetworkStatus.TWO_GENERATION;
        }
        if ("3G".equalsIgnoreCase(networkType)) {
            return NetworkStatus.THRID_GENERATION;
        }
        if ("4G".equalsIgnoreCase(networkType)) {
            return NetworkStatus.FOUR_GENERATION;
        }
        if ("Wi-Fi".equalsIgnoreCase(networkType)) {
            return NetworkStatus.WIFI;
        }
        return NetworkStatus.NONE;
    }

    public void parserConfig(String str) {
        JSONObject jSONObject;
        Iterator<String> itKeys;
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                UTBaseConfMgr confMgr = Variables.getInstance().getConfMgr();
                if (confMgr == null || (jSONObject = new JSONObject(str).getJSONObject(WeexContainerFragment.KEY_CONFIG)) == null) {
                    return;
                }
                Iterator<String> itKeys2 = jSONObject.keys();
                if (itKeys2 != null && itKeys2.hasNext()) {
                    while (itKeys2.hasNext()) {
                        String next = itKeys2.next();
                        if (!TextUtils.isEmpty(next)) {
                            HashMap map = new HashMap();
                            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                            if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
                                while (itKeys.hasNext()) {
                                    String next2 = itKeys.next();
                                    if (jSONObject2.get(next2) == null) {
                                        str2 = null;
                                    } else {
                                        str2 = jSONObject2.get(next2) + "";
                                    }
                                    map.put(next2, str2);
                                }
                            }
                            Logger.m1865d("Config Update", "namespace", next, "configs", map);
                            confMgr.updateAndDispatch(next, map);
                        }
                    }
                    UTBaseConfMgr.sendConfigTimeStamp("1");
                    return;
                }
                Logger.m1869i(null, "No Config Update");
                return;
            } catch (Throwable th) {
                Logger.m1867e("", th, new Object[0]);
                return;
            }
        }
        Logger.m1873w(null, "Config Is Empty");
    }
}
