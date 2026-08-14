package com.baidu.mobads.sdk.internal;

import java.util.Observer;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.x */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5821x {
    /* JADX INFO: renamed from: a */
    void mo17955a();

    /* JADX INFO: renamed from: a */
    void mo17958a(boolean z);

    void addObserver(Observer observer);

    /* JADX INFO: renamed from: b */
    void mo17959b();

    /* JADX INFO: renamed from: c */
    void mo17960c();

    /* JADX INFO: renamed from: d */
    void mo17961d();

    /* JADX INFO: renamed from: e */
    String mo17962e();

    /* JADX INFO: renamed from: f */
    String mo17963f();

    /* JADX INFO: renamed from: g */
    String mo17964g();

    /* JADX INFO: renamed from: h */
    String mo17965h();

    /* JADX INFO: renamed from: i */
    String mo17966i();

    /* JADX INFO: renamed from: j */
    int mo17967j();

    /* JADX INFO: renamed from: k */
    float mo17968k();

    /* JADX INFO: renamed from: l */
    a mo17969l();

    /* JADX INFO: renamed from: m */
    void mo17970m();

    /* JADX INFO: renamed from: n */
    boolean mo17971n();

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.x$a */
    public enum a {
        NONE(-1, "未开始"),
        INITING(0, "下载准备中"),
        DOWNLOADING(1, "正在下载"),
        CANCELLED(2, "已取消下载"),
        COMPLETED(3, "下载完成"),
        ERROR(4, "下载失败"),
        COMPLETE_BUT_FILE_REMOVED(5, "下载完但文件异常"),
        PAUSED(6, "已暂停下载");


        /* JADX INFO: renamed from: i */
        private int f21811i;

        /* JADX INFO: renamed from: j */
        private String f21812j;

        a(int i, String str) {
            this.f21811i = i;
            this.f21812j = str;
        }

        /* JADX INFO: renamed from: b */
        public int m18699b() {
            return this.f21811i;
        }

        /* JADX INFO: renamed from: c */
        public String m18700c() {
            return this.f21812j;
        }
    }
}
