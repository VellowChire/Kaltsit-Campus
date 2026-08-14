package com.taobao.android.weex_framework.p1469ui;

import com.taobao.android.weex_framework.bridge.JavascriptInvokable;
import com.taobao.android.weex_framework.bridge.MUSInvokable;
import com.taobao.android.weex_framework.p1469ui.INode;

/* JADX INFO: loaded from: classes6.dex */
public interface IMUSNodeHolder<T extends INode> extends UINodeCreator<T>, JavascriptInvokable<T> {
    MUSInvokable<T> getAttrInvoker(String str);

    MUSInvokable<T> getRefreshInvoker(String str);
}
