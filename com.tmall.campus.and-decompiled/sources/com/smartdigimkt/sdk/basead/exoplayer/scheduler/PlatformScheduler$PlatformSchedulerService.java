package com.smartdigimkt.sdk.basead.exoplayer.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.smartdigimkt.p1389q0.C18488a;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: loaded from: classes6.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        if (!new C18488a(extras.getInt("requirements")).m77476a(this)) {
            jobFinished(jobParameters, true);
            return false;
        }
        String string = extras.getString("service_action");
        AbstractC19100t.m78040a((Context) this, new Intent(string).setPackage(extras.getString("service_package")));
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
