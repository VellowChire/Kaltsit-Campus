package com.alipay.android.phone.mobilesdk.socketcraft.api;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BasicWebSocketContext implements WebSocketContext {
    private Map map;
    private final WebSocketContext parentContext;

    public BasicWebSocketContext() {
        this(null);
    }

    public BasicWebSocketContext(WebSocketContext webSocketContext) {
        this.map = null;
        this.parentContext = webSocketContext;
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.api.WebSocketContext
    public Object getAttribute(String str) {
        WebSocketContext webSocketContext;
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        Map map = this.map;
        Object obj = map != null ? map.get(str) : null;
        return (obj != null || (webSocketContext = this.parentContext) == null) ? obj : webSocketContext.getAttribute(str);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.api.WebSocketContext
    public void setAttribute(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        if (this.map == null) {
            this.map = new HashMap();
        }
        this.map.put(str, obj);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.api.WebSocketContext
    public Object removeAttribute(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        Map map = this.map;
        if (map != null) {
            return map.remove(str);
        }
        return null;
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.api.WebSocketContext
    public void clear() {
        Map map = this.map;
        if (map != null) {
            map.clear();
        }
        WebSocketContext webSocketContext = this.parentContext;
        if (webSocketContext != null) {
            webSocketContext.clear();
        }
    }
}
