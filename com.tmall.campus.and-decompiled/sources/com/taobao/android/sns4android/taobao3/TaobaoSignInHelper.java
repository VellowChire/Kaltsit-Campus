package com.taobao.android.sns4android.taobao3;

import android.app.Activity;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.session.Session;
import com.ali.user.open.tbauth.TbAuthService;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccService;
import com.ali.user.open.ucc.util.UccConstants;
import com.alibaba.fastjson.JSON;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;
import com.taobao.login4android.constants.LoginConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TaobaoSignInHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = SNSPlatform.PLATFORM_TAOBAO.getPlatform();

    public static TaobaoSignInHelper create() {
        return new TaobaoSignInHelper();
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        auth(activity, new HashMap());
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity, Map<String, String> map) {
        auth(activity, map);
    }

    private void auth(final Activity activity, Map<String, String> map) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, "Btn_Login");
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        ((TbAuthService) AliMemberSDK.getService(TbAuthService.class)).auth(map, new LoginCallback() { // from class: com.taobao.android.sns4android.taobao3.TaobaoSignInHelper.1
            @Override // com.ali.user.open.callback.LoginCallback
            public void onSuccess(Session session) {
                TaobaoSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, "T");
                if (TaobaoSignInHelper.this.snsSignInListener == null || session == null) {
                    return;
                }
                SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                sNSSignInAccount.token = session.topAuthCode;
                sNSSignInAccount.snsType = TaobaoSignInHelper.SNS_TYPE;
                TaobaoSignInHelper.this.snsSignInListener.onSucceed(activity, sNSSignInAccount);
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str) {
                TaobaoSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, UTConstant.Args.UT_SUCCESS_F);
                SNSSignInListener sNSSignInListener = TaobaoSignInHelper.this.snsSignInListener;
                if (sNSSignInListener != null) {
                    if (i == 10003 || i == 10004) {
                        sNSSignInListener.onCancel(activity, TaobaoSignInHelper.SNS_TYPE);
                    } else {
                        sNSSignInListener.onError(activity, TaobaoSignInHelper.SNS_TYPE, i, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                    }
                }
            }
        });
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, "Btn_Login");
        HashMap map = new HashMap();
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        ((TbAuthService) AliMemberSDK.getService(TbAuthService.class)).auth(map, new LoginCallback() { // from class: com.taobao.android.sns4android.taobao3.TaobaoSignInHelper.2
            @Override // com.ali.user.open.callback.LoginCallback
            public void onSuccess(Session session) {
                TaobaoSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, "T");
                if (sNSSignInListener == null || session == null) {
                    return;
                }
                SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                sNSSignInAccount.token = session.topAuthCode;
                sNSSignInAccount.snsType = TaobaoSignInHelper.SNS_TYPE;
                sNSSignInListener.onSucceed(activity, sNSSignInAccount);
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str) {
                TaobaoSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_TAOBAO3, UTConstant.Args.UT_SUCCESS_F);
                SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                if (sNSSignInListener2 != null) {
                    if (i == 10003 || i == 10004) {
                        sNSSignInListener2.onCancel(activity, TaobaoSignInHelper.SNS_TYPE);
                    } else {
                        sNSSignInListener2.onError(activity, TaobaoSignInHelper.SNS_TYPE, i, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                    }
                }
            }
        });
    }

    public void uccOAuthLogin(Activity activity) {
        ((UccService) AliMemberSDK.getService(UccService.class)).uccOAuthLogin(activity, "taobao", null, new UccCallback() { // from class: com.taobao.android.sns4android.taobao3.TaobaoSignInHelper.3
            @Override // com.ali.user.open.ucc.UccCallback
            public void onSuccess(String str, Map map) {
                if (map != null) {
                    String str2 = (String) map.get(UccConstants.PARAM_LOGIN_DATA);
                    if (!TextUtils.isEmpty(str2)) {
                        HashMap map2 = new HashMap();
                        map2.put(LoginConstants.LOGIN_TYPE, LoginType.ServerLoginType.TaobaoSSOLogin.getType());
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
                if (i == 10003 || i == 10004 || i == 15) {
                    BroadCastHelper.sendLoginFailBroadcast(701, "user cancel");
                } else {
                    BroadCastHelper.sendLoginFailBroadcast(i, str2);
                }
            }
        });
    }
}
