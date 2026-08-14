package com.tmall.ighw.wireless.task.gen;

import com.tmall.campus.launcher.job.AdInitJob;
import com.tmall.campus.launcher.job.AiAnswerInitJob;
import com.tmall.campus.launcher.job.ConfigInitJob;
import com.tmall.campus.launcher.job.CrashReporterInitJob;
import com.tmall.campus.launcher.job.ExpressionInitJob;
import com.tmall.campus.launcher.job.LatestVersionInitJob;
import com.tmall.campus.launcher.job.LoggerInitJob;
import com.tmall.campus.launcher.job.MtopInitJob;
import com.tmall.campus.launcher.job.OrangeInitJob;
import com.tmall.campus.launcher.job.SecurityInitJob;
import com.tmall.campus.launcher.job.StorageCheckJob;
import com.tmall.campus.launcher.job.UTInitJob;
import com.tmall.ighw.wireless.task.runtime.ITaskLoader;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TaskLoader$$campus_launcher implements ITaskLoader {
    @Override // com.tmall.ighw.wireless.task.runtime.ITaskLoader
    public void loadInto(List<Runnable> list) {
        list.add(new LoggerInitJob());
        list.add(new AiAnswerInitJob());
        list.add(new AdInitJob());
        list.add(new StorageCheckJob());
        list.add(new CrashReporterInitJob());
        list.add(new ConfigInitJob());
        list.add(new UTInitJob());
        list.add(new SecurityInitJob());
        list.add(new ExpressionInitJob());
        list.add(new MtopInitJob());
        list.add(new OrangeInitJob());
        list.add(new LatestVersionInitJob());
    }
}
