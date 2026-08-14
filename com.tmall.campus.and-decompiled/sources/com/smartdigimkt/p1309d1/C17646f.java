package com.smartdigimkt.p1309d1;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: renamed from: com.smartdigimkt.d1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17646f implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65445a;

    public C17646f(DialogC17649i dialogC17649i) {
        this.f65445a = dialogC17649i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        DialogC17649i dialogC17649i = this.f65445a;
        if (TextUtils.isEmpty(dialogC17649i.f65465r) && TextUtils.isEmpty(dialogC17649i.f65453f.getText().toString())) {
            dialogC17649i.f65455h.setEnabled(false);
        } else {
            dialogC17649i.f65455h.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
