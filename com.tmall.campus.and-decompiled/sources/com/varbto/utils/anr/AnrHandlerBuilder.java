package com.varbto.utils.anr;

import android.content.Context;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23964h;
import com.varbto.internal.InterfaceC23965i;

/* JADX INFO: loaded from: classes8.dex */
public class AnrHandlerBuilder {

    /* JADX INFO: renamed from: a */
    public final Context f75535a;

    /* JADX INFO: renamed from: b */
    public InterfaceC23965i f75536b;

    /* JADX INFO: renamed from: c */
    public AnrRecorder f75537c;

    /* JADX INFO: renamed from: d */
    public long f75538d = 5000;

    /* JADX INFO: renamed from: e */
    public boolean f75539e = true;

    /* JADX INFO: renamed from: f */
    public boolean f75540f;

    public AnrHandlerBuilder(Context context) {
        this.f75535a = context;
    }

    public AnrHandler build() {
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandlerBuilder", "Building AnrHandler, interval: " + this.f75538d + "ms, stackSwitch: " + this.f75540f);
        }
        if (this.f75536b == null) {
            this.f75536b = new C23964h();
        }
        if (this.f75537c == null) {
            this.f75537c = new LoggingAnrRecorder(this.f75535a, this.f75540f);
        }
        AnrHandler anrHandler = new AnrHandler(this.f75535a, this.f75536b, this.f75537c, this.f75538d, this.f75540f);
        if (this.f75539e) {
            if (AbstractC23961e.f75519a) {
                Log.d("AnrHandlerBuilder", "Starting ANR monitoring immediately");
            }
            anrHandler.startMonitoring();
        }
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandlerBuilder", "AnrHandler built successfully");
        }
        return anrHandler;
    }

    public AnrHandlerBuilder setAnrRecorder(AnrRecorder anrRecorder) {
        this.f75537c = anrRecorder;
        return this;
    }

    public AnrHandlerBuilder setAnrStaceSwitch(boolean z) {
        this.f75540f = z;
        return this;
    }

    public AnrHandlerBuilder setCheckIntervalMs(long j) {
        this.f75538d = j;
        return this;
    }

    public AnrHandlerBuilder setErrorService(InterfaceC23965i interfaceC23965i) {
        this.f75536b = interfaceC23965i;
        return this;
    }

    public AnrHandlerBuilder setStartImmediately(boolean z) {
        this.f75539e = z;
        return this;
    }
}
