package com.taobao.android.protodb;

/* JADX INFO: loaded from: classes6.dex */
public class KeyIterator implements Iterator<Key> {
    private int index = 0;
    private final String[] keys;

    public KeyIterator(String[] strArr) {
        this.keys = strArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.android.protodb.Iterator
    public Key next() {
        int i;
        String[] strArr = this.keys;
        if (strArr == null || (i = this.index) >= strArr.length) {
            return null;
        }
        this.index = i + 1;
        return new Key(strArr[i]);
    }
}
