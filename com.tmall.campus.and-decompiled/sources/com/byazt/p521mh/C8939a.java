package com.byazt.p521mh;

import android.os.Looper;
import com.byazt.p575oy.C9400jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;

/* JADX INFO: renamed from: com.byazt.mh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1737, 63})
public class C8939a extends AbstractRunnableC10183mj {

    /* JADX INFO: renamed from: a */
    public InterfaceC8942vf f39649a;

    /* JADX INFO: renamed from: dt */
    public long f39650dt;

    /* JADX INFO: renamed from: i */
    public String f39651i;

    /* JADX INFO: renamed from: t */
    public long f39652t;

    /* JADX INFO: renamed from: vf */
    public String f39653vf;

    /* JADX INFO: renamed from: w */
    public String f39654w;

    public C8939a(String str) {
        super(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f39649a == null) {
        }
        String str = this.f39653vf;
        str.hashCode();
        switch (str) {
            case "onIdle":
                this.f39649a.mo29633vf();
                break;
            case "onInstalled":
                this.f39649a.mo29636vf(this.f39651i, this.f39654w);
                break;
            case "onDownloadActive":
                this.f39649a.mo29634vf(this.f39652t, this.f39650dt, this.f39651i, this.f39654w);
                break;
            case "onDownloadFailed":
                this.f39649a.mo29632t(this.f39652t, this.f39650dt, this.f39651i, this.f39654w);
                break;
            case "onDownloadPaused":
                this.f39649a.mo29631a(this.f39652t, this.f39650dt, this.f39651i, this.f39654w);
                break;
            case "onDownloadFinished":
                this.f39649a.mo29635vf(this.f39652t, this.f39651i, this.f39654w);
                break;
        }
    }

    /* JADX INFO: renamed from: com.byazt.mh.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1737, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public long f39655a;

        /* JADX INFO: renamed from: dt */
        public String f39656dt;

        /* JADX INFO: renamed from: i */
        public String f39657i;

        /* JADX INFO: renamed from: t */
        public long f39658t;

        /* JADX INFO: renamed from: vf */
        public String f39659vf;

        /* JADX INFO: renamed from: w */
        public InterfaceC8942vf f39660w;

        /* JADX INFO: renamed from: vf */
        public vf m41801vf(String str) {
            this.f39659vf = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m41800vf(InterfaceC8942vf interfaceC8942vf) {
            this.f39660w = interfaceC8942vf;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m41799vf(long j) {
            this.f39655a = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m41796a(long j) {
            this.f39658t = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m41797a(String str) {
            this.f39656dt = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m41798t(String str) {
            this.f39657i = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public void m41802vf() {
            C8939a c8939a = new C8939a("tt_csj_download_thread");
            c8939a.f39654w = this.f39657i;
            c8939a.f39651i = this.f39656dt;
            c8939a.f39650dt = this.f39658t;
            c8939a.f39652t = this.f39655a;
            c8939a.f39653vf = this.f39659vf;
            c8939a.f39649a = this.f39660w;
            C8939a.m41790a(c8939a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m41790a(Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C9400jq.m44657w().post(runnable);
        } else {
            runnable.run();
        }
    }
}
