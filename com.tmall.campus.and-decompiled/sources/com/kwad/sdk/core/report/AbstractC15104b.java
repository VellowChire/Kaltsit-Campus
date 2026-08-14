package com.kwad.sdk.core.report;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.anythink.core.common.p117d.C4559i;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.AbstractC15107e;
import com.kwad.sdk.core.report.RunnableC15123u;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.threads.C15159a;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15104b<T extends AbstractC15107e, R extends InterfaceC15086f> {
    private static ExecutorService aUV;

    /* JADX INFO: renamed from: jk */
    private static volatile Handler f59628jk;
    private T aUY;
    private Context mContext;
    private volatile long als = C4559i.l.f11441c;
    protected InterfaceC15114l aUU = new C15115m();
    private AtomicInteger aUW = new AtomicInteger(0);
    private AtomicInteger mRetryCount = new AtomicInteger(0);
    private int aUX = 5;

    /* JADX INFO: renamed from: G */
    public abstract R mo68688G(List<T> list);

    public AbstractC15104b() {
        if (aUV == null) {
            aUV = GlobalThreadPools.m69219Ob();
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m68698j(Context context, int i) {
        this.mContext = context;
        if (f59628jk == null) {
            f59628jk = C15159a.m69238NR();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m68694a(InterfaceC15114l interfaceC15114l) {
        this.aUU = interfaceC15114l;
    }

    /* JADX INFO: renamed from: a */
    public final void m68693a(@NonNull final InterfaceC15113k<T> interfaceC15113k) {
        aUV.execute(new Runnable() { // from class: com.kwad.sdk.core.report.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (AbstractC15104b.f59628jk != null && !AbstractC15104b.f59628jk.hasMessages(R.attr.childDivider)) {
                    AbstractC15104b abstractC15104b = AbstractC15104b.this;
                    abstractC15104b.m68683aK(abstractC15104b.als);
                }
                AbstractC15107e abstractC15107eMo68703MV = interfaceC15113k.mo68703MV();
                if (abstractC15107eMo68703MV != null) {
                    AbstractC15104b.this.aUU.mo68713o(abstractC15107eMo68703MV);
                }
                if (AbstractC15104b.this.m68689MQ()) {
                    AbstractC15104b.this.m68690MR();
                }
            }
        });
    }

    /* JADX INFO: renamed from: MQ */
    public final boolean m68689MQ() {
        int i = this.mRetryCount.get();
        if (i > 16) {
            i = 16;
        }
        InterfaceC15121s interfaceC15121s = (InterfaceC15121s) ServiceProvider.get(InterfaceC15121s.class);
        return this.aUU.size() >= (interfaceC15121s != null ? (long) (interfaceC15121s.mo68738Fr() << i) : 20L);
    }

    /* JADX INFO: renamed from: MR */
    public final void m68690MR() {
        m68683aK(0L);
    }

    /* JADX INFO: renamed from: aJ */
    public final void m68696aJ(long j) {
        if (j < 60) {
            this.als = 60000L;
        } else {
            this.als = j * 1000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aK */
    public synchronized void m68683aK(long j) {
        if (f59628jk == null) {
            return;
        }
        f59628jk.removeMessages(R.attr.childDivider);
        Message messageObtain = Message.obtain(f59628jk, mo68692a(this.mContext, this.aUU, this.aUW));
        messageObtain.what = R.attr.childDivider;
        f59628jk.sendMessageDelayed(messageObtain, j);
    }

    /* JADX INFO: renamed from: a */
    public Runnable mo68692a(Context context, InterfaceC15114l<T> interfaceC15114l, AtomicInteger atomicInteger) {
        return new RunnableC15123u(context, interfaceC15114l, this, atomicInteger);
    }

    /* JADX INFO: renamed from: a */
    public final void m68695a(final List<T> list, final AtomicBoolean atomicBoolean, final RunnableC15123u.a aVar) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.aUW.getAndIncrement();
        new AbstractC15096l<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.2
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m68699fh(str);
            }

            @NonNull
            /* JADX INFO: renamed from: fh */
            private static BatchReportResult m68699fh(String str) {
                JSONObject jSONObject = new JSONObject(str);
                BatchReportResult batchReportResult = new BatchReportResult();
                batchReportResult.parseJson(jSONObject);
                return batchReportResult;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15071a
            public final ExecutorService getExecutor() {
                return AbstractC15104b.aUV;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final R createRequest() {
                return (R) AbstractC15104b.this.mo68688G(list);
            }
        }.request(new AbstractC15099o<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.3
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m68700a((BatchReportResult) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m68700a(@NonNull BatchReportResult batchReportResult) {
                AbstractC15104b.this.aUU.mo68706H(list);
                RunnableC15123u.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo68748No();
                }
                if (AbstractC15104b.this.aUW.decrementAndGet() == 0 && atomicBoolean.get()) {
                    AbstractC15104b.this.m68677MS();
                }
                AbstractC15104b.this.m68696aJ(batchReportResult.getInterval());
                AbstractC15104b abstractC15104b = AbstractC15104b.this;
                abstractC15104b.m68683aK(abstractC15104b.als);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final void onError(@NonNull R r, int i, String str) {
                atomicBoolean.set(true);
                if (AbstractC15104b.this.aUW.decrementAndGet() == 0) {
                    AbstractC15104b.this.m68677MS();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: MS */
    public void m68677MS() {
        int andIncrement = this.mRetryCount.getAndIncrement();
        if (andIncrement <= this.aUX) {
            if (andIncrement > 0) {
                this.als *= 2;
            }
            m68683aK(this.als);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m68697b(@NonNull InterfaceC15113k<T> interfaceC15113k) {
        try {
            m68686c(interfaceC15113k);
        } catch (Throwable th) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m68686c(@NonNull final InterfaceC15113k<T> interfaceC15113k) {
        new AbstractC15096l<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.4
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m68701fh(str);
            }

            @NonNull
            /* JADX INFO: renamed from: fh */
            private static BatchReportResult m68701fh(String str) {
                JSONObject jSONObject = new JSONObject(str);
                BatchReportResult batchReportResult = new BatchReportResult();
                batchReportResult.parseJson(jSONObject);
                return batchReportResult;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final R createRequest() {
                AbstractC15107e abstractC15107eMo68703MV = interfaceC15113k.mo68703MV();
                AbstractC15104b.this.aUY = abstractC15107eMo68703MV;
                return (R) AbstractC15104b.this.mo68691a(abstractC15107eMo68703MV);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15071a
            public final ExecutorService getExecutor() {
                return AbstractC15104b.aUV;
            }
        }.request(new AbstractC15099o<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.5
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m68702a((BatchReportResult) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m68702a(@NonNull BatchReportResult batchReportResult) {
                C14994c.m68247d("BaseBatchReporter", "立即上报 onSuccess action= " + AbstractC15104b.this.aUY + " result " + batchReportResult.getResult());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final void onError(@NonNull R r, int i, String str) {
                C14994c.m68249e("BaseBatchReporter", "立即上报 onError errorCode:" + i + " errorMsg:" + str + "\naction=" + AbstractC15104b.this.aUY);
                AbstractC15104b.this.m68693a((InterfaceC15113k) new InterfaceC15113k<T>() { // from class: com.kwad.sdk.core.report.b.5.1
                    @Override // com.kwad.sdk.core.report.InterfaceC15113k
                    @NonNull
                    /* JADX INFO: renamed from: MV */
                    public final T mo68703MV() {
                        return (T) AbstractC15104b.this.aUY;
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public R mo68691a(T t) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(t);
        return (R) mo68688G(arrayList);
    }
}
