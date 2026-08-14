package com.ubix.ssp.p1504ad.p1509e.p1520r;

import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.j */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC23219j {
    LaunchStart("launch_start", o0O0o.OooO0O0),
    LaunchLocalSuccess("launch_local_succ", o0O0o.OooO0Oo),
    LaunchLocalFail("launch_local_fail", "1", 2),
    LaunchNetFail("launch_net_fail", "1", 2),
    DetectSuccess("ask_succ", o0O0o.o0000o0O, 4),
    RequestStart("request_start", o0O0o.OooOOO0),
    RequestSuccess("request_succ", "200200"),
    RequestFail("request_fail", "2", 2),
    ResponseSuccess("response_succ", "201200"),
    ResponseFail("response_fail", "2", 2),
    RenderStart("render_start", "300000"),
    RenderSuccess("render_succ", o0O0o.OooOoOO),
    RenderFail("render_fail", "3", 2),
    FilledSuccess("filled_succ", "202200"),
    FilledFail("filled_fail", "2", 2),
    ShowStart("show_start", "400000"),
    ShowSuccess("show_succ", "400200"),
    ShowFail("show_fail", "4", 2),
    ShowRepeat("show_repeat", "400200"),
    ClickSuccess("click_succ", o0O0o.o00oO0o),
    ClickRepeat("click_repeat", o0O0o.o00oO0o),
    Crash("crash_msg", "700000", 8),
    Monitor("monitor_msg", "9", 16),
    Feedback("feedback", "6", 32);


    /* JADX INFO: renamed from: A */
    private String f72481A;

    /* JADX INFO: renamed from: B */
    private int f72482B;

    /* JADX INFO: renamed from: z */
    private String f72483z;

    EnumC23219j(String str, String str2) {
        this(str, str2, 1);
    }

    EnumC23219j(String str, String str2, int i) {
        this.f72483z = str;
        this.f72481A = str2;
        this.f72482B = i;
    }

    /* JADX INFO: renamed from: a */
    public String m79536a() {
        return this.f72481A;
    }

    /* JADX INFO: renamed from: b */
    public String m79537b() {
        return this.f72483z;
    }

    /* JADX INFO: renamed from: c */
    public int m79538c() {
        return this.f72482B;
    }

    /* JADX INFO: renamed from: d */
    public boolean m79539d() {
        return name().equals(LaunchLocalSuccess.name()) || name().equals(ResponseSuccess.name()) || name().equals(FilledSuccess.name()) || name().equals(ShowSuccess.name()) || name().equals(ClickSuccess.name()) || name().equals(ClickRepeat.name()) || name().equals(Monitor.name());
    }
}
