package com.taobao.android.dinamic.expressionv2;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicASTNode {
    public List<DinamicASTNode> children;
    public Object data;
    public String name;
    DinamicASTNode parent;
    public DinamicASTNodeType type;
    int value;

    public enum DinamicASTNodeType {
        DinamicASTNodeTypeNone,
        DinamicASTNodeTypeRoot,
        DinamicASTNodeTypeMethod,
        DinamicASTNodeTypeVar,
        DinamicASTNodeTypeConst,
        DinamicASTNodeTypeBranchBlock,
        DinamicASTNodeTypeSerialBlock
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public DinamicASTNodeType getType() {
        return DinamicASTNodeType.DinamicASTNodeTypeNone;
    }

    public void addChildNode(DinamicASTNode dinamicASTNode) {
        if (dinamicASTNode == null) {
            return;
        }
        if (this.children == null) {
            this.children = new LinkedList();
        }
        this.children.add(dinamicASTNode);
    }

    public void bindData(Object obj) {
        if (this.data == obj) {
            return;
        }
        this.data = obj;
        List<DinamicASTNode> list = this.children;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.children.get(i).bindData(obj);
            }
        }
    }

    public List<DinamicASTNode> getAllChildren() {
        List<DinamicASTNode> list = this.children;
        if (list != null) {
            return list;
        }
        return null;
    }

    public Object evaluate() {
        return this.name;
    }
}
