package com.kwad.components.p890ad.reward.p946i;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.C15550ae;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.i.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13298a implements InterfaceC13286n {

    @Nullable
    private Context mContext;

    public C13298a(Context context) {
        this.mContext = context;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13286n
    /* JADX INFO: renamed from: ip */
    public final boolean mo61000ip() {
        Context context = this.mContext;
        if (context == null) {
            return true;
        }
        C15550ae.m70830c(this.mContext, context.getResources().getString(C14385R.string.ksad_reward_playable_load_error_toast), 0L);
        return true;
    }
}
