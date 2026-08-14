package com.byazt.p620r;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.byazt.p340e.C7601jq;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
@InterfaceC10114vf(m49241vf = {0, 1, 474, 792})
public class RetryJobSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (jobParameters == null) {
            return false;
        }
        int jobId = jobParameters.getJobId();
        C8763vf.m40739t("RetrySchedulerService", "onStartJob, id = ".concat(String.valueOf(jobId)));
        C7601jq.m32755vf().m32770vf(jobId);
        return false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (C9018t.m42228fo()) {
            return 2;
        }
        return iOnStartCommand;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46246vf(DownloadInfo downloadInfo, long j, boolean z, int i) {
        Context contextM42238k;
        long j2;
        InterfaceC9011jq reserveWifiStatusListener;
        InterfaceC9011jq reserveWifiStatusListener2;
        if (downloadInfo == null || j <= 0 || (contextM42238k = C9018t.m42238k()) == null) {
            return;
        }
        int i2 = 2;
        if (downloadInfo.isPauseReserveOnWifi() && (reserveWifiStatusListener2 = Downloader.getInstance(C9018t.m42238k()).getReserveWifiStatusListener()) != null) {
            reserveWifiStatusListener2.mo30717vf(downloadInfo, 2, 3);
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) contextM42238k.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                return;
            }
            try {
                jobScheduler.cancel(downloadInfo.getId());
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            if (i == 0 || (z && i != 2)) {
                j = 1000;
                j2 = 0;
            } else {
                j2 = 60000 + j;
            }
            JobInfo.Builder minimumLatency = new JobInfo.Builder(downloadInfo.getId(), new ComponentName(contextM42238k.getPackageName(), RetryJobSchedulerService.class.getName())).setMinimumLatency(j);
            if (!z) {
                i2 = 1;
            }
            JobInfo.Builder requiresDeviceIdle = minimumLatency.setRequiredNetworkType(i2).setRequiresCharging(false).setRequiresDeviceIdle(false);
            if (j2 > 0) {
                requiresDeviceIdle.setOverrideDeadline(j2);
            }
            int iSchedule = jobScheduler.schedule(requiresDeviceIdle.build());
            if (iSchedule > 0 && downloadInfo.isPauseReserveOnWifi() && (reserveWifiStatusListener = Downloader.getInstance(C9018t.m42238k()).getReserveWifiStatusListener()) != null) {
                reserveWifiStatusListener.mo30717vf(downloadInfo, 3, 3);
            }
            if (iSchedule <= 0) {
                C8763vf.m40736dt("RetrySchedulerService", "schedule err errCode = ".concat(String.valueOf(iSchedule)));
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }
}
