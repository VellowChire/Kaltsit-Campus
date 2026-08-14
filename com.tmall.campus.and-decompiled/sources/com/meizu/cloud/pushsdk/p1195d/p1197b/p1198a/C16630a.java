package com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a;

import com.meizu.cloud.pushsdk.p1186c.p1189c.C16597i;
import com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.AbstractC16629a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.C16635e;
import com.meizu.cloud.pushsdk.p1195d.p1197b.C16637g;
import com.meizu.cloud.pushsdk.p1195d.p1200d.C16641a;
import com.meizu.cloud.pushsdk.p1195d.p1200d.C16643c;
import com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.b.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16630a extends AbstractC16629a {

    /* JADX INFO: renamed from: h */
    public final String f61904h;

    /* JADX INFO: renamed from: i */
    public InterfaceC16644d f61905i;

    /* JADX INFO: renamed from: j */
    public int f61906j;

    public C16630a(AbstractC16629a.a aVar) {
        super(aVar);
        String simpleName = C16630a.class.getSimpleName();
        this.f61904h = simpleName;
        C16641a c16641a = new C16641a(this.f61872a, this.f61875e);
        this.f61905i = c16641a;
        if (c16641a.mo72874a()) {
            return;
        }
        this.f61905i = new C16643c(this.f61875e);
        C16651c.m72924a(simpleName, "init memory store", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public final LinkedList<C16637g> m72818a(LinkedList<C16635e> linkedList) {
        int iIntValue;
        LinkedList<C16637g> linkedList2 = new LinkedList<>();
        LinkedList linkedList3 = new LinkedList();
        Iterator<C16635e> it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList3.add(C16631b.m72826a(m72821b(it.next().m72832a())));
        }
        C16651c.m72925b(this.f61904h, "Request Futures: %s", Integer.valueOf(linkedList3.size()));
        for (int i = 0; i < linkedList3.size(); i++) {
            try {
                iIntValue = ((Integer) ((Future) linkedList3.get(i)).get(5L, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException e) {
                C16651c.m72924a(this.f61904h, "Request Future was interrupted: %s", e.getMessage());
                iIntValue = -1;
            } catch (ExecutionException e2) {
                C16651c.m72924a(this.f61904h, "Request Future failed: %s", e2.getMessage());
                iIntValue = -1;
            } catch (TimeoutException e3) {
                C16651c.m72924a(this.f61904h, "Request Future had a timeout: %s", e3.getMessage());
                iIntValue = -1;
            }
            if (linkedList.get(i).m72834c()) {
                linkedList2.add(new C16637g(true, linkedList.get(i).m72833b()));
            } else {
                linkedList2.add(new C16637g(m72806a(iIntValue), linkedList.get(i).m72833b()));
            }
        }
        return linkedList2;
    }

    /* JADX INFO: renamed from: a */
    public final Callable<Boolean> m72819a(final Long l) {
        return new Callable<Boolean>() { // from class: com.meizu.cloud.pushsdk.d.b.a.a.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() {
                return Boolean.valueOf(C16630a.this.f61905i.mo72875a(l.longValue()));
            }
        };
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1197b.AbstractC16629a
    /* JADX INFO: renamed from: a */
    public void mo72802a() {
        C16631b.m72828a(new Runnable() { // from class: com.meizu.cloud.pushsdk.d.b.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C16630a.this.f61877g.compareAndSet(false, true)) {
                    C16630a.this.m72822c();
                }
            }
        });
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1197b.AbstractC16629a
    /* JADX INFO: renamed from: a */
    public void mo72805a(InterfaceC16626a interfaceC16626a, boolean z) {
        this.f61905i.mo72873a(interfaceC16626a);
        C16651c.m72924a(this.f61904h, "isRunning " + this.f61877g + " attemptEmit " + z, new Object[0]);
        if (!z) {
            try {
                this.f61876f.sleep(1L);
            } catch (InterruptedException e) {
                C16651c.m72924a(this.f61904h, "Emitter add thread sleep interrupted: " + e.toString(), new Object[0]);
            }
        }
        if (this.f61877g.compareAndSet(false, true)) {
            m72822c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final LinkedList<Boolean> m72820b(LinkedList<Long> linkedList) {
        boolean zBooleanValue;
        LinkedList<Boolean> linkedList2 = new LinkedList<>();
        LinkedList linkedList3 = new LinkedList();
        Iterator<Long> it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList3.add(C16631b.m72826a(m72819a(it.next())));
        }
        C16651c.m72925b(this.f61904h, "Removal Futures: %s", Integer.valueOf(linkedList3.size()));
        for (int i = 0; i < linkedList3.size(); i++) {
            try {
                zBooleanValue = ((Boolean) ((Future) linkedList3.get(i)).get(5L, TimeUnit.SECONDS)).booleanValue();
            } catch (InterruptedException e) {
                C16651c.m72924a(this.f61904h, "Removal Future was interrupted: %s", e.getMessage());
                zBooleanValue = false;
            } catch (ExecutionException e2) {
                C16651c.m72924a(this.f61904h, "Removal Future failed: %s", e2.getMessage());
                zBooleanValue = false;
            } catch (TimeoutException e3) {
                C16651c.m72924a(this.f61904h, "Removal Future had a timeout: %s", e3.getMessage());
                zBooleanValue = false;
            }
            linkedList2.add(Boolean.valueOf(zBooleanValue));
        }
        return linkedList2;
    }

    /* JADX INFO: renamed from: b */
    public final Callable<Integer> m72821b(final C16597i c16597i) {
        return new Callable<Integer>() { // from class: com.meizu.cloud.pushsdk.d.b.a.a.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer call() {
                return Integer.valueOf(C16630a.this.m72798a(c16597i));
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public final void m72822c() {
        if (!C16653e.m72934a(this.f61872a)) {
            C16651c.m72924a(this.f61904h, "Emitter loop stopping: emitter offline.", new Object[0]);
        } else {
            if (this.f61905i.mo72878c() > 0) {
                this.f61906j = 0;
                LinkedList<C16637g> linkedListM72818a = m72818a(m72801a(this.f61905i.mo72879d()));
                C16651c.m72926c(this.f61904h, "Processing emitter results.", new Object[0]);
                LinkedList<Long> linkedList = new LinkedList<>();
                int size = 0;
                int size2 = 0;
                for (C16637g c16637g : linkedListM72818a) {
                    if (c16637g.m72835a()) {
                        linkedList.addAll(c16637g.m72836b());
                        size += c16637g.m72836b().size();
                    } else {
                        size2 += c16637g.m72836b().size();
                        C16651c.m72924a(this.f61904h, "Request sending failed but we will retry later.", new Object[0]);
                    }
                }
                m72820b(linkedList);
                C16651c.m72925b(this.f61904h, "Success Count: %s", Integer.valueOf(size));
                C16651c.m72925b(this.f61904h, "Failure Count: %s", Integer.valueOf(size2));
                if (size2 > 0 && size == 0) {
                    if (C16653e.m72934a(this.f61872a)) {
                        C16651c.m72924a(this.f61904h, "Ensure collector path is valid: %s", m72807b());
                    }
                    C16651c.m72924a(this.f61904h, "Emitter loop stopping: failures.", new Object[0]);
                }
                m72822c();
                return;
            }
            int i = this.f61906j;
            if (i < this.f61874d) {
                this.f61906j = i + 1;
                C16651c.m72924a(this.f61904h, "Emitter database empty: " + this.f61906j, new Object[0]);
                try {
                    this.f61876f.sleep(this.f61873c);
                } catch (InterruptedException e) {
                    C16651c.m72924a(this.f61904h, "Emitter thread sleep interrupted: " + e.toString(), new Object[0]);
                }
                m72822c();
                return;
            }
            C16651c.m72924a(this.f61904h, "Emitter loop stopping: empty limit reached.", new Object[0]);
        }
        this.f61877g.compareAndSet(true, false);
    }
}
