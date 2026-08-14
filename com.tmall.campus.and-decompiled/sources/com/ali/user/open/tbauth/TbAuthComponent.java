package com.ali.user.open.tbauth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.config.AuthOption;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.service.StorageService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.tbauth.context.TbAuthContext;
import com.ali.user.open.tbauth.p028ui.C3075R;
import com.ali.user.open.tbauth.p028ui.TbAuthWebViewActivity;
import com.p1580ut.mini.UTHitBuilders;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TbAuthComponent {
    public static final TbAuthComponent INSTANCE = new TbAuthComponent();
    private static final String OAUTH_API = "taobao.oauth.code.create";
    private static final String TAG = "TbAuthComponent";

    private TbAuthComponent() {
    }

    public void showLogin(Activity activity) {
        SDKLogger.m1851d(TAG, "showLogin");
        AuthOption authOption = KernelContext.sOneTimeAuthOption;
        AuthOption authOption2 = AuthOption.H5ONLY;
        if (authOption == authOption2) {
            showH5Login(activity);
            return;
        }
        if (TbAuthContext.h5Only || KernelContext.authOption == authOption2) {
            showH5Login(activity);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.taobao.open.intent.action.GETWAY");
        intent.setPackage("com.taobao.taobao");
        StringBuilder sb = new StringBuilder("tbopen://m.taobao.com/getway/oauth?");
        sb.append("&appkey=");
        sb.append(((StorageService) AliMemberSDK.getService(StorageService.class)).getAppKey());
        sb.append("&pluginName=");
        sb.append(OAUTH_API);
        sb.append("&apkSign=");
        sb.append("&sign=");
        if (!TextUtils.isEmpty(getIbbCode())) {
            if (!TextUtils.isEmpty(TbAuthContext.sIBB)) {
                sb.append("&IBB=");
                sb.append(TbAuthContext.sIBB);
            }
            if (!TextUtils.isEmpty(TbAuthContext.sSceneCode)) {
                sb.append("&sceneCode=");
                sb.append(TbAuthContext.sSceneCode);
            } else {
                sb.append("&BaiChuanIBB4Bind=");
                sb.append(getIbbCode());
            }
        } else {
            if (!TextUtils.isEmpty(TbAuthContext.sIBB)) {
                sb.append("&IBB=");
                sb.append(TbAuthContext.sIBB);
            }
            if (!TextUtils.isEmpty(TbAuthContext.sSceneCode)) {
                sb.append("&sceneCode=");
                sb.append(TbAuthContext.sSceneCode);
            } else {
                sb.append("&sceneCode=10000");
            }
        }
        if (!TextUtils.isEmpty(TbAuthContext.authorizeToken)) {
            sb.append("&authorizeToken=");
            sb.append(TbAuthContext.authorizeToken);
        }
        sb.append("&sdkTraceId=" + TbAuthContext.traceId);
        intent.setData(Uri.parse(sb.toString()));
        if (activity.getPackageManager().queryIntentActivities(intent, 0).size() > 0) {
            try {
                HashMap map = new HashMap();
                map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Native", map);
                activity.startActivityForResult(intent, RequestCode.OPEN_TAOBAO);
                return;
            } catch (Throwable th) {
                SDKLogger.m1851d(TAG, "startActivityForResult fail == " + th.getMessage());
                showH5Login(activity);
                return;
            }
        }
        showH5Login(activity);
    }

    private String getIbbCode() {
        if (TbAuthContext.isBind) {
            String str = TbAuthContext.loginBridgeName;
            return "10024";
        }
        return "";
    }

    public void showH5Login(Activity activity) {
        SDKLogger.m1851d(TAG, "open H5 login");
        HashMap map = new HashMap();
        map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
        ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_H5", map);
        Intent intent = new Intent(activity, (Class<?>) TbAuthWebViewActivity.class);
        intent.putExtra("url", ConfigManager.LOGIN_HOST + ((StorageService) AliMemberSDK.getService(StorageService.class)).getAppKey() + "&sdkTraceId=" + TbAuthContext.traceId);
        intent.putExtra("title", activity.getString(C3075R.string.member_sdk_authorize_title));
        activity.startActivityForResult(intent, RequestCode.OPEN_H5_LOGIN);
    }
}
