package com.varbto.utils.crash;

import android.content.Context;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;

/* JADX INFO: loaded from: classes8.dex */
public class CrashHandlerBuilder {

    /* JADX INFO: renamed from: a */
    public final Context f75562a;

    /* JADX INFO: renamed from: b */
    public CrashAttributionService f75563b;

    /* JADX INFO: renamed from: c */
    public CrashRecorder f75564c;

    /* JADX INFO: renamed from: d */
    public boolean f75565d = true;

    /* JADX INFO: renamed from: e */
    public boolean f75566e = true;

    /* JADX INFO: renamed from: f */
    public boolean f75567f = false;

    public CrashHandlerBuilder(Context context) {
        this.f75562a = context.getApplicationContext();
    }

    public CrashHandler build() {
        if (AbstractC23961e.f75519a) {
            Log.d("CrashHandlerBuilder", "Building CrashHandler, saveStack: " + this.f75566e + ", attribution: " + this.f75567f);
        }
        if (!this.f75567f) {
            this.f75563b = null;
        } else if (this.f75563b == null) {
            this.f75563b = new DefaultCrashAttributionService();
        }
        if (this.f75564c == null) {
            this.f75564c = new LoggingCrashRecorder(this.f75562a, this.f75566e);
        }
        CrashHandler crashHandler = new CrashHandler(this.f75562a, this.f75563b, this.f75564c);
        if (this.f75565d) {
            if (AbstractC23961e.f75519a) {
                Log.d("CrashHandlerBuilder", "Installing crash handler immediately");
            }
            crashHandler.install();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("CrashHandlerBuilder", "CrashHandler built successfully");
        }
        return crashHandler;
    }

    public CrashHandlerBuilder setAttributionService(CrashAttributionService crashAttributionService) {
        this.f75563b = crashAttributionService;
        return this;
    }

    public CrashHandlerBuilder setCrashRecorder(CrashRecorder crashRecorder) {
        this.f75564c = crashRecorder;
        return this;
    }

    public CrashHandlerBuilder setEnableAttribution(boolean z) {
        this.f75567f = z;
        return this;
    }

    public CrashHandlerBuilder setSaveStackSwitch(boolean z) {
        this.f75566e = z;
        return this;
    }

    public CrashHandlerBuilder setStartImmediately(boolean z) {
        this.f75565d = z;
        return this;
    }
}
