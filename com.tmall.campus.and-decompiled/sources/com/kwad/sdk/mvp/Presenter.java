package com.kwad.sdk.mvp;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class Presenter {
    private Object bjo;
    private View mRootView;
    private final List<Presenter> bjn = new CopyOnWriteArrayList();
    private PresenterState bjp = PresenterState.INIT;

    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onUnbind() {
    }

    @UiThread
    /* JADX INFO: renamed from: N */
    public final void m70398N(View view) {
        try {
            this.bjp = PresenterState.CREATE;
            this.mRootView = view;
            onCreate();
            this.bjp.performCallState(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @UiThread
    /* JADX INFO: renamed from: q */
    public final void m70404q(@NonNull Object obj) {
        try {
            PresenterState presenterState = this.bjp;
            PresenterState presenterState2 = PresenterState.INIT;
            PresenterState presenterState3 = PresenterState.BIND;
            if (presenterState == presenterState3) {
                m70403oe();
            }
            this.bjp = presenterState3;
            this.bjo = obj;
            mo59127ay();
            this.bjp.performCallState(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @UiThread
    /* JADX INFO: renamed from: oe */
    public final void m70403oe() {
        try {
            this.bjp = PresenterState.UNBIND;
            onUnbind();
            this.bjp.performCallState(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @UiThread
    public final void destroy() {
        try {
            if (this.bjp == PresenterState.BIND) {
                m70403oe();
            }
            this.bjp = PresenterState.DESTROY;
            onDestroy();
            this.bjp.performCallState(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m70401a(Presenter presenter) {
        this.bjn.add(presenter);
        if (!m70393Sz() || presenter.m70393Sz()) {
            return;
        }
        m70398N(this.mRootView);
    }

    /* JADX INFO: renamed from: a */
    public final void m70402a(Presenter presenter, boolean z) {
        this.bjn.add(presenter);
        try {
            m70394b(presenter);
        } catch (Throwable th) {
            C15535d.gatherException(th);
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m70394b(Presenter presenter) {
        Object obj;
        View view;
        int iIndex = this.bjp.index();
        PresenterState presenterState = PresenterState.UNBIND;
        if (iIndex >= presenterState.index() || presenter.bjp.index() >= presenterState.index()) {
            return;
        }
        if (m70393Sz() && !presenter.m70393Sz() && (view = this.mRootView) != null) {
            presenter.m70398N(view);
        }
        if (!isBound() || !presenter.m70393Sz() || presenter.isBound() || (obj = this.bjo) == null) {
            return;
        }
        presenter.m70404q(obj);
    }

    /* JADX INFO: renamed from: Sz */
    private boolean m70393Sz() {
        return this.bjp.index() >= PresenterState.CREATE.index();
    }

    private boolean isBound() {
        return this.bjp == PresenterState.BIND;
    }

    public final View getRootView() {
        return this.mRootView;
    }

    /* JADX INFO: renamed from: SA */
    public final List<Presenter> m70399SA() {
        return this.bjn;
    }

    @Nullable
    @UiThread
    public final Activity getActivity() {
        return C15668m.getActivityFromContext(getContext());
    }

    /* JADX INFO: renamed from: SB */
    public final Object m70400SB() {
        return this.bjo;
    }

    @NonNull
    public final Context getContext() {
        return this.mRootView.getContext();
    }

    public final <T extends View> T findViewById(int i) {
        return (T) this.mRootView.findViewById(i);
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INIT' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class PresenterState {
        private static final /* synthetic */ PresenterState[] $VALUES;
        public static final PresenterState BIND;
        public static final PresenterState CREATE;
        public static final PresenterState DESTROY;
        public static final PresenterState INIT;
        public static final PresenterState UNBIND;
        private int mIndex;

        public abstract void performCallState(Presenter presenter);

        public static PresenterState valueOf(String str) {
            return (PresenterState) Enum.valueOf(PresenterState.class, str);
        }

        public static PresenterState[] values() {
            return (PresenterState[]) $VALUES.clone();
        }

        static {
            int i = 0;
            PresenterState presenterState = new PresenterState("INIT", i, i) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.1
                @Override // com.kwad.sdk.mvp.Presenter.PresenterState
                public final void performCallState(Presenter presenter) {
                }
            };
            INIT = presenterState;
            int i2 = 1;
            PresenterState presenterState2 = new PresenterState("CREATE", i2, i2) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.2
                @Override // com.kwad.sdk.mvp.Presenter.PresenterState
                public final void performCallState(Presenter presenter) {
                    Iterator it = presenter.bjn.iterator();
                    while (it.hasNext()) {
                        try {
                            ((Presenter) it.next()).m70398N(presenter.mRootView);
                        } catch (Exception e) {
                            C15535d.gatherException(e);
                            C14994c.printStackTrace(e);
                        }
                    }
                }
            };
            CREATE = presenterState2;
            int i3 = 2;
            PresenterState presenterState3 = new PresenterState("BIND", i3, i3) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.3
                @Override // com.kwad.sdk.mvp.Presenter.PresenterState
                public final void performCallState(Presenter presenter) {
                    Iterator it = presenter.bjn.iterator();
                    while (it.hasNext()) {
                        try {
                            ((Presenter) it.next()).m70404q(presenter.bjo);
                        } catch (Throwable th) {
                            C15535d.gatherException(th);
                            C14994c.printStackTrace(th);
                        }
                    }
                }
            };
            BIND = presenterState3;
            int i4 = 3;
            PresenterState presenterState4 = new PresenterState("UNBIND", i4, i4) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.4
                @Override // com.kwad.sdk.mvp.Presenter.PresenterState
                public final void performCallState(Presenter presenter) {
                    Iterator it = presenter.bjn.iterator();
                    while (it.hasNext()) {
                        try {
                            ((Presenter) it.next()).m70403oe();
                        } catch (Exception e) {
                            C15535d.gatherException(e);
                            C14994c.printStackTrace(e);
                        }
                    }
                }
            };
            UNBIND = presenterState4;
            int i5 = 4;
            PresenterState presenterState5 = new PresenterState("DESTROY", i5, i5) { // from class: com.kwad.sdk.mvp.Presenter.PresenterState.5
                @Override // com.kwad.sdk.mvp.Presenter.PresenterState
                public final void performCallState(Presenter presenter) {
                    Iterator it = presenter.bjn.iterator();
                    while (it.hasNext()) {
                        try {
                            ((Presenter) it.next()).destroy();
                        } catch (Exception e) {
                            C15535d.gatherException(e);
                            C14994c.printStackTrace(e);
                        }
                    }
                }
            };
            DESTROY = presenterState5;
            $VALUES = new PresenterState[]{presenterState, presenterState2, presenterState3, presenterState4, presenterState5};
        }

        private PresenterState(String str, int i, int i2) {
            this.mIndex = i2;
        }

        public int index() {
            return this.mIndex;
        }
    }
}
