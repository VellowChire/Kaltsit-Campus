package com.taobao.android.dinamicx.widget.recycler.refresh;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout;

/* JADX INFO: loaded from: classes6.dex */
public class TBDefaultLoadMoreFooter extends TBLoadMoreFooter {
    private String[] mDefaultLoadMoreTips;
    private String[] mLoadMoreTips;
    private TextView mLoadMoreView;
    private CustomProgressBar mProgressbar;
    private TBLoadMoreFooter.LoadMoreState mState;

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public void setProgress(float f) {
    }

    public TBDefaultLoadMoreFooter(Context context) {
        super(context);
        TBLoadMoreFooter.LoadMoreState loadMoreState = TBLoadMoreFooter.LoadMoreState.NONE;
        this.mState = loadMoreState;
        this.mDefaultLoadMoreTips = new String[]{getContext().getString(C19660R.string.dx_uik_load_more), getContext().getString(C19660R.string.dx_uik_release_to_load), getContext().getString(C19660R.string.dx_uik_loading), getContext().getString(C19660R.string.dx_uik_load_more_finished)};
        this.mLoadMoreTips = new String[]{getContext().getString(C19660R.string.dx_uik_load_more), getContext().getString(C19660R.string.dx_uik_release_to_load), getContext().getString(C19660R.string.dx_uik_loading), getContext().getString(C19660R.string.dx_uik_load_more_finished)};
        float f = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        linearLayout.setGravity(1);
        int i = (int) (12.0f * f);
        linearLayout.setPadding(0, i, 0, 0);
        addView(linearLayout, layoutParams);
        CustomProgressBar customProgressBar = new CustomProgressBar(context);
        this.mProgressbar = customProgressBar;
        customProgressBar.setId(C19660R.id.uik_load_more_footer_progress);
        int i2 = (int) (f * 28.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i2);
        layoutParams2.rightMargin = i;
        this.mProgressbar.setVisibility(8);
        linearLayout.addView(this.mProgressbar, layoutParams2);
        TextView textView = new TextView(context);
        this.mLoadMoreView = textView;
        textView.setId(C19660R.id.uik_load_more_footer_text);
        this.mLoadMoreView.setText(C19660R.string.dx_uik_load_more);
        this.mLoadMoreView.setTextSize(1, 10.0f);
        this.mLoadMoreView.setGravity(16);
        this.mLoadMoreView.setTextColor(Color.parseColor("#444444"));
        linearLayout.addView(this.mLoadMoreView, new LinearLayout.LayoutParams(-2, i2));
        setBackgroundResource(C19660R.color.uik_load_more_footer_bg);
        changeToState(loadMoreState);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public void changeToState(TBLoadMoreFooter.LoadMoreState loadMoreState) {
        TBLoadMoreFooter.LoadMoreState loadMoreState2;
        if (this.mLoadMoreView == null || (loadMoreState2 = this.mState) == loadMoreState) {
            return;
        }
        TBSwipeRefreshLayout.OnPushLoadMoreListener onPushLoadMoreListener = this.mPushLoadMoreListener;
        if (onPushLoadMoreListener != null) {
            onPushLoadMoreListener.onLoadMoreStateChanged(loadMoreState2, loadMoreState);
        }
        this.mState = loadMoreState;
        int i = C199501.f71242x1b79f057[loadMoreState.ordinal()];
        if (i == 1) {
            this.mProgressbar.stopLoadingAnimation();
            this.mProgressbar.setVisibility(8);
            TextView textView = this.mLoadMoreView;
            String[] strArr = this.mLoadMoreTips;
            textView.setText(strArr == null ? this.mDefaultLoadMoreTips[3] : strArr[3]);
            return;
        }
        if (i == 2) {
            this.mProgressbar.stopLoadingAnimation();
            this.mProgressbar.setVisibility(8);
            TextView textView2 = this.mLoadMoreView;
            String[] strArr2 = this.mLoadMoreTips;
            textView2.setText(strArr2 == null ? this.mDefaultLoadMoreTips[0] : strArr2[0]);
            setVisibility(0);
            return;
        }
        if (i == 3) {
            this.mProgressbar.stopLoadingAnimation();
            this.mProgressbar.setVisibility(8);
            TextView textView3 = this.mLoadMoreView;
            String[] strArr3 = this.mLoadMoreTips;
            textView3.setText(strArr3 == null ? this.mDefaultLoadMoreTips[1] : strArr3[1]);
            setVisibility(0);
            return;
        }
        if (i != 4) {
            return;
        }
        this.mProgressbar.setVisibility(0);
        this.mProgressbar.startLoadingAnimaton();
        TextView textView4 = this.mLoadMoreView;
        String[] strArr4 = this.mLoadMoreTips;
        textView4.setText(strArr4 == null ? this.mDefaultLoadMoreTips[2] : strArr4[2]);
        setVisibility(0);
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.recycler.refresh.TBDefaultLoadMoreFooter$1 */
    public static /* synthetic */ class C199501 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$dinamicx$widget$recycler$refresh$TBLoadMoreFooter$LoadMoreState */
        static final /* synthetic */ int[] f71242x1b79f057;

        static {
            int[] iArr = new int[TBLoadMoreFooter.LoadMoreState.values().length];
            f71242x1b79f057 = iArr;
            try {
                iArr[TBLoadMoreFooter.LoadMoreState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71242x1b79f057[TBLoadMoreFooter.LoadMoreState.PUSH_TO_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71242x1b79f057[TBLoadMoreFooter.LoadMoreState.RELEASE_TO_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71242x1b79f057[TBLoadMoreFooter.LoadMoreState.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTips(String[] strArr) {
        if (strArr == null || strArr.length != 4) {
            this.mLoadMoreTips = null;
        }
        this.mLoadMoreTips = strArr;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTipColor(@ColorInt int i) {
        TextView textView = this.mLoadMoreView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public TBLoadMoreFooter.LoadMoreState getCurrentState() {
        return this.mState;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBLoadMoreFooter
    public TextView getLoadMoreTipView() {
        return this.mLoadMoreView;
    }
}
