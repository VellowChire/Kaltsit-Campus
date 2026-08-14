package com.kwad.framework.filedownloader.services;

import android.content.Intent;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14291c;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14324f {
    /* JADX INFO: renamed from: f */
    public static void m66047f(C14272c c14272c) {
        if (c14272c == null) {
            throw new IllegalArgumentException();
        }
        if (c14272c.m65717AH() != -3) {
            throw new IllegalStateException();
        }
        Intent intent = new Intent("filedownloader.intent.action.completed");
        intent.putExtra("model", c14272c);
        C14291c.m65867Dx().sendBroadcast(intent);
    }
}
