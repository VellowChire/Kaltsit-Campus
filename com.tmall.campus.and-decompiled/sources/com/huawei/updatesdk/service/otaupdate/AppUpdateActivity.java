package com.huawei.updatesdk.service.otaupdate;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.TextAppearanceSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p861a.p866d.p868i.C12809a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p871b.AbstractC12811a;
import com.huawei.updatesdk.p860a.p869b.p871b.C12812b;
import com.huawei.updatesdk.p874b.p880d.AsyncTaskC12836c;
import com.huawei.updatesdk.p874b.p880d.C12834a;
import com.huawei.updatesdk.p874b.p880d.C12835b;
import com.huawei.updatesdk.p874b.p880d.C12839f;
import com.huawei.updatesdk.p874b.p881e.C12844e;
import com.huawei.updatesdk.p874b.p882f.C12847c;
import com.huawei.updatesdk.p874b.p882f.InterfaceC12846b;
import com.huawei.updatesdk.p874b.p884h.C12852b;
import com.huawei.updatesdk.p874b.p884h.C12853c;
import com.huawei.updatesdk.p874b.p884h.C12854d;
import com.huawei.updatesdk.p874b.p885i.C12855a;
import com.huawei.updatesdk.p874b.p885i.InterfaceC12856b;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.appmgr.bean.C12862c;
import com.huawei.updatesdk.service.otaupdate.C12885c;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class AppUpdateActivity extends Activity implements InterfaceC12884b, InterfaceC12846b {

    /* JADX INFO: renamed from: a */
    private String f54099a;

    /* JADX INFO: renamed from: b */
    private AlertDialog f54100b;

    /* JADX INFO: renamed from: c */
    private C12855a f54101c;

    /* JADX INFO: renamed from: d */
    private C12855a f54102d;

    /* JADX INFO: renamed from: e */
    private ProgressBar f54103e;

    /* JADX INFO: renamed from: f */
    private TextView f54104f;

    /* JADX INFO: renamed from: l */
    private AsyncTaskC12836c f54110l;

    /* JADX INFO: renamed from: q */
    private C12881q f54115q;

    /* JADX INFO: renamed from: g */
    private boolean f54105g = false;

    /* JADX INFO: renamed from: h */
    private boolean f54106h = false;

    /* JADX INFO: renamed from: i */
    private ApkUpgradeInfo f54107i = null;

    /* JADX INFO: renamed from: j */
    private boolean f54108j = false;

    /* JADX INFO: renamed from: k */
    private boolean f54109k = false;

    /* JADX INFO: renamed from: m */
    private int f54111m = -99;

    /* JADX INFO: renamed from: n */
    private int f54112n = -99;

    /* JADX INFO: renamed from: o */
    private int f54113o = -99;

    /* JADX INFO: renamed from: p */
    private Intent f54114p = null;

    /* JADX INFO: renamed from: r */
    private boolean f54116r = false;

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$a */
    public class DialogInterfaceOnKeyListenerC12865a implements DialogInterface.OnKeyListener {
        public DialogInterfaceOnKeyListenerC12865a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            AppUpdateActivity.this.f54111m = 4;
            AppUpdateActivity.this.finish();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$b */
    public class C12866b implements InterfaceC12856b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C12862c f54118a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C12855a f54119b;

        public C12866b(C12862c c12862c, C12855a c12855a) {
            this.f54118a = c12862c;
            this.f54119b = c12855a;
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: a */
        public void mo57922a() {
            AppUpdateActivity.this.m57980d(this.f54118a);
            this.f54119b.m57910a();
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: b */
        public void mo57923b() {
            this.f54119b.m57910a();
            if (AppUpdateActivity.this.f54108j) {
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                appUpdateActivity.m57966b(appUpdateActivity.f54107i);
            } else {
                AppUpdateActivity.this.f54111m = 4;
                AppUpdateActivity.this.finish();
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$c */
    public class C12867c implements C12855a.d {
        public C12867c() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.C12855a.d
        /* JADX INFO: renamed from: a */
        public void mo57921a() {
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$d */
    public class DialogInterfaceOnKeyListenerC12868d implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C12855a f54122a;

        public DialogInterfaceOnKeyListenerC12868d(C12855a c12855a) {
            this.f54122a = c12855a;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            if (!AppUpdateActivity.this.f54108j) {
                AppUpdateActivity.this.f54111m = 4;
                AppUpdateActivity.this.finish();
                return true;
            }
            this.f54122a.m57910a();
            AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
            appUpdateActivity.m57966b(appUpdateActivity.f54107i);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$e */
    public class RunnableC12869e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C12812b f54124a;

        public RunnableC12869e(C12812b c12812b) {
            this.f54124a = c12812b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle bundleM57727b = this.f54124a.m57727b();
            if (bundleM57727b == null) {
                return;
            }
            int i = bundleM57727b.getInt("INSTALL_STATE");
            C12886d.m57999a().m58001a(AppUpdateActivity.this.m57948a(i, bundleM57727b.getInt("INSTALL_TYPE"), -1));
            AppUpdateActivity.this.m57974c(i);
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$f */
    public class C12870f implements InterfaceC12856b {
        public C12870f() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: a */
        public void mo57922a() {
            AppUpdateActivity.this.f54103e.setProgress(0);
            AppUpdateActivity.this.f54103e.setMax(0);
            AppUpdateActivity.this.f54104f.setText("");
            AppUpdateActivity.this.m57950a();
            if (AppUpdateActivity.this.f54110l != null) {
                AppUpdateActivity.this.f54110l.m57842a();
            }
            AppUpdateActivity.this.f54101c.m57910a();
            if (AppUpdateActivity.this.f54108j) {
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                appUpdateActivity.m57966b(appUpdateActivity.f54107i);
            } else {
                AppUpdateActivity.this.f54111m = 4;
                AppUpdateActivity.this.finish();
            }
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: b */
        public void mo57923b() {
            AppUpdateActivity.this.f54101c.m57910a();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$g */
    public class C12871g implements C12855a.d {
        public C12871g() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.C12855a.d
        /* JADX INFO: renamed from: a */
        public void mo57921a() {
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$h */
    public class ViewOnClickListenerC12872h implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f54128a;

        public ViewOnClickListenerC12872h(String str) {
            this.f54128a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppUpdateActivity.this.m57977c(this.f54128a);
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$i */
    public class C12873i implements InterfaceC12856b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C12862c f54130a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C12855a f54131b;

        public C12873i(C12862c c12862c, C12855a c12855a) {
            this.f54130a = c12862c;
            this.f54131b = c12855a;
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: a */
        public void mo57922a() {
            if (!C12809a.m57715d(AppUpdateActivity.this)) {
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                Toast.makeText(appUpdateActivity, C12853c.m57900c(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0).show();
                AppUpdateActivity.this.finish();
            } else if (C12809a.m57714c(AppUpdateActivity.this) != 1) {
                AppUpdateActivity.this.m57976c(this.f54130a);
            } else {
                AppUpdateActivity.this.m57980d(this.f54130a);
                this.f54131b.m57910a();
            }
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: b */
        public void mo57923b() {
            this.f54131b.m57910a();
            if (AppUpdateActivity.this.f54108j) {
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                appUpdateActivity.m57966b(appUpdateActivity.f54107i);
            } else {
                AppUpdateActivity.this.f54111m = 4;
                AppUpdateActivity.this.finish();
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$j */
    public class C12874j implements C12855a.d {
        public C12874j() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.C12855a.d
        /* JADX INFO: renamed from: a */
        public void mo57921a() {
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$k */
    public class DialogInterfaceOnKeyListenerC12875k implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C12855a f54134a;

        public DialogInterfaceOnKeyListenerC12875k(C12855a c12855a) {
            this.f54134a = c12855a;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            if (!AppUpdateActivity.this.f54108j) {
                AppUpdateActivity.this.f54111m = 4;
                AppUpdateActivity.this.finish();
                return true;
            }
            this.f54134a.m57910a();
            AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
            appUpdateActivity.m57966b(appUpdateActivity.f54107i);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$l */
    public class C12876l implements InterfaceC12856b {
        public C12876l() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: a */
        public void mo57922a() {
            AppUpdateActivity.this.f54113o = 101;
            if (C12809a.m57715d(AppUpdateActivity.this)) {
                AppUpdateActivity.this.m57982e();
                return;
            }
            AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
            Toast.makeText(appUpdateActivity, C12853c.m57900c(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0).show();
            AppUpdateActivity.this.f54111m = 2;
            AppUpdateActivity.this.finish();
        }

        @Override // com.huawei.updatesdk.p874b.p885i.InterfaceC12856b
        /* JADX INFO: renamed from: b */
        public void mo57923b() {
            AppUpdateActivity.this.f54102d.m57910a();
            AppUpdateActivity.this.f54111m = 4;
            AppUpdateActivity.this.f54113o = 100;
            if (AppUpdateActivity.this.f54108j) {
                AppUpdateActivity.this.finish();
                return;
            }
            C12885c c12885c = new C12885c();
            AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
            c12885c.m57996a(appUpdateActivity, appUpdateActivity.f54099a, AppUpdateActivity.this.new C12878n());
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$m */
    public class C12877m implements C12855a.d {
        public C12877m() {
        }

        @Override // com.huawei.updatesdk.p874b.p885i.C12855a.d
        /* JADX INFO: renamed from: a */
        public void mo57921a() {
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$n */
    public class C12878n implements C12885c.a {
        public C12878n() {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.C12885c.a
        /* JADX INFO: renamed from: a */
        public void mo57991a(Boolean bool) {
            if (bool.booleanValue()) {
                try {
                    Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateRemindAction");
                    intent.setPackage(AppUpdateActivity.this.f54099a);
                    AppUpdateActivity.this.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    C12796a.m57642b("AppUpdateActivity", "goHiappUpgrade error: " + e.toString());
                }
            }
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$o */
    public static class DialogInterfaceOnDismissListenerC12879o implements DialogInterface.OnDismissListener {
        private DialogInterfaceOnDismissListenerC12879o() {
        }

        public /* synthetic */ DialogInterfaceOnDismissListenerC12879o(RunnableC12869e runnableC12869e) {
            this();
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra(UpdateKey.DIALOG_STATUS, 10001);
            C12886d.m57999a().m58003b(intent);
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$p */
    public static class DialogInterfaceOnShowListenerC12880p implements DialogInterface.OnShowListener {
        private DialogInterfaceOnShowListenerC12880p() {
        }

        public /* synthetic */ DialogInterfaceOnShowListenerC12880p(RunnableC12869e runnableC12869e) {
            this();
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra(UpdateKey.DIALOG_STATUS, 10002);
            C12886d.m57999a().m58003b(intent);
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$q */
    public class C12881q extends AbstractC12811a {
        private C12881q() {
        }

        public /* synthetic */ C12881q(AppUpdateActivity appUpdateActivity, RunnableC12869e runnableC12869e) {
            this();
        }

        @Override // com.huawei.updatesdk.p860a.p869b.p871b.AbstractC12811a
        /* JADX INFO: renamed from: a */
        public void mo57720a(Context context, C12812b c12812b) {
            if (c12812b.m57729d()) {
                if (AppUpdateActivity.this.f54101c != null) {
                    AppUpdateActivity.this.f54101c.m57910a();
                }
                AppUpdateActivity.this.m57950a();
                String strM57723a = c12812b.m57723a();
                String dataString = c12812b.m57728c().getDataString();
                if (dataString == null || dataString.length() < 9) {
                    return;
                }
                String strSubstring = dataString.substring(8);
                if ("android.intent.action.PACKAGE_ADDED".equals(strM57723a) && TextUtils.equals(AppUpdateActivity.this.f54099a, strSubstring)) {
                    C12886d.m57999a().m58001a(AppUpdateActivity.this.m57948a(6, 0, -1));
                    C12852b.m57888a();
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.m57961a(appUpdateActivity.f54107i.getPackage_(), AppUpdateActivity.this.f54107i.getDetailId_());
                    if (AppUpdateActivity.this.f54108j) {
                        AppUpdateActivity appUpdateActivity2 = AppUpdateActivity.this;
                        appUpdateActivity2.m57966b(appUpdateActivity2.f54107i);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private long m57947a(ApkUpgradeInfo apkUpgradeInfo) {
        long longSize_ = apkUpgradeInfo.getLongSize_();
        if (apkUpgradeInfo.getPackingType_() == 1 && apkUpgradeInfo.getBundleSize_() > 0) {
            return apkUpgradeInfo.getBundleSize_();
        }
        if (apkUpgradeInfo.getPackingType_() == 3 && apkUpgradeInfo.getObbSize_() > 0) {
            longSize_ += apkUpgradeInfo.getObbSize_();
        }
        if (apkUpgradeInfo.getDiffSize_() <= 0) {
            return longSize_;
        }
        long diffSize_ = apkUpgradeInfo.getDiffSize_();
        return (apkUpgradeInfo.getPackingType_() != 3 || apkUpgradeInfo.getObbSize_() <= 0) ? diffSize_ : diffSize_ + apkUpgradeInfo.getObbSize_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Intent m57948a(int i, int i2, int i3) {
        Intent intent = new Intent();
        intent.putExtra(UpdateKey.MARKET_DLD_STATUS, i3);
        intent.putExtra(UpdateKey.MARKET_INSTALL_STATE, i);
        intent.putExtra(UpdateKey.MARKET_INSTALL_TYPE, i2);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m57950a() {
        try {
            AlertDialog alertDialog = this.f54100b;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.f54100b.dismiss();
            this.f54100b = null;
        } catch (IllegalArgumentException unused) {
            C12796a.m57640a("AppUpdateActivity", "progressDialog dismiss IllegalArgumentException");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m57951a(View view) {
        if (C12806c.m57704i()) {
            try {
                ScrollView scrollView = (ScrollView) view.findViewById(C12853c.m57896a(this, "scroll_layout"));
                TypedValue typedValue = new TypedValue();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getTheme().resolveAttribute(R.attr.dialogPreferredPadding, typedValue, true);
                ((WindowManager) getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getMetrics(displayMetrics);
                int iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, displayMetrics);
                scrollView.setPadding(iComplexToDimensionPixelSize, 0, iComplexToDimensionPixelSize, 0);
            } catch (Exception e) {
                C12796a.m57642b("AppUpdateActivity", e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m57952a(C12812b c12812b) {
        Bundle bundleM57727b = c12812b.m57727b();
        if (bundleM57727b != null) {
            int i = bundleM57727b.getInt("download_status_param", -1);
            C12886d.m57999a().m58001a(m57948a(-1, -1, i));
            if (C12834a.m57822a(i)) {
                return;
            }
            m57950a();
            if (C12834a.m57823b(i)) {
                Toast.makeText(this, getString(C12853c.m57900c(this, "upsdk_third_app_dl_install_failed")), 0).show();
                finish();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m57953a(ApkUpgradeInfo apkUpgradeInfo, TextView textView) {
        if (textView == null) {
            return;
        }
        if (apkUpgradeInfo.getDiffSize_() <= 0) {
            textView.setVisibility(8);
            return;
        }
        String strM57904a = C12854d.m57904a(this, (apkUpgradeInfo.getPackingType_() != 3 || apkUpgradeInfo.getObbSize_() <= 0) ? apkUpgradeInfo.getLongSize_() : apkUpgradeInfo.getLongSize_() + apkUpgradeInfo.getObbSize_());
        SpannableString spannableString = new SpannableString(strM57904a);
        spannableString.setSpan(new StrikethroughSpan(), 0, strM57904a.length(), 33);
        spannableString.setSpan(new TextAppearanceSpan("HwChinese-medium", 0, (int) textView.getTextSize(), null, null), 0, spannableString.length(), 33);
        textView.setText(spannableString);
    }

    /* JADX INFO: renamed from: a */
    private void m57960a(String str) {
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage(this.f54099a);
        intent.putExtra("APP_PACKAGENAME", str);
        intent.putExtra("APP_MUST_UPDATE_BTN", this.f54109k);
        try {
            this.f54106h = false;
            startActivityForResult(intent, 1002);
        } catch (ActivityNotFoundException e) {
            C12796a.m57642b("AppUpdateActivity", "goHiappUpgrade error: " + e.toString());
            this.f54106h = true;
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            C12886d.m57999a().m58003b(intent2);
            m57966b(this.f54107i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m57961a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f54111m = 1;
            finish();
            return;
        }
        Intent intent = new Intent("com.huawei.appmarket.appmarket.intent.action.AppDetail.withdetailId");
        intent.setPackage(this.f54099a);
        intent.putExtra("appDetailId", str2);
        intent.putExtra("thirdId", str);
        intent.addFlags(268468224);
        try {
            startActivity(intent);
            if (this.f54108j) {
                return;
            }
            finish();
        } catch (Exception e) {
            C12793a.m57626a("AppUpdateActivity", "openMarketUpdateDetail error: " + e.toString());
            C12839f.m57850a(this);
            C12839f.m57851a(this.f54116r);
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            C12886d.m57999a().m58003b(intent2);
            C12855a c12855a = this.f54102d;
            if (c12855a != null) {
                c12855a.m57910a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m57964b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C12881q c12881q = new C12881q(this, null);
        this.f54115q = c12881q;
        AbstractC12883a.m57993a(this, intentFilter, c12881q);
    }

    /* JADX INFO: renamed from: b */
    private void m57965b(C12812b c12812b) {
        if (this.f54103e == null) {
            return;
        }
        this.f54103e.setProgress(C12854d.m57902a(c12812b.m57726b("download_apk_already", 0), c12812b.m57726b("download_apk_size", 0)));
        this.f54104f.setText(C12854d.m57903a((int) ((this.f54103e.getProgress() / this.f54103e.getMax()) * 100.0f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m57966b(ApkUpgradeInfo apkUpgradeInfo) {
        C12793a.m57627b("AppUpdateActivity", "showOtaDialog");
        if (apkUpgradeInfo == null) {
            finish();
            return;
        }
        String string = getString(C12853c.m57900c(this, "upsdk_ota_title"));
        String string2 = getString(C12853c.m57900c(this, "upsdk_ota_notify_updatebtn"));
        String string3 = getString(C12853c.m57900c(this, "upsdk_ota_cancel"));
        m57969b(string);
        if (1 == apkUpgradeInfo.getIsCompulsoryUpdate_()) {
            string3 = getString(C12853c.m57900c(this, "upsdk_ota_force_cancel_new"));
            if (this.f54109k) {
                this.f54102d.m57920c();
            }
            this.f54105g = true;
        }
        this.f54102d.m57917a(new C12876l());
        m57973c();
        this.f54102d.m57916a(new C12877m());
        if (this.f54105g) {
            this.f54102d.m57918a(false);
        } else {
            this.f54102d.m57912a(new DialogInterfaceOnKeyListenerC12865a());
        }
        this.f54102d.m57915a(C12855a.c.CONFIRM, string2);
        this.f54102d.m57915a(C12855a.c.CANCEL, string3);
    }

    /* JADX INFO: renamed from: b */
    private void m57967b(C12862c c12862c) {
        C12855a c12855aM57906a = C12855a.m57906a(this, null, getString(C12853c.m57900c(this, "upsdk_appstore_install"), c12862c.m57928a()));
        c12855aM57906a.m57917a(new C12873i(c12862c, c12855aM57906a));
        String string = getString(C12853c.m57900c(this, "upsdk_app_download_info_new"));
        c12855aM57906a.m57916a(new C12874j());
        c12855aM57906a.m57915a(C12855a.c.CONFIRM, string);
        c12855aM57906a.m57912a(new DialogInterfaceOnKeyListenerC12875k(c12855aM57906a));
    }

    /* JADX INFO: renamed from: b */
    private void m57969b(String str) {
        View viewInflate = LayoutInflater.from(this).inflate(C12853c.m57899b(this, "upsdk_ota_update_view"), (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C12853c.m57896a(this, "content_textview"))).setText(TextUtils.isEmpty(this.f54107i.getNewFeatures_()) ? getString(C12853c.m57900c(this, "upsdk_choice_update")) : this.f54107i.getNewFeatures_());
        ((TextView) viewInflate.findViewById(C12853c.m57896a(this, "version_textview"))).setText(this.f54107i.getVersion_());
        ((TextView) viewInflate.findViewById(C12853c.m57896a(this, "appsize_textview"))).setText(C12854d.m57904a(this, m57947a(this.f54107i)));
        ((TextView) viewInflate.findViewById(C12853c.m57896a(this, "name_textview"))).setText(this.f54107i.getName_());
        m57953a(this.f54107i, (TextView) viewInflate.findViewById(C12853c.m57896a(this, "allsize_textview")));
        m57951a(viewInflate);
        C12855a c12855aM57906a = C12855a.m57906a(this, str, null);
        this.f54102d = c12855aM57906a;
        c12855aM57906a.m57914a(viewInflate);
    }

    /* JADX INFO: renamed from: b */
    private void m57970b(String str, String str2) {
        AlertDialog alertDialog = this.f54100b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            this.f54100b = (C12806c.m57704i() ? new AlertDialog.Builder(this) : ((getResources().getConfiguration().uiMode & 48) != 32 || Build.VERSION.SDK_INT < 29) ? new AlertDialog.Builder(this, R.style.Theme.DeviceDefault.Light.Dialog.Alert) : new AlertDialog.Builder(this, R.style.Theme.DeviceDefault.Dialog.Alert)).create();
            View viewInflate = LayoutInflater.from(this).inflate(C12853c.m57899b(this, "upsdk_app_dl_progress_dialog"), (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C12853c.m57896a(this, "third_app_warn_text"))).setText(getString(C12853c.m57900c(this, "upsdk_app_download_installing"), str2));
            ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(C12853c.m57896a(this, "third_app_dl_progressbar"));
            this.f54103e = progressBar;
            progressBar.setMax(100);
            this.f54104f = (TextView) viewInflate.findViewById(C12853c.m57896a(this, "third_app_dl_progress_text"));
            viewInflate.findViewById(C12853c.m57896a(this, "cancel_bg")).setOnClickListener(new ViewOnClickListenerC12872h(str));
            this.f54100b.setView(viewInflate);
            this.f54100b.setCancelable(false);
            this.f54100b.setCanceledOnTouchOutside(false);
            if (!AbstractC12883a.m57994a(this)) {
                this.f54100b.show();
            }
            this.f54104f.setText(C12854d.m57903a(0));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m57973c() {
        C12855a c12855a = this.f54102d;
        if (c12855a != null) {
            RunnableC12869e runnableC12869e = null;
            c12855a.m57911a(new DialogInterfaceOnDismissListenerC12879o(runnableC12869e));
            this.f54102d.m57913a(new DialogInterfaceOnShowListenerC12880p(runnableC12869e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m57974c(int i) {
        if (i == 5 || i == 4) {
            Toast.makeText(this, getString(C12853c.m57900c(this, "upsdk_third_app_dl_install_failed")), 0).show();
            C12852b.m57888a();
            finish();
        }
        if (i == 7) {
            C12852b.m57888a();
            if (this.f54105g) {
                m57966b(this.f54107i);
            } else {
                finish();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m57975c(C12812b c12812b) {
        new Handler(Looper.getMainLooper()).post(new RunnableC12869e(c12812b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m57976c(C12862c c12862c) {
        C12855a c12855aM57906a = C12855a.m57906a(this, null, getString(C12853c.m57900c(this, "upsdk_mobile_dld_warn"), C12854d.m57904a(this, c12862c.m57930c())));
        c12855aM57906a.m57917a(new C12866b(c12862c, c12855aM57906a));
        String string = getString(C12853c.m57900c(this, "upsdk_app_download_info_new"));
        c12855aM57906a.m57916a(new C12867c());
        c12855aM57906a.m57915a(C12855a.c.CONFIRM, string);
        c12855aM57906a.m57912a(new DialogInterfaceOnKeyListenerC12868d(c12855aM57906a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m57977c(String str) {
        C12855a c12855aM57906a = C12855a.m57906a(this, null, getString(C12853c.m57900c(this, "upsdk_third_app_dl_cancel_download_prompt_ex")));
        this.f54101c = c12855aM57906a;
        c12855aM57906a.m57917a(new C12870f());
        String string = getString(C12853c.m57900c(this, "upsdk_third_app_dl_sure_cancel_download"));
        this.f54101c.m57916a(new C12871g());
        this.f54101c.m57915a(C12855a.c.CONFIRM, string);
    }

    /* JADX INFO: renamed from: d */
    private void m57979d() {
        AbstractC12883a.m57992a(this, this.f54115q);
        C12847c.m57869a().mo57867b(this);
        AsyncTaskC12836c asyncTaskC12836c = this.f54110l;
        if (asyncTaskC12836c != null) {
            asyncTaskC12836c.m57843b();
        }
        C12839f.m57850a((InterfaceC12884b) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m57980d(C12862c c12862c) {
        m57964b();
        m57970b(c12862c.m57931d(), c12862c.m57928a());
        C12835b c12835b = new C12835b(c12862c.m57929b(), c12862c.m57930c(), c12862c.m57932e());
        c12835b.m57827a(c12862c.m57931d());
        AsyncTaskC12836c asyncTaskC12836c = new AsyncTaskC12836c(c12835b);
        this.f54110l = asyncTaskC12836c;
        asyncTaskC12836c.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m57982e() {
        if (C12852b.m57893c(this, this.f54099a)) {
            m57961a(this.f54107i.getPackage_(), this.f54107i.getDetailId_());
            return;
        }
        C12839f.m57850a(this);
        C12839f.m57851a(this.f54116r);
        this.f54102d.m57910a();
    }

    @Override // com.huawei.updatesdk.service.otaupdate.InterfaceC12884b
    /* JADX INFO: renamed from: a */
    public void mo57988a(int i) {
        Toast.makeText(this, getString(C12853c.m57900c(this, "upsdk_getting_message_fail_prompt_toast")), 0).show();
        C12886d.m57999a().m58000a(i);
        finish();
    }

    @Override // com.huawei.updatesdk.p874b.p882f.InterfaceC12846b
    /* JADX INFO: renamed from: a */
    public void mo57868a(int i, C12812b c12812b) {
        if (c12812b == null) {
            return;
        }
        if (i == 0) {
            m57952a(c12812b);
        } else if (1 == i) {
            m57965b(c12812b);
        } else if (2 == i) {
            m57975c(c12812b);
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.InterfaceC12884b
    /* JADX INFO: renamed from: a */
    public void mo57989a(C12862c c12862c) {
        if (c12862c == null || !c12862c.m57933f()) {
            Toast.makeText(this, getString(C12853c.m57900c(this, "upsdk_getting_message_fail_prompt_toast")), 0).show();
            finish();
        } else {
            C12847c.m57869a().mo57866a(this);
            this.f54099a = c12862c.m57931d();
            m57967b(c12862c);
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.InterfaceC12884b
    /* JADX INFO: renamed from: b */
    public void mo57990b(int i) {
        Toast.makeText(this, getString(C12853c.m57900c(this, "upsdk_getting_message_fail_prompt_toast")), 0).show();
        C12886d.m57999a().m58000a(i);
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.f54105g) {
            overridePendingTransition(0, 0);
        }
        Intent intent = new Intent();
        this.f54114p = intent;
        intent.putExtra("status", this.f54111m);
        this.f54114p.putExtra(UpdateKey.FAIL_CODE, this.f54112n);
        this.f54114p.putExtra(UpdateKey.MUST_UPDATE, this.f54105g);
        this.f54114p.putExtra(UpdateKey.BUTTON_STATUS, this.f54113o);
        C12886d.m57999a().m58003b(this.f54114p);
        super.finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1002) {
            if (intent != null) {
                C12812b c12812bM57721a = C12812b.m57721a(intent);
                this.f54111m = i2;
                this.f54112n = c12812bM57721a.m57722a("installResultCode", -99);
                this.f54105g = c12812bM57721a.m57725a(UpdateKey.MUST_UPDATE, false);
            }
            this.f54113o = i2 == 4 ? 100 : 101;
            if (this.f54106h) {
                return;
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        requestWindowFeature(1);
        C12806c.m57694d().m57707a(getWindow());
        super.onCreate(bundle);
        Bundle bundleM57727b = C12812b.m57721a(getIntent()).m57727b();
        C12810a.m57716a(this);
        if (bundleM57727b != null) {
            try {
                serializable = bundleM57727b.getSerializable("app_update_parm");
                this.f54116r = bundleM57727b.getBoolean("is_apptouch", false);
            } catch (Exception e) {
                C12793a.m57626a("AppUpdateActivity", "Type Conversion Error: " + e.toString());
                super.finish();
                return;
            }
        } else {
            serializable = null;
        }
        String strMo57857b = C12844e.m57864a(this.f54116r ? "apptouch" : "default").mo57857b();
        this.f54099a = strMo57857b;
        if (TextUtils.isEmpty(strMo57857b)) {
            C12793a.m57626a("AppUpdateActivity", "finish activity and appStorePkgName is: " + this.f54099a);
            super.finish();
            return;
        }
        if (!(serializable instanceof ApkUpgradeInfo)) {
            this.f54111m = 3;
            finish();
            return;
        }
        this.f54107i = (ApkUpgradeInfo) serializable;
        this.f54109k = bundleM57727b.getBoolean("app_must_btn", false);
        if (this.f54107i.getIsCompulsoryUpdate_() == 1) {
            this.f54108j = true;
        }
        if (this.f54107i.getDevType_() == 1 && C12852b.m57887a(this, this.f54099a) == C12852b.b.INSTALLED) {
            m57960a(this.f54107i.getPackage_());
        } else {
            m57966b(this.f54107i);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C12855a c12855a = this.f54101c;
        if (c12855a != null) {
            c12855a.m57910a();
            this.f54101c = null;
        }
        C12855a c12855a2 = this.f54102d;
        if (c12855a2 != null) {
            c12855a2.m57910a();
            this.f54102d = null;
        }
        m57950a();
        m57979d();
        super.onDestroy();
        finishActivity(1002);
    }
}
