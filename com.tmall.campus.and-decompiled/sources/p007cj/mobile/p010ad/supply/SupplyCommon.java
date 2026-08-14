package p007cj.mobile.p010ad.supply;

import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.p010ad.supply.reward.RewardListener;

/* JADX INFO: loaded from: classes.dex */
public class SupplyCommon {
    public static Map<String, RewardListener> rewardListenerMap = new HashMap();
    public static String url = "";

    public static Bean toBean(JSONObject jSONObject) {
        Bean bean = new Bean();
        bean.setAp(jSONObject.optString("ap"));
        bean.setD_url(jSONObject.optString("d_url"));
        bean.setDesc(jSONObject.optString("desc"));
        bean.setTitle(jSONObject.optString("title"));
        bean.setTp(jSONObject.optInt("tp"));
        bean.setUid(jSONObject.optString("uid"));
        bean.setUrl(jSONObject.optString("url"));
        bean.setTs(jSONObject.optInt(TimeDisplaySetting.TIME_DISPLAY_SETTING));
        bean.setT_url(jSONObject.optString("t_url"));
        return bean;
    }
}
