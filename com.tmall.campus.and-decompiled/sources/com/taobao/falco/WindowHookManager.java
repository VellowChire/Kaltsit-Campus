package com.taobao.falco;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import anet.channel.util.ALog;
import com.taobao.falco.WindowInvocationHandler;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
public class WindowHookManager {
    public static volatile WindowHookManager INSTANCE;
    public final Set<DispatchEventListener> mListeners = new CopyOnWriteArraySet();
    public final Map<Integer, Boolean> mProxySet = new ConcurrentHashMap();
    public final Set<Integer> mInputMethodManagers = new HashSet();
    public volatile boolean mWindowManagerGlobalHooked = false;

    public interface DispatchEventListener {
        public static final int KEYCODE_CUSTOM_ENTER = KeyEvent.getMaxKeyCode() + 1;

        void onDispatchKeyEvent(Activity activity, KeyEvent keyEvent, long j);

        void onDispatchTouchEvent(Activity activity, int i, float f, float f2, long j);
    }

    public void init(DispatchEventListener dispatchEventListener, boolean z) {
        this.mListeners.add(dispatchEventListener);
        if (z) {
            this.mWindowManagerGlobalHooked = hookWindowManagerGlobal();
        }
        if (this.mWindowManagerGlobalHooked) {
            ALog.m356e("falco.WindowHookManager", "[init] WindowManagerGlobal hooked", null, new Object[0]);
        }
        INSTANCE = this;
    }

    public void addProxy(Activity activity, Fragment fragment) {
        DialogFragment dialogFragment;
        Dialog dialog;
        Window window;
        Window window2;
        if (activity != null && (window2 = activity.getWindow()) != null && !this.mProxySet.containsKey(Integer.valueOf(window2.hashCode())) && hookWindowCallback(window2, activity)) {
            ALog.m356e("falco.WindowHookManager", "[addProxy]", null, "activity", activity.getLocalClassName());
            this.mProxySet.put(Integer.valueOf(window2.hashCode()), Boolean.FALSE);
        }
        if (!(fragment instanceof DialogFragment) || (dialog = (dialogFragment = (DialogFragment) fragment).getDialog()) == null || (window = dialog.getWindow()) == null || this.mProxySet.containsKey(Integer.valueOf(window.hashCode())) || !hookWindowCallback(window, activity)) {
            return;
        }
        ALog.m356e("falco.WindowHookManager", "[addProxy]", null, "dialogFragment", dialogFragment.getClass().getName());
        this.mProxySet.put(Integer.valueOf(window.hashCode()), Boolean.FALSE);
    }

    public void removeProxy(Activity activity) {
        Window window;
        Boolean bool;
        if (activity == null || (window = activity.getWindow()) == null || (bool = this.mProxySet.get(Integer.valueOf(window.hashCode()))) == null || bool.booleanValue()) {
            return;
        }
        this.mProxySet.remove(Integer.valueOf(window.hashCode()));
        ALog.m356e("falco.WindowHookManager", "[removeProxy]", null, "activity", activity.getLocalClassName());
    }

    public void removeProxy(Fragment fragment) {
        Dialog dialog;
        Window window;
        Boolean bool;
        if (!(fragment instanceof DialogFragment) || (dialog = ((DialogFragment) fragment).getDialog()) == null || (window = dialog.getWindow()) == null || (bool = this.mProxySet.get(Integer.valueOf(window.hashCode()))) == null || bool.booleanValue()) {
            return;
        }
        this.mProxySet.remove(Integer.valueOf(window.hashCode()));
        ALog.m356e("falco.WindowHookManager", "[removeProxy]", null, "dialogFragment", fragment.getClass().getName());
    }

    public final boolean hookWindowCallback(Window window, Activity activity) {
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            return false;
        }
        try {
            window.setCallback((Window.Callback) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{Window.Callback.class}, new WindowInvocationHandler(callback, new InnerTouchListener(activity))));
            return true;
        } catch (Exception e) {
            ALog.m355e("falco.WindowHookManager", "addProxy error.", null, e, new Object[0]);
            return false;
        }
    }

    @SuppressLint({"PrivateApi"})
    public final boolean hookWindowManagerGlobal() {
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal", true, Context.class.getClassLoader());
            Object objInvoke = cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mLock");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            Field declaredField2 = cls.getDeclaredField("mViews");
            declaredField2.setAccessible(true);
            synchronized (obj) {
                declaredField2.set(objInvoke, new DecorViewArrayList((List) declaredField2.get(objInvoke)));
            }
            return true;
        } catch (Exception e) {
            ALog.m355e("falco.WindowHookManager", "hook WindowManagerGlobal error.", null, e, new Object[0]);
            return false;
        }
    }

    public final void dispatchKeyEvent(Activity activity, KeyEvent keyEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<DispatchEventListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onDispatchKeyEvent(activity, keyEvent, jCurrentTimeMillis);
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[dispatchKeyEvent] error", null, e, new Object[0]);
            }
        }
    }

    public class DecorViewArrayList extends ArrayList<View> {
        final Class<?> mDecorViewClazz;

        @SuppressLint({"PrivateApi"})
        public DecorViewArrayList(List<View> list) {
            Class<?> cls;
            super(list);
            try {
                cls = Class.forName("com.android.internal.policy.DecorView", true, Context.class.getClassLoader());
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[DecorViewArrayList]", null, e, new Object[0]);
                cls = null;
            }
            this.mDecorViewClazz = cls;
            Iterator<View> it = list.iterator();
            while (it.hasNext()) {
                hookDecorView(it.next());
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(View view) {
            hookDecorView(view);
            return super.add(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            removeDecorViewWindow(obj);
            return super.remove(obj);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public View remove(int i) {
            View view = (View) super.remove(i);
            removeDecorViewWindow(view);
            return view;
        }

        private void hookDecorView(View view) {
            try {
                Class<?> cls = this.mDecorViewClazz;
                if (cls == null || !cls.isInstance(view)) {
                    return;
                }
                Field declaredField = this.mDecorViewClazz.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                Window window = (Window) declaredField.get(view);
                if (window != null && WindowHookManager.this.hookWindowCallback(window, null)) {
                    WindowHookManager.this.mProxySet.put(Integer.valueOf(window.hashCode()), Boolean.TRUE);
                } else {
                    ALog.m356e("falco.WindowHookManager", "[hookDecorView] Window failed", null, new Object[0]);
                }
                if (hookInputMethodManager(view)) {
                    return;
                }
                ALog.m356e("falco.WindowHookManager", "[hookDecorView] InputMethodManager failed", null, new Object[0]);
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[hookDecorView]", null, e, new Object[0]);
            }
        }

        private void removeDecorViewWindow(Object obj) {
            Boolean bool;
            try {
                Class<?> cls = this.mDecorViewClazz;
                if (cls == null || !cls.isInstance(obj)) {
                    return;
                }
                Field declaredField = this.mDecorViewClazz.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                Window window = (Window) declaredField.get(obj);
                if (window == null || (bool = (Boolean) WindowHookManager.this.mProxySet.get(Integer.valueOf(window.hashCode()))) == null || !bool.booleanValue()) {
                    return;
                }
                WindowHookManager.this.mProxySet.remove(Integer.valueOf(window.hashCode()));
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[removeDecorViewWindow]", null, e, new Object[0]);
            }
        }

        @SuppressLint({"PrivateApi"})
        private boolean hookInputMethodManager(View view) {
            InputMethodManager inputMethodManager;
            boolean zHookInputMethodManagerLess13;
            Context context = view.getContext();
            if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
                return false;
            }
            if (WindowHookManager.this.mInputMethodManagers.contains(Integer.valueOf(inputMethodManager.hashCode()))) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                zHookInputMethodManagerLess13 = hookInputMethodManagerCommon(inputMethodManager);
            } else {
                zHookInputMethodManagerLess13 = hookInputMethodManagerLess13(inputMethodManager);
            }
            if (zHookInputMethodManagerLess13) {
                WindowHookManager.this.mInputMethodManagers.add(Integer.valueOf(inputMethodManager.hashCode()));
            }
            return zHookInputMethodManagerLess13;
        }

        private boolean hookInputMethodManagerCommon(InputMethodManager inputMethodManager) {
            try {
                Field declaredField = InputMethodManager.class.getDeclaredField("mH");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(inputMethodManager);
                Field declaredField2 = Handler.class.getDeclaredField("mCallback");
                declaredField2.setAccessible(true);
                declaredField2.set(handler, WindowHookManager.this.new InnerKeyEventListener(inputMethodManager, (Handler.Callback) declaredField2.get(handler), 31));
                return true;
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[hookInputMethodManagerCommon]", null, e, new Object[0]);
                return false;
            }
        }

        @SuppressLint({"PrivateApi"})
        private boolean hookInputMethodManagerLess13(InputMethodManager inputMethodManager) {
            try {
                Field declaredField = InputMethodManager.class.getDeclaredField("mIInputContext");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(inputMethodManager);
                Field declaredField2 = Class.forName("com.android.internal.view.IInputConnectionWrapper", true, Context.class.getClassLoader()).getDeclaredField("mH");
                declaredField2.setAccessible(true);
                Handler handler = (Handler) declaredField2.get(obj);
                Field declaredField3 = Handler.class.getDeclaredField("mCallback");
                declaredField3.setAccessible(true);
                declaredField3.set(handler, WindowHookManager.this.new InnerKeyEventListener(inputMethodManager, (Handler.Callback) declaredField3.get(handler), 65));
                return true;
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[hookInputMethodManagerLess13]", null, e, new Object[0]);
                return false;
            }
        }
    }

    public class InnerTouchListener implements WindowInvocationHandler.DispatchEventListener {
        public final WeakReference<Activity> activity;

        public InnerTouchListener(Activity activity) {
            this.activity = new WeakReference<>(activity);
        }

        @Override // com.taobao.falco.WindowInvocationHandler.DispatchEventListener
        public void dispatchTouchEvent(int i, float f, float f2, long j) {
            Iterator it = WindowHookManager.this.mListeners.iterator();
            while (it.hasNext()) {
                try {
                    ((DispatchEventListener) it.next()).onDispatchTouchEvent(this.activity.get(), i, f, f2, j);
                } catch (Exception e) {
                    ALog.m355e("falco.WindowHookManager", "[dispatchTouchEvent] error", null, e, new Object[0]);
                }
            }
        }

        @Override // com.taobao.falco.WindowInvocationHandler.DispatchEventListener
        public void dispatchKeyEvent(KeyEvent keyEvent) {
            WindowHookManager.this.dispatchKeyEvent(this.activity.get(), keyEvent);
        }
    }

    public class InnerKeyEventListener implements Handler.Callback {
        public final Class<?> mEditorClazz;
        public final Class<?> mInputContentTypeClazz;
        public final InputMethodManager mInputMethodManager;
        public final int mMessageWhat;
        public final Handler.Callback mOrigin;
        public final Set<Integer> mTextViews = new HashSet();

        @SuppressLint({"PrivateApi"})
        public InnerKeyEventListener(InputMethodManager inputMethodManager, Handler.Callback callback, int i) {
            Class<?> cls;
            this.mInputMethodManager = inputMethodManager;
            this.mOrigin = callback;
            this.mMessageWhat = i;
            Class<?> cls2 = null;
            try {
                cls = Class.forName("android.widget.Editor", true, Context.class.getClassLoader());
            } catch (Exception e) {
                e = e;
                cls = null;
            }
            try {
                cls2 = Class.forName("android.widget.Editor$InputContentType", true, Context.class.getClassLoader());
            } catch (Exception e2) {
                e = e2;
                ALog.m355e("falco.WindowHookManager", "[InnerKeyEventListener] error", null, e, new Object[0]);
            }
            this.mEditorClazz = cls;
            this.mInputContentTypeClazz = cls2;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what == this.mMessageWhat) {
                handleServedView();
            }
            Handler.Callback callback = this.mOrigin;
            if (callback != null) {
                return callback.handleMessage(message);
            }
            return false;
        }

        @SuppressLint({"PrivateApi"})
        public final void handleServedView() {
            try {
                Object objObtainServedView = obtainServedView();
                if (objObtainServedView instanceof TextView) {
                    hookTextView((TextView) objObtainServedView);
                }
            } catch (Exception e) {
                ALog.m355e("falco.WindowHookManager", "[handleServedView] error", null, e, new Object[0]);
            }
        }

        @SuppressLint({"PrivateApi"})
        public final Object obtainServedView() {
            Object obj;
            try {
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                declaredField.setAccessible(true);
                obj = declaredField.get(this.mInputMethodManager);
            } catch (Exception unused) {
                obj = null;
            }
            if (obj != null) {
                return obj;
            }
            try {
                Method declaredMethod = InputMethodManager.class.getDeclaredMethod("getServedViewLocked", new Class[0]);
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(this.mInputMethodManager, new Object[0]);
            } catch (Exception unused2) {
                return obj;
            }
        }

        @SuppressLint({"PrivateApi"})
        public final void hookTextView(TextView textView) throws Exception {
            if (this.mEditorClazz == null || this.mInputContentTypeClazz == null || this.mTextViews.contains(Integer.valueOf(textView.hashCode()))) {
                return;
            }
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(textView);
            if (this.mEditorClazz.isInstance(obj)) {
                Field declaredField2 = this.mEditorClazz.getDeclaredField("mInputContentType");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                if (this.mInputContentTypeClazz.isInstance(obj2)) {
                    Field declaredField3 = this.mInputContentTypeClazz.getDeclaredField("onEditorActionListener");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(obj2);
                    if (obj3 instanceof TextView.OnEditorActionListener) {
                        final TextView.OnEditorActionListener onEditorActionListener = (TextView.OnEditorActionListener) obj3;
                        declaredField3.set(obj2, new TextView.OnEditorActionListener() { // from class: com.taobao.falco.WindowHookManager.InnerKeyEventListener.1
                            @Override // android.widget.TextView.OnEditorActionListener
                            public boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                                WindowHookManager.this.dispatchKeyEvent(null, new KeyEvent(1, DispatchEventListener.KEYCODE_CUSTOM_ENTER));
                                return onEditorActionListener.onEditorAction(textView2, i, keyEvent);
                            }
                        });
                        this.mTextViews.add(Integer.valueOf(textView.hashCode()));
                    }
                }
            }
        }
    }
}
