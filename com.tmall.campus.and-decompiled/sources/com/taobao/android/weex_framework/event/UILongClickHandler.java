package com.taobao.android.weex_framework.event;

import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.MUSDKInstance;

/* JADX INFO: loaded from: classes6.dex */
public class UILongClickHandler extends BaseEventHandler implements View.OnLongClickListener {
    public UILongClickHandler(@NonNull MUSDKInstance mUSDKInstance, int i) {
        super(mUSDKInstance, MUSEvent.ON_LONG_CLICK_LOWER, i);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        fireEvent();
        return true;
    }
}
