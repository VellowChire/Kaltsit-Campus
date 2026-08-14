package com.taobao.android.dinamicx.render.diff;

import android.util.SparseArray;
import android.view.View;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXSimplePipelineDiff extends DXAbsDiff {
    @Override // com.taobao.android.dinamicx.render.diff.DXAbsDiff
    public void diff(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2, DXRuntimeContext dXRuntimeContext) {
        if (dXWidgetNode2 != null) {
            dXWidgetNode2.onDiff(dXWidgetNode);
        }
        boolean zIsFixViewReusePoolConfigNull = DXConfigCenter.isFixViewReusePoolConfigNull();
        if (dXWidgetNode == dXWidgetNode2 || dXWidgetNode2 == null) {
            return;
        }
        if (dXWidgetNode == null) {
            if (!zIsFixViewReusePoolConfigNull) {
                dXRuntimeContext = dXWidgetNode2.getDXRuntimeContext();
            }
            removeFromSuperView(dXRuntimeContext, dXWidgetNode2.getWRView());
            return;
        }
        int childrenCount = dXWidgetNode2.getChildrenCount();
        int childrenCount2 = dXWidgetNode.getChildrenCount();
        if (childrenCount == 0 && childrenCount2 == 0) {
            return;
        }
        if (childrenCount != 0 || childrenCount2 <= 0) {
            if (childrenCount > 0 && childrenCount2 == 0) {
                WeakReference<View> wRView = dXWidgetNode2.getWRView();
                if (!zIsFixViewReusePoolConfigNull) {
                    dXRuntimeContext = dXWidgetNode2.getDXRuntimeContext();
                }
                removeAllChildView(wRView, dXRuntimeContext);
                return;
            }
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
                DXWidgetNode sourceWidget = dXWidgetNode.getChildAt(i).getSourceWidget();
                if (sourceWidget != null) {
                    int autoId = sourceWidget.getAutoId();
                    List list = (List) sparseArray.get(autoId);
                    if (list == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Integer.valueOf(i));
                        sparseArray.put(autoId, arrayList);
                    } else {
                        list.add(Integer.valueOf(i));
                    }
                } else if (DXConfigCenter.supportSourceAutoId()) {
                    int sourceAutoId = dXWidgetNode.getChildAt(i).getSourceAutoId();
                    List list2 = (List) sparseArray.get(sourceAutoId);
                    if (list2 == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(i));
                        sparseArray.put(sourceAutoId, arrayList2);
                    } else {
                        list2.add(Integer.valueOf(i));
                    }
                }
            }
            int[] iArr = new int[childrenCount2];
            for (int i2 = 0; i2 < childrenCount2; i2++) {
                iArr[i2] = -1;
            }
            for (int i3 = 0; i3 < dXWidgetNode2.getChildrenCount(); i3++) {
                DXWidgetNode childAt = dXWidgetNode2.getChildAt(i3);
                if (childAt.getSourceWidget() != null && sparseArray.size() != 0) {
                    List list3 = (List) sparseArray.get(childAt.getSourceWidget().getAutoId());
                    if (list3 == null || list3.isEmpty()) {
                        removeFromSuperView(zIsFixViewReusePoolConfigNull ? dXRuntimeContext : childAt.getDXRuntimeContext(), childAt.getWRView());
                    } else {
                        iArr[((Integer) list3.get(0)).intValue()] = i3;
                        list3.remove(0);
                    }
                } else if (DXConfigCenter.supportSourceAutoId() && childAt.getSourceAutoId() >= 0 && sparseArray.size() != 0) {
                    List list4 = (List) sparseArray.get(childAt.getSourceAutoId());
                    if (list4 == null || list4.isEmpty()) {
                        removeFromSuperView(zIsFixViewReusePoolConfigNull ? dXRuntimeContext : childAt.getDXRuntimeContext(), childAt.getWRView());
                    } else {
                        iArr[((Integer) list4.get(0)).intValue()] = i3;
                        list4.remove(0);
                    }
                } else {
                    removeFromSuperView(zIsFixViewReusePoolConfigNull ? dXRuntimeContext : childAt.getDXRuntimeContext(), childAt.getWRView());
                }
            }
            for (int i4 = 0; i4 < childrenCount2; i4++) {
                int i5 = iArr[i4];
                DXWidgetNode childAt2 = dXWidgetNode.getChildAt(i4);
                if (i5 != -1) {
                    DXWidgetNode childAt3 = dXWidgetNode2.getChildAt(i5);
                    if (childAt2 != null && childAt3.getClass() != childAt2.getClass()) {
                        removeFromSuperView(zIsFixViewReusePoolConfigNull ? dXRuntimeContext : childAt3.getDXRuntimeContext(), childAt3.getWRView());
                    } else {
                        childAt2.setWRView(childAt3.getWRView());
                        if (childAt2.getWRView() != null && childAt2.getWRView().get() != null) {
                            DXUtils.setTagWidgetNodeOnView(childAt2.getWRView().get(), childAt2);
                        }
                        if (childAt2.getChildrenCount() > 0 || childAt3.getChildrenCount() > 0) {
                            diff(childAt2, childAt3, dXRuntimeContext);
                        } else {
                            childAt3.onDiff(childAt2);
                        }
                    }
                }
            }
        }
    }
}
