package com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseAmbienceView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC17953e f69799a;

    public BaseAmbienceView(Context context) {
        super(context);
        initView();
    }

    public abstract void initSetting(C18016a c18016a, InterfaceC17953e interfaceC17953e);

    public abstract void initView();

    public abstract void onPause();

    public abstract void onResume();

    public abstract void release();

    public BaseAmbienceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public BaseAmbienceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }
}
