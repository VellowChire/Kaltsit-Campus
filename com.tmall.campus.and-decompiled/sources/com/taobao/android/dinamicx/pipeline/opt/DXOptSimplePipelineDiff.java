package com.taobao.android.dinamicx.pipeline.opt;

import android.util.SparseArray;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.pipeline.DXPipelineDiffAbs;
import com.taobao.android.dinamicx.pipeline.DXPipelineUtil;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXOptSimplePipelineDiff extends DXPipelineDiffAbs {
    @Override // com.taobao.android.dinamicx.pipeline.DXPipelineDiffAbs
    public void diff(IDXFlattenNode iDXFlattenNode, IDXFlattenNode iDXFlattenNode2, DXRuntimeContext dXRuntimeContext) {
        DXConfigCenter.isFixViewReusePoolConfigNull();
        if (iDXFlattenNode == null && iDXFlattenNode2 == null) {
            return;
        }
        DXFlattenNode dXFlattenNode = (DXFlattenNode) iDXFlattenNode2;
        if (iDXFlattenNode2 == null) {
            return;
        }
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
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < dXFlattenNode2.getChildrenCount(); i++) {
                DXWidgetNode sourceWidget = dXFlattenNode2.getChildAt(i).getSourceWidget();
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
                    int sourceAutoId = dXFlattenNode2.getChildAt(i).getSourceAutoId();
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
            for (int i3 = 0; i3 < dXFlattenNode.getChildrenCount(); i3++) {
                DXFlattenNode childAt = dXFlattenNode.getChildAt(i3);
                if (childAt.getWidget().getSourceWidget() != null && sparseArray.size() != 0) {
                    List list3 = (List) sparseArray.get(childAt.getSourceWidget().getAutoId());
                    if (list3 == null || list3.isEmpty()) {
                        DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt.getView());
                    } else {
                        iArr[((Integer) list3.get(0)).intValue()] = i3;
                        list3.remove(0);
                    }
                } else if (DXConfigCenter.supportSourceAutoId() && childAt.getSourceAutoId() >= 0 && sparseArray.size() != 0) {
                    List list4 = (List) sparseArray.get(childAt.getSourceAutoId());
                    if (list4 == null || list4.isEmpty()) {
                        DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt.getView());
                    } else {
                        iArr[((Integer) list4.get(0)).intValue()] = i3;
                        list4.remove(0);
                    }
                } else {
                    DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt.getView());
                }
            }
            for (int i4 = 0; i4 < childrenCount2; i4++) {
                int i5 = iArr[i4];
                DXFlattenNode childAt2 = dXFlattenNode2.getChildAt(i4);
                if (i5 != -1) {
                    DXFlattenNode childAt3 = dXFlattenNode.getChildAt(i5);
                    if (childAt2 != null && childAt3.getNodeClass() != childAt2.getNodeClass()) {
                        DXPipelineUtil.removeFromSuperView(dXRuntimeContext, childAt3.getView());
                    } else {
                        childAt2.setView(childAt3.getView());
                        if (childAt2.getView() != null) {
                            DXUtils.setTagWidgetNodeOnView(childAt2.getView(), childAt2);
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
