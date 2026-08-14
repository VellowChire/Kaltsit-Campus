package com.byazt.p295cb;

import android.os.SystemClock;
import com.byazt.p432ie.C8273i;
import com.byazt.p432ie.C8276vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9032l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 3})
public class C7320ju {

    /* JADX INFO: renamed from: vf */
    public static final String f30872vf = "ju";

    /* JADX INFO: renamed from: com.byazt.cb.ju$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_AVNOSYNC_REPORT_THRES})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static C7320ju f30873vf = new C7320ju();
    }

    private C7320ju() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7320ju m30788vf() {
        return a.f30873vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m30791vf(C8782a c8782a) {
        C9032l.m42428vf().m42430vf(f30872vf, "tryListenInstallFinish", "开始通过轮询线程监听安装完成事件");
        C8273i.m37763vf().m37770t(new vf(c8782a));
    }

    /* JADX INFO: renamed from: com.byazt.cb.ju$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C8782a f30874a;

        public vf(C8782a c8782a) {
            this.f30874a = c8782a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.f30874a.m40805fo(true);
                    C7320ju.this.m30786a(this.f30874a);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            } finally {
                this.f30874a.m40805fo(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m30786a(C8782a c8782a) {
        JSONObject jSONObject = new JSONObject();
        int iM42382vf = C9030i.m42382vf(c8782a);
        int iM42361a = C9030i.m42361a(c8782a);
        if (C9030i.m42372i(c8782a) && C9030i.m42369dt(c8782a)) {
            C9032l.m42428vf().m42430vf(f30872vf, "tryListenInstallFinishEvent", "上层库开启二级线程轮询检测策略");
            m30790vf(c8782a, iM42382vf, iM42361a, jSONObject);
        } else {
            C9032l.m42428vf().m42430vf(f30872vf, "tryListenInstallFinishEvent", "采用原有默认轮询策略");
            m30787a(c8782a, 15, 20000, jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30790vf(C8782a c8782a, int i, int i2, JSONObject jSONObject) {
        int iM42386w;
        if (c8782a.m40783ab() == 4) {
            iM42386w = C7321l.m30801g().optInt("market_install_finish_check_time", 600);
        } else {
            iM42386w = C9030i.m42386w(c8782a);
        }
        int i3 = ((iM42386w * 1000) / 20000) + 1;
        C9032l c9032lM42428vf = C9032l.m42428vf();
        String str = f30872vf;
        c9032lM42428vf.m42430vf(str, "realListenInstallFinishEventOpt", "一级轮询次数，即广播生效期内的轮询次数为:".concat(String.valueOf(i3)));
        if (m30787a(c8782a, i3, 20000, jSONObject)) {
            return;
        }
        if (((long) iM42386w) * 1000 < C9030i.m42373mj(c8782a)) {
            C9032l.m42428vf().m42430vf(str, "tryListenInstallFinishEventOpt", "广播生效时间外，一级轮询完成且没有检测到安装完成事件，开始二级检测");
            if (m30787a(c8782a, i, i2, jSONObject)) {
                return;
            }
            C9032l.m42428vf().m42430vf(str, "tryListenInstallFinishEventOpt", "监听时间结束,依然没有监听到安装完成事件");
            return;
        }
        C9032l.m42428vf().m42430vf(str, "tryListenInstallFinishEventOpt", "一级轮询时间小于广播监听时间,且未监听到安装完成事件");
    }

    /* JADX INFO: renamed from: a */
    private boolean m30787a(C8782a c8782a, int i, int i2, JSONObject jSONObject) {
        C9032l.m42428vf().m42430vf(f30872vf, "realListenInstallFinishEvent", "开始轮询检测,轮询时间间隔为" + i2 + ",轮询次数为" + i);
        long j = (long) i2;
        SystemClock.sleep(j);
        while (i > 0) {
            if (C9031ju.m42393a(c8782a)) {
                C8276vf.m37786vf().m37803vf(c8782a.mo40682i());
                C9032l.m42428vf().m42430vf(f30872vf, "realListenInstallFinishEvent", "检测到安装成功，当前剩余的轮询次数为".concat(String.valueOf(i)));
                return true;
            }
            i--;
            if (i == 0) {
                return false;
            }
            SystemClock.sleep(j);
        }
        return false;
    }
}
