package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class CartesianList<E> extends AbstractList<List<E>> implements RandomAccess {
    public static /* synthetic */ ImmutableList access$000(CartesianList cartesianList) {
        throw null;
    }

    public static /* synthetic */ int access$100(CartesianList cartesianList, int i, int i2) {
        throw null;
    }

    /* JADX INFO: renamed from: com.google.common.collect.CartesianList$1 */
    class C120571 extends ImmutableList<Object> {
        final /* synthetic */ CartesianList this$0;
        final /* synthetic */ int val$index;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public C120571(CartesianList cartesianList, int i) {
            this.val$index = i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return CartesianList.access$000(null).size();
        }

        @Override // java.util.List
        public Object get(int i) {
            Preconditions.checkElementIndex(i, size());
            return ((List) CartesianList.access$000(null).get(i)).get(CartesianList.access$100(null, this.val$index, i));
        }
    }
}
