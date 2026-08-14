package com.taobao.android.dinamic.property;

import android.view.View;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamic.expressionv2.ExpressionProcessor;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.view.DinamicError;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicEventListener implements View.OnClickListener, View.OnLongClickListener {
    private DinamicParams dinamicParams;
    private String eventExp;
    private DinamicProperty property;

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        long jNanoTime = System.nanoTime();
        try {
            this.dinamicParams.setCurrentData(view.getTag(DinamicTagKey.SUBDATA));
            ExpressionProcessor.handleEvent(view, this.eventExp, this.dinamicParams);
            DinamicLog.logHandleEvent(this.dinamicParams.getModule(), this.property.viewIdentify, System.nanoTime() - jNanoTime);
            return true;
        } catch (Throwable unused) {
            this.dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_EVENT_HANDLER_EXCEPTION, this.property.viewIdentify);
            DinamicLog.logHandleEvent(this.dinamicParams.getModule(), this.property.viewIdentify, System.nanoTime() - jNanoTime);
            return true;
        }
    }

    public DinamicEventListener(DinamicParams dinamicParams, String str, DinamicProperty dinamicProperty) {
        this.dinamicParams = dinamicParams;
        this.eventExp = str;
        this.property = dinamicProperty;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jNanoTime = System.nanoTime();
        try {
            this.dinamicParams.setCurrentData(view.getTag(DinamicTagKey.SUBDATA));
            ExpressionProcessor.handleEvent(view, this.eventExp, this.dinamicParams);
            DinamicLog.logHandleEvent(this.dinamicParams.getModule(), this.property.viewIdentify, System.nanoTime() - jNanoTime);
        } catch (Throwable unused) {
            this.dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_EVENT_HANDLER_EXCEPTION, this.property.viewIdentify);
            DinamicLog.logHandleEvent(this.dinamicParams.getModule(), this.property.viewIdentify, System.nanoTime() - jNanoTime);
        }
    }
}
