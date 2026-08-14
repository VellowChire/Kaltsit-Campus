package com.p1449ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p599q.C9546vf;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10081dt;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p669t.InterfaceC10086ju;
import com.byazt.p669t.InterfaceC10087l;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadTaskDeleteActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private Intent f71146a;

    /* JADX INFO: renamed from: vf */
    private InterfaceC10087l f71147vf;

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        m78445vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m78445vf() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f71146a = getIntent();
        m78444a();
        InterfaceC10087l interfaceC10087l = this.f71147vf;
        if (interfaceC10087l != null && !interfaceC10087l.mo45775a()) {
            this.f71147vf.mo45776vf();
        } else if (this.f71147vf == null) {
            finish();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m78444a() {
        Intent intent;
        if (this.f71147vf != null || (intent = this.f71146a) == null) {
            return;
        }
        try {
            final boolean z = false;
            final int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
            final DownloadInfo downloadInfo = Downloader.getInstance(getApplicationContext()).getDownloadInfo(intExtra);
            if (downloadInfo == null) {
                return;
            }
            String title = downloadInfo.getTitle();
            if (TextUtils.isEmpty(title)) {
                C8826qa.m41121a("DeleteActivity", "Missing appName; skipping handle");
                return;
            }
            String str = String.format("确认要删除%1$s的下载任务吗？", title);
            InterfaceC10081dt interfaceC10081dtM46297a = C9693dt.m46296z().m46297a();
            InterfaceC10086ju interfaceC10086juMo47796vf = interfaceC10081dtM46297a != null ? interfaceC10081dtM46297a.mo47796vf(this) : null;
            if (interfaceC10086juMo47796vf == null) {
                interfaceC10086juMo47796vf = new C9546vf(this);
            }
            String str2 = "确定";
            String str3 = "取消";
            if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("cancel_with_net_opt", 0) == 1 && C7703w.m33566y() && downloadInfo.getCurBytes() != downloadInfo.getTotalBytes()) {
                z = true;
            }
            if (z) {
                str2 = "Wi-Fi下恢复";
                str3 = "直接取消";
                str = "您当前处于移动网络，是否需要在Wi-Fi环境下恢复下载？";
            }
            interfaceC10086juMo47796vf.mo45771vf((CharSequence) "提示").mo45773vf(str).mo45772vf(str2, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (!z) {
                        DownloadTaskDeleteActivity.this.m78446vf(downloadInfo, intExtra);
                    } else {
                        downloadInfo.setOnlyWifi(true);
                        Downloader.getInstance(DownloadTaskDeleteActivity.this).pause(downloadInfo.getId());
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Downloader.getInstance(DownloadTaskDeleteActivity.this).resume(downloadInfo.getId());
                            }
                        }, 100L);
                    }
                    DownloadTaskDeleteActivity.this.finish();
                }
            }).mo45769a(str3, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (z) {
                        DownloadTaskDeleteActivity.this.m78446vf(downloadInfo, intExtra);
                    }
                    DownloadTaskDeleteActivity.this.finish();
                }
            }).mo45770vf(new DialogInterface.OnCancelListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    DownloadTaskDeleteActivity.this.finish();
                }
            });
            this.f71147vf = interfaceC10086juMo47796vf.mo45774vf();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m78446vf(DownloadInfo downloadInfo, int i) {
        InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
        if (interfaceC10085iM46311t != null) {
            interfaceC10085iM46311t.mo47807vf(downloadInfo);
        }
        InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(C9018t.m42238k()).getDownloadNotificationEventListener(i);
        if (downloadNotificationEventListener != null) {
            downloadNotificationEventListener.mo33454vf(10, downloadInfo, "", "");
        }
        if (C9018t.m42238k() != null) {
            Downloader.getInstance(C9018t.m42238k()).cancel(i);
        }
    }
}
