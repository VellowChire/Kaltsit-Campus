package com.taobao.android.weex_framework.p1469ui;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Keep;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSProps;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSInvokable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface INode {
    void bindNodeHolder(IMUSNodeHolder iMUSNodeHolder);

    View getAttachedView();

    int getBottom();

    Rect getGlobalVisibleRect();

    MUSDKInstance getInstance();

    MUSInvokable getInvoker(MUSValue mUSValue);

    int getLeft();

    float getOpacity();

    int getRight();

    int getTop();

    void setInstance(MUSDKInstance mUSDKInstance);

    void setOpacity(float f);

    void updateAttrs(MUSProps mUSProps);

    void updateStyles(MUSProps mUSProps);
}
