package com.tmall.wireless.membershop.core;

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

/* JADX INFO: loaded from: classes7.dex */
public class PerfectDeliveryNavProcessorNode extends NavProcessorNode {
    public final List<ComponentFilterItem> componentFilterItems;
    public final List<UriFilterItem> uriFilterItems;

    public PerfectDeliveryNavProcessorNode(NavProcessor navProcessor) {
        super(navProcessor);
        this.uriFilterItems = new ArrayList<UriFilterItem>() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.1
            {
                add(new UriFilterItem() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.1.1
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.1.1.1
                        {
                            add("locType");
                        }
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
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
                add(new UriFilterItem() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.1.2
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.1.2.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("http") || str.equals("https");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return str == null || str.equals("/m/searchbar.htm") || str.equals("/m/search.htm") || str.equals("/search_product.htm") || str.equals("/m/supermarket.htm") || str.equals("/search.htm") || str.equals("/m/chaoshi.htm") || str.equals("/chaoshi.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("list.tmall.com") || str.equals("s.m.tmall.com");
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
        this.componentFilterItems = new ArrayList<ComponentFilterItem>() { // from class: com.tmall.wireless.membershop.core.PerfectDeliveryNavProcessorNode.2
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
