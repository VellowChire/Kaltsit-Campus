package p007cj.mobile;

import p007cj.mobile._cu;

/* JADX INFO: loaded from: classes.dex */
public final class _cr implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _cu.InterfaceC1484_a f635_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ int f636_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ int f637_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ String f638_d;

    public _cr(_cu.InterfaceC1484_a interfaceC1484_a, int i, int i2, String str) {
        this.f635_a = interfaceC1484_a;
        this.f636_b = i;
        this.f637_c = i2;
        this.f638_d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _cu.InterfaceC1484_a interfaceC1484_a = this.f635_a;
        if (interfaceC1484_a != null) {
            _d2 _d2Var = (_d2) interfaceC1484_a;
            _d2Var.f687_d.m549_a(this.f636_b, this.f637_c, this.f638_d, _d2Var.f684_a, _d2Var.f685_b, _d2Var.f686_c);
        }
    }
}
