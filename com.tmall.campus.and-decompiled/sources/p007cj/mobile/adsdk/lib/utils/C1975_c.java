package p007cj.mobile.adsdk.lib.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._c */
/* JADX INFO: loaded from: classes.dex */
public final class C1975_c implements Logger.ILogger {

    /* JADX INFO: renamed from: _a */
    public ArrayList f2670_a;

    public C1975_c(Logger.ILogger... iLoggerArr) {
        ArrayList arrayList = new ArrayList();
        this.f2670_a = arrayList;
        arrayList.addAll(Arrays.asList(iLoggerArr));
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    /* JADX INFO: renamed from: d */
    public final void mo1092d(Logger.LogMessage logMessage) {
        Logger.ILogger iLogger;
        Iterator it = this.f2670_a.iterator();
        while (true) {
            if (!it.hasNext()) {
                iLogger = null;
                break;
            } else {
                iLogger = (Logger.ILogger) it.next();
                if (iLogger.enable()) {
                    break;
                }
            }
        }
        if (iLogger != null) {
            iLogger.mo1092d(logMessage);
        }
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    /* JADX INFO: renamed from: e */
    public final void mo1093e(Logger.LogMessage logMessage) {
        Logger.ILogger iLogger;
        Iterator it = this.f2670_a.iterator();
        while (true) {
            if (!it.hasNext()) {
                iLogger = null;
                break;
            } else {
                iLogger = (Logger.ILogger) it.next();
                if (iLogger.enable()) {
                    break;
                }
            }
        }
        if (iLogger != null) {
            iLogger.mo1093e(logMessage);
        }
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    public final boolean enable() {
        return true;
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    /* JADX INFO: renamed from: i */
    public final void mo1094i(Logger.LogMessage logMessage) {
        Logger.ILogger iLogger;
        Iterator it = this.f2670_a.iterator();
        while (true) {
            if (!it.hasNext()) {
                iLogger = null;
                break;
            } else {
                iLogger = (Logger.ILogger) it.next();
                if (iLogger.enable()) {
                    break;
                }
            }
        }
        if (iLogger != null) {
            iLogger.mo1094i(logMessage);
        }
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    public final void setLoggerOutput(Class cls) {
        Iterator it = this.f2670_a.iterator();
        while (it.hasNext()) {
            ((Logger.ILogger) it.next()).setLoggerOutput(cls);
        }
    }

    @Override // cj.mobile.adsdk.lib.utils.Logger.ILogger
    /* JADX INFO: renamed from: w */
    public final void mo1095w(Logger.LogMessage logMessage) {
        Logger.ILogger iLogger;
        Iterator it = this.f2670_a.iterator();
        while (true) {
            if (!it.hasNext()) {
                iLogger = null;
                break;
            } else {
                iLogger = (Logger.ILogger) it.next();
                if (iLogger.enable()) {
                    break;
                }
            }
        }
        if (iLogger != null) {
            iLogger.mo1095w(logMessage);
        }
    }
}
