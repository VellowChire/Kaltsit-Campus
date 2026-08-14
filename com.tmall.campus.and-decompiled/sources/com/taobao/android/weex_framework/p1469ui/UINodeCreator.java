package com.taobao.android.weex_framework.p1469ui;

import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSProps;
import com.taobao.android.weex_framework.p1469ui.INode;

/* JADX INFO: loaded from: classes6.dex */
public interface UINodeCreator<T extends INode> {
    T create(MUSDKInstance mUSDKInstance, int i, @Nullable MUSProps mUSProps, @Nullable MUSProps mUSProps2);
}
