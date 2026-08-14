package com.byazt.dmn;

import android.os.FileObserver;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.dmn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 21, 16})
public class FileObserverC7537vf extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final int f31943a;

    /* JADX INFO: renamed from: t */
    public volatile boolean f31944t;

    /* JADX INFO: renamed from: vf */
    public final C7536t f31945vf;

    public FileObserverC7537vf(C7536t c7536t, String str, int i) {
        super(str, i);
        this.f31943a = 5000;
        this.f31944t = true;
        if (c7536t == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("params is not right path is null or ANRManager is null");
        }
        this.f31945vf = c7536t;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (this.f31944t && i == 8 && !TextUtils.isEmpty(str) && str.contains(AgooConstants.MESSAGE_TRACE) && this.f31945vf != null) {
            this.f31944t = false;
            this.f31945vf.m32215vf(200, "/data/anr/".concat(str), 80);
            new vf(5000).start();
        }
    }

    /* JADX INFO: renamed from: com.byazt.dmn.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 21, 303})
    public final class vf extends C8099t {

        /* JADX INFO: renamed from: a */
        public int f31946a;

        public vf(int i) {
            super("ANRFileObserver$RestartMonitorThread");
            this.f31946a = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(this.f31946a);
            FileObserverC7537vf.this.f31944t = true;
        }
    }
}
