package com.huawei.hms.update.manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.availableupdate.AbstractC12517n;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p859ui.UpdateBean;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateManager {
    /* JADX INFO: renamed from: a */
    public static boolean m57346a(Context context, String str) {
        PackageManagerHelper.PackageStates packageStates = new PackageManagerHelper(context).getPackageStates(str);
        HMSLog.m57339i("UpdateManager", "app is: " + str + ";status is:" + packageStates);
        return PackageManagerHelper.PackageStates.ENABLED == packageStates;
    }

    /* JADX INFO: renamed from: b */
    public static void m57347b(Context context, ArrayList<Integer> arrayList) {
        if (!m57346a(context, PackageConstants.SERVICES_PACKAGE_APPMARKET) || PackageConstants.SERVICES_PACKAGE_APPMARKET.equals(context.getPackageName())) {
            return;
        }
        arrayList.add(5);
    }

    /* JADX INFO: renamed from: c */
    public static void m57349c(Context context, ArrayList<Integer> arrayList) {
        if (m57346a(context, PackageConstants.SERVICES_PACKAGE_APPMARKET) && !PackageConstants.SERVICES_PACKAGE_APPMARKET.equals(context.getPackageName()) && m57350c(context)) {
            arrayList.add(5);
        } else if (m57351d(context)) {
            arrayList.add(7);
        } else {
            if (m57345a(context)) {
                return;
            }
            arrayList.add(6);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57351d(Context context) {
        String str;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.apptouch.intent.action.update_hms"), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            str = null;
        } else {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null) {
                    str = serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str) && SystemUtils.isSystemApp(context.getApplicationContext(), str)) {
                        break;
                    }
                }
            }
            str = null;
        }
        return str != null;
    }

    public static Intent getStartUpdateIntent(Activity activity, UpdateBean updateBean) {
        int iIntValue;
        if (activity == null || updateBean == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(updateBean.getClientAppName())) {
            m57343a(activity, (ArrayList<Integer>) arrayList);
        } else {
            m57344a((Context) activity, (ArrayList<Integer>) arrayList);
        }
        if (arrayList.size() > 0) {
            iIntValue = ((Integer) arrayList.get(0)).intValue();
        } else {
            HMSLog.m57339i("UpdateManager", "typeList is empty, no upgrade solution");
            iIntValue = -2;
        }
        updateBean.setTypeList(arrayList);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, AbstractC12517n.m56354a(iIntValue));
        intentStartBridgeActivity.putExtra(BridgeActivity.EXTRA_DELEGATE_UPDATE_INFO, updateBean);
        return intentStartBridgeActivity;
    }

    public static void startUpdate(Activity activity, int i, UpdateBean updateBean) {
        Intent startUpdateIntent = getStartUpdateIntent(activity, updateBean);
        if (startUpdateIntent != null) {
            activity.startActivityForResult(startUpdateIntent, i);
        }
    }

    public static Intent startUpdateIntent(Activity activity) {
        int iIntValue;
        Intent intentStartBridgeActivity;
        if (activity == null) {
            return null;
        }
        UpdateBean updateBean = new UpdateBean();
        updateBean.setHmsOrApkUpgrade(true);
        updateBean.setClientPackageName(HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName());
        updateBean.setClientVersionCode(HMSPackageManager.getInstance(activity.getApplicationContext()).getHmsVersionCode());
        updateBean.setClientAppId("C10132067");
        updateBean.setNeedConfirm(false);
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(activity.getApplicationContext());
        }
        updateBean.setClientAppName(ResourceLoaderUtil.getString("hms_update_title"));
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(updateBean.getClientAppName())) {
            m57343a(activity, (ArrayList<Integer>) arrayList);
        } else {
            m57344a((Context) activity, (ArrayList<Integer>) arrayList);
        }
        updateBean.setTypeList(arrayList);
        if (arrayList.size() > 1) {
            intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, AbstractC12517n.m56354a(((Integer) arrayList.get(1)).intValue()));
        } else {
            if (arrayList.size() > 0) {
                iIntValue = ((Integer) arrayList.get(0)).intValue();
            } else {
                HMSLog.m57339i("UpdateManager", "typeList is empty, no upgrade solution");
                iIntValue = -2;
            }
            intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, AbstractC12517n.m56354a(iIntValue));
        }
        intentStartBridgeActivity.putExtra(BridgeActivity.EXTRA_DELEGATE_UPDATE_INFO, updateBean);
        return intentStartBridgeActivity;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57348b(Context context) {
        int packageVersionCode = new PackageManagerHelper(context).getPackageVersionCode(PackageConstants.SERVICES_PACKAGE_APPMARKET);
        HMSLog.m57339i("UpdateManager", "getHiappVersion is " + packageVersionCode);
        return ((long) packageVersionCode) >= 70203000;
    }

    /* JADX INFO: renamed from: a */
    public static void m57344a(Context context, ArrayList<Integer> arrayList) {
        if (SystemUtils.isTVDevice()) {
            arrayList.add(5);
            return;
        }
        if (SystemUtils.isSystemApp(context.getApplicationContext(), PackageConstants.SERVICES_PACKAGE_APPMARKET) && m57348b(context) && SystemUtils.isChinaROM()) {
            arrayList.add(0);
            arrayList.add(6);
        } else {
            m57349c(context, arrayList);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57350c(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (context == null) {
            HMSLog.m57339i("UpdateManager", "In isAgNewVersion, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m57339i("UpdateManager", "In isAgNewVersion, configuration not found for base version setting");
            return false;
        }
        try {
            applicationInfo = packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_APPMARKET, 128).applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e("UpdateManager", "In isAgNewVersion, Failed to read meta data from base version setting channel.");
        }
        if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.client.service.name:base")) {
            String string = applicationInfo.metaData.getString("com.huawei.hms.client.service.name:base");
            if (!TextUtils.isEmpty(string) && string.split(SymbolExpUtil.SYMBOL_COLON).length == 2) {
                if (StringUtil.convertVersion2Integer(string.split(SymbolExpUtil.SYMBOL_COLON)[1]) >= 50004100) {
                    return true;
                }
                HMSLog.m57339i("UpdateManager", "In isAgNewVersion, configuration not found for base version setting");
                return false;
            }
            HMSLog.m57339i("UpdateManager", "In isAgNewVersion, configuration not found for base version setting");
            return false;
        }
        HMSLog.m57339i("UpdateManager", "In isAgNewVersion, configuration not found for base version setting");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m57343a(Activity activity, ArrayList<Integer> arrayList) {
        if (!m57346a(activity, PackageConstants.SERVICES_PACKAGE_APPMARKET) || PackageConstants.SERVICES_PACKAGE_APPMARKET.equals(activity.getPackageName())) {
            return;
        }
        arrayList.add(5);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57345a(Context context) {
        Bundle bundle;
        if (context == null) {
            HMSLog.m57337e("UpdateManager", "In getAndroidMarketSetting, context is null.");
            return true;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m57339i("UpdateManager", "In getAndroidMarketSetting, configuration not found for android channel market setting.");
            return true;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.client.channel.androidMarket")) {
                return applicationInfo.metaData.getBoolean("com.huawei.hms.client.channel.androidMarket", true);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e("UpdateManager", "In getAndroidMarketSetting, Failed to read meta data from android market channel.");
        }
        HMSLog.m57339i("UpdateManager", "In getAndroidMarketSetting, configuration not found for android channel market setting.");
        return true;
    }

    public static Intent getStartUpdateIntent(Context context, UpdateBean updateBean) {
        int iIntValue;
        if (context == null || updateBean == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(updateBean.getClientAppName())) {
            m57344a(context, (ArrayList<Integer>) arrayList);
        } else {
            m57347b(context, arrayList);
        }
        if (arrayList.size() > 0) {
            iIntValue = ((Integer) arrayList.get(0)).intValue();
        } else {
            HMSLog.m57339i("UpdateManager", "typeList is empty, no upgrade solution");
            iIntValue = -2;
        }
        updateBean.setTypeList(arrayList);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(context, AbstractC12517n.m56354a(iIntValue));
        intentStartBridgeActivity.putExtra(BridgeActivity.EXTRA_DELEGATE_UPDATE_INFO, updateBean);
        return intentStartBridgeActivity;
    }
}
