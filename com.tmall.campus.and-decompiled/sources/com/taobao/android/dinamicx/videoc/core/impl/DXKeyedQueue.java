package com.taobao.android.dinamicx.videoc.core.impl;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.videoc.core.IKeyedQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class DXKeyedQueue<Data> implements IKeyedQueue<Data> {
    private static final int DEFAULT_INIT_SIZE = 10;
    private static final int MAX_ARRAY_SIZE = 2147483639;
    private Set<Integer> mAccessedDataIndex;
    private Set<Integer> mCurrentIndexSet;
    private int[] mDataIndexes;
    private final Map<Integer, Data> mDataMap;
    private final Map<Integer, Integer> mDataPositionMap;
    private int mSize;

    public DXKeyedQueue() {
        this(10);
    }

    public DXKeyedQueue(int i) {
        this.mCurrentIndexSet = new LinkedHashSet();
        this.mAccessedDataIndex = new LinkedHashSet();
        this.mDataMap = new HashMap();
        this.mDataPositionMap = new HashMap();
        this.mDataIndexes = new int[i];
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void push(int i, @NonNull List<Data> list) {
        ensureCapacityInternal(this.mSize + list.size());
        Iterator<Data> it = list.iterator();
        while (it.hasNext()) {
            pushInternal(i, it.next());
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data last() {
        int[] iArr;
        int size = size() - 1;
        if (size >= 0 && (iArr = this.mDataIndexes) != null) {
            return this.mDataMap.get(Integer.valueOf(iArr[size]));
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data get(int i) {
        if (i < 0 || i > this.mSize - 1) {
            return null;
        }
        return this.mDataMap.get(Integer.valueOf(this.mDataIndexes[i]));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data remove(@NonNull Data data) {
        return remove(indexOf(data));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data remove(int i) {
        Data dataRemove;
        if (i < 0 || i > this.mSize - 1 || (dataRemove = this.mDataMap.remove(Integer.valueOf(this.mDataIndexes[i]))) == null) {
            return null;
        }
        int i2 = (this.mSize - i) - 1;
        this.mCurrentIndexSet.remove(Integer.valueOf(i));
        this.mAccessedDataIndex.remove(Integer.valueOf(i));
        this.mDataPositionMap.remove(Integer.valueOf(dataRemove.hashCode()));
        if (i2 > 0) {
            int[] iArr = this.mDataIndexes;
            System.arraycopy(iArr, i + 1, iArr, i, i2);
            for (Map.Entry<Integer, Integer> entry : this.mDataPositionMap.entrySet()) {
                if (entry.getValue().intValue() > i) {
                    this.mDataPositionMap.put(entry.getKey(), Integer.valueOf(entry.getValue().intValue() - 1));
                }
            }
            this.mCurrentIndexSet = updateSetIndex(this.mCurrentIndexSet, i);
            this.mAccessedDataIndex = updateSetIndex(this.mAccessedDataIndex, i);
        }
        int[] iArr2 = this.mDataIndexes;
        int i3 = this.mSize - 1;
        this.mSize = i3;
        iArr2[i3] = 0;
        return dataRemove;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data shift(@NonNull Data data) {
        int iIndexOf = indexOf(data);
        if (iIndexOf < 0) {
            return null;
        }
        this.mCurrentIndexSet.remove(Integer.valueOf(iIndexOf));
        return checkAndAddNextIndex(iIndexOf + 1);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Data addNext(@NonNull Data data) {
        int iIndexOf = indexOf(data);
        if (iIndexOf < 0) {
            return null;
        }
        return checkAndAddNextIndex(iIndexOf + 1);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public List<Data> peek() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.mCurrentIndexSet.iterator();
        while (it.hasNext()) {
            Data data = get(it.next().intValue());
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public List<Data> peekShifted() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.mAccessedDataIndex.iterator();
        while (it.hasNext()) {
            Data data = get(it.next().intValue());
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public int indexOf(@NonNull Data data) {
        Integer num = this.mDataPositionMap.get(Integer.valueOf(data.hashCode()));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public boolean contains(@NonNull Data data) {
        return indexOf(data) > -1;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void addCurrent(int i) {
        if (i < 0 || i > this.mSize - 1 || this.mAccessedDataIndex.contains(Integer.valueOf(i))) {
            return;
        }
        this.mCurrentIndexSet.add(Integer.valueOf(i));
        this.mAccessedDataIndex.add(Integer.valueOf(i));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void removeCurrent(int i) {
        if (i < 0 || i > this.mSize - 1 || !this.mCurrentIndexSet.contains(Integer.valueOf(i))) {
            return;
        }
        this.mCurrentIndexSet.remove(Integer.valueOf(i));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void skip(Data data) {
        int iIndexOf = indexOf(data);
        if (iIndexOf < 0) {
            return;
        }
        this.mCurrentIndexSet.remove(Integer.valueOf(iIndexOf));
        this.mAccessedDataIndex.add(Integer.valueOf(iIndexOf));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void reset(List<Integer> list) {
        this.mAccessedDataIndex.clear();
        this.mCurrentIndexSet.clear();
        if (list == null) {
            return;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(Math.max(it.next().intValue(), 0));
            this.mCurrentIndexSet.add(numValueOf);
            this.mAccessedDataIndex.add(numValueOf);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void reset() {
        reset(null);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public void reLoop() {
        this.mAccessedDataIndex.clear();
        this.mAccessedDataIndex.addAll(this.mCurrentIndexSet);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public boolean isEmpty() {
        return this.mSize == 0;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public int size() {
        return this.mSize;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public List<Data> toList() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.mDataIndexes) {
            Data data = this.mDataMap.get(Integer.valueOf(i));
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IKeyedQueue
    public Integer keyOf(Data data) {
        Integer num = this.mDataPositionMap.get(Integer.valueOf(data.hashCode()));
        if (num != null && num.intValue() >= 0 && num.intValue() <= this.mSize - 1) {
            return Integer.valueOf(decodeDataToKey(data, this.mDataIndexes[num.intValue()]));
        }
        return null;
    }

    public int encodeData(int i, Data data) {
        return data.hashCode() * (i + 1);
    }

    public int decodeDataToKey(Data data, int i) {
        return (i / data.hashCode()) - 1;
    }

    private Set<Integer> updateSetIndex(Set<Integer> set, int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue > i) {
                iIntValue--;
            }
            linkedHashSet.add(Integer.valueOf(iIntValue));
        }
        return linkedHashSet;
    }

    private Data checkAndAddNextIndex(int i) {
        while (this.mAccessedDataIndex.contains(Integer.valueOf(i)) && i < this.mSize) {
            i++;
        }
        Data data = get(i);
        if (data != null) {
            this.mAccessedDataIndex.add(Integer.valueOf(i));
            this.mCurrentIndexSet.add(Integer.valueOf(i));
        }
        return data;
    }

    private void pushInternal(int i, Data data) {
        this.mDataMap.put(Integer.valueOf(encodeData(i, data)), data);
        this.mDataPositionMap.put(Integer.valueOf(data.hashCode()), Integer.valueOf(this.mSize));
        int[] iArr = this.mDataIndexes;
        int i2 = this.mSize;
        this.mSize = i2 + 1;
        iArr[i2] = encodeData(i, data);
    }

    private void ensureCapacityInternal(int i) {
        if (i - this.mDataIndexes.length > 0) {
            grow(i);
        }
    }

    private void grow(int i) {
        int length = this.mDataIndexes.length;
        int iHugeCapacity = length + (length >> 1);
        if (iHugeCapacity - i < 0) {
            iHugeCapacity = i;
        }
        if (iHugeCapacity - MAX_ARRAY_SIZE > 0) {
            iHugeCapacity = hugeCapacity(i);
        }
        this.mDataIndexes = Arrays.copyOf(this.mDataIndexes, iHugeCapacity);
    }

    private static int hugeCapacity(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > MAX_ARRAY_SIZE) {
            return Integer.MAX_VALUE;
        }
        return MAX_ARRAY_SIZE;
    }
}
