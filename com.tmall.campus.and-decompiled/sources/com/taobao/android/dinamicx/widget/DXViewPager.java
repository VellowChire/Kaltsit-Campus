package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.tab.DXViewPageOnTabChangeEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.view.DXNativeViewPagerView;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.WaterfallLayout;
import com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView;
import com.taobao.android.dinamicx.widget.viewpager.LazyViewPagerAdapter;
import com.taobao.android.dinamicx.widget.viewpager.ViewPagerAdapter;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXViewPager extends DXAbsContainerBaseLayout {
    public static final long DXVIEWPAGER_DATASOURCE = -5948810534719014123L;
    public static final long DXVIEWPAGER_ENABLELAZYLOAD = 4265396554456303765L;
    public static final int DXVIEWPAGER_ENABLELAZYLOAD_TRUE = 1;
    public static final long DXVIEWPAGER_ENABLESCROLL_ANDROID = -5660415192656710902L;
    public static final long DXVIEWPAGER_FIXMULTINESTEDSCROLL_ANDROID = -8291848680749278880L;
    public static final long DXVIEWPAGER_ONCREATE = 5288680013941347641L;
    public static final long DXVIEWPAGER_ONTABCHANGED = -7836695228328867158L;
    public static final long DXVIEWPAGER_PAGELIMITKEEPINDEXES = 5075676565731354373L;
    public static final long DXVIEWPAGER_PAGELIMITSIZE = 3249025493328468804L;
    public static final long DXVIEWPAGER_RECURSIVESEARCHRL = -6303840311879476771L;
    public static final long DXVIEWPAGER_SCROLLENABLED = -8352681166307095225L;
    public static final int DXVIEWPAGER_SCROLLENABLED_TRUE = 1;
    public static final long DXVIEWPAGER_SELECTED = 6456471229575806289L;
    public static final long DXVIEWPAGER_VIEWPAGER = -4553855868367056749L;
    private int currentSelect;
    private int currentState;
    private DXTabHeaderLayoutWidgetNode dxTabHeaderLayoutWidgetNode;
    private JSONArray exportMethods;
    private boolean fixMultiNestedScroll_Android;
    private SparseBooleanArray hasSelectedMap;
    private String pageLimitKeepIndexes;
    private Set<Integer> pageLimitKeepSet;
    private int selected;
    private WeakReference<ViewPager> viewPagerRef;
    private int scrollEnabled = 1;
    private boolean enableLazyLoad = false;
    private int pageLimitSize = Integer.MAX_VALUE;
    private boolean enableScroll_Android = true;
    private boolean recursiveSearchRL = false;
    private int preSelect = -1;
    private int samplingRate = 3;
    private int samplingCount = 0;

    public static /* synthetic */ int access$108(DXViewPager dXViewPager) {
        int i = dXViewPager.samplingCount;
        dXViewPager.samplingCount = i + 1;
        return i;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXViewPager();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXViewPager();
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXViewPager)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXViewPager dXViewPager = (DXViewPager) dXWidgetNode;
        this.dataSource = dXViewPager.dataSource;
        this.selected = dXViewPager.selected;
        this.hasSelectedMap = dXViewPager.hasSelectedMap;
        this.dxTabHeaderLayoutWidgetNode = dXViewPager.dxTabHeaderLayoutWidgetNode;
        this.exportMethods = dXViewPager.exportMethods;
        this.viewPagerRef = dXViewPager.viewPagerRef;
        this.currentSelect = dXViewPager.currentSelect;
        this.preSelect = dXViewPager.preSelect;
        this.currentState = dXViewPager.currentState;
        this.samplingRate = dXViewPager.samplingRate;
        this.samplingCount = dXViewPager.samplingCount;
        this.scrollEnabled = dXViewPager.scrollEnabled;
        this.enableLazyLoad = dXViewPager.enableLazyLoad;
        this.pageLimitKeepIndexes = dXViewPager.pageLimitKeepIndexes;
        this.pageLimitKeepSet = dXViewPager.pageLimitKeepSet;
        this.pageLimitSize = dXViewPager.pageLimitSize;
        this.fixMultiNestedScroll_Android = dXViewPager.fixMultiNestedScroll_Android;
        this.enableScroll_Android = dXViewPager.enableScroll_Android;
        this.recursiveSearchRL = dXViewPager.recursiveSearchRL;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        if (this.originWidgetNodes == null) {
            ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
            this.originWidgetNodes = arrayList;
            arrayList.addAll(getChildren());
        }
        if (this.dataSource == null) {
            this.dataSource = new JSONArray();
        }
        if (this.hasSelectedMap == null) {
            this.hasSelectedMap = new SparseBooleanArray();
        }
        Iterator<DXWidgetNode> it = this.originWidgetNodes.iterator();
        while (it.hasNext()) {
            bindContext(it.next());
        }
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(0, this.dataSource, this.originWidgetNodes);
        setItemWidgetNodes(arrayListGenerateWidgetNodeByData);
        removeAllChild();
        setDisableFlatten(true);
        if (arrayListGenerateWidgetNodeByData == null || arrayListGenerateWidgetNodeByData.size() == 0) {
            trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_231001, "生成的子节点为空，或者数量为 0");
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public List<DXWidgetNode> getItemWidgetNodes() {
        return super.getItemWidgetNodes();
    }

    public ArrayList<DXWidgetNode> generateWidgetNodeByData(int i, List<Object> list, List<DXWidgetNode> list2) {
        Iterator<DXWidgetNode> it = list2.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof DXTemplateWidgetNode) {
                ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
                if (!list2.isEmpty() && list != null && !list.isEmpty()) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        Object obj = list.get(i2);
                        DXWidgetNode dXWidgetNode = null;
                        for (int i3 = 0; i3 < list2.size() && (dXWidgetNode = deepCopyChildForTemplate(list2.get(i3), obj, i2, null)) == null; i3++) {
                        }
                        if (dXWidgetNode == null) {
                            dXWidgetNode = new DXWidgetNode();
                            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = getDXRuntimeContext().cloneWithWidgetNode(this);
                            if (this.fixMultiNestedScroll_Android) {
                                dXRuntimeContextCloneWithWidgetNode.setViewPagerIndex(i2);
                            }
                            dXWidgetNode.setDXRuntimeContext(dXRuntimeContextCloneWithWidgetNode);
                            dXWidgetNode.setVisibility(2);
                        }
                        arrayList.add(dXWidgetNode);
                    }
                }
                return arrayList;
            }
        }
        ArrayList<DXWidgetNode> arrayList2 = new ArrayList<>();
        for (int i4 = 0; i4 < list.size(); i4++) {
            Object obj2 = list.get(i4);
            DXV3VariableInfo dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
            for (DXWidgetNode dXWidgetNode2 : list2) {
                DXRuntimeContext dXRuntimeContextCloneWithWidgetNode2 = dXWidgetNode2.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode2);
                dXRuntimeContextCloneWithWidgetNode2.setSubData(obj2);
                dXRuntimeContextCloneWithWidgetNode2.setSubdataIndex(i4);
                if (getDxv3VariableInfo() != null) {
                    dXRuntimeContextCloneWithWidgetNode2.setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                }
                if (this.fixMultiNestedScroll_Android) {
                    dXRuntimeContextCloneWithWidgetNode2.setViewPagerIndex(i4);
                }
                HashMap map = new HashMap();
                dXRuntimeContextCloneWithWidgetNode2.setEnv(map);
                map.put("i", DXExprVar.ofInt(i4));
                List<Object> list3 = this.dataSource;
                if (list3 instanceof JSONArray) {
                    map.put("dataSource", DXExprVar.ofArray((JSONArray) list3));
                } else if (dXRuntimeContextCloneWithWidgetNode2.getDataProxy() != null) {
                    List<Object> list4 = this.dataSource;
                    if (list4 instanceof Object) {
                        map.put("dataSource", DXExprVar.ofJavaObject(list4));
                    }
                }
                DXWidgetNode dXWidgetNodeDeepCopyChildNodeWithNeedCloneParentContext = DXLayoutUtil.deepCopyChildNodeWithNeedCloneParentContext(dXWidgetNode2, dXRuntimeContextCloneWithWidgetNode2, false);
                dXWidgetNodeDeepCopyChildNodeWithNeedCloneParentContext.setParentWidget(this);
                arrayList2.add(dXWidgetNodeDeepCopyChildNodeWithNeedCloneParentContext);
            }
        }
        return arrayList2;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public void onDeepCopyChildForTemplate(DXRuntimeContext dXRuntimeContext, int i) {
        super.onDeepCopyChildForTemplate(dXRuntimeContext, i);
        if (this.fixMultiNestedScroll_Android) {
            dXRuntimeContext.setViewPagerIndex(i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public JSONObject invokeRefMethod(String str, final JSONArray jSONArray) {
        str.hashCode();
        if (str.equals("changeTo")) {
            if (jSONArray != null && !jSONArray.isEmpty()) {
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXViewPager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int intValue = -1;
                        boolean booleanValue = true;
                        try {
                            intValue = jSONArray.getIntValue(0);
                            if (jSONArray.size() > 1) {
                                booleanValue = jSONArray.getBooleanValue(1);
                            }
                        } catch (Throwable th) {
                            DXExceptionUtil.printStack(th);
                        }
                        if (intValue < 0 || DXViewPager.this.viewPagerRef == null || DXViewPager.this.viewPagerRef.get() == null) {
                            return;
                        }
                        ((ViewPager) DXViewPager.this.viewPagerRef.get()).setCurrentItem(intValue, booleanValue);
                    }
                });
            }
            return null;
        }
        return super.invokeRefMethod(str, jSONArray);
    }

    public ViewPager getViewPager() {
        WeakReference<ViewPager> weakReference = this.viewPagerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        postEvent(new DXEvent(5288680013941347641L));
        DXNativeViewPagerView dXNativeViewPagerView = new DXNativeViewPagerView(context);
        prepareViewPager(dXNativeViewPagerView);
        this.viewPagerRef = new WeakReference<>(dXNativeViewPagerView);
        if (getDXRuntimeContext().getRootView().getDxNestedScrollerView(getDXRuntimeContext()) != null) {
            getDXRuntimeContext().getRootView().getDxNestedScrollerView(getDXRuntimeContext()).clearChildList();
        }
        return dXNativeViewPagerView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (DXWidgetNode.DXMeasureSpec.getMode(i2) != 1073741824) {
            super.onMeasure(i, DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getDXRuntimeContext().getRealRootExpandWidget().getMeasuredHeight(), 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
    }

    private void prepareViewPager(ViewPager viewPager) {
        viewPager.setOffscreenPageLimit(99);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view instanceof ViewPager) {
            DXRootView rootView = getDXRuntimeContext().getRootView();
            if (rootView != null && this.fixMultiNestedScroll_Android) {
                rootView.initDxNestedScrollerViewMap();
            }
            ViewPager viewPager = (ViewPager) view;
            if (viewPager instanceof DXNativeViewPagerView) {
                DXNativeViewPagerView dXNativeViewPagerView = (DXNativeViewPagerView) viewPager;
                dXNativeViewPagerView.setScrollable(this.scrollEnabled == 1);
                dXNativeViewPagerView.setEnableScroll_Android(this.enableScroll_Android);
            }
            this.viewPagerRef = new WeakReference<>(viewPager);
            setAdapter(viewPager, context);
            if (this.currentSelect == 0) {
                this.hasSelectedMap.put(0, true);
            }
            this.preSelect = this.currentSelect;
            final int size = (getItemWidgetNodes() != null ? getItemWidgetNodes().size() : 0) - 1;
            viewPager.clearOnPageChangeListeners();
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.taobao.android.dinamicx.widget.DXViewPager.2
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                    if (f <= 0.0f || DXViewPager.access$108(DXViewPager.this) % DXViewPager.this.samplingRate != 0) {
                        return;
                    }
                    postPercentEvent((f + i) / size);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    if (i >= DXViewPager.this.getItemWidgetNodes().size()) {
                        return;
                    }
                    DXViewPager dXViewPager = DXViewPager.this;
                    dXViewPager.processExpos(dXViewPager.currentSelect, i);
                    DXViewPager.this.currentSelect = i;
                    if (DXViewPager.this.currentSelect != DXViewPager.this.preSelect) {
                        postSelectEvent();
                    }
                    if (DXViewPager.this.dXRuntimeContext.getRootView().getDxNestedScrollerView(DXViewPager.this.getDXRuntimeContext()) != null) {
                        DXViewPager.this.updateRecyclerLayoutChildList(DXViewPager.this.getItemWidgetNodes().get(i));
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                    if (i == 0 && DXViewPager.this.currentSelect != DXViewPager.this.preSelect) {
                        postSelectEvent();
                    }
                    DXViewPager.this.currentState = i;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                private void postSelectEvent() {
                    JSONObject jSONObject;
                    int indexChangeType;
                    DXViewPager dXViewPager = DXViewPager.this;
                    List<Object> list = dXViewPager.dataSource;
                    if (list == null || !(list instanceof JSONArray) || dXViewPager.currentSelect >= DXViewPager.this.dataSource.size()) {
                        jSONObject = null;
                    } else {
                        DXViewPager dXViewPager2 = DXViewPager.this;
                        jSONObject = ((JSONArray) dXViewPager2.dataSource).getJSONObject(dXViewPager2.currentSelect);
                    }
                    JSONObject jSONObject2 = jSONObject;
                    boolean z = DXViewPager.this.hasSelectedMap.get(DXViewPager.this.currentSelect);
                    if (!z) {
                        DXViewPager.this.hasSelectedMap.put(DXViewPager.this.currentSelect, true);
                    }
                    if (DXViewPager.this.currentState == 2 || DXViewPager.this.currentState == 1) {
                        indexChangeType = 2;
                    } else {
                        DXRuntimeContext dXRuntimeContext = DXViewPager.this.getDXRuntimeContext();
                        if (dXRuntimeContext != null) {
                            View nativeView = dXRuntimeContext.getNativeView();
                            indexChangeType = nativeView instanceof DXNativeViewPagerView ? ((DXNativeViewPagerView) nativeView).getIndexChangeType() : 0;
                        }
                    }
                    DXViewPager.this.postEvent(new DXViewPageOnTabChangeEvent(DXViewPager.this.currentSelect, DXViewPager.this.preSelect, jSONObject2, !z, indexChangeType));
                    DXViewPager dXViewPager3 = DXViewPager.this;
                    dXViewPager3.preSelect = dXViewPager3.currentSelect;
                    DXViewPager.this.samplingCount = 0;
                }

                private void postPercentEvent(float f) {
                    DXEvent dXEvent = new DXEvent(5288751146867425108L);
                    HashMap map = new HashMap();
                    map.put("percent", DXExprVar.ofFloat(f));
                    dXEvent.setArgs(map);
                    DXViewPager.this.postEvent(dXEvent);
                }
            });
            if (this.fixMultiNestedScroll_Android && getDXRuntimeContext() != null) {
                getDXRuntimeContext().setVpHash(getViewPager() == null ? -1 : getViewPager().hashCode());
            }
            DXTabHeaderLayoutWidgetNode dXTabHeaderLayoutWidgetNode = this.dxTabHeaderLayoutWidgetNode;
            if (dXTabHeaderLayoutWidgetNode != null) {
                dXTabHeaderLayoutWidgetNode.bindViewPager(this);
            }
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXViewPager.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DXViewPager.this.updateRecyclerLayoutChildList(DXViewPager.this.getItemWidgetNodes().get(DXViewPager.this.currentSelect));
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            }, 100L);
            if (viewPager instanceof DXNativeViewPagerView) {
                ((DXNativeViewPagerView) viewPager).setCurrentItem(this.currentSelect, false, 1);
            } else {
                viewPager.setCurrentItem(this.currentSelect, false);
            }
        }
    }

    public void setAdapter(ViewPager viewPager, Context context) {
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            viewPager.setAdapter(createAdapter(context));
            return;
        }
        if (adapter.getCount() != getItemWidgetNodes().size()) {
            viewPager.setAdapter(createAdapter(context));
        } else if (adapter instanceof ViewPagerAdapter) {
            ViewPagerAdapter viewPagerAdapter = (ViewPagerAdapter) adapter;
            viewPagerAdapter.setChildren(getItemWidgetNodes());
            adapter.notifyDataSetChanged();
            viewPagerAdapter.notifyPager(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerLayoutChildList(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> list;
        DXNestedScrollerView dxNestedScrollerView = getDXRuntimeContext().getRootView().getDxNestedScrollerView(dXWidgetNode == null ? null : dXWidgetNode.getDXRuntimeContext());
        if (dxNestedScrollerView != null) {
            if (dXWidgetNode instanceof DXRecyclerLayout) {
                fixNestedScrollViewScroll(dxNestedScrollerView);
                setRLChild((DXRecyclerLayout) dXWidgetNode, dxNestedScrollerView);
                return;
            }
            if (dXWidgetNode != null && (list = dXWidgetNode.children) != null && list.size() > 0) {
                if (this.recursiveSearchRL) {
                    if (findFirstRecyclerLayout(dXWidgetNode, dxNestedScrollerView)) {
                        return;
                    }
                } else {
                    for (DXWidgetNode dXWidgetNode2 : dXWidgetNode.children) {
                        View nativeView = dXWidgetNode2.getDXRuntimeContext().getNativeView();
                        if ((dXWidgetNode2 instanceof DXRecyclerLayout) && dXWidgetNode2.getVisibility() == 0) {
                            fixNestedScrollViewScroll(dxNestedScrollerView);
                            setRLChild((DXRecyclerLayout) dXWidgetNode2, dxNestedScrollerView);
                            return;
                        } else if (dXWidgetNode2.getVisibility() == 0 && (nativeView instanceof RecyclerView)) {
                            fixNestedScrollViewScroll(dxNestedScrollerView);
                            dxNestedScrollerView.setCurrentChild((RecyclerView) nativeView);
                            return;
                        }
                    }
                }
            }
            if (this.fixMultiNestedScroll_Android) {
                return;
            }
            dxNestedScrollerView.clearChildList();
        }
    }

    private void fixNestedScrollViewScroll(DXNestedScrollerView dXNestedScrollerView) {
        if (DXConfigCenter.fixNestedscorllviewScroll()) {
            dXNestedScrollerView.setChildReachTop(false);
        }
    }

    private boolean findFirstRecyclerLayout(@Nullable DXWidgetNode dXWidgetNode, DXNestedScrollerView dXNestedScrollerView) {
        if (dXWidgetNode == null) {
            return false;
        }
        View nativeView = dXWidgetNode.getDXRuntimeContext().getNativeView();
        if ((dXWidgetNode instanceof DXRecyclerLayout) && dXWidgetNode.getVisibility() == 0) {
            fixNestedScrollViewScroll(dXNestedScrollerView);
            setRLChild((DXRecyclerLayout) dXWidgetNode, dXNestedScrollerView);
            return true;
        }
        if (dXWidgetNode.getVisibility() == 0 && (nativeView instanceof RecyclerView) && nativeView.canScrollVertically(-1)) {
            fixNestedScrollViewScroll(dXNestedScrollerView);
            dXNestedScrollerView.setCurrentChild((RecyclerView) nativeView);
            return true;
        }
        if (dXWidgetNode.children == null || dXWidgetNode.getChildrenCount() <= 0) {
            return false;
        }
        Iterator<DXWidgetNode> it = dXWidgetNode.children.iterator();
        while (it.hasNext()) {
            if (findFirstRecyclerLayout(it.next(), dXNestedScrollerView)) {
                return true;
            }
        }
        return false;
    }

    private void setRLChild(DXRecyclerLayout dXRecyclerLayout, DXNestedScrollerView dXNestedScrollerView) {
        WaterfallLayout waterfallLayout;
        RecyclerView recycler;
        if (dXRecyclerLayout == null || (waterfallLayout = dXRecyclerLayout.getWaterfallLayout()) == null || (recycler = waterfallLayout.getRecycler()) == null) {
            return;
        }
        dXNestedScrollerView.setCurrentChild(recycler);
    }

    public ViewPagerAdapter createAdapter(Context context) {
        if (this.enableLazyLoad) {
            return new LazyViewPagerAdapter(this, getItemWidgetNodes(), context);
        }
        return new ViewPagerAdapter(this, getItemWidgetNodes(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processExpos(int i, int i2) {
        if (getItemWidgetNodes() == null || getItemWidgetNodes().size() == 0) {
            return;
        }
        int size = getItemWidgetNodes().size();
        if (i >= 0 && i < size) {
            DXWidgetNode dXWidgetNodeFindFirstRecyclerLayout = getItemWidgetNodes().get(i);
            if (this.recursiveSearchRL) {
                dXWidgetNodeFindFirstRecyclerLayout = findFirstRecyclerLayout(dXWidgetNodeFindFirstRecyclerLayout);
            }
            if (dXWidgetNodeFindFirstRecyclerLayout instanceof DXRecyclerLayout) {
                ((DXRecyclerLayout) dXWidgetNodeFindFirstRecyclerLayout).triggerStayTime();
            }
        }
        if (i2 < 0 || i2 >= size) {
            return;
        }
        final DXWidgetNode dXWidgetNodeFindFirstRecyclerLayout2 = getItemWidgetNodes().get(i2);
        if (this.recursiveSearchRL) {
            dXWidgetNodeFindFirstRecyclerLayout2 = findFirstRecyclerLayout(dXWidgetNodeFindFirstRecyclerLayout2);
        }
        if (dXWidgetNodeFindFirstRecyclerLayout2 instanceof DXRecyclerLayout) {
            ((DXRecyclerLayout) dXWidgetNodeFindFirstRecyclerLayout2).triggerExposure();
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXViewPager.4
                @Override // java.lang.Runnable
                public void run() {
                    DXWidgetNode dXWidgetNode = dXWidgetNodeFindFirstRecyclerLayout2;
                    if (dXWidgetNode == null) {
                        return;
                    }
                    ((DXRecyclerLayout) dXWidgetNode).resumeStayTime();
                }
            }, 300L);
        }
    }

    private DXWidgetNode findFirstRecyclerLayout(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> list;
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            return dXWidgetNode;
        }
        if (dXWidgetNode.getChildrenCount() <= 0 || (list = dXWidgetNode.children) == null) {
            return null;
        }
        Iterator<DXWidgetNode> it = list.iterator();
        while (it.hasNext()) {
            DXWidgetNode dXWidgetNodeFindFirstRecyclerLayout = findFirstRecyclerLayout(it.next());
            if (dXWidgetNodeFindFirstRecyclerLayout instanceof DXRecyclerLayout) {
                return dXWidgetNodeFindFirstRecyclerLayout;
            }
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXVIEWPAGER_PAGELIMITKEEPINDEXES) {
            this.pageLimitKeepIndexes = str;
            processPageLimitKeepIndexes();
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (DXConfigCenter.isBugfixForViewPager()) {
            super.onSetListAttribute(j, jSONArray);
        } else if (j == -5948810534719014123L) {
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public JSONArray exportMethods() {
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.taobao.android.dinamicx.widget.DXViewPager.5
                {
                    add("changeTo");
                }
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if (DXTabItemWidgetNode.TYPE_SELECTED.equals(str)) {
            return Integer.valueOf(this.selected);
        }
        return super.getNodePropByKey(str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 6456471229575806289L) {
            this.selected = i;
            this.currentSelect = i;
            return;
        }
        if (j == -8352681166307095225L) {
            this.scrollEnabled = i;
            return;
        }
        if (j == DXVIEWPAGER_ENABLELAZYLOAD) {
            this.enableLazyLoad = i == 1;
            return;
        }
        if (j == DXVIEWPAGER_PAGELIMITSIZE) {
            this.pageLimitSize = i;
            return;
        }
        if (j == DXVIEWPAGER_FIXMULTINESTEDSCROLL_ANDROID) {
            this.fixMultiNestedScroll_Android = i != 0;
            return;
        }
        if (j == DXVIEWPAGER_ENABLESCROLL_ANDROID) {
            this.enableScroll_Android = i != 0;
        } else if (j == DXVIEWPAGER_RECURSIVESEARCHRL) {
            this.recursiveSearchRL = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public String getDefaultValueForStringAttr(long j) {
        if (j == DXVIEWPAGER_PAGELIMITKEEPINDEXES) {
            return "";
        }
        return super.getDefaultValueForStringAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXVIEWPAGER_PAGELIMITSIZE) {
            return Integer.MAX_VALUE;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        int i;
        if (!DXConfigCenter.isOpenFixViewPagerBroadcast()) {
            super.sendBroadcastEvent(dXEvent);
            return;
        }
        postEvent(dXEvent);
        List<DXWidgetNode> itemWidgetNodes = getItemWidgetNodes();
        if (itemWidgetNodes == null || itemWidgetNodes.isEmpty() || (i = this.currentSelect) < 0 || i >= itemWidgetNodes.size()) {
            return;
        }
        itemWidgetNodes.get(this.currentSelect).sendBroadcastEvent(dXEvent);
    }

    public void setTabLayoutWidget(DXTabHeaderLayoutWidgetNode dXTabHeaderLayoutWidgetNode) {
        this.dxTabHeaderLayoutWidgetNode = dXTabHeaderLayoutWidgetNode;
    }

    public void setCurrentItem(int i, boolean z) {
        setCurrentItem(i, z, 0);
    }

    public void setCurrentItem(int i, boolean z, @TabLayout.TabSelectedIndexChangeType int i2) {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXNativeViewPagerView) {
            ((DXNativeViewPagerView) nativeView).setCurrentItem(i, z, i2);
        } else if (nativeView instanceof ViewPager) {
            ((ViewPager) nativeView).setCurrentItem(i, z);
        }
    }

    public void resetHasSelectedMap() {
        SparseBooleanArray sparseBooleanArray = this.hasSelectedMap;
        if (sparseBooleanArray == null) {
            return;
        }
        sparseBooleanArray.clear();
        this.hasSelectedMap.put(this.currentSelect, true);
    }

    public void setScrollable(boolean z) {
        WeakReference<View> wRView;
        KeyEvent.Callback viewPager = getViewPager();
        if (viewPager == null && (wRView = getWRView()) != null) {
            viewPager = (View) wRView.get();
        }
        if (viewPager instanceof DXNativeViewPagerView) {
            ((DXNativeViewPagerView) viewPager).setScrollable(z);
        }
    }

    public void processPageLimitKeepIndexes() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            String str = this.pageLimitKeepIndexes;
            if (str != null) {
                for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str2)));
                }
            }
        } catch (Throwable unused) {
            hashSet = new HashSet();
        }
        this.pageLimitKeepSet = hashSet;
    }

    public int getPageLimitSize() {
        return this.pageLimitSize;
    }

    public Set<Integer> getPageLimitKeepIndexes() {
        return this.pageLimitKeepSet;
    }

    public void trackError(int i, String str) {
        trackError(i, str, DXMonitorConstant.DX_MONITOR_VIEWPAGER, DXMonitorConstant.DX_MONITOR_VIEWPAGER_ERROR);
    }
}
