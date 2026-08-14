package com.p1449ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.byazt.p495l.C8763vf;
import com.byazt.p620r.DownloadHandlerService;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadHandleNotificationActivity extends Activity {

    /* JADX INFO: renamed from: vf */
    private static final String[] f71144vf = {"android.permission.POST_NOTIFICATIONS"};

    /* JADX INFO: renamed from: a */
    private DownloadHandlerService f71145a = new DownloadHandlerService();

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION".equals(intent.getAction())) {
            m78443vf();
        } else {
            this.f71145a.onStartCommand(intent, 0, 0);
        }
        finish();
    }

    /* JADX INFO: renamed from: vf */
    private void m78443vf() {
        try {
            requestPermissions(f71144vf, 1000);
        } catch (Throwable th) {
            C8763vf.m40734a("DownloadNotificationJumpActivity", "requestNotificationPermissionError:".concat(String.valueOf(th)));
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1000 || iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            C8763vf.m40734a("DownloadNotificationJumpActivity", "onRequestPermissionsResultNotification Permission denied");
        }
    }
}
