package com.taobao.update.dialog;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.tao.update.common.R$anim;
import com.taobao.tao.update.common.R$id;
import com.taobao.tao.update.common.R$layout;
import com.taobao.update.framework.UpdateRuntime;

/* JADX INFO: loaded from: classes7.dex */
public class Dialog extends android.app.Dialog {
    public View backView;
    public ButtonFlat buttonAccept;
    public String buttonAcceptText;
    public ButtonFlat buttonCancel;
    public String buttonCancelText;
    public boolean clickBackViewToExit;
    public Context context;
    public View mCustomContentView;
    public String message;
    public TextView messageTextView;
    public View.OnClickListener onAcceptButtonClickListener;
    public View.OnClickListener onCancelButtonClickListener;
    public String title;
    public TextView titleTextView;
    public View view;

    public Dialog(Context context, String str, String str2, boolean z) {
        super(context, R.style.Theme.Translucent);
        this.context = context;
        this.message = str2;
        this.title = str;
        this.clickBackViewToExit = z;
    }

    public void addCancelButton(String str, View.OnClickListener onClickListener) {
        this.buttonCancelText = str;
        this.onCancelButtonClickListener = onClickListener;
    }

    public void addAcceptButton(String str, View.OnClickListener onClickListener) {
        this.buttonAcceptText = str;
        this.onAcceptButtonClickListener = onClickListener;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        this.mCustomContentView = view;
    }

    public View getContentView() {
        return this.mCustomContentView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        super.setContentView(LayoutInflater.from(UpdateRuntime.getContext()).inflate(R$layout.update_dialog, (ViewGroup) null));
        this.view = (RelativeLayout) findViewById(R$id.update_contentDialog);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.update_dialog_rootView);
        this.backView = frameLayout;
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.taobao.update.dialog.Dialog.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= Dialog.this.view.getLeft() && motionEvent.getX() <= Dialog.this.view.getRight() && motionEvent.getY() <= Dialog.this.view.getBottom() && motionEvent.getY() >= Dialog.this.view.getTop()) {
                    return false;
                }
                Dialog dialog = Dialog.this;
                if (!dialog.clickBackViewToExit) {
                    return false;
                }
                View.OnClickListener onClickListener = dialog.onCancelButtonClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(dialog.buttonCancel);
                }
                Dialog.this.dismiss();
                return false;
            }
        });
        this.titleTextView = (TextView) findViewById(R$id.update_title);
        setTitle(this.title);
        if (this.mCustomContentView != null) {
            ((FrameLayout) findViewById(R$id.update_dialog_content)).addView(this.mCustomContentView);
            findViewById(R$id.message_scrollView).setVisibility(8);
        } else {
            this.messageTextView = (TextView) findViewById(R$id.update_message);
            setMessage(this.message);
        }
        if (this.buttonCancelText != null) {
            ButtonFlat buttonFlat = (ButtonFlat) findViewById(R$id.update_button_cancel);
            this.buttonCancel = buttonFlat;
            buttonFlat.setVisibility(0);
            this.buttonCancel.setText(this.buttonCancelText);
            this.buttonCancel.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.update.dialog.Dialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Dialog.this.dismiss();
                    View.OnClickListener onClickListener = Dialog.this.onCancelButtonClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
        }
        if (this.buttonAcceptText != null) {
            ButtonFlat buttonFlat2 = (ButtonFlat) findViewById(R$id.update_button_accept);
            this.buttonAccept = buttonFlat2;
            buttonFlat2.setVisibility(0);
            this.buttonAccept.setText(this.buttonAcceptText);
            this.buttonAccept.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.update.dialog.Dialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!Dialog.this.buttonAcceptText.equals("立即安装")) {
                        Dialog.this.dismiss();
                    }
                    View.OnClickListener onClickListener = Dialog.this.onAcceptButtonClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Log.e("UIConfirmImpl", "dialog show");
        super.show();
        this.view.startAnimation(AnimationUtils.loadAnimation(this.context.getApplicationContext(), R$anim.dialog_main_show_amination));
        this.backView.startAnimation(AnimationUtils.loadAnimation(this.context.getApplicationContext(), R$anim.dialog_root_show_amin));
    }

    public void setMessage(String str) {
        this.message = str;
        this.messageTextView.setText(str);
    }

    public void setTitle(String str) {
        this.title = str;
        if (str == null) {
            this.titleTextView.setVisibility(8);
        } else {
            this.titleTextView.setVisibility(0);
            this.titleTextView.setText(str);
        }
    }

    public void setOnAcceptButtonClickListener(View.OnClickListener onClickListener) {
        this.onAcceptButtonClickListener = onClickListener;
        ButtonFlat buttonFlat = this.buttonAccept;
        if (buttonFlat != null) {
            buttonFlat.setOnClickListener(onClickListener);
        }
    }

    public void setOnCancelButtonClickListener(View.OnClickListener onClickListener) {
        this.onCancelButtonClickListener = onClickListener;
        ButtonFlat buttonFlat = this.buttonCancel;
        if (buttonFlat != null) {
            buttonFlat.setOnClickListener(onClickListener);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.context.getApplicationContext(), R$anim.dialog_main_hide_amination);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.taobao.update.dialog.Dialog.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Dialog.this.view.post(new Runnable() { // from class: com.taobao.update.dialog.Dialog.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Dialog.super.dismiss();
                    }
                });
            }
        });
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.context.getApplicationContext(), R$anim.dialog_root_hide_amin);
        this.view.startAnimation(animationLoadAnimation);
        this.backView.startAnimation(animationLoadAnimation2);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        View.OnClickListener onClickListener = this.onCancelButtonClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }
}
