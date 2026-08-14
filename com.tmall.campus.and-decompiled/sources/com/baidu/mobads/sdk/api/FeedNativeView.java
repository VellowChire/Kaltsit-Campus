package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.internal.C5715av;
import com.baidu.mobads.sdk.internal.C5742bu;
import com.baidu.mobads.sdk.internal.C5823z;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FeedNativeView extends RelativeLayout {
    private View mAdView;
    private Context mContext;
    private ClassLoader mLoader;

    public FeedNativeView(Context context) {
        super(context);
        init(context);
    }

    public FeedNativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public FeedNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public void setAdData(XAdNativeResponse xAdNativeResponse) {
        View view = this.mAdView;
        if (view != null) {
            C5715av.m18056a(C5823z.f21887f, view, this.mLoader, "setAdResponse", new Class[]{Object.class}, xAdNativeResponse);
        }
    }

    public void changeViewLayoutParams(Object obj) {
        View view = this.mAdView;
        if (view != null) {
            C5715av.m18056a(C5823z.f21887f, view, this.mLoader, "changeLayoutParams", new Class[]{Object.class}, obj);
        }
    }

    private void init(Context context) {
        this.mContext = context;
        Object[] objArr = {context};
        ClassLoader classLoaderM18281a = C5742bu.m18281a(context);
        this.mLoader = classLoaderM18281a;
        View view = (View) C5715av.m18055a(C5823z.f21887f, classLoaderM18281a, (Class<?>[]) new Class[]{Context.class}, objArr);
        this.mAdView = view;
        if (view != null) {
            addView(view, new RelativeLayout.LayoutParams(-2, -2));
        }
    }

    public int getAdContainerWidth() {
        View view = this.mAdView;
        if (view != null) {
            Object objM18056a = C5715av.m18056a(C5823z.f21887f, view, this.mLoader, "getAdContainerWidth", new Class[0], new Object[0]);
            if (objM18056a instanceof Number) {
                return ((Integer) objM18056a).intValue();
            }
        }
        return 0;
    }

    public int getAdContainerHeight() {
        View view = this.mAdView;
        if (view != null) {
            Object objM18056a = C5715av.m18056a(C5823z.f21887f, view, this.mLoader, "getAdContainerHeight", new Class[0], new Object[0]);
            if (objM18056a instanceof Number) {
                return ((Integer) objM18056a).intValue();
            }
        }
        return 0;
    }

    public RelativeLayout getContainerView() {
        View view = this.mAdView;
        if (view != null) {
            return (RelativeLayout) C5715av.m18056a(C5823z.f21887f, view, this.mLoader, "getAdView", new Class[0], new Object[0]);
        }
        return null;
    }
}
