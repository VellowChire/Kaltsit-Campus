package p007cj.mobile;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class _eu implements _nc {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _fo f852_a;

    public _eu(_as _asVar) {
        this.f852_a = _asVar;
    }

    @Override // p007cj.mobile._nc
    /* JADX INFO: renamed from: _a */
    public final void mo632_a(Object obj) {
        if (obj instanceof Bitmap) {
            _fo _foVar = this.f852_a;
            if (_foVar != null) {
                _foVar.mo419_a((Bitmap) obj);
                return;
            }
            return;
        }
        _fo _foVar2 = this.f852_a;
        if (_foVar2 != null) {
            _foVar2.mo418_a();
        }
    }
}
