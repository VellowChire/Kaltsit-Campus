package com.taobao.android.dinamicx.bindingx;

import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.plugin.android.INativeViewUpdater;
import com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXViewUpdateManager implements INativeViewUpdater {
    @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
    public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
        DinamicXEngine engine;
        if (DinamicXEngine.isDebug()) {
            DXLog.logdBindingXUpdate("开始更新" + str + " 属性，需要更新到的值为 " + obj + " 更新前的值为 " + getPropertyValue(str, view) + " 其对应的view为 " + view);
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
        if (nodeFromTagWidgetNodeOnView == null || nodeFromTagWidgetNodeOnView.getDXRuntimeContext() == null || (engine = nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getEngineContext().getEngine()) == null || engine.getIdxNativeViewUpdater() == null || !engine.getIdxNativeViewUpdater().update(view, str, obj, iDeviceResolutionTranslator, map)) {
            if (!TextUtils.isEmpty(str) && view != null) {
                str.hashCode();
                if (str.equals("height")) {
                    Runnable runnable = new Runnable() { // from class: com.taobao.android.dinamicx.bindingx.DXBindingXViewUpdateManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                DXWidgetNode nodeFromTagWidgetNodeOnView2 = DXUtils.getNodeFromTagWidgetNodeOnView(view);
                                if (nodeFromTagWidgetNodeOnView2 == null) {
                                    return;
                                }
                                int iIntValue = Double.valueOf("" + obj).intValue();
                                nodeFromTagWidgetNodeOnView2.setMeasuredDimension(nodeFromTagWidgetNodeOnView2.getMeasuredWidth(), iIntValue);
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                if (layoutParams == null) {
                                    return;
                                }
                                layoutParams.height = iIntValue;
                                view.setLayoutParams(layoutParams);
                            } catch (Throwable th) {
                                DXExceptionUtil.printStack(th);
                            }
                        }
                    };
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        runnable.run();
                        return;
                    } else {
                        DXRunnableManager.runOnUIThread(runnable);
                        return;
                    }
                }
                if (str.equals("width")) {
                    Runnable runnable2 = new Runnable() { // from class: com.taobao.android.dinamicx.bindingx.DXBindingXViewUpdateManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                DXWidgetNode nodeFromTagWidgetNodeOnView2 = DXUtils.getNodeFromTagWidgetNodeOnView(view);
                                if (nodeFromTagWidgetNodeOnView2 == null) {
                                    return;
                                }
                                int iIntValue = Double.valueOf("" + obj).intValue();
                                nodeFromTagWidgetNodeOnView2.setMeasuredDimension(iIntValue, nodeFromTagWidgetNodeOnView2.getMeasuredHeight());
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                if (layoutParams == null) {
                                    return;
                                }
                                layoutParams.width = iIntValue;
                                view.setLayoutParams(layoutParams);
                            } catch (Throwable th) {
                                DXExceptionUtil.printStack(th);
                            }
                        }
                    };
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        runnable2.run();
                        return;
                    } else {
                        DXRunnableManager.runOnUIThread(runnable2);
                        return;
                    }
                }
            }
            INativeViewUpdater iNativeViewUpdaterFindUpdater = NativeViewUpdateService.findUpdater(str);
            if (iNativeViewUpdaterFindUpdater != null) {
                iNativeViewUpdaterFindUpdater.update(view, str, obj, iDeviceResolutionTranslator, map);
            }
            if (DinamicXEngine.isDebug()) {
                DXLog.logdBindingXUpdate("更新完成" + str + " 属性，需要更新到的值为 " + obj + " 更新后的值为 " + getPropertyValue(str, view) + " 其对应的view为 " + view);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object getPropertyValue(String str, View view) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -1971608035:
                    b = !str.equals("transform.rotate") ? (byte) -1 : (byte) 9;
                    break;
                case -1954617072:
                    if (str.equals("transform.scaleX")) {
                        b = 6;
                        break;
                    }
                    break;
                case -1954617071:
                    if (str.equals("transform.scaleY")) {
                        b = 7;
                        break;
                    }
                    break;
                case -1744318324:
                    if (str.equals("transform.translateX")) {
                        b = 3;
                        break;
                    }
                    break;
                case -1744318323:
                    if (str.equals("transform.translateY")) {
                        b = 4;
                        break;
                    }
                    break;
                case -1725620152:
                    if (str.equals("transform.scale")) {
                        b = 8;
                        break;
                    }
                    break;
                case -1267206133:
                    if (str.equals("opacity")) {
                        b = 2;
                        break;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        b = 1;
                        break;
                    }
                    break;
                case -990306853:
                    if (str.equals("transform.rotateX")) {
                        b = 11;
                        break;
                    }
                    break;
                case -990306852:
                    if (str.equals("transform.rotateY")) {
                        b = 12;
                        break;
                    }
                    break;
                case -990306851:
                    if (str.equals("transform.rotateZ")) {
                        b = 10;
                        break;
                    }
                    break;
                case -194815668:
                    if (str.equals("transform.translate")) {
                        b = 5;
                        break;
                    }
                    break;
                case 94842723:
                    if (str.equals("color")) {
                        b = 14;
                        break;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        b = 0;
                        break;
                    }
                    break;
                case 605322756:
                    if (str.equals("background-color")) {
                        b = 13;
                        break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
        switch (b) {
            case 0:
                return "width:" + view.getLayoutParams().width;
            case 1:
                return "height: " + view.getLayoutParams().height;
            case 2:
                return "opacity: " + view.getAlpha();
            case 3:
                return "translateX :" + view.getTranslationX();
            case 4:
                return "translateY: " + view.getTranslationY();
            case 5:
                return "translateX :" + view.getTranslationX() + " translateY: " + view.getTranslationY();
            case 6:
                return "scaleX: " + view.getScaleX();
            case 7:
                return "scaleY: " + view.getScaleY();
            case 8:
                return "scaleX: " + view.getScaleX() + "scaleY: " + view.getScaleY();
            case 9:
                return "rotate :" + view.getRotation();
            case 10:
                return "rotateZ :" + view.getRotation();
            case 11:
                return "rotateX :" + view.getRotationX();
            case 12:
                return "rotateY :" + view.getRotationY();
            case 13:
                if (view.getBackground() instanceof ColorDrawable) {
                    return "background-color:  " + ((ColorDrawable) view.getBackground()).getColor();
                }
                return "targetView.getBackground() 不是ColorDrawable";
            case 14:
                if (view instanceof TextView) {
                    return "textColor:  " + ((TextView) view).getCurrentTextColor();
                }
                return "targetView 不是TextView";
            default:
                return str + " 当前属性不支持";
        }
    }
}
