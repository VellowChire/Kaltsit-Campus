package android.taobao.windvane.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.taobao.windvane.localization.WVLocalizationHelper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class PopupWindowController {
    public int cancelIndex;
    public boolean hideFromItemClick;
    public AtomicBoolean isShow;
    public Animation mAnimation;
    public Context mContext;
    public PopupWindow mPopupWindow;
    public View mView;
    public LinearLayout popupLayout;
    public FrameLayout popupViewGroup;

    public final void fixPopupWindow(PopupWindow popupWindow) {
    }

    public PopupWindowController(Context context, View view, String[] strArr, View.OnClickListener onClickListener) {
        this(context, view, null, strArr, onClickListener);
    }

    public PopupWindowController(Context context, View view, String str, String[] strArr, View.OnClickListener onClickListener) {
        this.isShow = new AtomicBoolean(false);
        this.cancelIndex = 4;
        this.mContext = context;
        this.mView = view;
        initButtons(str, strArr, onClickListener);
        initPopupWindow();
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        this.mAnimation = translateAnimation;
        translateAnimation.setDuration(250L);
    }

    public void show() {
        if (this.isShow.compareAndSet(false, true)) {
            try {
                this.mPopupWindow.showAtLocation(this.mView, 81, 0, 0);
                this.popupLayout.startAnimation(this.mAnimation);
                this.mPopupWindow.update();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void hide() {
        if (this.isShow.get()) {
            if (!this.mPopupWindow.isShowing()) {
                this.isShow.compareAndSet(true, false);
            }
            this.mPopupWindow.dismiss();
        }
    }

    public void hide(boolean z) {
        this.hideFromItemClick = z;
        hide();
    }

    public final void initPopupWindow() {
        PopupWindow popupWindow = new PopupWindow(this.mContext);
        this.mPopupWindow = popupWindow;
        popupWindow.setContentView(this.popupViewGroup);
        this.mPopupWindow.setWidth(-1);
        this.mPopupWindow.setHeight(-1);
        this.mPopupWindow.setFocusable(true);
        this.mPopupWindow.setOutsideTouchable(true);
        this.mPopupWindow.setBackgroundDrawable(new ColorDrawable(2130706432));
        fixPopupWindow(this.mPopupWindow);
        this.mPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: android.taobao.windvane.view.PopupWindowController.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (PopupWindowController.this.isShow.compareAndSet(true, false)) {
                    PopupWindowController popupWindowController = PopupWindowController.this;
                    if (!popupWindowController.hideFromItemClick) {
                        View childAt = popupWindowController.popupLayout.getChildAt(PopupWindowController.this.cancelIndex);
                        if (childAt != null) {
                            childAt.performClick();
                        }
                        PopupWindowController.this.mPopupWindow.dismiss();
                        return;
                    }
                    popupWindowController.hideFromItemClick = false;
                }
            }
        });
    }

    public final void initButtons(String str, String[] strArr, View.OnClickListener onClickListener) {
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        this.popupViewGroup = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        this.popupLayout = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.popupLayout.setLayoutParams(layoutParams);
        this.popupLayout.setBackgroundColor(-7829368);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            Button button = new Button(this.mContext);
            button.setText(str);
            button.setBackgroundColor(-657931);
            button.setTextColor(-7829368);
            button.setLayoutParams(layoutParams2);
            this.popupLayout.addView(button);
            TextView textView = new TextView(this.mContext);
            textView.setHeight(4);
            this.popupLayout.addView(textView);
        }
        if (strArr != null) {
            for (String str2 : strArr) {
                Button button2 = new Button(this.mContext);
                button2.setText(str2);
                button2.setTag(str2);
                button2.setBackgroundColor(-657931);
                button2.setTextColor(-16777216);
                button2.setLayoutParams(layoutParams2);
                button2.setOnClickListener(onClickListener);
                this.popupLayout.addView(button2);
                TextView textView2 = new TextView(this.mContext);
                textView2.setHeight(2);
                this.popupLayout.addView(textView2);
            }
        }
        final Button button3 = new Button(this.mContext);
        button3.setText(WVLocalizationHelper.getLocalizedString("取消"));
        button3.setBackgroundColor(-657931);
        button3.setTextColor(-7829368);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = 4;
        button3.setLayoutParams(layoutParams3);
        this.popupLayout.addView(button3);
        this.popupViewGroup.addView(this.popupLayout);
        button3.setOnClickListener(onClickListener);
        this.popupViewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: android.taobao.windvane.view.PopupWindowController.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int top2 = PopupWindowController.this.popupLayout.getTop();
                int y = (int) motionEvent.getY();
                if (motionEvent.getAction() == 1 && y < top2) {
                    button3.performClick();
                }
                return true;
            }
        });
    }
}
