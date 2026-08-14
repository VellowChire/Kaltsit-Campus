package com.taobao.android.dinamic.expressionv2;

import android.util.Pair;
import com.taobao.android.dinamic.expressionv2.DinamicASTNode;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicASTBuilder {
    private DinamicParams dinamicParams;

    public DinamicParams getDinamicParams() {
        return this.dinamicParams;
    }

    public void setDinamicParams(DinamicParams dinamicParams) {
        this.dinamicParams = dinamicParams;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0116, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DinamicASTNode parseWithTokens(Pair pair) {
        DinamicASTNode dinamicConstNode;
        if (pair == null) {
            return null;
        }
        List list = (List) pair.first;
        List list2 = (List) pair.second;
        int size = list.size();
        if (size < 1) {
            return null;
        }
        Stack stack = new Stack();
        DinamicASTNode dinamicMethodNode = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            if (iIntValue == 2) {
                i++;
                if (dinamicMethodNode != null) {
                    DinamicLog.print("TokenizerStateMethodName:" + dinamicMethodNode.type);
                    stack.push(dinamicMethodNode);
                }
                dinamicMethodNode = new DinamicMethodNode();
                dinamicMethodNode.name = (String) list2.get(i3);
            } else if (iIntValue == 7) {
                dinamicConstNode = new DinamicConstNode();
                dinamicConstNode.name = (String) list2.get(i3);
                if (dinamicMethodNode != null) {
                    dinamicMethodNode.addChildNode(dinamicConstNode);
                } else {
                    dinamicMethodNode = dinamicConstNode;
                }
            } else if (iIntValue == 4) {
                DinamicVarNode dinamicVarNode = new DinamicVarNode();
                dinamicVarNode.name = (String) list2.get(i3);
                dinamicMethodNode.addChildNode(dinamicVarNode);
            } else if (iIntValue == 5) {
                i--;
                if (!stack.empty()) {
                    dinamicConstNode = (DinamicASTNode) stack.peek();
                    stack.pop();
                    dinamicConstNode.addChildNode(dinamicMethodNode);
                    dinamicMethodNode = dinamicConstNode;
                }
            } else {
                switch (iIntValue) {
                    case 9:
                        if (i == 0 && dinamicMethodNode.type != DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeSerialBlock) {
                            dinamicConstNode = new DinamicSerialBlockNode();
                            dinamicConstNode.addChildNode(dinamicMethodNode);
                        } else {
                            if (dinamicMethodNode.type == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeBranchBlock) {
                                return null;
                            }
                        }
                        break;
                    case 10:
                        if (i != 0 && i2 == 0) {
                            DinamicLog.print("in method inner, ; and () is match!");
                            return null;
                        }
                        DinamicASTNode.DinamicASTNodeType dinamicASTNodeType = dinamicMethodNode.type;
                        if (dinamicASTNodeType == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeBranchBlock) {
                            continue;
                        } else if (dinamicASTNodeType == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeSerialBlock) {
                            List<DinamicASTNode> list3 = dinamicMethodNode.children;
                            if (list3 == null) {
                                return null;
                            }
                            DinamicASTNode dinamicASTNodeRemove = dinamicMethodNode.children.remove(list3.size() - 1);
                            DinamicBranchBlockNode dinamicBranchBlockNode = new DinamicBranchBlockNode();
                            dinamicBranchBlockNode.addChildNode(dinamicASTNodeRemove);
                            dinamicMethodNode.addChildNode(dinamicBranchBlockNode);
                        } else {
                            dinamicConstNode = new DinamicBranchBlockNode();
                            dinamicConstNode.addChildNode(dinamicMethodNode);
                        }
                        break;
                        break;
                    case 11:
                        i2++;
                        if (dinamicMethodNode != null) {
                            stack.push(dinamicMethodNode);
                        }
                        dinamicMethodNode = new DinamicBranchBlockNode();
                        continue;
                    case 12:
                        i2--;
                        if (!stack.empty()) {
                            dinamicConstNode = (DinamicASTNode) stack.peek();
                            stack.pop();
                            dinamicConstNode.addChildNode(dinamicMethodNode);
                        }
                        break;
                }
                dinamicMethodNode = dinamicConstNode;
            }
        }
        if (i != 0) {
            DinamicLog.print("method balance error!");
        }
        if (i2 != 0) {
            DinamicLog.print("branch balance error!");
        }
        if (dinamicMethodNode != null) {
            dinamicMethodNode.bindData(this.dinamicParams);
        }
        return dinamicMethodNode;
    }
}
