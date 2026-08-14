package com.taobao.android.dinamicx.eventchain;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChain {
    private Map<String, DXAtomicEventNode> atomicEventNodes;
    private String name;

    public DXEventChain(String str, int i) {
        this.name = str;
        this.atomicEventNodes = new HashMap(i);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void addAtomicEventNode(String str, DXAtomicEventNode dXAtomicEventNode) {
        this.atomicEventNodes.put(str, dXAtomicEventNode);
    }

    public DXAtomicEventNode getAtomicEvent(String str) {
        return this.atomicEventNodes.get(str);
    }

    public DXEventChain deepClone() {
        DXEventChain dXEventChain = new DXEventChain(this.name, this.atomicEventNodes.size());
        for (Map.Entry<String, DXAtomicEventNode> entry : this.atomicEventNodes.entrySet()) {
            dXEventChain.addAtomicEventNode(entry.getKey(), entry.getValue().deepClone());
        }
        return dXEventChain;
    }
}
