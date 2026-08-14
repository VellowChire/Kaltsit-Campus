package com.taobao.android.dinamicx.widget.recycler.manager.operator;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerJsOperator extends DXRecyclerOperatorBase {
    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean appendItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean deleteItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean insertItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean insertItemsByOffset(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean updateCurrent(DXRecyclerLayout dXRecyclerLayout, JSONObject jSONObject, boolean z, FalcoSpan falcoSpan) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean updateCurrent(DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, Object obj, boolean z) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean updateItems(DXRecyclerLayout dXRecyclerLayout, JSONObject jSONObject) {
        return false;
    }

    public void insertItemsByRef(DXRecyclerLayout dXRecyclerLayout, JSONArray jSONArray) {
        if (jSONArray != null || jSONArray.size() > 0) {
            Object obj = jSONArray.get(0);
            DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
            if (obj == null || dataSourceManager == null || dataSourceManager.isItemsNull()) {
                return;
            }
            int realCount = dataSourceManager.getRealCount();
            if (jSONArray.size() > 1) {
                try {
                    Integer integer = jSONArray.getInteger(1);
                    if (integer != null) {
                        if (integer.intValue() > dataSourceManager.getRealCount()) {
                            integer = Integer.valueOf(dataSourceManager.getRealCount());
                        } else if (integer.intValue() < 0) {
                            integer = 0;
                        }
                        realCount = integer.intValue();
                    }
                } catch (Exception unused) {
                }
            }
            if (jSONArray.size() > 2) {
                try {
                    jSONArray.getBooleanValue(2);
                } catch (Exception unused2) {
                }
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (realCount < 0 || realCount > dataSourceManager.getRealCount()) {
                    return;
                }
                if (getDataSource(dXRecyclerLayout) != null && realCount >= 0 && realCount <= getDataSource(dXRecyclerLayout).size()) {
                    getDataSource(dXRecyclerLayout).add(realCount, jSONObject);
                }
                dataSourceManager.addItem(realCount, generateItemWithData(dXRecyclerLayout, jSONObject, getOriginWidgetNodes(dXRecyclerLayout), realCount, null));
                refresh(dXRecyclerLayout);
                return;
            }
            if (!(obj instanceof JSONArray) || realCount < 0 || realCount > dataSourceManager.getRealCount()) {
                return;
            }
            if (getDataSource(dXRecyclerLayout) != null && realCount >= 0 && realCount <= getDataSource(dXRecyclerLayout).size()) {
                getDataSource(dXRecyclerLayout).addAll(realCount, (JSONArray) obj);
            }
            ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(dXRecyclerLayout, getDataSource(dXRecyclerLayout), getOriginWidgetNodes(dXRecyclerLayout), realCount, realCount + ((JSONArray) obj).size(), null);
            if (arrayListGenerateWidgetNodeByData == null || arrayListGenerateWidgetNodeByData.isEmpty()) {
                return;
            }
            dataSourceManager.addAllItem(realCount, arrayListGenerateWidgetNodeByData);
            refresh(dXRecyclerLayout);
        }
    }

    public void updateItemsByRef(DXRecyclerLayout dXRecyclerLayout, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.size() <= 1) {
            return;
        }
        Object obj = jSONArray.get(0);
        if (obj == null) {
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            int iIntValue = -1;
            try {
                Integer integer = jSONArray.getInteger(1);
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
            } catch (Exception unused) {
            }
            updateItemWithData(dXRecyclerLayout, jSONObject, RLRefreshOption.getRLRefreshOptionFromParams(null), iIntValue, null);
        } else if (obj instanceof JSONArray) {
            Object obj2 = jSONArray.get(2);
            if (obj2 instanceof JSONArray) {
                for (int i = 0; i < ((JSONArray) obj2).size(); i++) {
                    try {
                        updateItemWithData(dXRecyclerLayout, ((JSONArray) obj).getJSONObject(i), RLRefreshOption.getRLRefreshOptionFromParams(null), ((JSONArray) obj2).getInteger(i).intValue(), null);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        refresh(dXRecyclerLayout);
    }

    public void appendItemsByRef(DXRecyclerLayout dXRecyclerLayout, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.size() <= 0) {
            return;
        }
        int size = 0;
        Object obj = jSONArray.get(0);
        if (obj instanceof JSONArray) {
            if (getDataSource(dXRecyclerLayout) != null) {
                size = getDataSource(dXRecyclerLayout).size();
                getDataSource(dXRecyclerLayout).addAll((JSONArray) obj);
            }
            ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(dXRecyclerLayout, getDataSource(dXRecyclerLayout), getOriginWidgetNodes(dXRecyclerLayout), size, getDataSource(dXRecyclerLayout).size(), null);
            DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
            if (arrayListGenerateWidgetNodeByData == null || arrayListGenerateWidgetNodeByData.isEmpty() || dataSourceManager == null || dataSourceManager.isItemsNull()) {
                return;
            }
            dataSourceManager.addAllItem(size, arrayListGenerateWidgetNodeByData);
            refresh(dXRecyclerLayout);
        }
    }

    public void removeItemsByRef(DXRecyclerLayout dXRecyclerLayout, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.size() < 1) {
            return;
        }
        boolean z = false;
        Object obj = jSONArray.get(0);
        if (obj == null) {
            return;
        }
        if (obj instanceof JSONArray) {
            for (Object obj2 : (JSONArray) obj) {
                if (obj2 != null && (obj2 instanceof Integer) && removeItemByIndex(dXRecyclerLayout, ((Integer) obj2).intValue())) {
                    z = true;
                }
            }
            if (!z) {
                return;
            }
        } else if (!(obj instanceof Integer) || !removeItemByIndex(dXRecyclerLayout, ((Integer) obj).intValue())) {
            return;
        }
        refresh(dXRecyclerLayout);
    }

    private boolean removeItemByIndex(DXRecyclerLayout dXRecyclerLayout, int i) {
        if (getDataSource(dXRecyclerLayout) != null && i >= 0 && i < getDataSource(dXRecyclerLayout).size()) {
            getDataSource(dXRecyclerLayout).remove(i);
        }
        DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
        if (dataSourceManager == null || dataSourceManager.isItemsNull() || i < 0 || i >= dataSourceManager.getRealCount()) {
            return false;
        }
        dataSourceManager.removeItem(i);
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public ArrayList<DXWidgetNode> generateWidgetNodeByData(DXRecyclerLayout dXRecyclerLayout, List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        return super.generateWidgetNodeByData(dXRecyclerLayout, list, list2, i, i2, falcoSpan);
    }
}
