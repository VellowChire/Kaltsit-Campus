package com.taobao.android.dinamic.expressionv2;

import android.util.LruCache;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.dinamic.DinamicEventHandler;
import com.taobao.android.dinamic.expressionv2.DinamicASTNode;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DinamicProperty;
import com.taobao.android.dinamic.view.DinamicError;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ExpressionProcessor implements DinamicProcessor {
    private static LruCache<String, DinamicASTNode> expressionTreeCache = new LruCache<>(32);
    private DinamicParams dinamicParams;
    private String expression;
    private String viewIdentify;

    public String getExpression() {
        return this.expression;
    }

    public void setExpression(String str) {
        this.expression = str;
    }

    public ExpressionProcessor(String str, DinamicParams dinamicParams) {
        this.expression = str;
        this.dinamicParams = dinamicParams;
    }

    public ExpressionProcessor(String str, String str2, DinamicParams dinamicParams) {
        this.expression = str;
        this.viewIdentify = str2;
        this.dinamicParams = dinamicParams;
    }

    @Override // com.taobao.android.dinamic.expressionv2.DinamicProcessor
    public Object process() {
        return process(this.expression, this.viewIdentify, this.dinamicParams);
    }

    public static Object process(String str, String str2, DinamicParams dinamicParams) {
        DinamicASTNode dinamicASTNode = DinamicConstant.ISCACHE ? expressionTreeCache.get(str) : null;
        if (dinamicASTNode == null) {
            Pair<List, List> pair = new DinamicTokenizer().tokensWithExpr(str);
            if (pair != null) {
                DinamicASTBuilder dinamicASTBuilder = new DinamicASTBuilder();
                dinamicASTBuilder.setDinamicParams(dinamicParams);
                DinamicASTNode withTokens = dinamicASTBuilder.parseWithTokens(pair);
                if (withTokens != null) {
                    if (DinamicConstant.ISCACHE) {
                        expressionTreeCache.put(str, withTokens);
                    }
                    Object objComputeValue = computeValue(withTokens, str, dinamicParams);
                    if (objComputeValue != null) {
                        return objComputeValue;
                    }
                } else {
                    DinamicLog.print("build AST Tree error!");
                }
            } else {
                DinamicLog.print("token error!");
            }
        } else {
            dinamicASTNode.bindData(dinamicParams);
            Object objComputeValue2 = computeValue(dinamicASTNode, str, dinamicParams);
            if (objComputeValue2 != null && objComputeValue2 != DinamicConstant.f71216NL) {
                return objComputeValue2;
            }
        }
        return null;
    }

    @Nullable
    private static Object computeValue(DinamicASTNode dinamicASTNode, String str, DinamicParams dinamicParams) {
        return dinamicASTNode.evaluate();
    }

    public static void handleEvent(View view, String str, DinamicParams dinamicParams) {
        DinamicASTNode dinamicASTNode = DinamicConstant.ISCACHE ? expressionTreeCache.get(str) : null;
        if (dinamicASTNode == null) {
            Pair<List, List> pair = new DinamicTokenizer().tokensWithExpr(str);
            if (pair != null) {
                DinamicASTBuilder dinamicASTBuilder = new DinamicASTBuilder();
                dinamicASTBuilder.setDinamicParams(dinamicParams);
                DinamicASTNode withTokens = dinamicASTBuilder.parseWithTokens(pair);
                if (withTokens != null) {
                    if (DinamicConstant.ISCACHE) {
                        expressionTreeCache.put(str, withTokens);
                    }
                    handleEvent_(view, withTokens);
                    return;
                }
                return;
            }
            return;
        }
        dinamicASTNode.bindData(dinamicParams);
        handleEvent_(view, dinamicASTNode);
    }

    private static void handleEvent_(View view, DinamicASTNode dinamicASTNode) {
        if (dinamicASTNode != null) {
            DinamicASTNode.DinamicASTNodeType dinamicASTNodeType = dinamicASTNode.type;
            if (dinamicASTNodeType == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeMethod) {
                try {
                    ((DinamicMethodNode) dinamicASTNode).handleEvent(view);
                } catch (ClassCastException unused) {
                    DinamicLog.m78465e(Dinamic.TAG, "root node class cast error!");
                }
            } else if (dinamicASTNodeType == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeSerialBlock) {
                int size = dinamicASTNode.children.size();
                for (int i = 0; i < size; i++) {
                    DinamicASTNode dinamicASTNode2 = dinamicASTNode.children.get(i);
                    if (dinamicASTNode2.type == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeMethod) {
                        try {
                            ((DinamicMethodNode) dinamicASTNode2).handleEvent(view);
                        } catch (ClassCastException unused2) {
                            DinamicLog.m78465e(Dinamic.TAG, "child node class cast error!");
                            return;
                        }
                    }
                }
            }
        }
    }

    public static DinamicASTNode[] getEventArray(View view, String str, DinamicParams dinamicParams) {
        DinamicASTNode dinamicASTNode = DinamicConstant.ISCACHE ? expressionTreeCache.get(str) : null;
        if (dinamicASTNode == null) {
            Pair<List, List> pair = new DinamicTokenizer().tokensWithExpr(str);
            if (pair != null) {
                DinamicASTBuilder dinamicASTBuilder = new DinamicASTBuilder();
                dinamicASTBuilder.setDinamicParams(dinamicParams);
                DinamicASTNode withTokens = dinamicASTBuilder.parseWithTokens(pair);
                if (withTokens != null) {
                    if (DinamicConstant.ISCACHE) {
                        expressionTreeCache.put(str, withTokens);
                    }
                    return getEventArray_(view, withTokens);
                }
            }
            return null;
        }
        dinamicASTNode.bindData(dinamicParams);
        return getEventArray_(view, dinamicASTNode);
    }

    private static DinamicASTNode[] getEventArray_(View view, DinamicASTNode dinamicASTNode) {
        int size;
        if (dinamicASTNode == null) {
            return null;
        }
        DinamicASTNode.DinamicASTNodeType dinamicASTNodeType = dinamicASTNode.type;
        if (dinamicASTNodeType == DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeMethod) {
            try {
                ((DinamicMethodNode) dinamicASTNode).evaluateMidlle();
                return new DinamicASTNode[]{dinamicASTNode};
            } catch (ClassCastException unused) {
                DinamicLog.m78465e(Dinamic.TAG, "root node class cast error!");
                return null;
            }
        }
        if (dinamicASTNodeType != DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeSerialBlock || (size = dinamicASTNode.children.size()) <= 0) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            DinamicASTNode dinamicASTNode2 = dinamicASTNode.children.get(i);
            if (dinamicASTNode2 instanceof DinamicMethodNode) {
                ((DinamicMethodNode) dinamicASTNode2).evaluateMidlle();
            }
        }
        return (DinamicASTNode[]) dinamicASTNode.children.toArray(new DinamicASTNode[size]);
    }

    public static void handlePreEvent(View view, String str, DinamicParams dinamicParams, DinamicProperty dinamicProperty) {
        try {
            DinamicASTNode[] eventArray = getEventArray(view, str, dinamicParams);
            if (eventArray == null || eventArray.length <= 0) {
                return;
            }
            for (int i = 0; i < eventArray.length; i++) {
                DinamicEventHandler eventHandler = Dinamic.getEventHandler(eventArray[i].name);
                if (eventHandler != null) {
                    DinamicASTNode dinamicASTNode = eventArray[i];
                    if (dinamicASTNode instanceof DinamicMethodNode) {
                        eventHandler.prepareBindEvent(view, ((DinamicMethodNode) dinamicASTNode).getMiddle(), dinamicParams.getOriginalData());
                    }
                }
            }
        } catch (Throwable unused) {
            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_EVENT_HANDLER_EXCEPTION, dinamicProperty.viewIdentify);
        }
    }
}
