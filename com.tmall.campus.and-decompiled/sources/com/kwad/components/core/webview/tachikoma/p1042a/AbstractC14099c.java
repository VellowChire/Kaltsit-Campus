package com.kwad.components.core.webview.tachikoma.p1042a;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.core.p1107d.C14994c;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14099c implements InterfaceC14522m {
    /* JADX INFO: renamed from: b */
    public abstract void mo65164b(C14027a.a aVar);

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(@Nullable Object... objArr) {
        String str = TextNode.PADDING_TEXT;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        str = (String) obj;
                    }
                }
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                return null;
            }
        }
        C14027a.a aVar = new C14027a.a();
        aVar.parseJson(new JSONObject(str));
        mo65164b(aVar);
        return null;
    }
}
