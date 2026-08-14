package com.taobao.android.weex_framework.event;

import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.MUSDKInstance;

/* JADX INFO: loaded from: classes6.dex */
public class UIClickHandler extends BaseEventHandler implements View.OnClickListener {
    public UIClickHandler(@NonNull MUSDKInstance mUSDKInstance, int i) {
        super(mUSDKInstance, "click", i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        fireEvent();
    }
}
