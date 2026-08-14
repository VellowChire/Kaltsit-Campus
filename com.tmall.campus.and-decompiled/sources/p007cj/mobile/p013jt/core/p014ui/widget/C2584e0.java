package p007cj.mobile.p013jt.core.p014ui.widget;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2584e0 implements InterfaceC2615r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4042a;

    public C2584e0(int i) {
        this.f4042a = i;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2615r
    /* JADX INFO: renamed from: a */
    public final String mo1777a(int i) {
        if (i <= 0) {
            return "成功领取奖励｜跳过";
        }
        return "去体验" + Math.min(i, this.f4042a / 1000) + "秒即可立即领奖｜跳过";
    }
}
