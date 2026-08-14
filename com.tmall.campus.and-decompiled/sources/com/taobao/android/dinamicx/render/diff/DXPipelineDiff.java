package com.taobao.android.dinamicx.render.diff;

import android.view.View;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXPipelineDiff extends DXAbsDiff {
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
            HashMap map = new HashMap(childrenCount2);
            for (int i = 0; i < dXWidgetNode.getChildrenCount(); i++) {
                map.put(Integer.valueOf(dXWidgetNode.getChildAt(i).getAutoId()), Integer.valueOf(i));
            }
            ArrayList arrayList = new ArrayList(childrenCount2);
            for (int i2 = 0; i2 < childrenCount2; i2++) {
                arrayList.add(-1);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < dXWidgetNode2.getChildrenCount(); i4++) {
                DXWidgetNode childAt = dXWidgetNode2.getChildAt(i4);
                int autoId = childAt.getAutoId();
                if (!map.containsKey(Integer.valueOf(autoId))) {
                    removeFromSuperView(zIsFixViewReusePoolConfigNull ? dXRuntimeContext : childAt.getDXRuntimeContext(), childAt.getWRView());
                } else {
                    arrayList.set(((Integer) map.get(Integer.valueOf(autoId))).intValue(), Integer.valueOf(i3));
                }
                i3++;
            }
            for (int i5 = 0; i5 < childrenCount2; i5++) {
                int iIntValue = ((Integer) arrayList.get(i5)).intValue();
                DXWidgetNode childAt2 = dXWidgetNode.getChildAt(i5);
                if (iIntValue != -1) {
                    DXWidgetNode childAt3 = dXWidgetNode2.getChildAt(iIntValue);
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
