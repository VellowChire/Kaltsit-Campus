package com.byazt.p653si;

import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.si.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.OPEN_LOGIN_PAGE_EXCEPTION_FROM_LOGOUT, 63})
public class C9932a {
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m47920vf(Map<String, Object> map, InterfaceC9952t interfaceC9952t, boolean z) {
        if (interfaceC9952t == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = interfaceC9952t.decrypt(key);
            }
            concurrentHashMap.put(key, interfaceC9952t.decrypt(value.toString()));
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m47919a(Map<String, Object> map, InterfaceC9952t interfaceC9952t, boolean z) {
        if (interfaceC9952t == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = interfaceC9952t.encrypt(key);
            }
            concurrentHashMap.put(key, interfaceC9952t.encrypt(value.toString()));
        }
        return concurrentHashMap;
    }
}
