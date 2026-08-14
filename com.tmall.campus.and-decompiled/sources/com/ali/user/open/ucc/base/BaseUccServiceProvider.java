package com.ali.user.open.ucc.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.model.LoginDataModel;
import com.ali.user.open.core.model.LoginReturnData;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthService;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccServiceProvider;
import com.ali.user.open.ucc.biz.UccBindPresenter;
import com.ali.user.open.ucc.biz.UccH5Presenter;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.alibaba.fastjson.JSON;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DTileBuildType;
import com.taobao.login4android.session.constants.SessionConstants;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.security.util.SignConstants;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseUccServiceProvider implements UccServiceProvider {
    public static final String TAG = "TaobaoUccServiceProviderImpl";

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void cleanUp(Context context) {
    }

    public abstract boolean isAuthByNative(Context context, String str, Map<String, String> map);

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void logout(Context context) {
    }

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    @Override // com.ali.user.open.ucc.UccServiceProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bind(Activity activity, UccParams uccParams, AppCredential appCredential, Map<String, String> map, UccCallback uccCallback) {
        boolean z;
        if ((uccParams == null || TextUtils.isEmpty(uccParams.userToken)) && (map == null || TextUtils.isEmpty(map.get("requestToken")))) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_InvalidParams", uccParams, null);
            if (uccCallback != null) {
                uccCallback.onFail(uccParams.bindSite, 102, "参数错误");
                return;
            }
            return;
        }
        if (map != null && !TextUtils.isEmpty(map.get(SignConstants.MIDDLE_PARAM_AUTHCODE))) {
            HashMap map2 = new HashMap();
            String str = map.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
            map2.put(SignConstants.MIDDLE_PARAM_AUTHCODE, str);
            map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
            map.put(ParamsConstants.Key.PARAM_IS_BIND, "1");
            map.put(ParamsConstants.Key.PARAM_TRACE_ID, uccParams.traceId);
            map.put("userToken", uccParams.userToken);
            UccBindPresenter.getInstance().bindByNativeAuth(activity, uccParams, str, "oauthcode", map, uccCallback);
            return;
        }
        if (map != null && !TextUtils.isEmpty(map.get(ParamsConstants.Key.PARAM_BIND_TOKEN))) {
            map.put(ParamsConstants.Key.PARAM_TRACE_ID, uccParams.traceId);
            map.put("userToken", uccParams.userToken);
            String str2 = map.get(ParamsConstants.Key.PARAM_BIND_TOKEN_TYPE);
            if (TextUtils.isEmpty(str2)) {
                str2 = "oauthcode";
            }
            UccBindPresenter.getInstance().bindByNativeAuth(activity, uccParams, map.get(ParamsConstants.Key.PARAM_BIND_TOKEN), str2, map, uccCallback);
            return;
        }
        boolean zIsH5OnlyBindSites = ConfigManager.getInstance().isH5OnlyBindSites(uccParams.bindSite);
        if (map != null && !TextUtils.isEmpty(map.get(ParamsConstants.Key.PARAM_H5ONLY))) {
            if (!TextUtils.equals(map.get(ParamsConstants.Key.PARAM_H5ONLY), "1")) {
                if (TextUtils.equals(map.get(ParamsConstants.Key.PARAM_H5ONLY), "0")) {
                }
            }
        } else if (!zIsH5OnlyBindSites) {
            z = !isAuthByNative(activity, uccParams.bindSite, map);
        }
        if (!z && (map == null || !TextUtils.equals(map.get(ParamsConstants.Key.PARAM_ENABLE_RECOMMEND_BIND), "true"))) {
            HashMap map3 = new HashMap();
            map3.put("from", "bind");
            if (map != null) {
                map3.put("scene", map.get("scene"));
                map3.put("needSession", TextUtils.equals(map.get("needSession"), "1") ? "T" : UTConstant.Args.UT_SUCCESS_F);
            }
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_GoOauthBindAction", uccParams, map3);
            authByNatvie(activity, uccParams, appCredential, map, uccCallback);
            return;
        }
        UccH5Presenter.showH5BindPage(activity, uccParams, map, z, uccCallback);
    }

    private void authByNatvie(final Activity activity, final UccParams uccParams, AppCredential appCredential, Map<String, String> map, final UccCallback uccCallback) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        map.put(ParamsConstants.Key.PARAM_IS_BIND, "1");
        map.put(ParamsConstants.Key.PARAM_TRACE_ID, uccParams.traceId);
        map.put("userToken", uccParams.userToken);
        final Map<String, String> map2 = map;
        ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, uccParams.bindSite, map, new OauthCallback() { // from class: com.ali.user.open.ucc.base.BaseUccServiceProvider.1
            @Override // com.ali.user.open.oauth.OauthCallback
            public void onSuccess(String str, Map map3) {
                resultHit(AMap3DTileBuildType.HOUSING);
                String str2 = (String) map3.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                String str3 = (String) map3.get(XStateConstants.KEY_ACCESS_TOKEN);
                UccBindPresenter.getInstance().bindByNativeAuth(activity, uccParams, TextUtils.isEmpty(str3) ? str2 : str3, TextUtils.isEmpty(str3) ? "oauthcode" : HttpHeaderConstant.KEY_EXTDATA_ACCESSTOKEN, map2, uccCallback);
            }

            @Override // com.ali.user.open.oauth.OauthCallback
            public void onFail(String str, int i, String str2) {
                resultHit(i + "");
                if (i == 10003 || i == 15) {
                    UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Cancel", uccParams, new HashMap());
                } else if (i == 1011) {
                    HashMap map3 = new HashMap();
                    map3.put("needSession", "1");
                    UccBindPresenter uccBindPresenter = UccBindPresenter.getInstance();
                    Activity activity2 = activity;
                    UccParams uccParams2 = uccParams;
                    uccBindPresenter.getUserInfo(activity2, uccParams2, uccParams2.userToken, "userToken", "native", map3, uccCallback);
                }
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, i, str2);
                }
            }

            private void resultHit(String str) {
                HashMap map3 = new HashMap();
                map3.put("code", str);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_GoOauthResult", uccParams, map3);
            }
        });
    }

    private void authByNatvieWithIbb(final Activity activity, final UccParams uccParams, Map<String, String> map, final UccCallback uccCallback) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(ParamsConstants.Key.PARAM_TRACE_ID, uccParams.traceId);
        final Map<String, String> map2 = map;
        ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, uccParams.bindSite, map, new OauthCallback() { // from class: com.ali.user.open.ucc.base.BaseUccServiceProvider.2
            @Override // com.ali.user.open.oauth.OauthCallback
            public void onSuccess(String str, Map map3) {
                resultHit(AMap3DTileBuildType.HOUSING);
                UccBindPresenter.getInstance().getUserInfo(activity, uccParams, (String) map3.get(SignConstants.MIDDLE_PARAM_AUTHCODE), "oauthcode", "native", map2, uccCallback);
            }

            @Override // com.ali.user.open.oauth.OauthCallback
            public void onFail(String str, int i, String str2) {
                resultHit(i + "");
                if (i == 10003 || i == 15) {
                    UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_Cancel", uccParams, null);
                } else if (i == 1011) {
                    UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_NativeSkip", uccParams, null);
                }
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, i, str2);
                }
            }

            private void resultHit(String str) {
                HashMap map3 = new HashMap();
                map3.put("code", str);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_GoOauthResult", uccParams, map3);
            }
        });
    }

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void refreshWhenLogin(String str, String str2, boolean z) {
        ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshCookie(str, (LoginReturnData) JSON.parseObject(str2, LoginReturnData.class));
    }

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void bindWithIBB(Activity activity, UccParams uccParams, String str, Map<String, String> map, UccCallback uccCallback) {
        if (uccParams == null || TextUtils.isEmpty(str)) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_InvalidParams", uccParams, null);
            if (uccCallback != null) {
                uccCallback.onFail(uccParams.bindSite, 102, "参数错误");
                return;
            }
            return;
        }
        if (isAuthByNative(activity, uccParams.bindSite, map)) {
            HashMap map2 = new HashMap();
            map2.put("from", "bind");
            if (map != null) {
                map2.put("scene", map.get("scene"));
                map2.put("needSession", TextUtils.equals(map.get("needSession"), "1") ? "T" : UTConstant.Args.UT_SUCCESS_F);
            }
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_GoOauthBindAction", uccParams, map2);
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(ParamsConstants.Key.PARAM_SCENE_CODE, "10010");
            map.put(ParamsConstants.Key.PARAM_IBB, str);
            authByNatvieWithIbb(activity, uccParams, map, uccCallback);
            return;
        }
        UccH5Presenter.showH5BindPageFoeNewBind(activity, uccParams, str, map, uccCallback);
    }

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public Map<String, String> buildSessionInfo(String str, String str2) {
        LoginDataModel loginDataModel;
        HashMap map = new HashMap();
        if (Site.isHavanaSite(str)) {
            try {
                LoginReturnData loginReturnData = (LoginReturnData) JSON.parseObject(str2, LoginReturnData.class);
                if (loginReturnData != null && (loginDataModel = (LoginDataModel) JSON.parseObject(loginReturnData.data, LoginDataModel.class)) != null) {
                    map.put("openId", loginDataModel.openId);
                    map.put(ParamsConstants.Key.PARAM_BIND_TOKEN, loginDataModel.bindToken);
                    map.put(XStateConstants.KEY_ACCESS_TOKEN, loginDataModel.topAccessToken);
                    map.put(SignConstants.MIDDLE_PARAM_AUTHCODE, loginDataModel.topAuthCode);
                    map.put("userId", loginDataModel.userId);
                    map.put("sid", loginDataModel.sid);
                    map.put(SessionConstants.NICK, loginDataModel.nick);
                    map.put("avatarUrl", loginDataModel.headPicLink);
                    map.put("openSid", loginDataModel.openSid);
                }
            } catch (Throwable unused) {
            }
        }
        return map;
    }

    @Override // com.ali.user.open.ucc.UccServiceProvider
    public void applyToken(UccParams uccParams, Map<String, String> map, UccCallback uccCallback) {
        if (Site.isHavanaSite(uccParams.bindSite)) {
            UccBindPresenter.getInstance().applyToken(uccParams, "native", map, uccCallback);
        } else {
            uccCallback.onFail(uccParams.bindSite, 1601, "unsupportedSite");
        }
    }
}
