package com.anythink.core.common.p186s.p187a;

import android.util.Log;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.d */
/* JADX INFO: loaded from: classes2.dex */
final class C5107d implements InterfaceC5104c {

    /* JADX INFO: renamed from: a */
    private static final String f17091a = "FastKV";

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
    /* JADX INFO: renamed from: a */
    public final void mo13698a(String str, String str2) {
        Log.i(f17091a, str + TextNode.PADDING_TEXT + str2);
    }

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
    /* JADX INFO: renamed from: a */
    public final void mo13697a(String str, Exception exc) {
        Log.w(f17091a, str, exc);
    }

    @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
    /* JADX INFO: renamed from: b */
    public final void mo13699b(String str, Exception exc) {
        Log.e(f17091a, str, exc);
    }
}
