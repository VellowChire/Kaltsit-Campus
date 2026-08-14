package com.taobao.android.dinamicx.widget.viewpager.tab.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.taobao.android.dinamic.C19660R;

/* JADX INFO: loaded from: classes6.dex */
public final class TabItem extends View {
    final int mCustomLayout;
    final Drawable mIcon;
    final CharSequence mText;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C19660R.styleable.TabItem);
        this.mText = tintTypedArrayObtainStyledAttributes.getText(C19660R.styleable.TabItem_android_text);
        this.mIcon = tintTypedArrayObtainStyledAttributes.getDrawable(C19660R.styleable.TabItem_android_icon);
        this.mCustomLayout = tintTypedArrayObtainStyledAttributes.getResourceId(C19660R.styleable.TabItem_android_layout, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }
}
