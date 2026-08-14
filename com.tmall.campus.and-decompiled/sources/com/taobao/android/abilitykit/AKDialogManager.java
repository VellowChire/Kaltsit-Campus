package com.taobao.android.abilitykit;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class AKDialogManager {
    private WeakReference<Dialog> weakReference;
    private IWidgetService widgetService = null;

    public void saveDialog(Dialog dialog) {
        this.weakReference = new WeakReference<>(dialog);
    }

    public Dialog getDialog() {
        WeakReference<Dialog> weakReference = this.weakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void showLoading(String str, Context context) {
        View viewInflate = View.inflate(context, C19606R.layout.ability_kit_loading, null);
        if (!TextUtils.isEmpty(str)) {
            ((TextView) viewInflate.findViewById(C19606R.id.mega_loading_text)).setText(str);
        }
        showLoadingWithView(viewInflate, context);
    }

    public void showLoading(@NonNull final JSONObject jSONObject, final Context context) {
        IWidgetService iWidgetServiceCreateWidgetService = AKAbilityGlobalCenter.createWidgetService();
        this.widgetService = iWidgetServiceCreateWidgetService;
        if (iWidgetServiceCreateWidgetService == null || OrangeUtil.degradeLoading()) {
            showLoading(jSONObject.getString("message"), context);
        } else {
            this.widgetService.createWidget(DXRecyclerLayout.LOAD_MORE_LOADING_STRING, jSONObject, context, new IWidgetCallback() { // from class: com.taobao.android.abilitykit.AKDialogManager.1
                @Override // com.taobao.android.abilitykit.IWidgetCallback
                public void onEvent(String str) {
                }

                @Override // com.taobao.android.abilitykit.IWidgetCallback
                public void onCreateView(@NotNull View view) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    if (view.getLayoutParams() != null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getLayoutParams());
                        layoutParams.gravity = 17;
                        view.setLayoutParams(layoutParams);
                    } else {
                        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    frameLayout.addView(view);
                    AKDialogManager.this.showLoadingWithView(frameLayout, context);
                }

                @Override // com.taobao.android.abilitykit.IWidgetCallback
                public void onFailed(String str) {
                    View viewInflate = View.inflate(context, C19606R.layout.ability_kit_loading, null);
                    String string = jSONObject.getString("message");
                    if (!TextUtils.isEmpty(string)) {
                        ((TextView) viewInflate.findViewById(C19606R.id.mega_loading_text)).setText(string);
                    }
                    AKDialogManager.this.showLoadingWithView(viewInflate, context);
                }
            });
        }
    }

    public void showLoadingWithView(@NotNull View view, @NotNull Context context) {
        try {
            boolean zLoadingCancelable = OrangeUtil.loadingCancelable();
            final Dialog dialog = new Dialog(context, C19606R.style.Dialog_Status_Container);
            dialog.setContentView(view);
            Window window = dialog.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
            if (!zLoadingCancelable) {
                hideLoading();
                dialog.setCancelable(false);
            }
            int screenHeight = getScreenHeight(context);
            int statusBarHeight = Utils.getStatusBarHeight(context);
            int i = screenHeight - statusBarHeight;
            if (screenHeight > 0 && statusBarHeight > 0 && i > 0) {
                dialog.getWindow().setLayout(-1, i);
            }
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.taobao.android.abilitykit.AKDialogManager.2
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            });
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.taobao.android.abilitykit.AKDialogManager.3
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    Dialog dialog2;
                    if (AKDialogManager.this.widgetService == null || OrangeUtil.degradeLoading() || (dialog2 = dialog) == null) {
                        return;
                    }
                    try {
                        Context context2 = dialog2.getContext();
                        if (context2 instanceof ContextThemeWrapper) {
                            AKDialogManager.this.widgetService.release(((ContextThemeWrapper) context2).getBaseContext());
                        } else {
                            AKDialogManager.this.widgetService.release(context2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            dialog.show();
            saveDialog(dialog);
        } catch (Throwable th) {
            LoggingUtils.INSTANCE.logE("AbilityKit", "showLoading error = " + th);
        }
    }

    public static int getScreenHeight(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public void hideLoading() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("AbilityKit", "hideLoading error = " + th);
            }
        }
    }
}
