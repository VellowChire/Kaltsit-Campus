package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock("Use ImmutableRangeSet or TreeRangeSet")
public interface RangeSet<C extends Comparable> {
    Set<Range<C>> asRanges();

    RangeSet<C> complement();

    boolean encloses(Range<C> range);

    boolean isEmpty();

    void removeAll(RangeSet<C> rangeSet);

    RangeSet<C> subRangeSet(Range<C> range);
}
