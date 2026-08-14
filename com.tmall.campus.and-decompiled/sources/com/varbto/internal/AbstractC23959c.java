package com.varbto.internal;

import android.os.Process;
import android.os.SystemClock;
import java.io.File;

/* JADX INFO: renamed from: com.varbto.internal.c */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23959c {

    /* JADX INFO: renamed from: a */
    public static long f75515a;

    /* JADX INFO: renamed from: b */
    public static long f75516b = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: c */
    public static final File f75517c = new File(AbstractC23960d.m83321a("L3Byb2Mv") + Process.myPid() + AbstractC23960d.m83321a("L3N0YXQ="));
}
