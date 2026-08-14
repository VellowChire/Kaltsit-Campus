package com.taobao.android.weex_ability.page;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_ability.WeexEngine;
import com.taobao.android.weex_ability.page.IMUSNavigationAdapter;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.uikit.actionbar.ITBPublicMenu;
import com.taobao.uikit.actionbar.TBPublicMenu;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMSNavigationBarModule extends MUSModule {
    private static final String KEY_INDEX = "index";
    private static final String KEY_TRANSPARENT = "transparent";
    public static final String NAME = "navigationBar";

    public AliMSNavigationBarModule(String str, MUSDKInstance mUSDKInstance) {
        super(str, mUSDKInstance);
    }

    @MUSMethod(uiThread = true)
    public void show(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError aliMSNavigationErrorShow = adapter.show(getInstance(), jSONObject);
            if (aliMSNavigationErrorShow != null) {
                mUSCallback = mUSCallback2;
            }
            mUSCallback.invoke(getResultData(aliMSNavigationErrorShow));
        }
    }

    @MUSMethod(uiThread = true)
    public void hasMenu(Boolean bool, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("show", (Object) bool);
                AliMSNavigationError aliMSNavigationErrorHasMenu = adapter.hasMenu(getInstance(), jSONObject);
                if (aliMSNavigationErrorHasMenu != null) {
                    mUSCallback = mUSCallback2;
                }
                if (mUSCallback != null) {
                    mUSCallback.invoke(getResultData(aliMSNavigationErrorHasMenu));
                }
            } catch (Throwable unused) {
                if (mUSCallback2 != null) {
                    notSupported(mUSCallback2);
                }
            }
        }
    }

    @MUSMethod(uiThread = true)
    public void hide(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError aliMSNavigationErrorHide = adapter.hide(getInstance(), jSONObject);
            if (aliMSNavigationErrorHide != null) {
                mUSCallback = mUSCallback2;
            }
            if (mUSCallback != null) {
                mUSCallback.invoke(getResultData(aliMSNavigationErrorHide));
            }
        }
    }

    @MUSMethod(uiThread = true)
    public void setTitle(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError title = adapter.setTitle(getInstance(), jSONObject);
            if (title != null) {
                mUSCallback = mUSCallback2;
            }
            if (mUSCallback != null) {
                mUSCallback.invoke(getResultData(title));
            }
        }
    }

    @MUSMethod(uiThread = true)
    public void setLeftItem(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        setMenuItem(new MSMenuItem(jSONObject, mUSCallback, mUSCallback2), true);
    }

    @MUSMethod(uiThread = true)
    public void setRightItem(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        setMenuItem(new MSMenuItem(jSONObject, mUSCallback, mUSCallback2), false);
    }

    @MUSMethod(uiThread = true)
    public void appendMenu(JSONObject jSONObject, final MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError moreItem = adapter.setMoreItem(getInstance(), jSONObject, new IMUSNavigationAdapter.OnItemClickListener() { // from class: com.taobao.android.weex_ability.page.AliMSNavigationBarModule.1
                @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter.OnItemClickListener
                public void onClick(int i) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("index", (Object) Integer.valueOf(i));
                    mUSCallback.invokeAndKeepAlive(jSONObject2);
                }
            });
            JSONObject resultData = getResultData(moreItem);
            if (moreItem == null) {
                mUSCallback.invokeAndKeepAlive(resultData);
            } else {
                mUSCallback2.invoke(resultData);
            }
        }
    }

    @MUSMethod(uiThread = true)
    public void setStyle(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError style = adapter.setStyle(getInstance(), jSONObject);
            if (style != null) {
                mUSCallback = mUSCallback2;
            }
            mUSCallback.invoke(getResultData(style));
        }
    }

    @MUSMethod(uiThread = true)
    public void setBadgeStyle(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError badgeStyle = adapter.setBadgeStyle(getInstance(), jSONObject);
            if (badgeStyle != null) {
                mUSCallback = mUSCallback2;
            }
            mUSCallback.invoke(getResultData(badgeStyle));
        }
    }

    @MUSMethod(uiThread = true)
    public void showMenu(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            AliMSNavigationError aliMSNavigationErrorShowMenu = adapter.showMenu(getInstance(), jSONObject);
            if (aliMSNavigationErrorShowMenu != null) {
                mUSCallback = mUSCallback2;
            }
            mUSCallback.invoke(getResultData(aliMSNavigationErrorShowMenu));
            return;
        }
        if (getInstance() == null || getInstance().getContext() == null || !(getInstance().getContext().getUIContext() instanceof Activity)) {
            return;
        }
        TBPublicMenu tBPublicMenu = new TBPublicMenu((Activity) getInstance().getContext().getUIContext());
        tBPublicMenu.setReportArguments(new ITBPublicMenu() { // from class: com.taobao.android.weex_ability.page.AliMSNavigationBarModule.2
            public TBPublicMenu getPublicMenu() {
                return null;
            }

            public Bundle pageUserInfo() {
                return null;
            }
        });
        tBPublicMenu.show();
    }

    @MUSMethod(uiThread = true)
    public void setStatusBarStyle(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        if (!(getInstance().getUIContext() instanceof Activity)) {
            if (mUSCallback2 != null) {
                mUSCallback2.invoke(getResultData(new AliMSNavigationError("WX_FAILED", "not support device")));
                return;
            }
            return;
        }
        Window window = ((Activity) getInstance().getUIContext()).getWindow();
        if (!"lightContent".equals(jSONObject.getString("style"))) {
            addSystemUiFlag(window, 8192);
        } else {
            removeSystemUiFlag(window, 8192);
        }
        if (mUSCallback != null) {
            mUSCallback.invoke(new Object[0]);
        }
    }

    private static void addSystemUiFlag(Window window, int i) {
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    private static void removeSystemUiFlag(Window window, int i) {
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if ((systemUiVisibility & i) > 0) {
            decorView.setSystemUiVisibility(i ^ systemUiVisibility);
        }
    }

    @MUSMethod(uiThread = false)
    public int getStatusBarHeight(MUSCallback mUSCallback) {
        AliMSNavigationError statusBarHeight;
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), null);
        if (adapter == null || (statusBarHeight = adapter.getStatusBarHeight(getInstance())) == null) {
            return 0;
        }
        return toDp(statusBarHeight.getResult());
    }

    @MUSMethod(uiThread = false)
    public int getHeight() {
        AliMSNavigationError height;
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), null);
        if (adapter == null || (height = adapter.getHeight(getInstance())) == null) {
            return 0;
        }
        return toDp(height.getResult());
    }

    private int toDp(String str) {
        try {
            return (int) ((Integer.parseInt(str) / getInstance().getUIContext().getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return 0;
        }
    }

    @MUSMethod(uiThread = true)
    public void setTransparent(boolean z, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mUSCallback2);
        if (adapter != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("transparent", (Object) Boolean.valueOf(z));
                AliMSNavigationError transparent = adapter.setTransparent(getInstance(), jSONObject);
                if (transparent != null) {
                    mUSCallback = mUSCallback2;
                }
                if (mUSCallback != null) {
                    mUSCallback.invoke(getResultData(transparent));
                }
            } catch (Throwable unused) {
                if (mUSCallback2 != null) {
                    notSupported(mUSCallback2);
                }
            }
        }
    }

    private void notSupported(MUSCallback mUSCallback) {
        if (mUSCallback == null) {
            MUSLog.m78525e(NAME, "notSupported -> failure callback is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", (Object) "MS_NOT_SUPPORTED");
        mUSCallback.invoke(jSONObject);
    }

    private void setMenuItem(final MSMenuItem mSMenuItem, boolean z) {
        AliMSNavigationError rightItem;
        IMUSNavigationAdapter adapter = getAdapter(getInstance(), mSMenuItem.failure);
        if (adapter != null) {
            if (z) {
                rightItem = adapter.setLeftItem(getInstance(), mSMenuItem.options, new IMUSNavigationAdapter.OnItemClickListener() { // from class: com.taobao.android.weex_ability.page.AliMSNavigationBarModule.3
                    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter.OnItemClickListener
                    public void onClick(int i) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("index", (Object) Integer.valueOf(i));
                        mSMenuItem.success.invokeAndKeepAlive(jSONObject);
                    }
                });
            } else {
                rightItem = adapter.setRightItem(getInstance(), mSMenuItem.options, new IMUSNavigationAdapter.OnItemClickListener() { // from class: com.taobao.android.weex_ability.page.AliMSNavigationBarModule.4
                    @Override // com.taobao.android.weex_ability.page.IMUSNavigationAdapter.OnItemClickListener
                    public void onClick(int i) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("index", (Object) Integer.valueOf(i));
                        mSMenuItem.success.invokeAndKeepAlive(jSONObject);
                    }
                });
            }
            JSONObject resultData = getResultData(rightItem);
            if (rightItem == null) {
                mSMenuItem.success.invokeAndKeepAlive(resultData);
            } else {
                mSMenuItem.failure.invoke(resultData);
            }
        }
    }

    @Nullable
    private static IMUSNavigationAdapter getAdapter(@NonNull MUSInstance mUSInstance, MUSCallback mUSCallback) {
        IMUSNavigationAdapter navigationAdapter = (IMUSNavigationAdapter) mUSInstance.getTag("ali_ms_navigation");
        if (navigationAdapter == null) {
            navigationAdapter = WeexEngine.getInstance().getNavigationAdapter();
        }
        if (navigationAdapter != null) {
            return navigationAdapter;
        }
        AliMSNavigationError aliMSNavigationError = new AliMSNavigationError("MUS_FAILED", AliMSNavigationError.ERROR_NAVIGATION_ADAPTER);
        if (mUSCallback != null) {
            mUSCallback.invoke(getResultData(aliMSNavigationError));
        }
        return null;
    }

    @NonNull
    private static JSONObject getResultData(@Nullable AliMSNavigationError aliMSNavigationError) {
        JSONObject jSONObject = new JSONObject();
        if (aliMSNavigationError == null) {
            return jSONObject;
        }
        jSONObject.put("message", (Object) aliMSNavigationError.getMessage());
        jSONObject.put("result", (Object) aliMSNavigationError.getResult());
        if (aliMSNavigationError.getExtra() != null) {
            for (Map.Entry<String, Object> entry : aliMSNavigationError.getExtra().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    @MUSMethod(uiThread = false)
    public boolean getIsStatusBarFullScreen() {
        if (getInstance() == null || getInstance().getContext() == null || !(getInstance().getContext().getUIContext() instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) getInstance().getContext().getUIContext();
        return (activity.getWindow() == null || activity.getWindow().getDecorView() == null || activity.getWindow().getDecorView().getSystemUiVisibility() != 1024) ? false : true;
    }

    public static class MSMenuItem {
        MUSCallback failure;
        JSONObject options;
        MUSCallback success;

        public MSMenuItem(JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
            this.options = jSONObject;
            this.success = mUSCallback;
            this.failure = mUSCallback2;
        }
    }
}
