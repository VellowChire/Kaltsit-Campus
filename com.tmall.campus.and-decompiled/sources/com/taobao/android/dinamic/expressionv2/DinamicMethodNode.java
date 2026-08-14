package com.taobao.android.dinamic.expressionv2;

import android.view.View;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamic.dinamic.DinamicEventHandler;
import com.taobao.android.dinamic.expression.parser.DinamicDataParser;
import com.taobao.android.dinamic.expression.parser.DinamicDataParserFactory;
import com.taobao.android.dinamic.expressionv2.DinamicASTNode;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicMethodNode extends DinamicASTNode {
    private List middle;

    public List getMiddle() {
        return this.middle;
    }

    public void setMiddle(List list) {
        this.middle = list;
    }

    @Override // com.taobao.android.dinamic.expressionv2.DinamicASTNode
    public DinamicASTNode.DinamicASTNodeType getType() {
        return DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeMethod;
    }

    public DinamicMethodNode() {
        this.type = DinamicASTNode.DinamicASTNodeType.DinamicASTNodeTypeMethod;
    }

    @Override // com.taobao.android.dinamic.expressionv2.DinamicASTNode
    public Object evaluate() {
        ArrayList arrayList = new ArrayList();
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            Object objEvaluate = this.children.get(i).evaluate();
            if (objEvaluate != null) {
                arrayList.add(objEvaluate);
            } else {
                arrayList.add(DinamicConstant.f71216NL);
            }
        }
        String str = this.name;
        DinamicDataParser parser = str != null ? DinamicDataParserFactory.getParser(str) : null;
        DinamicLog.print("MethodName:" + this.name);
        if (parser == null) {
            return null;
        }
        try {
            DinamicLog.print("args:" + arrayList.toString());
            return parser.evalWithArgs(arrayList, (DinamicParams) this.data);
        } catch (Throwable th) {
            DinamicLog.m78468w("DinamicExpresstion", th, "parse express failed, parser=", parser.getClass().getName());
            return null;
        }
    }

    public void handleEvent(View view) {
        DinamicLog.m78469w("DinamicExpression handleEvent", new String[0]);
        if (this.children == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(this.children.get(i).evaluate());
        }
        String str = this.name;
        DinamicEventHandler eventHandler = str != null ? Dinamic.getEventHandler(str) : null;
        if (eventHandler != null) {
            try {
                DinamicParams dinamicParams = (DinamicParams) this.data;
                eventHandler.handleEvent(view, dinamicParams.getModule(), arrayList, dinamicParams.getOriginalData(), dinamicParams.getDinamicContext(), (ArrayList) view.getTag(DinamicTagKey.VIEW_PARAMS));
            } catch (Throwable th) {
                DinamicLog.m78468w("DinamicExpression", th, "parse express failed, parser=", eventHandler.getClass().getName());
            }
        }
    }

    public void evaluateMidlle() {
        this.middle = new ArrayList();
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            this.middle.add(this.children.get(i).evaluate());
        }
    }
}
