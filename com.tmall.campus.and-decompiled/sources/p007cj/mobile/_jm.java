package p007cj.mobile;

import android.util.Pair;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class _jm implements Comparator<Pair<Integer, _n0>> {
    @Override // java.util.Comparator
    public final int compare(Pair<Integer, _n0> pair, Pair<Integer, _n0> pair2) {
        return ((Integer) pair.first).intValue() - ((Integer) pair2.first).intValue();
    }
}
