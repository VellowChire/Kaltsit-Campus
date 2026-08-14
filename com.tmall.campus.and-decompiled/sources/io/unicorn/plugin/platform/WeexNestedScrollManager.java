package io.unicorn.plugin.platform;

import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.weex_framework.listeners.IWeexGestureEventListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class WeexNestedScrollManager {
    private final String KEY_HORIZONTAL_DRAG = "HorizontalDrag";
    private IWeexPlatformListDelegate PlatformListDelegate;
    private WeexNestedFrameLayout weexNestedFrameLayout;
    private WeexPlatformView weexPlatformView;

    public WeexNestedScrollManager(WeexPlatformView weexPlatformView, IWeexPlatformListDelegate iWeexPlatformListDelegate) {
        this.weexPlatformView = weexPlatformView;
        this.PlatformListDelegate = iWeexPlatformListDelegate;
        if (weexPlatformView.getMUSInstance() != null) {
            this.weexPlatformView.getMUSInstance().setGestureEventListener(new IWeexGestureEventListener() { // from class: io.unicorn.plugin.platform.WeexNestedScrollManager.1
                @Override // com.taobao.android.weex_framework.listeners.IWeexGestureEventListener
                public void onGestureEvent(Map<String, Object> map) {
                    if (map != null) {
                        boolean zBooleanValue = ((Boolean) map.get("state")).booleanValue();
                        String str = (String) map.get("acceptGestureType");
                        if (zBooleanValue && "HorizontalDrag".equals(str) && WeexNestedScrollManager.this.weexNestedFrameLayout != null) {
                            WeexNestedScrollManager.this.weexNestedFrameLayout.setInterceptRoll(true);
                        }
                    }
                }
            });
        }
    }

    public View getNestedFrameLayout(View view) {
        if (this.weexNestedFrameLayout == null) {
            this.weexNestedFrameLayout = new WeexNestedFrameLayout(this.weexPlatformView.getContext());
            this.weexNestedFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            if (view != null) {
                this.weexNestedFrameLayout.addView(view);
            }
        }
        return this.weexNestedFrameLayout;
    }

    public void triggerWeexScroll(boolean z, int i) {
        this.weexNestedFrameLayout.setPlatformListCanScroll(false);
        this.PlatformListDelegate.setEnableScroll(false);
        HashMap map = new HashMap();
        if (this.weexNestedFrameLayout.isActionMove()) {
            i = 0;
        }
        map.put("enable", Boolean.TRUE);
        map.put("velocity", Integer.valueOf(i));
        this.weexPlatformView.fireEvent("scrollable.scroll", map);
    }

    public void triggerWeexScrollEnable(boolean z) {
        if (this.weexNestedFrameLayout.isMoveSlideUp()) {
            this.weexNestedFrameLayout.setPlatformListCanScroll(false);
            this.PlatformListDelegate.setEnableScroll(false);
            HashMap map = new HashMap();
            map.put("enable", Boolean.TRUE);
            this.weexPlatformView.fireEvent("scrollable.scroll", map);
        }
    }

    public void triggerPlatformListScroll(boolean z, double d) {
        this.weexNestedFrameLayout.setPlatformListCanScroll(z);
        this.PlatformListDelegate.setEnableScroll(z);
        this.PlatformListDelegate.scroll(d);
    }
}
