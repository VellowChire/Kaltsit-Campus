package p007cj.mobile;

import android.graphics.Movie;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class _dy implements _a0 {

    /* JADX INFO: renamed from: _a */
    public static final _dy f780_a = new _dy();

    @Override // p007cj.mobile._a0
    /* JADX INFO: renamed from: _a */
    public final Object mo372_a(_c2 _c2Var) {
        try {
            if (_c2Var.m487_a().m476_c() != 6) {
                return null;
            }
            _bz _bzVarM487_a = _c2Var.m487_a();
            if (_bzVarM487_a.f425_f == null) {
                _bzVarM487_a.f425_f = _bzVarM487_a.f421_b.mo483_b();
            }
            return Movie.decodeStream(new ByteArrayInputStream(_bzVarM487_a.f425_f));
        } catch (Exception unused) {
            return null;
        }
    }
}
