package com.taobao.android.dinamic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.view.CompatibleView;
import com.taobao.android.dinamic.view.DinamicError;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicInflater extends LayoutInflater {
    private DinamicParams dinamicParams;

    public DinamicInflater(Context context) {
        super(context);
    }

    public DinamicInflater(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
    }

    public static DinamicInflater from(Context context, DinamicParams dinamicParams) {
        DinamicInflater dinamicInflater = new DinamicInflater(LayoutInflater.from(context), context);
        dinamicInflater.setDinamicParams(dinamicParams);
        return dinamicInflater;
    }

    @Override // android.view.LayoutInflater
    public View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
        if (Dinamic.getViewConstructor(str) != null) {
            try {
                return DinamicViewCreator.createView(str, getContext(), attributeSet, this.dinamicParams);
            } catch (Throwable th) {
                this.dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_EXCEPTION, str);
                DinamicLog.m78464e("DinamicInflater", th, "onCreateView failed");
                return buildCompatibleView(DinamicError.ERROR_CODE_VIEW_EXCEPTION, str);
            }
        }
        this.dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, str);
        return buildCompatibleView(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, str);
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return LayoutInflater.from(context);
    }

    @Deprecated
    public View inflateView(int i, ViewGroup viewGroup, boolean z) {
        View viewInflate = super.inflate(i, (ViewGroup) null);
        DAttrUtils.handleRootViewLayoutParams(viewInflate, viewGroup);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return viewInflate;
    }

    public void setDinamicParams(DinamicParams dinamicParams) {
        this.dinamicParams = dinamicParams;
    }

    private CompatibleView buildCompatibleView(String str, String str2) {
        return new CompatibleView(getContext(), str2 + str);
    }
}
