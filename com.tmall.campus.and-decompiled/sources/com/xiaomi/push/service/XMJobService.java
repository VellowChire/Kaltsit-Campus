package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24283er;

/* JADX INFO: loaded from: classes8.dex */
public class XMJobService extends Service {

    /* JADX INFO: renamed from: a */
    public static Service f77817a;

    /* JADX INFO: renamed from: a */
    public IBinder f77818a = null;

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMJobService$a */
    @TargetApi(21)
    public static class JobServiceC24423a extends JobService {

        /* JADX INFO: renamed from: a */
        public Binder f77819a;

        /* JADX INFO: renamed from: a */
        public Handler f77820a;

        /* JADX INFO: renamed from: com.xiaomi.push.service.XMJobService$a$a */
        public static class a extends Handler {

            /* JADX INFO: renamed from: a */
            public JobService f77821a;

            public a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f77821a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                JobParameters jobParameters = (JobParameters) message.obj;
                AbstractC24090b.m83710a("Job finished " + jobParameters.getJobId());
                this.f77821a.jobFinished(jobParameters, false);
                if (jobParameters.getJobId() == 1) {
                    C24283er.m84765a(false);
                }
            }
        }

        public JobServiceC24423a(Service service) {
            this.f77819a = null;
            this.f77819a = (Binder) C24199bi.m84165a((Object) this, "onBind", new Intent());
            C24199bi.m84165a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            AbstractC24090b.m83710a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f77820a == null) {
                this.f77820a = new a(this);
            }
            Handler handler = this.f77820a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            AbstractC24090b.m83710a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f77818a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f77818a = new JobServiceC24423a(this).f77819a;
        f77817a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f77817a = null;
    }
}
