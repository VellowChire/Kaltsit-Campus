package com.smartdigimkt.p1405s4;

import android.util.Log;
import com.smartdigimkt.p1412t4.InterfaceC18970a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.smartdigimkt.s4.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18885m implements InterfaceC18970a {
    @Override // com.smartdigimkt.p1412t4.InterfaceC18970a
    /* JADX INFO: renamed from: a */
    public final void mo77674a(String str, String str2) {
        Log.i("FastKV", str + TextNode.PADDING_TEXT + str2);
    }

    @Override // com.smartdigimkt.p1412t4.InterfaceC18970a
    /* JADX INFO: renamed from: b */
    public final void mo77675b(String str, Exception exc) {
        Log.e("FastKV", str, exc);
    }

    @Override // com.smartdigimkt.p1412t4.InterfaceC18970a
    /* JADX INFO: renamed from: a */
    public final void mo77673a(String str, Exception exc) {
        Log.w("FastKV", str, exc);
    }
}
