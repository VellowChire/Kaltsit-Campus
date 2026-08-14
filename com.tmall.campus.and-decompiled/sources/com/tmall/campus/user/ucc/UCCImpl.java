package com.tmall.campus.user.ucc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.helper.IUccInterface;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.biz.UccH5Presenter;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UccConstants;
import com.alibaba.fastjson.JSON;
import com.taobao.login4android.constants.LoginConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UCCImpl implements IUccInterface {
    @Override // com.ali.user.mobile.helper.IUccInterface
    public void openUrl(Context context, final UrlParam urlParam, final CommonDataCallback commonDataCallback) {
        Bundle bundle = new Bundle();
        bundle.putString("url", urlParam.url);
        bundle.putString("needSession", "1".equals(urlParam.uccNeedSession) ? "1" : "0");
        bundle.putString(ParamsConstants.Key.PARAM_NEED_TOAST, "0");
        bundle.putString(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION, "0");
        UccParams uccParams = new UccParams();
        uccParams.sdkVersion = AppInfo.getInstance().getSdkVersion();
        bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
        UccH5Presenter.openUrl(context, bundle, new UccCallback() { // from class: com.tmall.campus.user.ucc.UCCImpl.1
            @Override // com.ali.user.open.ucc.UccCallback
            public void onSuccess(String str, Map map) {
                CommonDataCallback commonDataCallback2 = commonDataCallback;
                if (commonDataCallback2 != null) {
                    commonDataCallback2.onSuccess(map);
                    return;
                }
                if (map != null) {
                    String str2 = (String) map.get(UccConstants.PARAM_LOGIN_DATA);
                    if (!TextUtils.isEmpty(str2)) {
                        HashMap map2 = new HashMap();
                        if (!TextUtils.isEmpty(urlParam.loginType)) {
                            map2.put(LoginConstants.LOGIN_TYPE, urlParam.loginType);
                        }
                        LoginDataHelper.processLoginReturnData(true, (LoginReturnData) JSON.parseObject(str2, LoginReturnData.class), (Map<String, String>) map2);
                        return;
                    }
                    BroadCastHelper.sendLoginFailBroadcast(702, "");
                    return;
                }
                BroadCastHelper.sendLoginFailBroadcast(702, "");
            }

            @Override // com.ali.user.open.ucc.UccCallback
            public void onFail(String str, int i, String str2) {
                CommonDataCallback commonDataCallback2 = commonDataCallback;
                if (commonDataCallback2 != null) {
                    commonDataCallback2.onFail(i, str2);
                } else if (i == 10003 || i == 10004 || i == 15) {
                    BroadCastHelper.sendLoginFailBroadcast(701, "user cancel");
                } else {
                    BroadCastHelper.sendLoginFailBroadcast(i, str2);
                }
            }
        });
    }
}
