package com.taobao.android.dinamicx.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class RecycledViewPool {
    private static final int DEFAULT_MAX_SCRAP = 10;
    private SparseArray<ArrayList<DXWidgetNode>> mScrap = new SparseArray<>();
    private SparseIntArray mMaxScrap = new SparseIntArray();

    public void clear() {
        this.mScrap.clear();
    }

    public void setMaxRecycledViews(int i, int i2) {
        this.mMaxScrap.put(i, i2);
        ArrayList<DXWidgetNode> arrayList = this.mScrap.get(i);
        if (arrayList != null) {
            while (arrayList.size() > i2) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
    }

    public DXWidgetNode getRecycledView(int i) {
        ArrayList<DXWidgetNode> arrayList = this.mScrap.get(i);
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size() - 1;
        DXWidgetNode dXWidgetNode = arrayList.get(size);
        arrayList.remove(size);
        return dXWidgetNode;
    }

    public int size() {
        int size = 0;
        for (int i = 0; i < this.mScrap.size(); i++) {
            ArrayList<DXWidgetNode> arrayListValueAt = this.mScrap.valueAt(i);
            if (arrayListValueAt != null) {
                size += arrayListValueAt.size();
            }
        }
        return size;
    }

    public void putRecycledView(int i, DXWidgetNode dXWidgetNode) {
        ArrayList<DXWidgetNode> scrapHeapForType = getScrapHeapForType(i);
        if (this.mMaxScrap.get(i) <= scrapHeapForType.size()) {
            return;
        }
        scrapHeapForType.add(dXWidgetNode);
    }

    private ArrayList<DXWidgetNode> getScrapHeapForType(int i) {
        ArrayList<DXWidgetNode> arrayList = this.mScrap.get(i);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mScrap.put(i, arrayList);
            if (this.mMaxScrap.indexOfKey(i) < 0) {
                this.mMaxScrap.put(i, 10);
            }
        }
        return arrayList;
    }
}
