package com.taobao.android.dinamicx.elder;

import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.IDXElderTextSizeStrategy;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXElderTextSizeStrategy implements IDXElderTextSizeStrategy {
    @Override // com.taobao.android.dinamicx.IDXElderTextSizeStrategy
    public float convertTextSize(float f) {
        return px2oldPx((int) f);
    }

    private static int px2oldPx(int i) {
        float fPx2dip = DXScreenTool.px2dip(DinamicXEngine.getApplicationContext(), i);
        if (fPx2dip < 12.0f) {
            return DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 15.0f);
        }
        if (fPx2dip < 15.0f) {
            return DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 18.0f);
        }
        if (fPx2dip < 18.0f) {
            return DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 21.0f);
        }
        if (fPx2dip < 21.0f) {
            return DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 24.0f);
        }
        return DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 30.0f);
    }
}
