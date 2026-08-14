package com.meishu.sdk.platform;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.utils.LogUtil;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ADPlatformHelper {
    private static final String TAG = "ADPlatformHelper";

    private static boolean checkPlatformPermission(Context context, String str) {
        List<String> neededPermissions = C15901a.m71656a(str).config().getNeededPermissions();
        if (neededPermissions == null) {
            return true;
        }
        Iterator<String> it = neededPermissions.iterator();
        while (it.hasNext()) {
            if (ContextCompat.checkSelfPermission(context, it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkTypeSupport(AbstractC15975c abstractC15975c, String str) {
        for (AdType adType : C15901a.m71656a(str).support()) {
            if (abstractC15975c.getAdType().equals(adType)) {
                return true;
            }
        }
        return false;
    }

    public static SdkAdInfo[] filterValidSdk(Context context, SdkAdInfo[] sdkAdInfoArr, AbstractC15975c abstractC15975c) {
        if (sdkAdInfoArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(sdkAdInfoArr.length);
        for (int i = 0; i < sdkAdInfoArr.length; i++) {
            if (isSdkValid(context, sdkAdInfoArr[i], abstractC15975c)) {
                if (AdSdk.adConfig() != null && AdSdk.adConfig().isUseMediation()) {
                    arrayList.add(sdkAdInfoArr[i]);
                } else if (!TextUtils.isEmpty(sdkAdInfoArr[i].getCls())) {
                    arrayList.add(sdkAdInfoArr[i]);
                }
            }
        }
        return (SdkAdInfo[]) arrayList.toArray(new SdkAdInfo[0]);
    }

    private static boolean isSdkValid(Context context, SdkAdInfo sdkAdInfo, AbstractC15975c abstractC15975c) {
        String sdk;
        try {
            sdk = sdkAdInfo.getSdk();
            try {
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            sdk = null;
        }
        if (TextUtils.isEmpty(sdk)) {
            LogUtil.m71802e(TAG, "sdk invalid, platform is empty");
            return false;
        }
        if (GlobalSetting.ADMOB_SDK_WRAPPER.equals(sdkAdInfo.getSdk())) {
            if (AdSdk.getAdmobVersionName() != null) {
                return true;
            }
            LogUtil.m71802e(TAG, "sdk invalid (" + sdk + "), check lib import");
            return false;
        }
        if ("PANGLE".equals(sdkAdInfo.getSdk())) {
            if (AdSdk.getPangleVersionName() != null) {
                return true;
            }
            LogUtil.m71802e(TAG, "sdk invalid (" + sdk + "), check lib import");
            return false;
        }
        if ("DM".equals(sdkAdInfo.getSdk())) {
            if (AdSdk.getDuoMengVersionName() != null) {
                return true;
            }
            LogUtil.m71802e(TAG, "sdk invalid (" + sdk + "), check lib import");
            return false;
        }
        if ("SGM".equals(sdkAdInfo.getSdk())) {
            if (AdSdk.getSGMVersionName() != null) {
                return true;
            }
            LogUtil.m71802e(TAG, "sdk invalid (" + sdk + "), check lib import");
            return false;
        }
        Iterator<String> it = PlatformFactory.ploatforms.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(sdk) && checkPlatformPermission(context, sdk) && checkTypeSupport(abstractC15975c, sdk)) {
                return true;
            }
        }
        LogUtil.m71802e(TAG, "sdk invalid (" + sdk + "), check lib import");
        return false;
    }
}
