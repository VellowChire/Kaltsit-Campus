package p007cj.mobile;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class _et implements _nc {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _fo f851_a;

    public _et(_f7 _f7Var) {
        this.f851_a = _f7Var;
    }

    @Override // p007cj.mobile._nc
    /* JADX INFO: renamed from: _a */
    public final void mo632_a(Object obj) {
        if (obj instanceof Bitmap) {
            _fo _foVar = this.f851_a;
            if (_foVar != null) {
                _foVar.mo419_a((Bitmap) obj);
                return;
            }
            return;
        }
        _fo _foVar2 = this.f851_a;
        if (_foVar2 != null) {
            _foVar2.mo418_a();
        }
    }
}
