package com.kwad.components.p890ad.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class KsAppTagsView extends LinearLayout {

    /* JADX INFO: renamed from: Oj */
    private int f58425Oj;

    public KsAppTagsView(Context context) {
        super(context);
        this.f58425Oj = 3;
    }

    public KsAppTagsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58425Oj = 3;
    }

    public KsAppTagsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f58425Oj = 3;
    }

    @RequiresApi(api = 21)
    public KsAppTagsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f58425Oj = 3;
    }

    public void setMaxCount(int i) {
        this.f58425Oj = i;
    }

    public void setAppTags(List<String> list) {
        m62937a(list, C14385R.layout.ksad_reward_apk_info_card_tag_item);
    }

    /* JADX INFO: renamed from: a */
    public final void m62937a(List<String> list, @LayoutRes int i) {
        if (list == null) {
            return;
        }
        int i2 = 0;
        for (String str : list) {
            i2++;
            if (i2 > this.f58425Oj) {
                return;
            } else {
                m62936a(this, str, i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m62936a(LinearLayout linearLayout, String str, @LayoutRes int i) {
        TextView textView = (TextView) C15668m.m71590a(linearLayout.getContext(), i, linearLayout, false);
        textView.setText(str);
        linearLayout.addView(textView);
    }
}
