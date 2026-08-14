package com.byazt.p465jp;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.abx.InterfaceC6959vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.jp.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8550a<T> extends InterfaceC6959vf {

    /* JADX INFO: renamed from: com.byazt.jp.a$vf */
    public enum vf {
        hideCloseBtn,
        alwayShowBackBtn,
        alwayShowMediaView,
        fixedSize,
        hideBackBtn,
        hideTopMoreBtn
    }

    /* JADX INFO: renamed from: a */
    void mo39424a();

    /* JADX INFO: renamed from: t */
    View mo39425t();

    /* JADX INFO: renamed from: vf */
    void mo39426vf();

    /* JADX INFO: renamed from: vf */
    void mo39427vf(int i);

    /* JADX INFO: renamed from: vf */
    void mo39428vf(Drawable drawable);

    /* JADX INFO: renamed from: vf */
    void mo39429vf(T t, WeakReference<Context> weakReference, boolean z);

    /* JADX INFO: renamed from: vf */
    void mo39430vf(boolean z);
}
