package com.taobao.message.util;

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
public class MessageNavProcessorV2Node extends NavProcessorNode {
    public final List<ComponentFilterItem> componentFilterItems;
    public final List<UriFilterItem> uriFilterItems;

    public MessageNavProcessorV2Node(NavProcessor navProcessor) {
        super(navProcessor);
        this.uriFilterItems = new ArrayList<UriFilterItem>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1
            {
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.1
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.1.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return str == null || str.contains("/n/dt/chat") || str.contains("/n/im/chat") || str.contains("/n/im/group/newchat") || str.contains("/n/im/chat") || str.contains("/n/ww/newchat") || str.contains("/n/ww/chatdetail") || str.contains("/n/ww/official") || str.contains("/n/ww/inner/official") || str.contains("/n/im/openapi") || str.contains("/n/im/group/group_list");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.2
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.2.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/message_list");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("com.taobao.taobao");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.3
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.3.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return str == null || str.contains("/wx/h5chat.html") || str.contains("/ww/index.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("h5.m.taobao.com") || str.equals("wapp.m.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.4
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.4.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return str == null || str.contains("/app/tb-chatting/tbms-chat/pages/index") || str.contains("/app/tb-chatting/chat-universal-page/pages/index");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("market.m.taobao.com") || str.equals("market.wapa.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.5
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.5.1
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
                        if (str == null) {
                            return true;
                        }
                        return str.equals("openapi");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.6
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.6.1
                        {
                            add("nav_source_id");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.7
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.7.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/ww/wap_ww_my.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("im.m.taobao.com");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.8
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.8.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/categorylist");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("message");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.9
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.9.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/n/im/dynamic/profile.html");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.10
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.10.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/im/fragment/auraFragment");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.11
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.11.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/n/im/dynamic/chat.html");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.12
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.12.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/n/im/chatlayer");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.13
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.13.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/n/im/dynamic/quickchat.html");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("tb.cn");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.14
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.14.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/messagelayer");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("com.taobao.taobao");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.15
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.15.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.equals("com.taobao.message");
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
                add(new UriFilterItem() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.16
                    public List<String> queryFilters = new ArrayList<String>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.1.16.1
                    };

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean schemeFilter(String str) {
                        return true;
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean pathFilter(String str) {
                        if (str == null) {
                            return true;
                        }
                        return str.contains("/vgbot/index.htm");
                    }

                    @Override // com.taobao.android.nav.UriFilterItem
                    public boolean hostFilter(String str) {
                        return str == null || str.equals("ai.alimebot.taobao.com") || str.equals("pre-ai.alimebot.taobao.com");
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
        this.componentFilterItems = new ArrayList<ComponentFilterItem>() { // from class: com.taobao.message.util.MessageNavProcessorV2Node.2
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
