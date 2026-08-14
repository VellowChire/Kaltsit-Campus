package com.alibaba.android.ultron.vfw.popupwindow;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.vfw.R$id;
import com.alibaba.android.ultron.vfw.R$layout;
import com.alibaba.android.ultron.vfw.adapter.RecyclerViewAdapter;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.android.ultron.vfw.viewholder.ViewHolderProviderManager;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PopupWindowManager {
    public static float DEFAULT_HEIGHT_RATIO = 0.6f;
    public RecyclerViewAdapter mAdapter;
    public AlphaAnimation mAlphaAnimationIn;
    public AlphaAnimation mAlphaAnimationOut;
    public View mBgdView;
    public ImageView mCloseView;
    public boolean mConfirmed = false;
    public FrameLayout mContentView;
    public DataSource mDataSource;
    public LinearLayout mFooterView;
    public LinearLayout mHeaderView;
    public OnCancelListener mOnCancelListener;
    public PopupRecyclerViewLayoutManager mPopupRecyclerViewLayoutManager;
    public PopupWindow mPopupWindow;
    public RelativeLayout mRealView;
    public RecyclerView mRecyclerView;
    public TranslateAnimation mTranslateAnimationIn;
    public TranslateAnimation mTranslateAnimationOut;
    public ViewEngine mViewEngine;

    public interface OnBottomListener {
    }

    public interface OnCancelListener {
        void onCancel();
    }

    public void setOnBottomListener(OnBottomListener onBottomListener) {
    }

    public static /* synthetic */ OnBottomListener access$1400(PopupWindowManager popupWindowManager) {
        popupWindowManager.getClass();
        return null;
    }

    public PopupWindowManager(ViewEngine viewEngine) {
        this.mViewEngine = viewEngine;
        initViews();
        bindKeyListeners();
        initAnimation();
    }

    public void setDataSource(DataSource dataSource) {
        this.mDataSource = dataSource;
    }

    public final void initViews() {
        this.mContentView = new FrameLayout(this.mViewEngine.getContext());
        View view = new View(this.mViewEngine.getContext());
        this.mBgdView = view;
        view.setBackgroundColor(Color.parseColor("#7F000000"));
        this.mContentView.addView(this.mBgdView);
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this.mViewEngine.getContext()).inflate(R$layout.ultron_popop_window, (ViewGroup) this.mContentView, false);
        this.mRealView = relativeLayout;
        relativeLayout.setClickable(true);
        this.mHeaderView = (LinearLayout) this.mRealView.findViewById(R$id.ultron_popup_header_view);
        this.mRecyclerView = (RecyclerView) this.mRealView.findViewById(R$id.ultron_popup_recycler_view);
        this.mFooterView = (LinearLayout) this.mRealView.findViewById(R$id.ultron_popup_footer_view);
        this.mCloseView = (ImageView) this.mRealView.findViewById(R$id.ultron_popup_close_button);
        this.mContentView.addView(this.mRealView, new FrameLayout.LayoutParams(-1, (int) (ViewUtil.getScreenHeight(this.mViewEngine.getContext()) * DEFAULT_HEIGHT_RATIO), 80));
        this.mContentView.setFocusable(true);
        this.mContentView.setFocusableInTouchMode(true);
        this.mAdapter = new RecyclerViewAdapter(this.mViewEngine);
        PopupRecyclerViewLayoutManager popupRecyclerViewLayoutManager = new PopupRecyclerViewLayoutManager(this.mViewEngine.getContext());
        this.mPopupRecyclerViewLayoutManager = popupRecyclerViewLayoutManager;
        popupRecyclerViewLayoutManager.setOrientation(1);
        this.mRecyclerView.setLayoutManager(this.mPopupRecyclerViewLayoutManager);
        this.mRecyclerView.setAdapter(this.mAdapter);
    }

    public final void initAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.mAlphaAnimationIn = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.mAlphaAnimationOut = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
        this.mAlphaAnimationOut.setAnimationListener(new Animation.AnimationListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                PopupWindowManager.this.mPopupWindow.dismiss();
            }
        });
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        this.mTranslateAnimationIn = translateAnimation;
        translateAnimation.setDuration(200L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        this.mTranslateAnimationOut = translateAnimation2;
        translateAnimation2.setDuration(200L);
    }

    public final void bindKeyListeners() {
        this.mBgdView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PopupWindowManager.this.mBgdView.setEnabled(false);
                PopupWindowManager.this.dismiss(false);
            }
        });
        this.mContentView.setOnKeyListener(new View.OnKeyListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.3
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i == 4 && PopupWindowManager.this.mPopupWindow.isShowing() && !PopupWindowManager.this.mAlphaAnimationOut.hasStarted()) {
                    PopupWindowManager.this.dismiss(false);
                }
                return false;
            }
        });
    }

    public void show(WindowConfig windowConfig) {
        if (this.mPopupWindow == null) {
            PopupWindow popupWindow = new PopupWindow(this.mViewEngine.getContext());
            this.mPopupWindow = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            this.mPopupWindow.setWidth(-1);
            this.mPopupWindow.setHeight(-1);
            this.mPopupWindow.setSoftInputMode(16);
            this.mPopupWindow.setOutsideTouchable(true);
            this.mPopupWindow.setFocusable(true);
        }
        if (windowConfig != null) {
            if (windowConfig.bgColor < 0) {
                this.mBgdView.setBackgroundColor(windowConfig.bgColor);
            }
            if (windowConfig.windowHeight > 0.0f && windowConfig.windowHeight != DEFAULT_HEIGHT_RATIO) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRealView.getLayoutParams();
                layoutParams.height = (int) (ViewUtil.getScreenHeight(this.mViewEngine.getContext()) * windowConfig.windowHeight);
                this.mRealView.setLayoutParams(layoutParams);
            }
            if (windowConfig.closeDrawable != null) {
                this.mCloseView.setVisibility(0);
                this.mCloseView.setContentDescription("关闭");
                this.mCloseView.setImageDrawable(windowConfig.closeDrawable);
                this.mCloseView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        PopupWindowManager.this.dismiss(false);
                    }
                });
            } else {
                this.mCloseView.setVisibility(8);
            }
            if (windowConfig.bodyBgColor < 0) {
                this.mRecyclerView.setBackgroundColor(windowConfig.bodyBgColor);
            }
            if (windowConfig.windowColor < 0) {
                this.mRealView.setBackgroundDrawable(ViewUtil.getGradientDrawable(windowConfig.windowColor, windowConfig.topCornersRadius, windowConfig.bottomCornersRadius));
            }
            if (windowConfig.marginBottom != 0) {
                dealMarginBottom(150);
            }
        }
        this.mBgdView.setEnabled(true);
        this.mPopupWindow.setContentView(this.mContentView);
        this.mPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.5
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (PopupWindowManager.this.mOnCancelListener == null || PopupWindowManager.this.mConfirmed) {
                    return;
                }
                PopupWindowManager.this.mOnCancelListener.onCancel();
            }
        });
        rebuildHeader();
        rebuildBody();
        rebuildFooter();
        this.mBgdView.startAnimation(this.mAlphaAnimationIn);
        this.mRealView.startAnimation(this.mTranslateAnimationIn);
        this.mPopupWindow.showAtLocation(this.mContentView, windowConfig.gravity, 0, 0);
    }

    public final void dealMarginBottom(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ViewUtil.getScreenHeight(this.mViewEngine.getContext()), 80);
        layoutParams.setMargins(0, 0, 0, i);
        this.mBgdView.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) (ViewUtil.getScreenHeight(this.mViewEngine.getContext()) * DEFAULT_HEIGHT_RATIO), 80);
        layoutParams2.setMargins(0, 0, 0, i);
        this.mRealView.setLayoutParams(layoutParams2);
        View view = new View(this.mViewEngine.getContext());
        view.setBackgroundColor(Color.parseColor("#00000000"));
        this.mContentView.addView(view, new FrameLayout.LayoutParams(-1, i, 80));
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                PopupWindowManager.access$1400(PopupWindowManager.this);
                throw null;
            }
        });
    }

    public void dismiss(boolean z) {
        this.mConfirmed = z;
        this.mBgdView.startAnimation(this.mAlphaAnimationOut);
        this.mRealView.startAnimation(this.mTranslateAnimationOut);
    }

    public final void rebuildHeader() {
        LinearLayout linearLayout = this.mHeaderView;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                this.mHeaderView.removeAllViews();
            }
            ViewHolderProviderManager viewHolderProviderManager = (ViewHolderProviderManager) this.mViewEngine.getService(ViewHolderProviderManager.class);
            List<IDMComponent> headerList = this.mDataSource.getHeaderList();
            if (headerList == null || headerList.size() <= 0) {
                return;
            }
            for (IDMComponent iDMComponent : headerList) {
                RecyclerViewHolder recyclerViewHolderCreateViewHolder = viewHolderProviderManager.createViewHolder(this.mHeaderView, viewHolderProviderManager.getItemViewType(iDMComponent));
                View view = recyclerViewHolderCreateViewHolder.itemView;
                if (view != null) {
                    this.mHeaderView.addView(view);
                }
                viewHolderProviderManager.bindData(recyclerViewHolderCreateViewHolder, iDMComponent);
            }
        }
    }

    public final void rebuildBody() {
        List<IDMComponent> bodyList = this.mDataSource.getBodyList();
        if (bodyList != null && bodyList.size() <= 1) {
            this.mPopupRecyclerViewLayoutManager.setScrollEnabled(false);
        } else {
            this.mPopupRecyclerViewLayoutManager.setScrollEnabled(true);
        }
        this.mAdapter.setData(bodyList);
        this.mAdapter.notifyDataSetChanged();
    }

    public void refreshBody() {
        this.mAdapter.notifyDataSetChanged();
    }

    public final void rebuildFooter() {
        LinearLayout linearLayout = this.mFooterView;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                this.mFooterView.removeAllViews();
            }
            List<IDMComponent> footerList = this.mDataSource.getFooterList();
            ViewHolderProviderManager viewHolderProviderManager = (ViewHolderProviderManager) this.mViewEngine.getService(ViewHolderProviderManager.class);
            if (footerList == null || footerList.size() <= 0) {
                return;
            }
            for (IDMComponent iDMComponent : footerList) {
                RecyclerViewHolder recyclerViewHolderCreateViewHolder = viewHolderProviderManager.createViewHolder(this.mFooterView, viewHolderProviderManager.getItemViewType(iDMComponent));
                View view = recyclerViewHolderCreateViewHolder.itemView;
                if (view != null) {
                    this.mFooterView.addView(view);
                }
                viewHolderProviderManager.bindData(recyclerViewHolderCreateViewHolder, iDMComponent);
            }
        }
    }

    public void setOnCancelListener(OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
    }

    public boolean isShowing() {
        PopupWindow popupWindow = this.mPopupWindow;
        return popupWindow != null && popupWindow.isShowing();
    }

    public static class WindowConfig {
        public float bottomCornersRadius;
        public Drawable closeDrawable;
        public int gravity;
        public int marginBottom;
        public float topCornersRadius;
        public float windowHeight;
        public int bgColor = 0;
        public int windowColor = 0;
        public int bodyBgColor = 0;

        public void setWindowHeight(float f) {
            this.windowHeight = f;
        }

        public void setWindowBackgroundColor(@ColorInt int i) {
            this.windowColor = i;
        }

        public void setWindowCornerRadius(float f, float f2) {
            this.topCornersRadius = f;
            this.bottomCornersRadius = f2;
        }

        public void setShowLocation(int i) {
            this.gravity = i;
        }

        public void setCloseImage(Drawable drawable) {
            this.closeDrawable = drawable;
        }
    }
}
