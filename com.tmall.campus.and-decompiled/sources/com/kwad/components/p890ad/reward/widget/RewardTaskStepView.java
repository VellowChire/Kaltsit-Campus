package com.kwad.components.p890ad.reward.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.p890ad.reward.p950l.InterfaceC13335c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.widget.DividerView;
import com.kwad.sdk.wrapper.C15668m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RewardTaskStepView extends LinearLayout {

    /* JADX INFO: renamed from: FK */
    private List<InterfaceC13335c> f57757FK;

    /* JADX INFO: renamed from: tS */
    private String f57758tS;

    public RewardTaskStepView(Context context) {
        super(context);
        this.f57757FK = new ArrayList();
        m62194lK();
    }

    public RewardTaskStepView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57757FK = new ArrayList();
        m62194lK();
    }

    public RewardTaskStepView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57757FK = new ArrayList();
        m62194lK();
    }

    @RequiresApi(api = 21)
    public RewardTaskStepView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f57757FK = new ArrayList();
        m62194lK();
    }

    /* JADX INFO: renamed from: lK */
    private void m62194lK() {
        setOrientation(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m62196a(List<InterfaceC13335c> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f57758tS = str;
        this.f57757FK.clear();
        this.f57757FK.addAll(list);
        m62195lL();
    }

    /* JADX INFO: renamed from: lL */
    private void m62195lL() {
        int size = this.f57757FK.size();
        int i = 0;
        while (i < size) {
            InterfaceC13335c interfaceC13335c = this.f57757FK.get(i);
            int i2 = i + 1;
            m62190a(i2, interfaceC13335c.mo61239la(), interfaceC13335c.mo61240lb(), interfaceC13335c.isCompleted());
            if (i < size - 1) {
                m62193af(this.f57757FK.get(i2).isCompleted());
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62190a(int i, String str, String str2, boolean z) {
        int i2;
        if (z) {
            i2 = C14385R.layout.ksad_reward_task_step_item_checked;
        } else {
            i2 = C14385R.layout.ksad_reward_task_step_item_unchecked;
        }
        ViewGroup viewGroup = (ViewGroup) C15668m.m71590a(getContext(), i2, this, false);
        if (z) {
            m62192a(viewGroup, str);
        } else {
            m62191a(viewGroup, i, str2);
        }
        addView(viewGroup);
    }

    /* JADX INFO: renamed from: af */
    private void m62193af(boolean z) {
        DividerView dividerView = (DividerView) C15668m.m71590a(getContext(), C14385R.layout.ksad_reward_task_dialog_dash, this, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_apk_info_card_step_icon_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_apk_info_card_step_divider_height);
        dividerView.setDividerColor(getResources().getColor(z ? C14385R.color.ksad_reward_main_color : C14385R.color.ksad_reward_undone_color));
        addView(dividerView, dimensionPixelSize, dimensionPixelSize2);
    }

    /* JADX INFO: renamed from: a */
    private static void m62192a(ViewGroup viewGroup, String str) {
        ((TextView) viewGroup.findViewById(C14385R.id.ksad_reward_task_step_item_text)).setText(str);
    }

    /* JADX INFO: renamed from: a */
    private void m62191a(ViewGroup viewGroup, int i, String str) {
        ((TextView) viewGroup.findViewById(C14385R.id.ksad_reward_task_step_item_text)).setText(String.format(str, this.f57758tS));
        ((TextView) viewGroup.findViewById(C14385R.id.ksad_reward_task_step_item_icon_text)).setText(String.valueOf(i));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}
