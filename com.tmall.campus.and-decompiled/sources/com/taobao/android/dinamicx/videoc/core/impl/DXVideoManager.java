package com.taobao.android.dinamicx.videoc.core.impl;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager;
import com.taobao.android.dinamicx.videoc.core.IDXVideoFinder;
import com.taobao.android.dinamicx.videoc.core.IKeyedQueue;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoManager extends AbstractDXVideoManager<ViewExposeData, IDXVideoListener> {
    public DXVideoManager(@NonNull IDXVideoFinder<ViewExposeData, IDXVideoListener> iDXVideoFinder, @NonNull Comparator<ViewExposeData> comparator, boolean z, boolean z2) {
        super(iDXVideoFinder, comparator, z, z2);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public boolean shouldRefreshItem(@NonNull List<ViewExposeData> list, @NonNull List<ViewExposeData> list2) {
        if (list2.size() != list.size()) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getIndex() != list2.get(i).getIndex()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    @NonNull
    public IKeyedQueue<IDXVideoListener> onCreateVideoQueue() {
        return new DXKeyedQueue();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public List<ViewExposeData> onDeleteVideo(List<ViewExposeData> list, ViewExposeData viewExposeData) {
        ArrayList arrayList = new ArrayList();
        for (ViewExposeData viewExposeData2 : list) {
            if (viewExposeData2.getIndex() != viewExposeData.getIndex()) {
                arrayList.add(viewExposeData2);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public List<ViewExposeData> onAppendVideo(List<ViewExposeData> list, ViewExposeData viewExposeData) {
        ArrayList arrayList = new ArrayList();
        for (ViewExposeData viewExposeData2 : list) {
            if (viewExposeData2.getIndex() != viewExposeData.getIndex()) {
                arrayList.add(viewExposeData2);
            }
        }
        arrayList.add(viewExposeData);
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public List<ViewExposeData> onBatchAppendVideo(List<ViewExposeData> list, List<ViewExposeData> list2) {
        if (list2 == null || list2.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (ViewExposeData viewExposeData : list) {
            Iterator<ViewExposeData> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (viewExposeData.getIndex() == it.next().getIndex()) {
                        break;
                    }
                } else {
                    arrayList.add(viewExposeData);
                    break;
                }
            }
        }
        arrayList.addAll(list2);
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public List<IDXVideoListener> onFindOldVideos(@NonNull ViewExposeData viewExposeData, @NonNull List<ViewExposeData> list, @NonNull IKeyedQueue<IDXVideoListener> iKeyedQueue) {
        ArrayList arrayList = new ArrayList();
        for (IDXVideoListener iDXVideoListener : iKeyedQueue.toList()) {
            Integer numKeyOf = iKeyedQueue.keyOf(iDXVideoListener);
            if (numKeyOf == null || numKeyOf.intValue() < 0 || numKeyOf.intValue() > list.size() - 1) {
                return null;
            }
            if (viewExposeData.getIndex() == list.get(numKeyOf.intValue()).getIndex()) {
                arrayList.add(iDXVideoListener);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.AbstractDXVideoManager
    public int onGetVideoIndexInContainer(@NonNull ViewExposeData viewExposeData) {
        return viewExposeData.getIndex();
    }
}
