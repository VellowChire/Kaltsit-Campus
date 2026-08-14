package com.taobao.android.dinamicx.pipeline;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXPipelineDiffAbs {
    public void diff(IDXFlattenNode iDXFlattenNode, IDXFlattenNode iDXFlattenNode2, DXRuntimeContext dXRuntimeContext) {
        if ((iDXFlattenNode == null && iDXFlattenNode2 == null) || iDXFlattenNode2 == null) {
            return;
        }
        DXFlattenNode dXFlattenNode = (DXFlattenNode) iDXFlattenNode2;
        if (iDXFlattenNode == null) {
            DXPipelineUtil.removeFromSuperView(dXRuntimeContext, dXFlattenNode.getView());
            return;
        }
        DXFlattenNode dXFlattenNode2 = (DXFlattenNode) iDXFlattenNode;
        int childrenCount = dXFlattenNode.getChildrenCount();
        int childrenCount2 = dXFlattenNode2.getChildrenCount();
        if (childrenCount == 0 && childrenCount2 == 0) {
            return;
        }
        if (childrenCount != 0 || childrenCount2 <= 0) {
            if (childrenCount > 0 && childrenCount2 == 0) {
                DXPipelineUtil.removeAllChildView(dXFlattenNode.getView(), dXRuntimeContext);
                return;
            }
            HashMap map = new HashMap(childrenCount2);
            for (int i = 0; i < dXFlattenNode2.getChildrenCount(); i++) {
                map.put(Integer.valueOf(dXFlattenNode2.getChildAt(i).getAutoId()), Integer.valueOf(i));
            }
            ArrayList arrayList = new ArrayList(childrenCount2);
            for (int i2 = 0; i2 < childrenCount2; i2++) {
                arrayList.add(-1);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < dXFlattenNode.getChildrenCount(); i4++) {
                DXFlattenNode childAt = dXFlattenNode.getChildAt(i4);
                int autoId = childAt.getAutoId();
                if (!map.containsKey(Integer.valueOf(autoId))) {
                    DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt.getView());
                } else {
                    arrayList.set(((Integer) map.get(Integer.valueOf(autoId))).intValue(), Integer.valueOf(i3));
                }
                i3++;
            }
            for (int i5 = 0; i5 < childrenCount2; i5++) {
                int iIntValue = ((Integer) arrayList.get(i5)).intValue();
                DXFlattenNode childAt2 = dXFlattenNode2.getChildAt(i5);
                if (iIntValue != -1) {
                    DXFlattenNode childAt3 = dXFlattenNode.getChildAt(iIntValue);
                    if (childAt2 != null && childAt3.getWidget().getClass() != childAt2.getWidget().getClass()) {
                        DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt3.getView());
                    } else {
                        childAt2.setView(childAt3.getView());
                        if (childAt2.getView() != null) {
                            DXUtils.setFlattenNodeOnView(childAt2, childAt2.getView());
                        }
                        if (childAt2.getChildrenCount() > 0 || childAt3.getChildrenCount() > 0) {
                            diff(childAt2, childAt3, dXRuntimeContext);
                        }
                    }
                }
            }
        }
    }
}
