package com.kwad.sdk.crash.online.monitor.block.p1145a;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.report.C15105c;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15295a extends C15105c {
    private static String aWD = "CREATE TABLE IF NOT EXISTS ksad_block_actions (actionId varchar(60) primary key, aLog TEXT)";

    public C15295a(@Nullable Context context, int i) {
        super(context, "ksadBlock.db", i, aWD);
    }
}
