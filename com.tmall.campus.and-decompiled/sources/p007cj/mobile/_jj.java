package p007cj.mobile;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class _jj implements Comparator<_bg> {
    @Override // java.util.Comparator
    public final int compare(_bg _bgVar, _bg _bgVar2) {
        _bg _bgVar3 = _bgVar;
        _ci _ciVar = _bgVar2.f363_c;
        long j = _ciVar != null ? _ciVar.f534_h : 0L;
        _ci _ciVar2 = _bgVar3.f363_c;
        return Long.compare(j, _ciVar2 != null ? _ciVar2.f534_h : 0L);
    }
}
