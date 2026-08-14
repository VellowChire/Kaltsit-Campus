package com.taobao.order.downgrade.list;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.taobao.android.nav.ComponentFilterItem;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;
import com.taobao.android.nav.NavProcessorNode;
import com.taobao.android.nav.UriFilterItem;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class OrderListNavProcessorNode extends NavProcessorNode {
    public final List<ComponentFilterItem> componentFilterItems;
    public final List<UriFilterItem> uriFilterItems;

    public OrderListNavProcessorNode(NavProcessor navProcessor) {
        super(navProcessor);
        this.uriFilterItems = new ArrayList<UriFilterItem>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1
            {
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.1
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.1.1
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
                        return str.equals("/trade/itemlist/list_bought_items.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("trade.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.2
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.2.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("taobao") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/orderlist.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("taobao.trade.order");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.3
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.3.1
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
                        return str.equals("/list.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tm.m.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.4
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.4.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("taobao");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/my_orders");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals(MUSConstants.ReturnTypes.f71281GO);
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.5
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.5.1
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
                        return str.equals("/awp/mtb/olist.htm");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.6
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.6.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("taobao") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/mlapp/olist.html");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.7
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.7.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return str == null || str.equals("https") || str.equals("taobao") || str.equals("http");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("/mlapp/olist.html");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("h5.wapa.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.8
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.1.8.1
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
                        return str.equals("/order_search_result.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("taobao.com");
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
        this.componentFilterItems = new ArrayList<ComponentFilterItem>() { // from class: com.taobao.order.downgrade.list.OrderListNavProcessorNode.2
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
