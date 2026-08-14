package p007cj.mobile;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class _g6 {

    /* JADX INFO: renamed from: cj.mobile._g6$_a */
    public class C1542_a implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f1063_a;

        public C1542_a(_a4 _a4Var) {
            this.f1063_a = _a4Var;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            _a4 _a4Var = this.f1063_a;
            if (_a4Var != null) {
                _a4Var.mo379_a(str);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m703_a(Context context, _a4 _a4Var) {
        try {
            new _g5(context).mo371_a(new C1542_a(_a4Var));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
