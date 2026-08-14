package com.ali.user.mobile.rpc.filter;

import com.ali.user.mobile.rpc.RpcResponse;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilterManager {
    public static final String STOP = "STOP";
    private static FilterManager instance;

    private FilterManager() {
    }

    public static FilterManager getInstance() {
        if (instance == null) {
            synchronized (FilterManager.class) {
                try {
                    if (instance == null) {
                        instance = new FilterManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void beforeRpc(List<IBeforeFilter> list) {
        String strDoBefore;
        if (list == null) {
            return;
        }
        Iterator<IBeforeFilter> it = list.iterator();
        while (it.hasNext() && (strDoBefore = it.next().doBefore()) != null && !"STOP".equals(strDoBefore)) {
        }
    }

    public void afterRpc(List<IAfterFilter> list, RpcResponse rpcResponse) {
        String strDoAfter;
        if (list == null) {
            return;
        }
        Iterator<IAfterFilter> it = list.iterator();
        while (it.hasNext() && (strDoAfter = it.next().doAfter(rpcResponse)) != null && !"STOP".equals(strDoAfter)) {
        }
    }
}
