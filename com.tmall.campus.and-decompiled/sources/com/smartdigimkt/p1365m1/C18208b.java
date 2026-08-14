package com.smartdigimkt.p1365m1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.m1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18208b implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public MraidBaseWebView f67636a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f67637b = new ArrayList(Arrays.asList("open", "close", MUSEvent.ON_UNLOAD, "useCustomClose", "expand"));

    public C18208b() {
        new Handler(Looper.getMainLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
