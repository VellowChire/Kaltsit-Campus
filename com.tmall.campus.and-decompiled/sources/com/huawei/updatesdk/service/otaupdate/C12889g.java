package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12804a;
import com.huawei.updatesdk.p860a.p861a.p866d.p868i.C12809a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import com.huawei.updatesdk.p874b.p879c.C12829b;
import com.huawei.updatesdk.p874b.p883g.C12849b;
import com.huawei.updatesdk.p874b.p883g.C12850c;
import com.huawei.updatesdk.p874b.p884h.C12853c;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.appmgr.bean.AppInfoAdapter;
import com.huawei.updatesdk.service.otaupdate.UpdateParams;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C12889g {
    /* JADX INFO: renamed from: a */
    public static void m58025a() {
        Log.i("UpdateSdk", "UpdateSDK releaseCallBack");
        C12886d.m57999a().m58002a((CheckUpdateCallBack) null);
        List<AsyncTask> listM57876a = C12849b.m57876a();
        if (listM57876a == null || listM57876a.isEmpty()) {
            return;
        }
        for (AsyncTask asyncTask : listM57876a) {
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            Log.d("UpdateSdk", "cancel task");
        }
        listM57876a.clear();
    }

    /* JADX INFO: renamed from: a */
    private static void m58026a(Context context) {
        C12810a.m57716a(context);
        Log.i("updatesdk", "UpdateSDK version is: 3.0.1.300 ,flavor: envrelease ,pkgName: " + context.getPackageName());
        if (C12829b.m57816a().mo57811b() == 3) {
            C12804a.m57673b(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58027a(Context context, ApkUpgradeInfo apkUpgradeInfo, AppInfoAdapter appInfoAdapter) {
        if (appInfoAdapter != null && !TextUtils.isEmpty(appInfoAdapter.getAppStorePkgName()) && !TextUtils.equals(C12888f.m58015f().m58020c(), appInfoAdapter.getAppStorePkgName())) {
            C12888f.m58015f().m58022d(appInfoAdapter.getAppStorePkgName());
        }
        if (appInfoAdapter != null && !TextUtils.isEmpty(appInfoAdapter.getAppStorePkgName())) {
            C12888f.m58015f().m58021c(appInfoAdapter.getBusiness());
        }
        m58029a(context, apkUpgradeInfo, appInfoAdapter != null && appInfoAdapter.isMustBtnOne(), true);
    }

    /* JADX INFO: renamed from: a */
    public static void m58028a(Context context, ApkUpgradeInfo apkUpgradeInfo, boolean z) {
        m58029a(context, apkUpgradeInfo, z, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m58029a(Context context, ApkUpgradeInfo apkUpgradeInfo, boolean z, boolean z2) {
        StringBuilder sb;
        String str;
        if (context == null || apkUpgradeInfo == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AppUpdateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("app_update_parm", apkUpgradeInfo);
        bundle.putBoolean("app_must_btn", z);
        bundle.putBoolean("is_apptouch", z2);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e = e;
            sb = new StringBuilder();
            str = "go AppUpdateActivity error: ";
            sb.append(str);
            sb.append(e.toString());
            Log.e("UpdateSdk", sb.toString());
        } catch (SecurityException e2) {
            e = e2;
            sb = new StringBuilder();
            str = "go AppUpdateActivity security error: ";
            sb.append(str);
            sb.append(e.toString());
            Log.e("UpdateSdk", sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58030a(Context context, CheckUpdateCallBack checkUpdateCallBack, AppInfoAdapter appInfoAdapter) {
        String business;
        if (context == null) {
            return;
        }
        UpdateParams.Builder builder = new UpdateParams.Builder();
        if (appInfoAdapter == null || TextUtils.isEmpty(appInfoAdapter.getAppStorePkgName())) {
            C12888f.m58015f().m58021c(null);
            business = null;
        } else {
            business = appInfoAdapter.getBusiness();
            C12888f.m58015f().m58021c(business);
        }
        if (appInfoAdapter != null) {
            if (!TextUtils.isEmpty(appInfoAdapter.getServiceZone())) {
                builder.setServiceZone(appInfoAdapter.getServiceZone());
            }
            m58036a(appInfoAdapter.getAppStorePkgName());
            builder.setTargetPkgName(appInfoAdapter.getTargetPkgName()).setPackageList(appInfoAdapter.getPackageList()).setMustBtnOne(appInfoAdapter.isMustBtnOne()).setIsShowImmediate(appInfoAdapter.isShowImmediate()).setMinIntervalDay(appInfoAdapter.getMinIntervalDay());
        }
        UpdateParams updateParamsBuild = builder.build();
        updateParamsBuild.resetParamList();
        m58034a(context, updateParamsBuild, checkUpdateCallBack, !TextUtils.isEmpty(business));
    }

    /* JADX INFO: renamed from: a */
    public static void m58031a(Context context, CheckUpdateCallBack checkUpdateCallBack, boolean z, int i, boolean z2) {
        if (context == null || !C12809a.m57715d(context)) {
            return;
        }
        m58026a(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM57797b = C12824a.m57791d().m57797b();
        if (i == 0 || Math.abs(jCurrentTimeMillis - jM57797b) >= ((long) i) * 86400000) {
            C12824a.m57791d().m57794a(jCurrentTimeMillis);
            AsyncTaskC12887e asyncTaskC12887e = new AsyncTaskC12887e(context, new UpdateParams.Builder().setIsShowImmediate(z).setMustBtnOne(z2).setMinIntervalDay(i).build(), checkUpdateCallBack);
            asyncTaskC12887e.m58014b(true);
            asyncTaskC12887e.executeOnExecutor(C12850c.f54066b, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58032a(Context context, CheckUpdateCallBack checkUpdateCallBack, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        if (C12809a.m57715d(context)) {
            m58026a(context);
            new AsyncTaskC12887e(context, new UpdateParams.Builder().setIsShowImmediate(z).setMustBtnOne(z2).build(), checkUpdateCallBack).executeOnExecutor(C12850c.f54066b, new Void[0]);
            return;
        }
        if (checkUpdateCallBack != null) {
            Intent intent = new Intent();
            intent.putExtra("status", 2);
            checkUpdateCallBack.onUpdateInfo(intent);
        }
        Toast.makeText(context, C12853c.m57900c(context, "upsdk_no_available_network_prompt_toast"), 0).show();
    }

    /* JADX INFO: renamed from: a */
    public static void m58033a(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack) {
        if (context == null || updateParams == null || checkUpdateCallBack == null) {
            return;
        }
        m58026a(context);
        updateParams.resetParamList();
        m58037b(context, updateParams, checkUpdateCallBack);
    }

    /* JADX INFO: renamed from: a */
    private static void m58034a(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack, boolean z) {
        if (context == null || updateParams == null || checkUpdateCallBack == null) {
            return;
        }
        m58026a(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM57797b = C12824a.m57791d().m57797b();
        if (updateParams.getMinIntervalDay() == 0 || Math.abs(jCurrentTimeMillis - jM57797b) >= ((long) updateParams.getMinIntervalDay()) * 86400000) {
            if (!C12809a.m57715d(context)) {
                Intent intent = new Intent();
                intent.putExtra("status", 2);
                checkUpdateCallBack.onUpdateInfo(intent);
            } else {
                C12824a.m57791d().m57794a(jCurrentTimeMillis);
                AsyncTaskC12887e asyncTaskC12887e = new AsyncTaskC12887e(context, updateParams, checkUpdateCallBack);
                asyncTaskC12887e.m58013a(z);
                asyncTaskC12887e.executeOnExecutor(C12850c.f54066b, new Void[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58035a(Context context, String str, CheckUpdateCallBack checkUpdateCallBack) {
        if (context == null || TextUtils.isEmpty(str) || checkUpdateCallBack == null) {
            if (checkUpdateCallBack != null) {
                Intent intent = new Intent();
                intent.putExtra("status", 1);
                checkUpdateCallBack.onUpdateInfo(intent);
                return;
            }
            return;
        }
        if (C12809a.m57715d(context)) {
            m58026a(context);
            new AsyncTaskC12887e(context, new UpdateParams.Builder().setMustBtnOne(false).setTargetPkgName(str).build(), checkUpdateCallBack).executeOnExecutor(C12850c.f54066b, new Void[0]);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("status", 2);
            checkUpdateCallBack.onUpdateInfo(intent2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58036a(String str) {
        C12888f.m58015f().m58022d(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m58037b(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack) {
        m58034a(context, updateParams, checkUpdateCallBack, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m58038b(String str) {
        C12888f.m58015f().m58019b(str);
    }
}
