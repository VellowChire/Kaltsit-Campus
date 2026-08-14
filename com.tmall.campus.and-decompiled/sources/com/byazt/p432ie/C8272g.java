package com.byazt.p432ie;

import com.byazt.p295cb.C7320ju;
import com.byazt.p295cb.C7321l;
import com.byazt.p390gk.C7985t;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9032l;
import com.byazt.p620r.C9693dt;
import com.byazt.p669t.InterfaceC10088lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ie.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8272g {

    /* JADX INFO: renamed from: a */
    public static boolean f36365a = false;

    /* JADX INFO: renamed from: vf */
    public static final String f36366vf = "g";

    /* JADX INFO: renamed from: com.byazt.ie.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 894, 147})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8272g f36371vf = new C8272g();
    }

    private C8272g() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8272g m37756vf() {
        return vf.f36371vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m37758vf(C8755i c8755i, final C8782a c8782a) {
        if (!C9030i.m42378t(c8782a)) {
            C9032l.m42428vf().m42430vf(f36366vf, "checkMarketInstallFinishEvent", "开关未开启, 不使用动态广播监听能力");
            return;
        }
        if (c8782a == null) {
            C9032l.m42428vf().m42429a(f36366vf, "checkMarketInstallFinishEvent", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (c8782a.m40855u()) {
            C9032l.m42428vf().m42429a(f36366vf, "checkMarketInstallFinishEvent", "正在监听中,不重复监听");
            return;
        }
        try {
            C9032l c9032lM42428vf = C9032l.m42428vf();
            String str = f36366vf;
            c9032lM42428vf.m42430vf(str, "checkMarketInstallFinishEvent", "针对商店直投广告,开始检测安装完成事件");
            if (C9030i.m42369dt(c8782a)) {
                C9032l.m42428vf().m42430vf(str, "checkMarketInstallFinishEvent", "开始进行动态广播监听");
                int iOptInt = C7321l.m30801g().optInt("market_install_finish_check_time", 600);
                if (c8782a.m40873yf() == 0 || System.currentTimeMillis() - c8782a.m40873yf() > ((long) iOptInt) * 1000) {
                    c8782a.m40803fo(System.currentTimeMillis());
                    m37757vf(iOptInt, new InterfaceC10088lg() { // from class: com.byazt.ie.g.1
                        @Override // com.byazt.p669t.InterfaceC10088lg
                        /* JADX INFO: renamed from: vf */
                        public void mo37761vf() {
                            C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEvent", "注册广播监听成功,注册耗时" + (System.currentTimeMillis() - c8782a.m40873yf()));
                            c8782a.m40805fo(true);
                            C8759w.m40707vf().m40726vf(c8782a);
                        }

                        @Override // com.byazt.p669t.InterfaceC10088lg
                        /* JADX INFO: renamed from: a */
                        public void mo37760a() {
                            C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEvent", "广播监听时间结束,主动解除了广播监听");
                            if (!C9031ju.m42393a(c8782a)) {
                                C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEvent", "监听结束依然没有完成安装");
                            }
                            c8782a.m40805fo(false);
                            C8759w.m40707vf().m40726vf(c8782a);
                        }
                    });
                } else {
                    C9032l.m42428vf().m42430vf(str, "checkMarketInstallFinishEvent", "目前仍在广播监听的生效期内,不进行重复注册");
                }
            }
            if (C9030i.m42372i(c8782a)) {
                C9032l.m42428vf().m42430vf(str, "checkMarketInstallFinishEvent", "开启轮询线程能力,作为容灾手段");
                C7320ju.m30788vf().m30791vf(c8782a);
            }
            C8754g.m40667vf().m40669vf(c8782a);
        } catch (Exception unused) {
            C7985t.m35686vf().m35691vf(false, "监听商店场景安装完成事件发生异常");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37759vf(final C8782a c8782a) {
        if (!C9030i.m42378t(c8782a)) {
            C9032l.m42428vf().m42430vf(f36366vf, "checkMarketInstallFinishEventForReboot", "线程轮询总开关未开启,因此不执行兜底逻辑");
            return;
        }
        if (c8782a == null) {
            C9032l.m42428vf().m42429a(f36366vf, "checkMarketInstallFinishEventForReboot", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (c8782a.f38935i.get() && System.currentTimeMillis() - c8782a.m40873yf() > 30000) {
            C9032l.m42428vf().m42430vf(f36366vf, "checkMarketInstallFinishEventForReboot", "兜底过一次了,不进行重复兜底");
            return;
        }
        if (C9030i.m42369dt(c8782a)) {
            long jOptInt = ((long) C7321l.m30801g().optInt("market_install_finish_check_time", 600)) * 1000;
            if (System.currentTimeMillis() - c8782a.m40873yf() >= jOptInt) {
                C9032l.m42428vf().m42430vf(f36366vf, "checkMarketInstallFinishEventForReboot", "当前时间距离首次检测时间超出了广播生效期,不再执行兜底策略");
            } else {
                m37757vf((int) (((c8782a.m40873yf() + jOptInt) - System.currentTimeMillis()) / 1000), new InterfaceC10088lg() { // from class: com.byazt.ie.g.2
                    @Override // com.byazt.p669t.InterfaceC10088lg
                    /* JADX INFO: renamed from: vf */
                    public void mo37761vf() {
                        C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEventForReboot", "进程被杀,重新注册广播监听成功,正式执行冷启兜底逻辑");
                        c8782a.f38935i.compareAndSet(false, true);
                        C8754g.m40667vf().m40669vf(c8782a);
                    }

                    @Override // com.byazt.p669t.InterfaceC10088lg
                    /* JADX INFO: renamed from: a */
                    public void mo37760a() {
                        C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEventForReboot", "兜底监听执行完毕,解除广播监听");
                        if (!C9031ju.m42393a(c8782a)) {
                            C9032l.m42428vf().m42430vf(C8272g.f36366vf, "checkMarketInstallFinishEventForReboot", "监听结束依然没有完成安装");
                        }
                        c8782a.f38935i.compareAndSet(true, false);
                        c8782a.m40805fo(false);
                        C8754g.m40667vf().m40669vf(c8782a);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37757vf(int i, InterfaceC10088lg interfaceC10088lg) {
        C9032l.m42428vf().m42430vf(f36366vf, "registerMarketInstallFinishBroadcast", "动态广播监听的持续时间为:".concat(String.valueOf(i)));
        if (!f36365a) {
            C9693dt.m46296z().m46323vf(interfaceC10088lg);
            f36365a = true;
        }
        C9693dt.m46296z().m46317vf(i);
    }
}
