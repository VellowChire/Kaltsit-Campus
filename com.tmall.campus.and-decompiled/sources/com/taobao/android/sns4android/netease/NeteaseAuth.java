package com.taobao.android.sns4android.netease;

import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.eventbus.Event;
import com.ali.user.mobile.eventbus.EventBus;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.mobile.eventbus.EventListener;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.p025ui.WebConstant;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInListener;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NeteaseAuth {
    public static void auth(String str, String str2, final SNSSignInListener sNSSignInListener) {
        if ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && sNSSignInListener != null) {
            sNSSignInListener.onError(null, SNSPlatform.PLATFORM_NETEASE.getPlatform(), -1, "");
        }
        EventBus.getDefault().registerEventListener("neteaseH5", new EventListener() { // from class: com.taobao.android.sns4android.netease.NeteaseAuth.1
            @Override // com.ali.user.mobile.eventbus.EventListener
            public void onEvent(Event event) {
                EventBus.getDefault().unregisterEventListener("neteaseH5", this);
                Map<String, Object> map = event.params;
                if (map == null || sNSSignInListener == null) {
                    return;
                }
                String str3 = (String) map.get("result");
                if (TextUtils.equals(str3, "success")) {
                    SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                    sNSSignInAccount.token = (String) event.params.get("token");
                    sNSSignInAccount.snsType = SNSPlatform.PLATFORM_NETEASE.getPlatform();
                    sNSSignInListener.onSucceed(null, sNSSignInAccount);
                    return;
                }
                if (TextUtils.equals(str3, EventBusEnum.ResultType.RESULT_CANCEL)) {
                    sNSSignInListener.onCancel(null, SNSPlatform.PLATFORM_NETEASE.getPlatform());
                } else if (TextUtils.equals(str3, "fail")) {
                    try {
                        sNSSignInListener.onError(null, SNSPlatform.PLATFORM_NETEASE.getPlatform(), ((Integer) event.params.get("errorCode")).intValue(), (String) event.params.get(ErrorMessageInfo.KEY));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        Intent intent = new Intent();
        intent.putExtra(WebConstant.WEBURL, "https://reg.163.com/open/oauth2/authorize.do?response_type=code&client_id=" + str + "&redirect_uri=" + str2);
        intent.putExtra("redirectUri", str2);
        intent.setAction("com.aliuser.netease.auth");
        intent.setPackage(DataProviderFactory.getApplicationContext().getPackageName());
        intent.setFlags(268435456);
        DataProviderFactory.getApplicationContext().startActivity(intent);
    }
}
