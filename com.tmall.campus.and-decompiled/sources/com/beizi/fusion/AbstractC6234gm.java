package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.gm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6234gm {
    /* JADX INFO: renamed from: a */
    public static int m21572a(Context context, String str) {
        return m21573a(context, "id", str);
    }

    /* JADX INFO: renamed from: a */
    public static int m21573a(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str2, str, context.getPackageName());
    }
}
