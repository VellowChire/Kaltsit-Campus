package com.anythink.network.p221ks;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.common.C4813k;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.NativeAdExtraData;
import com.kwad.sdk.api.model.SplashAdExtraData;
import com.mobile.auth.gatewayauth.Constant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class KSBidRequestInfo extends ATBidRequestInfo {

    /* JADX INFO: renamed from: a */
    String f19611a;

    /* JADX INFO: renamed from: b */
    JSONObject f19612b = new JSONObject();

    /* JADX INFO: renamed from: c */
    int f19613c;

    /* JADX INFO: renamed from: d */
    String f19614d;

    /* JADX INFO: renamed from: e */
    String f19615e;

    public KSBidRequestInfo(Map<String, Object> map, Map<String, Object> map2, int i) {
        try {
            String str = (String) map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID);
            String str2 = (String) map.get("position_id");
            if (map.containsKey(Constant.PROTOCOL_WEB_VIEW_ORIENTATION)) {
                this.f19613c = Integer.parseInt(map.get(Constant.PROTOCOL_WEB_VIEW_ORIENTATION).toString());
            }
            if (map2 != null) {
                this.f19614d = map2.get("user_id") != null ? map2.get("user_id").toString() : "";
                this.f19615e = map2.get(ATAdConst.KEY.USER_CUSTOM_DATA) != null ? map2.get(ATAdConst.KEY.USER_CUSTOM_DATA).toString() : "";
            }
            if (!TextUtils.isEmpty(this.f19615e) && this.f19615e.contains(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME)) {
                this.f19615e = this.f19615e.replace(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME, str2 + "");
            }
            HashMap map3 = new HashMap();
            if (!TextUtils.isEmpty(this.f19614d)) {
                map3.put("thirdUserId", this.f19614d);
            }
            if (!TextUtils.isEmpty(this.f19615e)) {
                map3.put("extraData", this.f19615e);
            }
            boolean z = true;
            KsScene.Builder builderAdNum = new KsScene.Builder(Long.parseLong(str2)).adNum(1);
            int i2 = 2;
            if (this.f19613c != 2) {
                i2 = 1;
            }
            KsScene.Builder builderScreenOrientation = builderAdNum.screenOrientation(i2);
            builderScreenOrientation = map3.isEmpty() ? builderScreenOrientation : builderScreenOrientation.rewardCallbackExtraData(map3);
            Object obj = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? map2.get(ATAdConst.KEY.AD_WIDTH) : null;
            Object obj2 = map2.containsKey(ATAdConst.KEY.AD_HEIGHT) ? map2.get(ATAdConst.KEY.AD_HEIGHT) : null;
            if (obj != null) {
                try {
                    int i3 = (int) Double.parseDouble(obj.toString());
                    if (i3 > 0) {
                        builderScreenOrientation.width(i3);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (obj2 != null) {
                try {
                    int i4 = (int) Double.parseDouble(obj2.toString());
                    if (i4 > 0) {
                        builderScreenOrientation.height(i4);
                    }
                } catch (Throwable unused) {
                }
            }
            try {
                Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(28);
                if (i == 4) {
                    SplashAdExtraData splashAdExtraData = new SplashAdExtraData();
                    splashAdExtraData.setDisableRotateStatus(!boolIsShakeEnabled.booleanValue());
                    splashAdExtraData.setDisableShakeStatus(!boolIsShakeEnabled.booleanValue());
                    splashAdExtraData.setDisableSlideStatus(!boolIsShakeEnabled.booleanValue());
                    builderScreenOrientation.setSplashExtraData(splashAdExtraData);
                } else if (i == 0) {
                    NativeAdExtraData nativeAdExtraData = new NativeAdExtraData();
                    if (boolIsShakeEnabled != null) {
                        nativeAdExtraData.setEnableShake(boolIsShakeEnabled.booleanValue());
                        nativeAdExtraData.setEnableRotate(boolIsShakeEnabled.booleanValue());
                    } else {
                        nativeAdExtraData.setEnableShake(ATInitMediation.getIntFromMap(map, C4813k.f14652aG) == 1);
                        if (ATInitMediation.getIntFromMap(map, "rotate_type") != 1) {
                            z = false;
                        }
                        nativeAdExtraData.setEnableRotate(z);
                    }
                    builderScreenOrientation.setNativeAdExtraData(nativeAdExtraData);
                }
            } catch (Throwable unused2) {
            }
            this.f19611a = KsAdSDK.getLoadManager().getBidRequestTokenV2(builderScreenOrientation.build());
            this.f19612b.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID, str);
            this.f19612b.put("unit_id", str2);
            this.f19612b.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN, this.f19611a);
        } catch (Throwable unused3) {
        }
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.f19611a);
    }

    @Override // com.anythink.core.api.ATBidRequestInfo
    public JSONObject toRequestJSONObject() {
        return this.f19612b;
    }
}
