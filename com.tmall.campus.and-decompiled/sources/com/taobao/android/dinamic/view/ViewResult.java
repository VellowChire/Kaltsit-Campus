package com.taobao.android.dinamic.view;

import android.view.View;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ViewResult {
    private ArrayList<View> bindDataList;
    private DinamicError dinamicError;
    private DinamicTemplate dinamicTemplate;
    private String module;
    private View view;

    public ViewResult(String str) {
        this.module = str;
    }

    public DinamicTemplate getDinamicTemplate() {
        return this.dinamicTemplate;
    }

    public void setDinamicTemplate(DinamicTemplate dinamicTemplate) {
        this.dinamicTemplate = dinamicTemplate;
    }

    public DinamicError getDinamicError() {
        if (this.dinamicError == null) {
            this.dinamicError = new DinamicError(this.module);
        }
        return this.dinamicError;
    }

    public boolean isRenderSuccess() {
        DinamicError dinamicError = this.dinamicError;
        return dinamicError == null || dinamicError.isEmpty();
    }

    public boolean isBindDataSuccess() {
        DinamicError dinamicError = this.dinamicError;
        return dinamicError == null || dinamicError.isEmpty();
    }

    public View getView() {
        return this.view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public ArrayList<View> getBindDataList() {
        return this.bindDataList;
    }

    public void setBindDataList(ArrayList<View> arrayList) {
        this.bindDataList = arrayList;
    }
}
