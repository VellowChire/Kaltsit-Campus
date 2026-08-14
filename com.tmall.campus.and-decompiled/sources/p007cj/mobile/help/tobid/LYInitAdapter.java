package p007cj.mobile.help.tobid;

import android.content.Context;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.windmill.sdk.custom.WMCustomAdapterProxy;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInitListener;

/* JADX INFO: loaded from: classes.dex */
public class LYInitAdapter extends WMCustomAdapterProxy {
    public int baseOnToBidCustomAdapterVersion() {
        return 10391;
    }

    public String getNetworkSdkVersion() {
        return CJMobileAd.getSdkVersion();
    }

    public void initializeADN(Context context, Map<String, Object> map) {
        String strOptString;
        try {
            strOptString = new JSONObject(map.get(GlobalSetting.CUSTOM_INFO_KEY).toString()).optString("appid");
        } catch (Exception unused) {
            strOptString = "";
        }
        CJMobileAd.init(context, strOptString, new CJInitListener() { // from class: cj.mobile.help.tobid.LYInitAdapter.1
            @Override // p007cj.mobile.listener.CJInitListener
            public void initFailed(String str) {
                LYInitAdapter.this.callInitFail(0, str);
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initSuccess() {
                LYInitAdapter.this.callInitSuccess();
            }
        });
    }

    public void notifyPrivacyStatusChange() {
    }
}
