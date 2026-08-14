package com.byazt.p441in;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.in.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 16})
public class C8385vf extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a */
    public static Field f36910a;

    /* JADX INFO: renamed from: mj */
    public View f36915mj;

    /* JADX INFO: renamed from: w */
    public View.AccessibilityDelegate f36916w;

    /* JADX INFO: renamed from: vf */
    public static C8385vf f36914vf = new C8385vf(null, null);

    /* JADX INFO: renamed from: t */
    public static int f36913t = 0;

    /* JADX INFO: renamed from: dt */
    public static String f36911dt = "";

    /* JADX INFO: renamed from: i */
    public static Set<Integer> f36912i = new HashSet();

    static {
        f36910a = null;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                Field declaredField = Class.forName("android.view.View").getDeclaredField("mAccessibilityDelegate");
                declaredField.setAccessible(true);
                f36910a = declaredField;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    public C8385vf(View.AccessibilityDelegate accessibilityDelegate, View view) {
        this.f36916w = accessibilityDelegate;
        this.f36915mj = view;
        SoftDecTool.f28109h = true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m38385vf(View view) {
        View.AccessibilityDelegate accessibilityDelegate;
        Field field;
        if (f36912i.contains(Integer.valueOf(view.hashCode()))) {
            return;
        }
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 29) {
            accessibilityDelegate = view.getAccessibilityDelegate();
        } else {
            try {
                field = f36910a;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            if (field != null) {
                accessibilityDelegate = (View.AccessibilityDelegate) field.get(view);
            } else {
                z = false;
                accessibilityDelegate = null;
            }
        }
        if (!(accessibilityDelegate instanceof C8385vf) && z) {
            view.setAccessibilityDelegate(new C8385vf(accessibilityDelegate, view));
            f36912i.add(Integer.valueOf(view.hashCode()));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        SoftDecTool.f28106a = true;
        view.setAccessibilityDelegate(this.f36916w);
        View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
        if (accessibilityDelegate != null) {
            zPerformAccessibilityAction = accessibilityDelegate.performAccessibilityAction(view, i, bundle);
        } else {
            zPerformAccessibilityAction = super.performAccessibilityAction(view, i, bundle);
        }
        view.setAccessibilityDelegate(this);
        return zPerformAccessibilityAction;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean zDispatchPopulateAccessibilityEvent;
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
        if (accessibilityDelegate != null) {
            zDispatchPopulateAccessibilityEvent = accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            zDispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        view.setAccessibilityDelegate(this);
        return zDispatchPopulateAccessibilityEvent;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        if (m38386vf()) {
            return;
        }
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        SoftDecTool.f28108f = true;
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void addExtraDataToAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        view.setAccessibilityDelegate(this.f36916w);
        try {
            View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
            if (accessibilityDelegate != null) {
                accessibilityDelegate.addExtraDataToAccessibilityNodeInfo(view, accessibilityNodeInfo, str, bundle);
            } else {
                super.addExtraDataToAccessibilityNodeInfo(view, accessibilityNodeInfo, str, bundle);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        view.setAccessibilityDelegate(this);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        boolean zOnRequestSendAccessibilityEvent;
        f36913t = hashCode();
        f36911dt = String.valueOf(this.f36916w);
        viewGroup.setAccessibilityDelegate(this.f36916w);
        View.AccessibilityDelegate accessibilityDelegate = this.f36916w;
        if (accessibilityDelegate != null) {
            zOnRequestSendAccessibilityEvent = accessibilityDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        } else {
            zOnRequestSendAccessibilityEvent = super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        viewGroup.setAccessibilityDelegate(this);
        return zOnRequestSendAccessibilityEvent;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38386vf() {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4 || (stackTraceElement = stackTrace[3]) == null) {
            return false;
        }
        for (int i = 4; i < stackTrace.length; i++) {
            if (stackTrace[i] != null && stackTraceElement.getMethodName().equals(stackTrace[i].getMethodName()) && stackTraceElement.getClassName().equals(stackTrace[i].getClassName())) {
                return true;
            }
        }
        return false;
    }
}
