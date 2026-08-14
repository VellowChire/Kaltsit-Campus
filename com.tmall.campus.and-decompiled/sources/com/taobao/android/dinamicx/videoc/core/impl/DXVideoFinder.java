package com.taobao.android.dinamicx.videoc.core.impl;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.videoc.core.IDXVideoFinder;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.view.DXRootNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXScrollerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoFinder implements IDXVideoFinder<ViewExposeData, IDXVideoListener> {

    @NonNull
    private final Map<String, List<Class<? extends DXWidgetNode>>> mCheckInstanceTypes;

    public DXVideoFinder(@NonNull Map<String, List<Class<? extends DXWidgetNode>>> map) {
        this.mCheckInstanceTypes = map;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoFinder
    public Collection<String> scenes() {
        return this.mCheckInstanceTypes.keySet();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoFinder
    @Nullable
    public List<IDXVideoListener> findVideos(@NonNull ViewExposeData viewExposeData, @NonNull String str) {
        View viewFindRootView;
        View view = viewExposeData.getView();
        if (view == null || (viewFindRootView = findRootView(view, new Class[]{DXRootView.class, DXRootNativeFrameLayout.class})) == null) {
            return null;
        }
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            return findVideosNew(viewFindRootView, str);
        }
        DXWidgetNode flattenWidgetNode = getFlattenWidgetNode(viewFindRootView);
        if (flattenWidgetNode == null) {
            return null;
        }
        return findVideoListeners(flattenWidgetNode, str);
    }

    public List<IDXVideoListener> findVideosNew(View view, String str) {
        DXFlattenNode flattenNodeFromView = DXUtils.getFlattenNodeFromView(view);
        if (flattenNodeFromView == null) {
            return null;
        }
        return findVideoListenersNew(flattenNodeFromView, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<IDXVideoListener> findVideoListenersNew(@NonNull DXFlattenNode dXFlattenNode, @NonNull String str) {
        DXWidgetNode widget = dXFlattenNode.getWidget();
        List<IDXVideoListener> arrayList = new ArrayList<>();
        if (isInstances(widget, str)) {
            arrayList.add((IDXVideoListener) widget);
        }
        List<DXFlattenNode> children = dXFlattenNode.getChildren();
        if (children == null || children.size() == 0) {
            checkScrollLayout(widget, arrayList, str);
        } else {
            Iterator<DXFlattenNode> it = children.iterator();
            while (it.hasNext()) {
                arrayList.addAll(findVideoListenersNew(it.next(), str));
            }
        }
        return arrayList;
    }

    private View findRootView(View view, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (cls.isInstance(view)) {
                return view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewFindRootView = findRootView(viewGroup.getChildAt(i), clsArr);
            if (viewFindRootView != null) {
                return viewFindRootView;
            }
        }
        return null;
    }

    private DXWidgetNode getFlattenWidgetNode(@NonNull View view) {
        if (view instanceof DXRootView) {
            return ((DXRootView) view).getFlattenWidgetNode();
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
        if (nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) {
            return nodeFromTagWidgetNodeOnView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<IDXVideoListener> findVideoListeners(@NonNull DXWidgetNode dXWidgetNode, @NonNull String str) {
        ArrayList arrayList = new ArrayList();
        if (isInstances(dXWidgetNode, str)) {
            if (DXConfigCenter.isVideoControlNotifyExpandWT(dXWidgetNode.getDXRuntimeContext().getBizType()) && dXWidgetNode.isFlatten()) {
                IDXBuilderWidgetNode referenceNode = dXWidgetNode.getReferenceNode();
                if (referenceNode != null) {
                    arrayList.add((IDXVideoListener) referenceNode);
                }
            } else {
                arrayList.add((IDXVideoListener) dXWidgetNode);
            }
        }
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            checkScrollLayout(dXWidgetNode, arrayList, str);
        } else {
            Iterator<DXWidgetNode> it = children.iterator();
            while (it.hasNext()) {
                arrayList.addAll(findVideoListeners(it.next(), str));
            }
        }
        return arrayList;
    }

    private void checkScrollLayout(DXWidgetNode dXWidgetNode, List<IDXVideoListener> list, @NonNull String str) {
        ArrayList<DXWidgetNode> arrayList_getItemWidgetNodes;
        if (DXConfigCenter.isDinamicFixScrollChildVideo() && (dXWidgetNode instanceof DXScrollerLayout) && (arrayList_getItemWidgetNodes = ((DXScrollerLayout) dXWidgetNode)._getItemWidgetNodes()) != null) {
            Iterator<DXWidgetNode> it = arrayList_getItemWidgetNodes.iterator();
            while (it.hasNext()) {
                list.addAll(findVideoListeners(it.next(), str));
            }
        }
    }

    private boolean isInstances(Object obj, @NonNull String str) {
        List<Class<? extends DXWidgetNode>> list = this.mCheckInstanceTypes.get(str);
        if (!(obj instanceof IDXVideoListener) || list == null) {
            return false;
        }
        Iterator<Class<? extends DXWidgetNode>> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(obj)) {
                return true;
            }
        }
        return false;
    }
}
