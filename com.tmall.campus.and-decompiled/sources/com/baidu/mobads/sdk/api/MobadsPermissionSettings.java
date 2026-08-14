package com.baidu.mobads.sdk.api;

import android.os.Bundle;
import com.baidu.mobads.sdk.internal.C5694aa;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.baidu.mobads.sdk.internal.C5719az;
import com.baidu.mobads.sdk.internal.C5725bd;
import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MobadsPermissionSettings {
    private static final String PERMISSION_APP_LIST = "permission_app_list";
    private static final String PERMISSION_APP_UPDATE = "permission_app_update";
    private static final String PERMISSION_DEVICE_INFO = "permission_device_info";
    private static final String PERMISSION_LIMIT_STATE = "permission_limitpersonalads";
    private static final String PERMISSION_LOCATION = "permission_location";
    private static final String PERMISSION_OAID = "permission_oaid";
    private static final String PERMISSION_PHONE_STATE = "permission_read_phone_state";
    private static final String PERMISSION_RUNNING_APP = "permission_running_app";
    private static final String PERMISSION_STORAGE = "permission_storage";
    private static boolean mAccessAppListGranted = false;
    private static boolean mAccessLocationGranted = false;
    private static boolean mAppUpdateGranted = true;
    private static boolean mCheckSPLimit = false;
    private static boolean mDeviceInfoGranted = true;
    private static boolean mExternalStorageGranted = false;
    private static boolean mLimitPrivacyAds = false;
    private static boolean mOAIDGranted = true;
    private static boolean mReadPhoneStateGranted = false;
    private static boolean mRunningAppGranted = true;

    public static void setPermissionReadDeviceID(boolean z) {
        mReadPhoneStateGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionLocation(boolean z) {
        mAccessLocationGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionStorage(boolean z) {
        mExternalStorageGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionAppList(boolean z) {
        mAccessAppListGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionOAID(boolean z) {
        mOAIDGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionDeviceInfo(boolean z) {
        mDeviceInfoGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionAppUpdate(boolean z) {
        mAppUpdateGranted = z;
        postPermissionInfoRemote();
    }

    public static void setPermissionRunningApp(boolean z) {
        mRunningAppGranted = z;
        postPermissionInfoRemote();
    }

    public static void setLimitPersonalAds(boolean z) {
        mLimitPrivacyAds = z;
        postLimitInfoRemote();
    }

    public static boolean getLimitPersonalAdsStatus() {
        updateSPLimitTag();
        return mLimitPrivacyAds;
    }

    private static void updateSPLimitTag() {
        C5694aa c5694aaM17892a;
        IXAdContainerFactory iXAdContainerFactoryM17904c;
        try {
            if (mCheckSPLimit || (c5694aaM17892a = C5694aa.m17892a()) == null || (iXAdContainerFactoryM17904c = c5694aaM17892a.m17904c()) == null) {
                return;
            }
            Object remoteParam = iXAdContainerFactoryM17904c.getRemoteParam("limitPersonalAds", new Object[0]);
            if (remoteParam instanceof Boolean) {
                mLimitPrivacyAds = ((Boolean) remoteParam).booleanValue();
                mCheckSPLimit = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static boolean handleIntegrationInfo(Bundle bundle) {
        try {
            switchDebugLog(bundle);
            IXAdContainerFactory iXAdContainerFactoryM17904c = C5694aa.m17892a().m17904c();
            if (iXAdContainerFactoryM17904c == null) {
                return false;
            }
            iXAdContainerFactoryM17904c.getRemoteParam("integrationInfo", bundle);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private static void switchDebugLog(Bundle bundle) {
        if (bundle != null && bundle.containsKey(Constants.SP_KEY_DEBUG_MODE)) {
            if (bundle.getBoolean(Constants.SP_KEY_DEBUG_MODE)) {
                C5719az.m18083a(true);
                return;
            } else {
                C5719az.m18073a();
                return;
            }
        }
        if (bundle == null || !bundle.containsKey(C5718ay.f21134b)) {
            return;
        }
        if (bundle.getBoolean(C5718ay.f21134b)) {
            C5719az.m18078a((C5719az.a) new C5718ay());
        } else {
            C5719az.m18113i(C5718ay.f21134b);
        }
    }

    public static JSONObject getPermissionInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PERMISSION_LOCATION, "" + mAccessLocationGranted);
            jSONObject.put(PERMISSION_STORAGE, "" + mExternalStorageGranted);
            jSONObject.put(PERMISSION_APP_LIST, "" + mAccessAppListGranted);
            jSONObject.put(PERMISSION_PHONE_STATE, "" + mReadPhoneStateGranted);
            jSONObject.put(PERMISSION_OAID, "" + mOAIDGranted);
            jSONObject.put(PERMISSION_APP_UPDATE, "" + mAppUpdateGranted);
            jSONObject.put(PERMISSION_RUNNING_APP, "" + mRunningAppGranted);
            jSONObject.put(PERMISSION_DEVICE_INFO, "" + mDeviceInfoGranted);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static void postPermissionInfoRemote() {
        IXAdContainerFactory iXAdContainerFactoryM17904c = C5694aa.m17892a().m17904c();
        if (iXAdContainerFactoryM17904c != null) {
            iXAdContainerFactoryM17904c.onTaskDistribute(C5725bd.f21249a, getPermissionInfo());
        }
    }

    public static JSONObject getLimitInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PERMISSION_LIMIT_STATE, mLimitPrivacyAds);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static void postLimitInfoRemote() {
        IXAdContainerFactory iXAdContainerFactoryM17904c = C5694aa.m17892a().m17904c();
        if (iXAdContainerFactoryM17904c != null) {
            iXAdContainerFactoryM17904c.onTaskDistribute(C5725bd.f21250b, getLimitInfo());
        }
    }
}
