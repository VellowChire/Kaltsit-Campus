package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p869b.p872c.AsyncTaskC12814b;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12817c;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12818d;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import com.huawei.updatesdk.p874b.p881e.AbstractC12840a;
import com.huawei.updatesdk.p874b.p881e.C12844e;
import com.huawei.updatesdk.p874b.p883g.C12849b;
import com.huawei.updatesdk.p874b.p884h.C12852b;
import com.huawei.updatesdk.p874b.p884h.C12853c;
import com.huawei.updatesdk.p874b.p884h.C12854d;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.appmgr.bean.C12863d;
import com.huawei.updatesdk.service.appmgr.bean.C12864e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.e */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC12887e extends AsyncTask<Void, Void, C12818d> {

    /* JADX INFO: renamed from: a */
    private Context f54145a;

    /* JADX INFO: renamed from: b */
    private CheckUpdateCallBack f54146b;

    /* JADX INFO: renamed from: c */
    private UpdateParams f54147c;

    /* JADX INFO: renamed from: d */
    private Toast f54148d;

    /* JADX INFO: renamed from: g */
    private AsyncTaskC12814b f54151g;

    /* JADX INFO: renamed from: e */
    private boolean f54149e = false;

    /* JADX INFO: renamed from: f */
    private List<String> f54150f = new ArrayList();

    /* JADX INFO: renamed from: h */
    private boolean f54152h = false;

    public AsyncTaskC12887e(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack) {
        this.f54147c = updateParams;
        this.f54145a = context;
        this.f54146b = checkUpdateCallBack;
        C12888f.m58015f().m58019b(updateParams.getServiceZone());
    }

    /* JADX INFO: renamed from: a */
    private PackageInfo m58004a(Context context, String str) {
        PackageInfo packageInfoM57886a = C12852b.m57886a(str, context);
        if (packageInfoM57886a != null) {
            return packageInfoM57886a;
        }
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = str;
        packageInfo.versionName = "1.0";
        packageInfo.versionCode = 1;
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.targetSdkVersion = 19;
        packageInfo.applicationInfo = applicationInfo;
        return packageInfo;
    }

    /* JADX INFO: renamed from: a */
    private C12818d m58005a(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m58004a(context, it.next()));
        }
        C12863d c12863d = !C12854d.m57905a(this.f54147c.getParamList()) ? new C12863d(this.f54147c.getParamList()) : C12863d.m57934a(arrayList);
        c12863d.m57939d(this.f54152h ? 34 : 0);
        c12863d.m57937b(0);
        c12863d.m57940d(C12806c.m57690b(context, C12844e.m57864a(this.f54152h ? "apptouch" : "default").mo57857b()));
        if (isCancelled()) {
            C12793a.m57628c("UpdateSDKCheckTask", "UpdateSDK task is canceled and return empty upgradeInfo");
            return null;
        }
        AsyncTaskC12814b asyncTaskC12814b = new AsyncTaskC12814b(c12863d, null);
        this.f54151g = asyncTaskC12814b;
        return asyncTaskC12814b.m57746c();
    }

    /* JADX INFO: renamed from: a */
    private void m58006a() {
        Toast toast = this.f54148d;
        if (toast != null) {
            toast.cancel();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m58007a(Context context, ApkUpgradeInfo apkUpgradeInfo) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AppUpdateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("app_update_parm", apkUpgradeInfo);
        bundle.putBoolean("app_must_btn", this.f54147c.isMustBtnOne());
        bundle.putBoolean("is_apptouch", this.f54152h);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            C12796a.m57642b("UpdateSDKCheckTask", "go AppUpdateActivity error: " + e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m58008a(List<ApkUpgradeInfo> list) {
        if (C12854d.m57905a(list)) {
            return;
        }
        for (ApkUpgradeInfo apkUpgradeInfo : list) {
            if (apkUpgradeInfo != null && !TextUtils.isEmpty(apkUpgradeInfo.getFullDownUrl_())) {
                if (apkUpgradeInfo.getDiffSize_() > 0) {
                    apkUpgradeInfo.setDiffDownUrl_(apkUpgradeInfo.getDownurl_());
                }
                apkUpgradeInfo.setDownurl_(apkUpgradeInfo.getFullDownUrl_());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m58009b(C12818d c12818d) {
        if (this.f54146b != null) {
            Intent intent = new Intent();
            intent.putExtra("status", 6);
            if (c12818d.m57758a() != null) {
                intent.putExtra(UpdateKey.FAIL_CODE, c12818d.m57758a().ordinal());
            }
            intent.putExtra(UpdateKey.FAIL_REASON, c12818d.m57764c());
            intent.putExtra(UpdateKey.RESPONSE_CODE, c12818d.m57762b());
            this.f54146b.onUpdateInfo(intent);
            this.f54146b.onUpdateStoreError(c12818d.m57765d());
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m58010b() {
        return !this.f54149e && TextUtils.isEmpty(this.f54147c.getTargetPkgName()) && C12854d.m57905a(this.f54147c.getPackageList()) && C12854d.m57905a(this.f54147c.getParamList());
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C12818d doInBackground(Void... voidArr) {
        C12796a.m57640a("UpdateSDKCheckTask", "CheckOtaAndUpdataTask doInBackground");
        C12824a.m57791d().m57801c();
        C12849b.m57877a(this);
        AbstractC12840a abstractC12840aM57864a = C12844e.m57864a(this.f54152h ? "apptouch" : "default");
        abstractC12840aM57864a.mo57860d();
        abstractC12840aM57864a.m57859c();
        C12817c.m57750c(abstractC12840aM57864a.m57858b(this.f54145a));
        String targetPkgName = this.f54147c.getTargetPkgName();
        if (TextUtils.isEmpty(targetPkgName)) {
            targetPkgName = this.f54145a.getPackageName();
        }
        if (!C12854d.m57905a(this.f54147c.getPackageList())) {
            this.f54150f.addAll(this.f54147c.getPackageList());
        } else if (!TextUtils.isEmpty(targetPkgName)) {
            this.f54150f.add(targetPkgName);
        }
        C12824a.m57791d().m57803e(C12888f.m58015f().m58016a());
        return m58005a(this.f54145a, this.f54150f);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C12818d c12818d) {
        ArrayList<ApkUpgradeInfo> arrayList;
        C12849b.m57876a().remove(this);
        m58006a();
        if (this.f54146b == null) {
            C12793a.m57628c("UpdateSDKCheckTask", "UpdateSDK callback is null");
        }
        if (c12818d == null) {
            if (this.f54146b != null) {
                Intent intent = new Intent();
                intent.putExtra("status", 3);
                this.f54146b.onUpdateInfo(intent);
                return;
            }
            return;
        }
        int iM57762b = c12818d.m57762b();
        if (c12818d.m57767f()) {
            C12864e c12864e = (C12864e) c12818d;
            arrayList = c12864e.list;
            if (!C12854d.m57905a(c12864e.notRcmList)) {
                ApkUpgradeInfo apkUpgradeInfo = c12864e.notRcmList.get(0);
                C12793a.m57628c("UpdateSDKCheckTask", "UpdateSDK get update info is not recommend,reason: " + apkUpgradeInfo.getNotRcmReason_() + ",is same signature: " + apkUpgradeInfo.getSameS_());
            }
            m58008a(arrayList);
            if (C12854d.m57905a(arrayList) && this.f54146b != null) {
                C12793a.m57627b("UpdateSDKCheckTask", "no upgrade info");
                Intent intent2 = new Intent();
                intent2.putExtra("status", 3);
                intent2.putExtra(UpdateKey.RESPONSE_CODE, iM57762b);
                this.f54146b.onUpdateInfo(intent2);
            }
        } else {
            m58009b(c12818d);
            C12793a.m57626a("UpdateSDKCheckTask", "get app update msg failed,responseCode is " + c12818d.m57765d() + ",failreason: " + c12818d.m57764c());
            arrayList = null;
        }
        if (C12854d.m57905a(arrayList)) {
            if (m58010b()) {
                C12793a.m57627b("UpdateSDKCheckTask", "show no upgrade info toast.");
                Context context = this.f54145a;
                Toast.makeText(context, C12853c.m57900c(context, "upsdk_update_check_no_new_version"), 0).show();
                return;
            }
            return;
        }
        ApkUpgradeInfo apkUpgradeInfo2 = arrayList.get(0);
        if (this.f54146b != null) {
            Intent intent3 = new Intent();
            intent3.putExtra(UpdateKey.INFO, (Serializable) apkUpgradeInfo2);
            intent3.putParcelableArrayListExtra(UpdateKey.INFO_LIST, arrayList);
            intent3.putExtra("status", 7);
            intent3.putExtra(UpdateKey.RESPONSE_CODE, iM57762b);
            this.f54146b.onUpdateInfo(intent3);
        }
        if (apkUpgradeInfo2 != null) {
            C12793a.m57627b("UpdateSDKCheckTask", "ApkUpgradeInfo,version = " + apkUpgradeInfo2.getVersion_() + ",versionCode = " + apkUpgradeInfo2.getVersionCode_() + ",detailId = " + apkUpgradeInfo2.getDetailId_() + ",devType = " + apkUpgradeInfo2.getDevType_() + ",packageName = " + apkUpgradeInfo2.getPackage_() + ",oldVersionCode = " + apkUpgradeInfo2.getOldVersionCode_());
        } else {
            C12793a.m57626a("UpdateSDKCheckTask", "info == null");
        }
        if (this.f54147c.isShowImmediate()) {
            m58007a(this.f54145a, apkUpgradeInfo2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58013a(boolean z) {
        this.f54152h = z;
    }

    /* JADX INFO: renamed from: b */
    public void m58014b(boolean z) {
        this.f54149e = z;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        AsyncTaskC12814b asyncTaskC12814b = this.f54151g;
        if (asyncTaskC12814b != null) {
            asyncTaskC12814b.m57745b();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        C12886d.m57999a().m58002a(this.f54146b);
        if (m58010b()) {
            Context context = this.f54145a;
            Toast toastMakeText = Toast.makeText(context, C12853c.m57900c(context, "upsdk_checking_update_prompt"), 1);
            this.f54148d = toastMakeText;
            toastMakeText.show();
        }
    }
}
