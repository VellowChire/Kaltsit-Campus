package com.ali.user.open.ucc;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.model.LoginDataModel;
import com.ali.user.open.core.model.LoginReturnData;
import com.ali.user.open.core.util.JSONUtils;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.ucc.base.BaseUccServiceProvider;
import com.alibaba.fastjson.JSON;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultUccServiceProviderImpl extends BaseUccServiceProvider {
    public static final String TAG = "AlipayUccServiceProviderImpl";

    @Override // com.ali.user.open.ucc.base.BaseUccServiceProvider
    public boolean isAuthByNative(Context context, String str, Map<String, String> map) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.ali.user.open.ucc.base.BaseUccServiceProvider, com.ali.user.open.ucc.UccServiceProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void refreshWhenLogin(String str, String str2, boolean z) {
        LoginDataModel loginDataModel;
        LoginReturnData loginReturnData = (LoginReturnData) JSON.parseObject(str2, LoginReturnData.class);
        try {
            loginDataModel = (LoginDataModel) JSONUtils.toPOJO(new JSONObject(loginReturnData.data), LoginDataModel.class);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(loginDataModel.sid)) {
            if (loginDataModel.loginServiceExt != null) {
                if (!z) {
                    ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshWhenLogin(str, loginReturnData);
                    return;
                }
            }
        }
        ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshCookie(str, loginReturnData);
    }
}
