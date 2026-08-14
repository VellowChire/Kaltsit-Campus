package com.taobao.android.detail.wrapper.nav;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.taobao.android.nav.ComponentFilterItem;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;
import com.taobao.android.nav.NavProcessorNode;
import com.taobao.android.nav.UriFilterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DetailNavProcessorNode extends NavProcessorNode {
    private final List<ComponentFilterItem> componentFilterItems;
    private final List<UriFilterItem> uriFilterItems;

    @Override // com.taobao.android.nav.NavProcessorNode
    public boolean addSchemaWhenDeficiency() {
        return true;
    }

    public DetailNavProcessorNode(NavProcessor navProcessor) {
        super(navProcessor);
        this.uriFilterItems = new ArrayList<UriFilterItem>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1
            {
                add(new UriFilterItem() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.1
                    private List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.1.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return str == null || str.equals("/awp/core/detail.htm") || str.equals("/awp/core/detail/inside.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("h5.m.taobao.com");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean queryFilter(Uri uri) {
                        if (this.queryFilters.size() == 0) {
                            return true;
                        }
                        if (uri.isOpaque()) {
                            return false;
                        }
                        Iterator<String> it = this.queryFilters.iterator();
                        while (it.hasNext()) {
                            if (uri.getQueryParameter(it.next()) != null) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
                add(new UriFilterItem() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.2
                    private List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.2.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/item.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("item.taobao.com") || str.equals("item.tmall.com");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean queryFilter(Uri uri) {
                        if (this.queryFilters.size() == 0) {
                            return true;
                        }
                        if (uri.isOpaque()) {
                            return false;
                        }
                        Iterator<String> it = this.queryFilters.iterator();
                        while (it.hasNext()) {
                            if (uri.getQueryParameter(it.next()) != null) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
                add(new UriFilterItem() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.3
                    private List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.3.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/item.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("detail.m.tmall.com") || str.equals("detail.tmall.com");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean queryFilter(Uri uri) {
                        if (this.queryFilters.size() == 0) {
                            return true;
                        }
                        if (uri.isOpaque()) {
                            return false;
                        }
                        Iterator<String> it = this.queryFilters.iterator();
                        while (it.hasNext()) {
                            if (uri.getQueryParameter(it.next()) != null) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
                add(new UriFilterItem() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.4
                    private List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.1.4.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.startsWith("/i");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("a.m.taobao.com") || str.equals("a.m.tmall.com");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean queryFilter(Uri uri) {
                        if (this.queryFilters.size() == 0) {
                            return true;
                        }
                        if (uri.isOpaque()) {
                            return false;
                        }
                        Iterator<String> it = this.queryFilters.iterator();
                        while (it.hasNext()) {
                            if (uri.getQueryParameter(it.next()) != null) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
        };
        this.componentFilterItems = new ArrayList<ComponentFilterItem>() { // from class: com.taobao.android.detail.wrapper.nav.DetailNavProcessorNode.2
        };
    }

    @Override // com.taobao.android.nav.NavProcessorNode, com.taobao.android.nav.Filter
    public boolean filter(Intent intent, NavContext navContext) {
        Uri uriCompat = getUriCompat(intent.getData());
        if (uriCompat != null && !this.uriFilterItems.isEmpty()) {
            String scheme = uriCompat.getScheme();
            String host = uriCompat.getHost();
            String path = uriCompat.getPath();
            for (UriFilterItem uriFilterItem : this.uriFilterItems) {
                if (uriFilterItem.schemeFilter(scheme) && uriFilterItem.hostFilter(host) && uriFilterItem.pathFilter(path) && uriFilterItem.queryFilter(uriCompat)) {
                    return true;
                }
            }
        }
        ComponentName component = intent.getComponent();
        if (component == null || this.componentFilterItems.isEmpty()) {
            return false;
        }
        String packageName = component.getPackageName();
        String className = component.getClassName();
        for (ComponentFilterItem componentFilterItem : this.componentFilterItems) {
            if (componentFilterItem.packageNameFilter(packageName) && componentFilterItem.classNameFilter(className)) {
                return true;
            }
        }
        return false;
    }
}
