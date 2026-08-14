package com.kwad.components.core.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.widget.C14202a;
import com.kwad.components.core.widget.C14207c;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.widget.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractDialogInterfaceOnDismissListenerC14206b<T extends AdResultData, R extends AdTemplate> extends KSFrameLayout implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, InterfaceC15067c {
    public a avs;
    private long avt;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f59528dH;

    /* JADX INFO: renamed from: fx */
    private C14205c f59529fx;
    public AdInfo mAdInfo;

    @NonNull
    protected T mAdResultData;

    @NonNull
    public R mAdTemplate;

    @NonNull
    public Context mContext;
    private C15598bx mTimerHelper;

    /* JADX INFO: renamed from: pw */
    protected boolean f59530pw;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.b$a */
    public interface a {
        void onAdClicked();

        void onAdShow();

        void onDislikeClicked();

        void onDownloadTipsDialogDismiss();

        void onDownloadTipsDialogShow();
    }

    /* JADX INFO: renamed from: bA */
    public void mo59299bA() {
    }

    /* JADX INFO: renamed from: bC */
    public abstract void mo59625bC();

    /* JADX INFO: renamed from: bz */
    public void mo59300bz() {
    }

    /* JADX INFO: renamed from: cw */
    public void mo59627cw() {
    }

    public float getHWRatio() {
        return 0.0f;
    }

    public abstract int getLayoutId();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ long m65470a(AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b, long j) {
        long j2 = abstractDialogInterfaceOnDismissListenerC14206b.avt + j;
        abstractDialogInterfaceOnDismissListenerC14206b.avt = j2;
        return j2;
    }

    public AbstractDialogInterfaceOnDismissListenerC14206b(@NonNull Context context) {
        this(context, null);
    }

    public AbstractDialogInterfaceOnDismissListenerC14206b(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractDialogInterfaceOnDismissListenerC14206b(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        initView();
    }

    public void setMargin(int i) {
        setPadding(i, i, i, i);
        if (C14969e.m68152KD()) {
            return;
        }
        setBackgroundColor(-1);
    }

    private void initView() {
        C15668m.inflate(this.mContext, getLayoutId(), this);
        setRatio(getHWRatio());
        mo59625bC();
        this.f59529fx = new C14205c(this, 70);
    }

    /* JADX INFO: renamed from: fx */
    public final boolean m65476fx() {
        int i = this.mAdInfo.status;
        return (i == 2 || i == 3) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public void mo59628d(@NonNull T t) {
        this.mAdResultData = t;
        R r = (R) C15134c.m69145r(t);
        this.mAdTemplate = r;
        this.mAdInfo = C15136e.m69168eO(r);
        m65471b(this);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public void mo59666af() {
        super.mo59666af();
        this.f59529fx.m65463Ab();
        this.f59529fx.mo65467b(this);
        mo59627cw();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public void mo59080ae() {
        super.mo59080ae();
        this.f59529fx.mo65466a(this);
        this.f59529fx.mo65466a(this.f59528dH);
        this.f59529fx.m65462Aa();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        a aVar = this.avs;
        if (aVar != null) {
            aVar.onDownloadTipsDialogDismiss();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        a aVar = this.avs;
        if (aVar != null) {
            aVar.onDownloadTipsDialogShow();
        }
    }

    public void setInnerAdInteractionListener(a aVar) {
        this.avs = aVar;
    }

    public void setPageExitListener(AbstractC15066b abstractC15066b) {
        this.f59528dH = abstractC15066b;
    }

    public C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            this.mTimerHelper = new C15598bx();
        }
        return this.mTimerHelper;
    }

    public long getStayTime() {
        return this.avt + getTimerHelper().getTime();
    }

    /* JADX INFO: renamed from: b */
    private void m65471b(ViewGroup viewGroup) {
        if (!C14969e.m68181Kg() && C14969e.m68180Kf() >= 0.0f) {
            m65473e(viewGroup);
            C14202a c14202a = new C14202a(viewGroup.getContext(), viewGroup);
            viewGroup.addView(c14202a);
            c14202a.setViewCallback(new C14202a.a() { // from class: com.kwad.components.core.widget.b.1
                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: ae */
                public final void mo59157ae() {
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                public final void onWindowFocusChanged(boolean z) {
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: af */
                public final void mo59158af() {
                    if (AbstractDialogInterfaceOnDismissListenerC14206b.this.mAdTemplate.mPvReported) {
                        AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = AbstractDialogInterfaceOnDismissListenerC14206b.this;
                        if (abstractDialogInterfaceOnDismissListenerC14206b.f59530pw) {
                            long jM71274Xg = abstractDialogInterfaceOnDismissListenerC14206b.getTimerHelper().m71274Xg();
                            AbstractDialogInterfaceOnDismissListenerC14206b.m65470a(AbstractDialogInterfaceOnDismissListenerC14206b.this, jM71274Xg);
                            C14552c.m67126a(AbstractDialogInterfaceOnDismissListenerC14206b.this.mAdTemplate, jM71274Xg, (JSONObject) null);
                            AbstractDialogInterfaceOnDismissListenerC14206b.this.f59530pw = false;
                        }
                    }
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: b */
                public final void mo59159b(View view) {
                    if (!AbstractDialogInterfaceOnDismissListenerC14206b.this.mAdTemplate.mPvReported) {
                        AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = AbstractDialogInterfaceOnDismissListenerC14206b.this;
                        if (abstractDialogInterfaceOnDismissListenerC14206b.avs != null) {
                            abstractDialogInterfaceOnDismissListenerC14206b.f59530pw = true;
                            abstractDialogInterfaceOnDismissListenerC14206b.mo59849aa();
                            AbstractDialogInterfaceOnDismissListenerC14206b.this.getTimerHelper().startTiming();
                        }
                    }
                    AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b2 = AbstractDialogInterfaceOnDismissListenerC14206b.this;
                    if (!abstractDialogInterfaceOnDismissListenerC14206b2.f59530pw) {
                        abstractDialogInterfaceOnDismissListenerC14206b2.getTimerHelper().startTiming();
                    }
                    AbstractDialogInterfaceOnDismissListenerC14206b.this.f59530pw = true;
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: aD */
                public final void mo59156aD() {
                    if (AbstractDialogInterfaceOnDismissListenerC14206b.this.mAdTemplate.mPvReported) {
                        AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = AbstractDialogInterfaceOnDismissListenerC14206b.this;
                        if (abstractDialogInterfaceOnDismissListenerC14206b.f59530pw) {
                            long jM71274Xg = abstractDialogInterfaceOnDismissListenerC14206b.getTimerHelper().m71274Xg();
                            AbstractDialogInterfaceOnDismissListenerC14206b.m65470a(AbstractDialogInterfaceOnDismissListenerC14206b.this, jM71274Xg);
                            C14552c.m67126a(AbstractDialogInterfaceOnDismissListenerC14206b.this.mAdTemplate, jM71274Xg, (JSONObject) null);
                            AbstractDialogInterfaceOnDismissListenerC14206b.this.f59530pw = false;
                        }
                    }
                }
            });
            c14202a.m65458zM();
            return;
        }
        C14207c c14207cM65472d = m65472d(viewGroup);
        if (c14207cM65472d == null) {
            c14207cM65472d = new C14207c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(c14207cM65472d);
        }
        c14207cM65472d.setViewCallback(new C14207c.a() { // from class: com.kwad.components.core.widget.b.2
            @Override // com.kwad.components.core.widget.C14207c.a
            /* JADX INFO: renamed from: fz */
            public final void mo60777fz() {
                AbstractDialogInterfaceOnDismissListenerC14206b.this.mo59849aa();
            }
        });
        c14207cM65472d.setNeedCheckingShow(true);
    }

    /* JADX INFO: renamed from: d */
    private static C14207c m65472d(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C14207c) {
                return (C14207c) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m65473e(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C14202a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: aa */
    public void mo59849aa() {
        a aVar;
        if (!this.mAdTemplate.mPvReported && (aVar = this.avs) != null) {
            aVar.onAdShow();
        }
        C14554b c14554b = new C14554b();
        C14543a.a aVar2 = new C14543a.a();
        R r = this.mAdTemplate;
        FeedType feedTypeFromInt = FeedType.fromInt(r.type, r.defaultType);
        if (feedTypeFromInt == FeedType.FEED_TYPE_TEXT_NEW) {
            feedTypeFromInt = FeedType.FEED_TYPE_TEXT_BELOW;
        }
        aVar2.templateId = String.valueOf(feedTypeFromInt.getType());
        aVar2.aLh = String.valueOf(feedTypeFromInt.getFeedDefaultType() == null ? 0 : feedTypeFromInt.getFeedDefaultType().getDefaultType());
        c14554b.m67223b(aVar2);
        c14554b.m67247z(getHeight(), getWidth());
        C13959b.m64682wF().m64683a(this.mAdTemplate, null, c14554b);
    }

    /* JADX INFO: renamed from: c */
    public final void m65475c(@NonNull C14554b c14554b) {
        c14554b.m67245f(getTouchCoords());
        C14552c.m67132a(this.mAdTemplate, c14554b, (JSONObject) null);
        a aVar = this.avs;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    /* JADX INFO: renamed from: zN */
    public final void m65477zN() {
        a aVar = this.avs;
        if (aVar != null) {
            aVar.onAdClicked();
        }
    }

    /* JADX INFO: renamed from: bY */
    public final void m65474bY(int i) {
        C14553a c14553a = new C14553a();
        c14553a.f59594nm = i;
        C14543a.a aVar = new C14543a.a();
        R r = this.mAdTemplate;
        FeedType feedTypeFromInt = FeedType.fromInt(r.type, r.defaultType);
        aVar.templateId = String.valueOf(feedTypeFromInt.getType());
        aVar.aLh = String.valueOf(feedTypeFromInt.getFeedDefaultType() == null ? 0 : feedTypeFromInt.getFeedDefaultType().getDefaultType());
        c14553a.f59590QZ = aVar;
        int i2 = this.mAdTemplate.swipeAngle;
        if (i2 != 0) {
            c14553a.aMR = i2;
        }
        if (getTouchCoords() != null) {
            c14553a.f59595no = getTouchCoords();
        }
        C14552c.m67130a(this.mAdTemplate, c14553a, (JSONObject) null);
        a aVar2 = this.avs;
        if (aVar2 != null) {
            aVar2.onAdClicked();
        }
    }

    /* JADX INFO: renamed from: zO */
    public final void m65478zO() {
        C14552c.m67154cn(this.mAdTemplate);
        a aVar = this.avs;
        if (aVar != null) {
            aVar.onDislikeClicked();
        }
    }
}
