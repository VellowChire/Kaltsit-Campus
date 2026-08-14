package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.tab.DXOnTabChangeEvent;
import com.taobao.android.dinamicx.expression.event.tab.DXOnTabClickEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.dinamicx.widget.viewpager.tab.view.DXTabItem;
import com.taobao.android.dinamicx.widget.viewpager.tab.view.DXTabLayout;
import com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class DXTabHeaderLayoutWidgetNode extends DXLinearLayoutWidgetNode {
    public static final long DXTABHEADERLAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long DXTABHEADERLAYOUT_ENABLESCROLL = -8426770838617723422L;
    public static final long DXTABHEADERLAYOUT_INDICATORBOTTOMGAP = 1170909693104794716L;
    public static final long DXTABHEADERLAYOUT_INDICATORCOLOR = -5151416374116397110L;
    public static final long DXTABHEADERLAYOUT_INDICATORCOLORMAP = -9087820153495724821L;
    public static final long DXTABHEADERLAYOUT_INDICATORHEIGHT = -3761529437537503451L;
    public static final long DXTABHEADERLAYOUT_INDICATORIMAGEURL = 5400402516109499876L;
    public static final long DXTABHEADERLAYOUT_INDICATORRADIUS = -3394712782565958860L;
    public static final long DXTABHEADERLAYOUT_INDICATORWIDTH = -5149988469975039285L;
    public static final long DXTABHEADERLAYOUT_INDICATORZINDEX = -3104225124614969570L;
    public static final long DXTABHEADERLAYOUT_ITEMMATCHPARENTHEIGHT_ANDROID = -2388227689824506212L;
    public static final long DXTABHEADERLAYOUT_ITEMWIDTH = -5480582194049152328L;
    public static final long DXTABHEADERLAYOUT_LAZYLOADITEM = -8415387862592909349L;
    public static final long DXTABHEADERLAYOUT_ONCHANGE = 5288679823228297259L;
    public static final long DXTABHEADERLAYOUT_ONTABCLICK = 5327268914103406564L;
    public static final long DXTABHEADERLAYOUT_RELATEDCOMPONENTANIMATED = 1821589090930999503L;
    public static final long DXTABHEADERLAYOUT_RELATEDCOMPONENTID = -4472384284971071661L;
    public static final long DXTABHEADERLAYOUT_SELECTEDINDEX = 4437946449641611086L;
    public static final long DXTABHEADERLAYOUT_SHOWINDICATOR = -3765027987112450965L;
    public static final int DXTABHEADERLAYOUT_SHOWINDICATOR_FALSE = 1;
    public static final int DXTABHEADERLAYOUT_SHOWINDICATOR_TRUE = 0;
    public static final long DXTABHEADERLAYOUT_TABHEADERLAYOUT = 5297988424120091629L;
    private static final String TAG = "DXTabHeaderLayoutWidgetNode";
    private int currentIndex;
    private List<View> dxSelectedView;
    private DXViewPager dxViewPager;
    private Map<Integer, Boolean> hasSelectedMap;
    private int indicatorBottomGap;
    private int indicatorColor;
    private JSONObject indicatorColorMap;
    private JSONObject indicatorColorMapOrigin;
    private int indicatorHeight;
    private String indicatorImageUrl;
    private int indicatorRadius;
    private int indicatorWidth;
    private ArrayList<DXWidgetNode> itemNodes;
    private int itemWidth;
    private boolean lazyLoadItem;
    private TabLayout.OnTabClickListener onTabClickListener;
    private TabLayout.OnTabSelectedListener onTabSelectedListener;
    private String relatedComponentId;
    private int selectedIndex;
    private boolean showIndicator;
    private DXSimpleRenderPipeline simpleRenderPipeline;
    private List<DXTabItem> tabItemList;
    private List<View> unSelectedView;
    private boolean enableScroll = false;
    private int indicatorZIndex = 1;
    private boolean relatedComponentAnimated = false;
    private boolean itemMatchParentHeight_Android = false;

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if ("selectedIndex".equals(str)) {
            return Integer.valueOf(this.currentIndex);
        }
        return super.getNodePropByKey(str);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXTabHeaderLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXTabHeaderLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXTabHeaderLayoutWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXTabHeaderLayoutWidgetNode dXTabHeaderLayoutWidgetNode = (DXTabHeaderLayoutWidgetNode) dXWidgetNode;
        this.indicatorBottomGap = dXTabHeaderLayoutWidgetNode.indicatorBottomGap;
        this.indicatorColor = dXTabHeaderLayoutWidgetNode.indicatorColor;
        this.indicatorHeight = dXTabHeaderLayoutWidgetNode.indicatorHeight;
        this.indicatorImageUrl = dXTabHeaderLayoutWidgetNode.indicatorImageUrl;
        this.indicatorRadius = dXTabHeaderLayoutWidgetNode.indicatorRadius;
        this.indicatorWidth = dXTabHeaderLayoutWidgetNode.indicatorWidth;
        this.indicatorZIndex = dXTabHeaderLayoutWidgetNode.indicatorZIndex;
        this.itemWidth = dXTabHeaderLayoutWidgetNode.itemWidth;
        this.relatedComponentId = dXTabHeaderLayoutWidgetNode.relatedComponentId;
        this.relatedComponentAnimated = dXTabHeaderLayoutWidgetNode.relatedComponentAnimated;
        this.selectedIndex = dXTabHeaderLayoutWidgetNode.selectedIndex;
        this.showIndicator = dXTabHeaderLayoutWidgetNode.showIndicator;
        this.simpleRenderPipeline = dXTabHeaderLayoutWidgetNode.simpleRenderPipeline;
        this.dxSelectedView = dXTabHeaderLayoutWidgetNode.dxSelectedView;
        this.unSelectedView = dXTabHeaderLayoutWidgetNode.unSelectedView;
        this.tabItemList = dXTabHeaderLayoutWidgetNode.tabItemList;
        this.currentIndex = dXTabHeaderLayoutWidgetNode.currentIndex;
        this.hasSelectedMap = dXTabHeaderLayoutWidgetNode.hasSelectedMap;
        this.itemNodes = dXTabHeaderLayoutWidgetNode.itemNodes;
        this.onTabClickListener = dXTabHeaderLayoutWidgetNode.onTabClickListener;
        this.onTabSelectedListener = dXTabHeaderLayoutWidgetNode.onTabSelectedListener;
        this.dxViewPager = dXTabHeaderLayoutWidgetNode.dxViewPager;
        this.indicatorColorMap = dXTabHeaderLayoutWidgetNode.indicatorColorMap;
        this.indicatorColorMapOrigin = dXTabHeaderLayoutWidgetNode.indicatorColorMapOrigin;
        this.enableScroll = dXTabHeaderLayoutWidgetNode.enableScroll;
        this.itemMatchParentHeight_Android = dXTabHeaderLayoutWidgetNode.itemMatchParentHeight_Android;
        this.lazyLoadItem = dXTabHeaderLayoutWidgetNode.lazyLoadItem;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXTabLayout(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        DXWidgetNode dXWidgetNode;
        if (getChildren() != null && this.originItems == null) {
            if (!DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
                ArrayList arrayList = new ArrayList();
                this.originItems = arrayList;
                arrayList.addAll(getChildren());
            } else {
                DXOriginInfo dXOriginInfo = this.originInfo;
                if (dXOriginInfo != null && (dXWidgetNode = dXOriginInfo.originNode) != null) {
                    this.originItems = dXWidgetNode.getChildren();
                }
            }
        }
        if (this.hasSelectedMap == null) {
            this.hasSelectedMap = new HashMap();
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.originItems.size(); i++) {
            arrayList2.add(this.originItems.get(i).deepClone(getDXRuntimeContext()));
        }
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(0, getListData(), arrayList2);
        this.itemNodes = new ArrayList<>();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            this.itemNodes.add((DXWidgetNode) arrayList2.get(i2));
        }
        for (int i3 = 0; i3 < arrayListGenerateWidgetNodeByData.size(); i3++) {
            this.itemNodes.add(arrayListGenerateWidgetNodeByData.get(i3));
        }
        removeAllChild();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXWidgetNode realRootExpandWidget;
        super.onRenderView(context, view);
        if ((view instanceof DXTabLayout) && (realRootExpandWidget = getDXRuntimeContext().getRealRootExpandWidget()) != null) {
            final DXTabLayout dXTabLayout = (DXTabLayout) view;
            dXTabLayout.clearOnTabClickListeners();
            dXTabLayout.clearOnTabSelectedListeners();
            dXTabLayout.setViewPagerSmoothScroll(this.relatedComponentAnimated);
            renderTabItems(dXTabLayout);
            renderIndicator(dXTabLayout);
            TabLayout.OnTabSelectedListener onTabSelectedListener = new TabLayout.OnTabSelectedListener() { // from class: com.taobao.android.dinamicx.widget.DXTabHeaderLayoutWidgetNode.1
                @Override // com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout.OnTabSelectedListener
                public void onTabSelected(TabLayout.Tab tab, @TabLayout.TabSelectedIndexChangeType int i) {
                    int i2 = DXTabHeaderLayoutWidgetNode.this.currentIndex;
                    int position = tab.getPosition();
                    if (tab.getCustomView() == null) {
                        return;
                    }
                    ((DXTabItem) tab.getCustomView()).setSelected(true);
                    DXTabHeaderLayoutWidgetNode.this.currentIndex = position;
                    if (DXTabHeaderLayoutWidgetNode.this.indicatorColorMap != null) {
                        DXTabHeaderLayoutWidgetNode.this.renderIndicatorColor(dXTabLayout);
                    }
                    DXTabHeaderLayoutWidgetNode dXTabHeaderLayoutWidgetNode = DXTabHeaderLayoutWidgetNode.this;
                    if (dXTabHeaderLayoutWidgetNode != null) {
                        JSONArray listData = dXTabHeaderLayoutWidgetNode.getListData();
                        boolean zBooleanValue = DXTabHeaderLayoutWidgetNode.this.hasSelectedMap.containsKey(Integer.valueOf(position)) ? ((Boolean) DXTabHeaderLayoutWidgetNode.this.hasSelectedMap.get(Integer.valueOf(position))).booleanValue() : false;
                        if (!zBooleanValue) {
                            DXTabHeaderLayoutWidgetNode.this.hasSelectedMap.put(Integer.valueOf(position), Boolean.valueOf(!zBooleanValue));
                        }
                        dXTabHeaderLayoutWidgetNode.postEvent(new DXOnTabChangeEvent(position, i2, (listData == null || listData.size() <= position) ? null : listData.getJSONObject(position), !zBooleanValue, tab.isTapEvent(), i));
                    }
                }

                @Override // com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout.OnTabSelectedListener
                public void onTabUnselected(TabLayout.Tab tab) {
                    if (tab.getCustomView() == null) {
                        return;
                    }
                    ((DXTabItem) tab.getCustomView()).setSelected(false);
                }

                @Override // com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout.OnTabSelectedListener
                public void onTabReselected(TabLayout.Tab tab, @TabLayout.TabSelectedIndexChangeType int i) {
                    int position = tab.getPosition();
                    if (tab.getCustomView() == null || DXTabHeaderLayoutWidgetNode.this.dxViewPager == null) {
                        return;
                    }
                    DXTabHeaderLayoutWidgetNode.this.dxViewPager.setCurrentItem(position, false, i);
                }
            };
            this.onTabSelectedListener = onTabSelectedListener;
            dXTabLayout.addOnTabSelectedListener(onTabSelectedListener);
            TabLayout.OnTabClickListener onTabClickListener = this.onTabClickListener;
            if (onTabClickListener != null) {
                dXTabLayout.removeOnTabClickListener(onTabClickListener);
            }
            TabLayout.OnTabClickListener onTabClickListener2 = new TabLayout.OnTabClickListener() { // from class: com.taobao.android.dinamicx.widget.DXTabHeaderLayoutWidgetNode.2
                @Override // com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout.OnTabClickListener
                public void onTabClick(TabLayout.Tab tab) {
                    int position = tab.getPosition();
                    DXTabHeaderLayoutWidgetNode dXTabHeaderLayoutWidgetNode = DXTabHeaderLayoutWidgetNode.this;
                    if (dXTabHeaderLayoutWidgetNode != null) {
                        JSONArray listData = dXTabHeaderLayoutWidgetNode.getListData();
                        dXTabHeaderLayoutWidgetNode.postEvent(new DXOnTabClickEvent(position, DXTabHeaderLayoutWidgetNode.this.currentIndex, listData == null ? null : listData.getJSONObject(position)));
                    }
                }
            };
            this.onTabClickListener = onTabClickListener2;
            dXTabLayout.addOnTabClickListener(onTabClickListener2);
            DXViewPager dXViewPager = (DXViewPager) realRootExpandWidget.queryWidgetNodeByUserId(this.relatedComponentId);
            this.dxViewPager = dXViewPager;
            if (dXViewPager != null) {
                dXViewPager.setTabLayoutWidget(this);
                if (this.dxViewPager.getDXRuntimeContext().getNativeView() != null) {
                    DXLog.m78472d(TAG, "触发重新绑定");
                    bindViewPager(this.dxViewPager);
                }
            }
        }
    }

    private void renderIndicator(DXTabLayout dXTabLayout) {
        parserIndicatorColorMap();
        if (this.showIndicator) {
            renderIndicatorColor(dXTabLayout);
            dXTabLayout.setSelectedTabIndicatorHeight(this.indicatorHeight);
            dXTabLayout.setSelectedTabIndicatorWidth(this.indicatorWidth);
            dXTabLayout.setSelectedTabIndicatorRadius(this.indicatorRadius);
            dXTabLayout.setSelectedTabIndicatorBottomGap(this.indicatorBottomGap);
            dXTabLayout.setSelectedTabIndicatorZIndex(this.indicatorZIndex);
            return;
        }
        renderIndicatorColor(dXTabLayout);
        dXTabLayout.setSelectedTabIndicatorHeight(this.indicatorHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderIndicatorColor(DXTabLayout dXTabLayout) {
        if (this.showIndicator) {
            if (this.indicatorColorMap == null) {
                dXTabLayout.setSelectedTabIndicatorColor(this.indicatorColor);
                return;
            }
            String strValueOf = String.valueOf(this.currentIndex);
            if (this.indicatorColorMap.containsKey(strValueOf)) {
                dXTabLayout.setSelectedTabIndicatorColor(this.indicatorColorMap.getInteger(strValueOf).intValue());
                return;
            } else {
                dXTabLayout.setSelectedTabIndicatorColor(this.indicatorColor);
                return;
            }
        }
        dXTabLayout.setSelectedTabIndicatorColor(0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndParser() {
        super.onEndParser();
    }

    private void parserIndicatorColorMap() {
        if (this.indicatorColorMapOrigin == null || this.itemNodes == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : this.indicatorColorMapOrigin.entrySet()) {
            try {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    int i = 0;
                    while (true) {
                        if (i >= this.itemNodes.size()) {
                            break;
                        }
                        if (key.equals(this.itemNodes.get(i).getUserId())) {
                            jSONObject.put(String.valueOf(i / 2), (Object) Integer.valueOf(Color.parseColor(String.valueOf(entry.getValue()))));
                            break;
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        this.indicatorColorMap = jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void renderTabItems(DXTabLayout dXTabLayout) {
        boolean z;
        DXTabItemWidgetNode dXTabItemWidgetNode;
        FrameLayout.LayoutParams layoutParams;
        View view;
        boolean zIsFixTabRenderScroll = DXConfigCenter.isFixTabRenderScroll(getDXRuntimeContext().getBizType());
        DXLog.m78472d(TAG, "重新调用 renderTabItems  ");
        this.dxSelectedView = new ArrayList();
        this.unSelectedView = new ArrayList();
        this.tabItemList = new ArrayList();
        if (dXTabLayout != null) {
            dXTabLayout.removeAllTabs();
            dXTabLayout.setReselectAnimated(!zIsFixTabRenderScroll);
        }
        int size = this.itemNodes.size();
        if (size <= 0) {
            return;
        }
        int iMax = this.itemWidth;
        if (iMax <= 0) {
            iMax = getMeasuredWidth() / this.listData.size();
        }
        if (!isEnableScroll() || dXTabLayout == null) {
            z = false;
        } else {
            DXTabItemWidgetNode firstSelectedTabItem = getFirstSelectedTabItem();
            if (this.itemWidth > 0 || (firstSelectedTabItem != null && (firstSelectedTabItem.getLayoutWidth() == -2 || firstSelectedTabItem.getLayoutWidth() > 0))) {
                dXTabLayout.setTabMode(0);
                z = true;
            }
        }
        if (!z && this.itemWidth > 0) {
            iMax = Math.max(0, Math.min(getMeasuredWidth() / this.listData.size(), this.itemWidth));
        }
        int i = iMax;
        for (int i2 = 0; i2 < size; i2++) {
            final DXTabItemWidgetNode dXTabItemWidgetNode2 = (DXTabItemWidgetNode) this.itemNodes.get(i2);
            final int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(i, (this.itemWidth > 0 || (!z && i > 0)) ? 1073741824 : z ? 0 : Integer.MIN_VALUE);
            final int iMakeMeasureSpec2 = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getMeasuredHeight(), this.itemMatchParentHeight_Android ? 1073741824 : Integer.MIN_VALUE);
            if (this.itemWidth > 0) {
                dXTabItemWidgetNode2.setLayoutWidth(-1);
            } else if (dXTabItemWidgetNode2.getLayoutWidth() < 0) {
                dXTabItemWidgetNode2.setLayoutWidth(-2);
            }
            if (this.itemMatchParentHeight_Android) {
                dXTabItemWidgetNode2.setLayoutHeight(-1);
            }
            final DXNativeFrameLayout dXNativeFrameLayout = new DXNativeFrameLayout(getDXRuntimeContext().getContext());
            if (this.lazyLoadItem && dXTabItemWidgetNode2.isSelected()) {
                dXTabItemWidgetNode = dXTabItemWidgetNode2;
                Runnable runnable = new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXTabHeaderLayoutWidgetNode.3
                    @Override // java.lang.Runnable
                    public void run() {
                        FrameLayout.LayoutParams layoutParams2;
                        View dXNativeFrameLayout2 = new DXNativeFrameLayout(DXTabHeaderLayoutWidgetNode.this.getDXRuntimeContext().getContext());
                        DXSimpleRenderPipeline dXSimpleRenderPipeline = DXTabHeaderLayoutWidgetNode.this.simpleRenderPipeline;
                        DXTabItemWidgetNode dXTabItemWidgetNode3 = dXTabItemWidgetNode2;
                        dXSimpleRenderPipeline.renderWidgetNode(dXTabItemWidgetNode3, null, dXNativeFrameLayout2, dXTabItemWidgetNode3.getDXRuntimeContext(), 2, 9, iMakeMeasureSpec, iMakeMeasureSpec2, -1);
                        ViewGroup.LayoutParams layoutParams3 = dXNativeFrameLayout2.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams2 = new FrameLayout.LayoutParams(layoutParams3.width, layoutParams3.height);
                        } else {
                            layoutParams2 = new FrameLayout.LayoutParams(dXTabItemWidgetNode2.getMeasuredWidth(), dXTabItemWidgetNode2.getMeasuredHeight());
                        }
                        layoutParams2.gravity = DXUtils.transformToNativeGravity(DXWidgetNode.getAbsoluteGravity(dXTabItemWidgetNode2.getLayoutGravity(), dXTabItemWidgetNode2.getDirection()));
                        dXNativeFrameLayout2.setLayoutParams(layoutParams2);
                        dXNativeFrameLayout.addView(dXNativeFrameLayout2);
                        if (dXNativeFrameLayout.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                            dXNativeFrameLayout.getLayoutParams().width = dXNativeFrameLayout2.getLayoutParams().width;
                            dXNativeFrameLayout.getLayoutParams().height = dXNativeFrameLayout2.getLayoutParams().height;
                            ((FrameLayout.LayoutParams) dXNativeFrameLayout.getLayoutParams()).gravity = layoutParams2.gravity;
                            return;
                        }
                        dXNativeFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(layoutParams3.width, layoutParams3.height));
                        ((FrameLayout.LayoutParams) dXNativeFrameLayout.getLayoutParams()).gravity = layoutParams2.gravity;
                    }
                };
                if (this.dxSelectedView.size() == this.currentIndex) {
                    runnable.run();
                } else {
                    DXRunnableManager.runOnUIThread(runnable);
                }
                view = dXNativeFrameLayout;
            } else {
                dXTabItemWidgetNode = dXTabItemWidgetNode2;
                this.simpleRenderPipeline.renderWidgetNode(dXTabItemWidgetNode, null, dXNativeFrameLayout, dXTabItemWidgetNode.getDXRuntimeContext(), 2, 9, iMakeMeasureSpec, iMakeMeasureSpec2, -1);
                ViewGroup.LayoutParams layoutParams2 = dXNativeFrameLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams = new FrameLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
                } else {
                    layoutParams = new FrameLayout.LayoutParams(dXTabItemWidgetNode.getMeasuredWidth(), dXTabItemWidgetNode.getMeasuredHeight());
                }
                layoutParams.gravity = DXUtils.transformToNativeGravity(DXWidgetNode.getAbsoluteGravity(dXTabItemWidgetNode.getLayoutGravity(), dXTabItemWidgetNode.getDirection()));
                view = dXNativeFrameLayout;
                view.setLayoutParams(layoutParams);
            }
            if (!dXTabItemWidgetNode.isSelected()) {
                this.unSelectedView.add(view);
            } else if (dXTabItemWidgetNode.isSelected()) {
                this.dxSelectedView.add(view);
            }
        }
        for (int i3 = 0; i3 < this.listData.size(); i3++) {
            DXTabItem dXTabItem = new DXTabItem(getDXRuntimeContext().getContext());
            if (i3 < this.dxSelectedView.size()) {
                dXTabItem.setSelectView(this.dxSelectedView.get(i3));
            }
            if (i3 < this.unSelectedView.size()) {
                dXTabItem.setUnSelectView(this.unSelectedView.get(i3));
            }
            if (i3 == this.currentIndex) {
                dXTabItem.setSelected(true);
            } else {
                dXTabItem.setSelected(false);
            }
            this.tabItemList.add(dXTabItem);
            dXTabLayout.addTab(dXTabLayout.newTab().setCustomView(dXTabItem), !zIsFixTabRenderScroll);
        }
        TabLayout.Tab tabAt = dXTabLayout.getTabAt(this.currentIndex);
        if (tabAt != null) {
            tabAt.setTapEvent(false);
        }
        if (zIsFixTabRenderScroll && z) {
            dXTabLayout.selectTab(tabAt, true, false, 1);
        } else {
            dXTabLayout.selectTab(tabAt, true, true, 1);
        }
    }

    public void bindViewPager(DXViewPager dXViewPager) {
        DXTabLayout dXTabLayout = (DXTabLayout) getDXRuntimeContext().getNativeView();
        if (dXTabLayout == null) {
            return;
        }
        if (dXViewPager instanceof DXViewPager) {
            dXTabLayout.setupWithViewPager((ViewPager) dXViewPager.getDXRuntimeContext().getNativeView());
        }
        if (dXViewPager == null || dXViewPager.getItemWidgetNodes() == null) {
            return;
        }
        int size = dXViewPager.getItemWidgetNodes().size();
        for (int i = 0; i < size; i++) {
            TabLayout.Tab tabAt = dXTabLayout.getTabAt(i);
            if (i == this.currentIndex) {
                if (i >= this.tabItemList.size()) {
                    break;
                }
                DXTabItem dXTabItem = this.tabItemList.get(i);
                dXTabItem.setSelected(true);
                tabAt.setCustomView(dXTabItem);
                DXLog.m78472d(TAG, "bindViewPager set " + i + " view " + tabAt.getCustomView());
            } else {
                if (i >= this.tabItemList.size()) {
                    break;
                }
                DXTabItem dXTabItem2 = this.tabItemList.get(i);
                dXTabItem2.setSelected(false);
                tabAt.setCustomView(dXTabItem2);
                DXLog.m78472d(TAG, "bindViewPager set " + i + " view " + tabAt.getCustomView());
            }
        }
        int i2 = this.currentIndex;
        if (i2 != 0) {
            this.dxViewPager.setCurrentItem(i2, false, 1);
        } else {
            this.hasSelectedMap.put(0, Boolean.TRUE);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (this.simpleRenderPipeline == null) {
            this.simpleRenderPipeline = new DXSimpleRenderPipeline(getDXRuntimeContext().getEngineContext(), 3, UUID.randomUUID().toString());
        }
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (4399723831998020670L == j) {
            setListData(jSONArray);
            setStatFlag(2);
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXTABHEADERLAYOUT_INDICATORIMAGEURL) {
            this.indicatorImageUrl = str;
        } else if (j == DXTABHEADERLAYOUT_RELATEDCOMPONENTID) {
            this.relatedComponentId = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        if (j != DXTABHEADERLAYOUT_INDICATORCOLORMAP) {
            super.onSetMapAttribute(j, jSONObject);
        } else {
            if (jSONObject == null) {
                return;
            }
            this.indicatorColorMapOrigin = jSONObject;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXTABHEADERLAYOUT_INDICATORBOTTOMGAP) {
            if (i <= 0) {
                this.indicatorBottomGap = 0;
                return;
            } else {
                this.indicatorBottomGap = i;
                return;
            }
        }
        if (j == -5151416374116397110L) {
            this.indicatorColor = i;
            return;
        }
        if (j == DXTABHEADERLAYOUT_INDICATORHEIGHT) {
            if (i <= 0) {
                this.indicatorHeight = 0;
                return;
            } else {
                this.indicatorHeight = i;
                return;
            }
        }
        if (j == DXTABHEADERLAYOUT_INDICATORRADIUS) {
            if (i <= 0) {
                this.indicatorRadius = 0;
                return;
            } else {
                this.indicatorRadius = i;
                return;
            }
        }
        if (j == DXTABHEADERLAYOUT_INDICATORWIDTH) {
            if (i <= 0) {
                this.indicatorWidth = 0;
                return;
            } else {
                this.indicatorWidth = i;
                return;
            }
        }
        if (j == -5480582194049152328L) {
            if (i <= 0) {
                this.itemWidth = 0;
                return;
            } else {
                this.itemWidth = i;
                return;
            }
        }
        if (j == DXTABHEADERLAYOUT_SELECTEDINDEX) {
            if (i <= 0) {
                this.selectedIndex = 0;
            } else {
                this.selectedIndex = i;
            }
            this.currentIndex = this.selectedIndex;
            return;
        }
        if (j == -3765027987112450965L) {
            this.showIndicator = i == 1;
            return;
        }
        if (j == DXTABHEADERLAYOUT_ENABLESCROLL) {
            this.enableScroll = i != 0;
            return;
        }
        if (j == DXTABHEADERLAYOUT_INDICATORZINDEX) {
            this.indicatorZIndex = i;
            return;
        }
        if (j == DXTABHEADERLAYOUT_RELATEDCOMPONENTANIMATED) {
            this.relatedComponentAnimated = i != 0;
            return;
        }
        if (j == DXTABHEADERLAYOUT_ITEMMATCHPARENTHEIGHT_ANDROID) {
            this.itemMatchParentHeight_Android = i != 0;
        } else if (j == DXTABHEADERLAYOUT_LAZYLOADITEM) {
            this.lazyLoadItem = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXTABHEADERLAYOUT_ENABLESCROLL) {
            return 0;
        }
        if (j == DXTABHEADERLAYOUT_INDICATORZINDEX) {
            return 1;
        }
        if (j == DXTABHEADERLAYOUT_RELATEDCOMPONENTANIMATED || j == DXTABHEADERLAYOUT_ITEMMATCHPARENTHEIGHT_ANDROID) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void setSelectTab(int i) {
        DXTabLayout dXTabLayout = (DXTabLayout) getDXRuntimeContext().getNativeView();
        if (dXTabLayout == null) {
            return;
        }
        dXTabLayout.setScrollPosition(i, 0.0f, true);
    }

    public void resetHasSelectedMap() {
        Map<Integer, Boolean> map = this.hasSelectedMap;
        if (map == null) {
            this.hasSelectedMap = new HashMap();
        } else {
            map.clear();
            this.hasSelectedMap.put(Integer.valueOf(this.currentIndex), Boolean.TRUE);
        }
    }

    public boolean isEnableScroll() {
        return this.enableScroll;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        if (dXEvent == null) {
            return;
        }
        if (getReferenceNode() != null && isSelfResponseEvent()) {
            postEvent(dXEvent);
        }
        ArrayList<DXWidgetNode> arrayList = this.itemNodes;
        if (arrayList != null) {
            for (DXWidgetNode dXWidgetNode : arrayList) {
                if (isChildResponseEvent()) {
                    dXWidgetNode.sendBroadcastEvent(dXEvent);
                }
            }
        }
    }

    public List<DXWidgetNode> getItemNodes() {
        return this.itemNodes;
    }

    private DXTabItemWidgetNode getFirstSelectedTabItem() {
        if (this.itemNodes == null) {
            return null;
        }
        for (int i = 0; i < this.itemNodes.size(); i++) {
            DXTabItemWidgetNode dXTabItemWidgetNode = (DXTabItemWidgetNode) this.itemNodes.get(i);
            if (dXTabItemWidgetNode.isSelected()) {
                return dXTabItemWidgetNode;
            }
        }
        return null;
    }
}
