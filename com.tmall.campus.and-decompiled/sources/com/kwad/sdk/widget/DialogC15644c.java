package com.kwad.sdk.widget;

import android.app.Dialog;
import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.widget.c */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class DialogC15644c extends Dialog {
    public DialogC15644c(@NonNull Context context) {
        super(C15668m.wrapContextIfNeed(context));
        requestWindowFeature(1);
    }
}
