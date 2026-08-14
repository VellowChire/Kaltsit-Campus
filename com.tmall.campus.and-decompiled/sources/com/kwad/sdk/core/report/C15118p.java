package com.kwad.sdk.core.report;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C15118p extends C15105c {

    /* JADX INFO: renamed from: Pj */
    public static int f59633Pj = 1;
    private static String aWD = "CREATE TABLE IF NOT EXISTS ksad_actions (actionId varchar(60) primary key, aLog TEXT)";

    public C15118p(@Nullable Context context, int i) {
        super(context, "ksadrep.db", i, aWD);
    }
}
