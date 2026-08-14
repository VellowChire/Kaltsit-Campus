package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.text.NumberFormat;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.w */
/* JADX INFO: compiled from: DownloadProgress.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12526w extends AbstractC12518o {

    /* JADX INFO: renamed from: c */
    public ProgressBar f53083c;

    /* JADX INFO: renamed from: d */
    public TextView f53084d;

    /* JADX INFO: renamed from: e */
    public int f53085e = 0;

    /* JADX INFO: renamed from: f */
    public DialogInterface.OnKeyListener f53086f = new b();

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.w$b */
    /* JADX INFO: compiled from: DownloadProgress.java */
    public static class b implements DialogInterface.OnKeyListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return i == 4 && keyEvent.getRepeatCount() == 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56378a(int i) {
        this.f53085e = i;
    }

    /* JADX INFO: renamed from: b */
    public void m56379b(int i) {
        ProgressBar progressBar;
        Activity activityM56370e = m56370e();
        if (activityM56370e == null || activityM56370e.isFinishing()) {
            HMSLog.m57340w("DownloadProgress", "In setDownloading, The activity is null or finishing.");
        } else {
            if (this.f53084d == null || (progressBar = this.f53083c) == null) {
                return;
            }
            progressBar.setProgress(i);
            this.f53084d.setText(NumberFormat.getPercentInstance().format(i / 100.0f));
        }
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12518o
    /* JADX INFO: renamed from: g */
    public AlertDialog mo56292g() {
        AlertDialog.Builder builder = new AlertDialog.Builder(m56370e(), m56371f());
        View viewInflate = View.inflate(m56370e(), ResourceLoaderUtil.getLayoutId("hms_download_progress"), null);
        builder.setView(viewInflate);
        builder.setCancelable(false);
        builder.setOnKeyListener(this.f53086f);
        this.f53083c = (ProgressBar) viewInflate.findViewById(ResourceLoaderUtil.getIdId("download_info_progress"));
        this.f53084d = (TextView) viewInflate.findViewById(ResourceLoaderUtil.getIdId("hms_progress_text"));
        m56379b(this.f53085e);
        return builder.create();
    }
}
