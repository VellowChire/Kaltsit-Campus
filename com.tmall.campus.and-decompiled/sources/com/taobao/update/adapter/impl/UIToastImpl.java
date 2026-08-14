package com.taobao.update.adapter.impl;

import android.widget.Toast;
import com.taobao.update.adapter.UIToast;
import com.taobao.update.framework.UpdateRuntime;

/* JADX INFO: loaded from: classes7.dex */
public class UIToastImpl implements UIToast {
    @Override // com.taobao.update.adapter.UIToast
    public void toast(String str) {
        Toast.makeText(UpdateRuntime.getContext(), str, 1).show();
    }
}
