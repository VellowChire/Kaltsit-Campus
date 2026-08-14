package com.taobao.android.dinamicx.widget.recycler.manager.datasource;

import androidx.annotation.NonNull;
import androidx.collection.LruCache;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataSourceLruManager implements IDXDataSourceManager {
    private List<Long> cacheKeys;
    private List<Object> dataSource;
    private DXRecyclerLruCache dxRecyclerLruCache;
    private LruKeepPredicate lruKeepPredicate;
    private final int maxSize;
    private final AtomicLong nextCacheKey = new AtomicLong(0);

    public interface LruKeepPredicate {
        boolean shouldKeepWidget(Long l, DXWidgetNode dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addItem(DXWidgetNode dXWidgetNode) {
    }

    public DXDataSourceLruManager(int i) {
        this.maxSize = i;
    }

    public List<DXWidgetNode> getItemWidgetNodes() {
        if (this.dxRecyclerLruCache == null) {
            return null;
        }
        return new ArrayList(this.dxRecyclerLruCache.snapshot().values());
    }

    public void setItemWidgetNodes(List<DXWidgetNode> list) {
        if (list == null) {
            return;
        }
        int iMax = Math.max(this.maxSize, list.size());
        this.cacheKeys = new ArrayList();
        this.dxRecyclerLruCache = new DXRecyclerLruCache(iMax, onCreateLruKeepPredicate());
        for (int i = 0; i < list.size(); i++) {
            Long lGenerateItemCacheKey = generateItemCacheKey(i, list.get(i));
            this.cacheKeys.add(lGenerateItemCacheKey);
            this.dxRecyclerLruCache.putCache(lGenerateItemCacheKey, list.get(i));
        }
    }

    public List<Object> getDataSource() {
        return this.dataSource;
    }

    public void setDataSource(List<Object> list) {
        this.dataSource = list;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public DXWidgetNode getItem(int i) {
        Long l;
        if (this.dxRecyclerLruCache != null && i >= 0 && i < this.cacheKeys.size() && (l = this.cacheKeys.get(i)) != null) {
            return this.dxRecyclerLruCache.get(l);
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addItem(int i, DXWidgetNode dXWidgetNode) {
        if (this.dxRecyclerLruCache == null || this.cacheKeys == null) {
            return;
        }
        Long lGenerateItemCacheKey = generateItemCacheKey(i, dXWidgetNode);
        if (i < 0 || i > this.cacheKeys.size()) {
            DXRemoteLog.remoteLoge("DXRecyclerLayout(LRU) appendItem indexOutOfBounds: " + i + " size: " + this.cacheKeys.size());
            return;
        }
        this.cacheKeys.add(i, lGenerateItemCacheKey);
        this.dxRecyclerLruCache.putCache(lGenerateItemCacheKey, dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean addWidgetNodeOnly(int i, DXWidgetNode dXWidgetNode) {
        List<Long> list;
        Long l;
        if (this.dxRecyclerLruCache == null || (list = this.cacheKeys) == null || i < 0 || i >= list.size() || (l = this.cacheKeys.get(i)) == null) {
            return false;
        }
        this.dxRecyclerLruCache.putCache(l, dXWidgetNode);
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void addAllItem(int i, Collection<DXWidgetNode> collection) {
        if (collection == null || collection.isEmpty() || this.dxRecyclerLruCache == null || this.cacheKeys == null) {
            return;
        }
        int i2 = 0;
        for (DXWidgetNode dXWidgetNode : collection) {
            int i3 = i + i2;
            Long lGenerateItemCacheKey = generateItemCacheKey(i3, dXWidgetNode);
            if (i3 < 0 || i3 > this.cacheKeys.size()) {
                return;
            }
            this.cacheKeys.add(i3, lGenerateItemCacheKey);
            this.dxRecyclerLruCache.putCache(lGenerateItemCacheKey, dXWidgetNode);
            i2++;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int indexOfItem(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null || this.dataSource == null || dXWidgetNode.getDXRuntimeContext().getSubData() == null) {
            return -1;
        }
        return this.dataSource.indexOf(dXWidgetNode.getDXRuntimeContext().getSubData());
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public DXWidgetNode removeItem(int i) {
        if (this.dxRecyclerLruCache == null) {
            return null;
        }
        List<Long> list = this.cacheKeys;
        Long lRemove = (list == null || i < 0 || i >= list.size()) ? null : this.cacheKeys.remove(i);
        if (lRemove != null) {
            return this.dxRecyclerLruCache.remove(lRemove);
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean isItemsEmpty() {
        DXRecyclerLruCache dXRecyclerLruCache = this.dxRecyclerLruCache;
        return dXRecyclerLruCache == null || dXRecyclerLruCache.size() <= 0;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public boolean isItemsNull() {
        return this.dxRecyclerLruCache == null;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int getItemSize() {
        DXRecyclerLruCache dXRecyclerLruCache = this.dxRecyclerLruCache;
        if (dXRecyclerLruCache == null) {
            return 0;
        }
        return dXRecyclerLruCache.size();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public int getRealCount() {
        List<Object> list = this.dataSource;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.dataSource.size();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.IDXDataSourceManager
    public void setItem(int i, DXWidgetNode dXWidgetNode) {
        if (this.dxRecyclerLruCache == null) {
            return;
        }
        List<Long> list = this.cacheKeys;
        Long l = (list == null || i < 0 || i >= list.size()) ? null : this.cacheKeys.get(i);
        if (l == null) {
            return;
        }
        this.dxRecyclerLruCache.remove(l);
        Long lGenerateItemCacheKey = generateItemCacheKey(i, dXWidgetNode);
        this.cacheKeys.set(i, lGenerateItemCacheKey);
        this.dxRecyclerLruCache.putCache(lGenerateItemCacheKey, dXWidgetNode);
    }

    public void clearWidgetsCache() {
        DXRecyclerLruCache dXRecyclerLruCache = this.dxRecyclerLruCache;
        if (dXRecyclerLruCache == null || dXRecyclerLruCache.size() == 0) {
            return;
        }
        for (Map.Entry<Long, DXWidgetNode> entry : this.dxRecyclerLruCache.snapshot().entrySet()) {
            if ((entry.getValue() instanceof DXTemplateWidgetNode) && !((DXTemplateWidgetNode) entry.getValue()).isKeepInRecyclerLru()) {
                this.dxRecyclerLruCache.remove(entry.getKey());
            }
        }
    }

    public Long generateItemCacheKey(int i, @NonNull DXWidgetNode dXWidgetNode) {
        return Long.valueOf(this.nextCacheKey.getAndIncrement());
    }

    public LruKeepPredicate onCreateLruKeepPredicate() {
        if (this.lruKeepPredicate == null) {
            this.lruKeepPredicate = new LruKeepPredicate() { // from class: com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceLruManager.1
                @Override // com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceLruManager.LruKeepPredicate
                public boolean shouldKeepWidget(Long l, DXWidgetNode dXWidgetNode) {
                    return (dXWidgetNode instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNode).isKeepInRecyclerLru();
                }
            };
        }
        return this.lruKeepPredicate;
    }

    public static class DXRecyclerLruCache extends LruCache<Long, DXWidgetNode> {
        protected final LruKeepPredicate lruKeepPredicate;
        protected final Map<Long, DXWidgetNode> waitKeepWidgets;

        public DXRecyclerLruCache(int i, LruKeepPredicate lruKeepPredicate) {
            super(i);
            this.waitKeepWidgets = new HashMap();
            this.lruKeepPredicate = lruKeepPredicate;
        }

        public DXWidgetNode putCache(Long l, DXWidgetNode dXWidgetNode) {
            DXWidgetNode dXWidgetNodePut = put(l, dXWidgetNode);
            if (!this.waitKeepWidgets.isEmpty()) {
                resize(maxSize() + this.waitKeepWidgets.size());
                for (Map.Entry<Long, DXWidgetNode> entry : this.waitKeepWidgets.entrySet()) {
                    put(entry.getKey(), entry.getValue());
                }
                this.waitKeepWidgets.clear();
            }
            return dXWidgetNodePut;
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, Long l, DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2) {
            if (z) {
                keepWidget(l, dXWidgetNode);
            }
        }

        public void keepWidget(Long l, DXWidgetNode dXWidgetNode) {
            LruKeepPredicate lruKeepPredicate;
            Long key;
            if (dXWidgetNode == null || (lruKeepPredicate = this.lruKeepPredicate) == null || !lruKeepPredicate.shouldKeepWidget(l, dXWidgetNode)) {
                return;
            }
            Iterator<Map.Entry<Long, DXWidgetNode>> it = snapshot().entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    key = null;
                    break;
                }
                Map.Entry<Long, DXWidgetNode> next = it.next();
                key = next.getKey();
                if (!this.lruKeepPredicate.shouldKeepWidget(key, next.getValue())) {
                    break;
                }
            }
            if (key != null) {
                remove(key);
                put(l, dXWidgetNode);
            } else {
                this.waitKeepWidgets.put(l, dXWidgetNode);
            }
        }
    }
}
