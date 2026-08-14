package com.taobao.android.dinamic.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.DViewGenerator;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamic.DinamicViewUtils;
import com.taobao.android.dinamic.expression.DinamicExpression;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DinamicProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DLoopLinearLayout extends DLinearLayout {
    private static final String TAG = "DLoopLinearLayout";
    final RecycledViewPool recycledPool;
    private Map<Integer, ViewInfo> templateViews;
    private int viewTypeFlag;

    public DLoopLinearLayout(Context context) {
        super(context);
        this.viewTypeFlag = 0;
        this.templateViews = new LinkedHashMap();
        this.recycledPool = new RecycledViewPool();
    }

    public DLoopLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.viewTypeFlag = 0;
        this.templateViews = new LinkedHashMap();
        this.recycledPool = new RecycledViewPool();
    }

    public DLoopLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.viewTypeFlag = 0;
        this.templateViews = new LinkedHashMap();
        this.recycledPool = new RecycledViewPool();
    }

    public Map<Integer, ViewInfo> cloneTemplateViews() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.templateViews);
        return linkedHashMap;
    }

    public void setTemplateViews(Map<Integer, ViewInfo> map) {
        this.templateViews = map;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        addViewInfo(view);
        removeBindList(view);
    }

    private void removeBindList(View view) {
        ArrayList<View> arrayList = (ArrayList) getTag(DinamicTagKey.TAG_DINAMIC_BIND_DATA_LIST);
        DinamicProperty dinamicProperty = (DinamicProperty) view.getTag(DinamicTagKey.PROPERTY_KEY);
        if (!dinamicProperty.dinamicProperty.isEmpty() || !dinamicProperty.eventProperty.isEmpty()) {
            arrayList.remove(view);
        }
        if (isViewGroup(view)) {
            recursiveViewTree(view, arrayList);
        }
    }

    private boolean isViewGroup(View view) {
        if (view instanceof DLoopLinearLayout) {
            return false;
        }
        return (view instanceof DLinearLayout) || (view instanceof DFrameLayout);
    }

    private void recursiveViewTree(View view, ArrayList<View> arrayList) {
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            DinamicProperty dinamicProperty = (DinamicProperty) childAt.getTag(DinamicTagKey.PROPERTY_KEY);
            if (dinamicProperty != null && (!dinamicProperty.dinamicProperty.isEmpty() || !dinamicProperty.eventProperty.isEmpty())) {
                arrayList.remove(childAt);
            }
            if (isViewGroup(childAt)) {
                recursiveViewTree(childAt, arrayList);
            }
        }
    }

    private void addViewInfo(View view) {
        Iterator<Map.Entry<Integer, ViewInfo>> it = this.templateViews.entrySet().iterator();
        while (it.hasNext()) {
            if (view == it.next().getValue().view) {
                return;
            }
        }
        DinamicProperty viewProperty = DinamicViewUtils.getViewProperty(view);
        ViewInfo viewInfo = new ViewInfo();
        viewInfo.view = view;
        viewInfo.viewType = this.viewTypeFlag;
        viewInfo.viewIdentify = viewProperty.viewIdentify;
        if (viewProperty.fixedProperty.containsKey("dFilter")) {
            viewInfo.filter = String.valueOf(viewProperty.fixedProperty.get("dFilter"));
        } else {
            viewInfo.filter = viewProperty.dinamicProperty.get("dFilter");
        }
        this.templateViews.put(Integer.valueOf(viewInfo.viewType), viewInfo);
        view.setTag(DinamicTagKey.VIEW_TYPE_KEY, Integer.valueOf(viewInfo.viewType));
        this.viewTypeFlag++;
    }

    public void bindListData(DinamicParams dinamicParams, List list) {
        bindChildView(dinamicParams, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bindChildView(DinamicParams dinamicParams, List list) {
        View cacheView;
        ViewResult viewResult;
        if (this.templateViews.size() == 0 || list == null || list.size() == 0) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                recyleView(childCount);
            }
            return;
        }
        if (getChildCount() > list.size()) {
            int childCount2 = getChildCount();
            while (true) {
                childCount2--;
                if (childCount2 < list.size()) {
                    break;
                } else {
                    recyleView(childCount2);
                }
            }
        }
        DViewGenerator dViewGeneratorViewGeneratorWithModule = DViewGenerator.viewGeneratorWithModule(dinamicParams.getModule());
        Object currentData = dinamicParams.getCurrentData();
        for (int i = 0; i < list.size(); i++) {
            dinamicParams.setCurrentData(getBindData(list.get(i)));
            int itemViewType = getItemViewType(dinamicParams);
            if (itemViewType == -1) {
                super.addView(new CompatibleView(getContext(), "no view match data"), i);
            } else if (i < getChildCount()) {
                cacheView = getChildAt(i);
                Integer num = (Integer) cacheView.getTag(DinamicTagKey.VIEW_TYPE_KEY);
                if (num == null || itemViewType != num.intValue()) {
                    recyleView(i);
                    cacheView = null;
                }
                if (cacheView == null) {
                    cacheView = getCacheView(itemViewType);
                    if (cacheView == null) {
                        ViewResult viewResultCopyView = dViewGeneratorViewGeneratorWithModule.copyView(this.templateViews.get(Integer.valueOf(itemViewType)).view, getContext(), dinamicParams);
                        View view = viewResultCopyView.getView();
                        view.setTag(DinamicTagKey.TAG_ROOT_VIEW_RESULT, viewResultCopyView);
                        view.setTag(DinamicTagKey.VIEW_TYPE_KEY, Integer.valueOf(itemViewType));
                        cacheView = view;
                    }
                    super.addView(cacheView, i, cacheView.getLayoutParams());
                }
                viewResult = (ViewResult) cacheView.getTag(DinamicTagKey.TAG_ROOT_VIEW_RESULT);
                if (viewResult == null) {
                    dViewGeneratorViewGeneratorWithModule.bindDataLoopCloneView(viewResult.getBindDataList(), dinamicParams);
                }
            } else {
                cacheView = null;
                if (cacheView == null) {
                }
                viewResult = (ViewResult) cacheView.getTag(DinamicTagKey.TAG_ROOT_VIEW_RESULT);
                if (viewResult == null) {
                }
            }
        }
        dinamicParams.setCurrentData(currentData);
    }

    private Object getBindData(Object obj) {
        if (!(obj instanceof String)) {
            return obj;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", obj);
        return jSONObject;
    }

    private View getCacheView(int i) {
        return this.recycledPool.getRecycledView(i);
    }

    public int getItemViewType(DinamicParams dinamicParams) {
        Iterator<Map.Entry<Integer, ViewInfo>> it = this.templateViews.entrySet().iterator();
        while (it.hasNext()) {
            ViewInfo value = it.next().getValue();
            String str = value.filter;
            if (str == null) {
                if (this.templateViews.size() == 1) {
                    return value.viewType;
                }
            } else {
                if ("true".equals(str)) {
                    return value.viewType;
                }
                Object value2 = DinamicExpression.getValue(value.filter, value.viewIdentify, dinamicParams);
                if (value2 != null && (((value2 instanceof Boolean) && ((Boolean) value2).booleanValue()) || ((value2 instanceof String) && "true".equals(value2.toString())))) {
                    return value.viewType;
                }
            }
        }
        return -1;
    }

    private void recyleView(int i) {
        if (i >= super.getChildCount()) {
            return;
        }
        View childAt = super.getChildAt(i);
        super.removeViewAt(i);
        Integer num = (Integer) childAt.getTag(DinamicTagKey.VIEW_TYPE_KEY);
        if (num == null) {
            return;
        }
        this.recycledPool.putRecycledView(num.intValue(), childAt);
    }

    public class ViewInfo {
        String filter;
        View view;
        String viewIdentify;
        int viewType;

        public ViewInfo() {
        }
    }

    public static class RecycledViewPool {
        private static final int DEFAULT_MAX_SCRAP = 10;
        private SparseArray<ArrayList<View>> mScrap = new SparseArray<>();
        private SparseIntArray mMaxScrap = new SparseIntArray();

        public void clear() {
            this.mScrap.clear();
        }

        public void setMaxRecycledViews(int i, int i2) {
            this.mMaxScrap.put(i, i2);
            ArrayList<View> arrayList = this.mScrap.get(i);
            if (arrayList != null) {
                while (arrayList.size() > i2) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }

        public View getRecycledView(int i) {
            ArrayList<View> arrayList = this.mScrap.get(i);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            int size = arrayList.size() - 1;
            View view = arrayList.get(size);
            arrayList.remove(size);
            return view;
        }

        public int size() {
            int size = 0;
            for (int i = 0; i < this.mScrap.size(); i++) {
                ArrayList<View> arrayListValueAt = this.mScrap.valueAt(i);
                if (arrayListValueAt != null) {
                    size += arrayListValueAt.size();
                }
            }
            return size;
        }

        public void putRecycledView(int i, View view) {
            ArrayList<View> scrapHeapForType = getScrapHeapForType(i);
            if (this.mMaxScrap.get(i) <= scrapHeapForType.size()) {
                return;
            }
            scrapHeapForType.add(view);
        }

        private ArrayList<View> getScrapHeapForType(int i) {
            ArrayList<View> arrayList = this.mScrap.get(i);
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
}
