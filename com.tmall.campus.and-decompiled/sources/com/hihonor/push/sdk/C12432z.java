package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.InterfaceC12377b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.hihonor.push.sdk.z */
/* JADX INFO: loaded from: classes4.dex */
public class C12432z implements Handler.Callback {

    /* JADX INFO: renamed from: c */
    public static final C12432z f52754c = new C12432z();

    /* JADX INFO: renamed from: a */
    public final Handler f52755a;

    /* JADX INFO: renamed from: b */
    public final Map<C12426w, a> f52756b = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: com.hihonor.push.sdk.z$b */
    public static class b implements InterfaceC12399i0 {

        /* JADX INFO: renamed from: a */
        public AbstractC12391f1<?> f52763a;

        public b(AbstractC12391f1<?> abstractC12391f1) {
            this.f52763a = abstractC12391f1;
        }
    }

    public C12432z() {
        HandlerThread handlerThread = new HandlerThread("HonorApiManager");
        handlerThread.start();
        this.f52755a = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX INFO: renamed from: a */
    public <TResult> C12375a1 m56073a(AbstractC12391f1<TResult> abstractC12391f1) {
        C12409n0<TResult> c12409n0 = new C12409n0<>();
        abstractC12391f1.f52673a = c12409n0;
        Log.i("HonorApiManager", "sendRequest start");
        Handler handler = this.f52755a;
        handler.sendMessage(handler.obtainMessage(1, abstractC12391f1));
        return c12409n0.f52707a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            AbstractC12391f1 abstractC12391f1 = (AbstractC12391f1) message.obj;
            C12426w c12426w = abstractC12391f1.f52676d;
            if (c12426w != null && this.f52756b.containsKey(c12426w) && (aVar = this.f52756b.get(c12426w)) != null) {
                synchronized (aVar) {
                    try {
                        aVar.f52758b.remove(abstractC12391f1);
                        if (aVar.f52757a.peek() == null || aVar.f52758b.peek() == null) {
                            aVar.m56074a();
                            C12432z.this.f52756b.remove(aVar.f52761e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return true;
        }
        AbstractC12391f1<?> abstractC12391f12 = (AbstractC12391f1) message.obj;
        C12426w c12426w2 = abstractC12391f12.f52676d;
        a aVar2 = this.f52756b.get(c12426w2);
        if (aVar2 == null) {
            Log.i("HonorApiManager", "connect and send request, create new connection manager.");
            aVar2 = new a(c12426w2);
            this.f52756b.put(c12426w2, aVar2);
        }
        synchronized (aVar2) {
            try {
                C12376b.m56033a(C12432z.this.f52755a);
                if (((C12384d0) aVar2.f52759c).m56053a()) {
                    aVar2.m56075a(abstractC12391f12);
                } else {
                    aVar2.f52757a.add(abstractC12391f12);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.f52760d;
                    if (honorPushErrorEnum == null || honorPushErrorEnum.getErrorCode() == 0) {
                        synchronized (aVar2) {
                            try {
                                C12376b.m56033a(C12432z.this.f52755a);
                                if (((C12384d0) aVar2.f52759c).m56053a()) {
                                    Log.i("HonorApiManager", "client is connected");
                                } else if (((C12384d0) aVar2.f52759c).f52658a.get() == 5) {
                                    Log.i("HonorApiManager", "client is isConnecting");
                                } else {
                                    C12384d0 c12384d0 = (C12384d0) aVar2.f52759c;
                                    c12384d0.getClass();
                                    Log.i("PushConnectionClient", " ==== PUSHSDK VERSION 70041301 ====");
                                    int i2 = c12384d0.f52658a.get();
                                    Log.i("PushConnectionClient", "enter connect, connection Status: " + i2);
                                    if (i2 != 3 && i2 != 5 && i2 != 4) {
                                        C12404l c12404l = C12404l.f52696e;
                                        int iM56038b = C12376b.m56038b(c12404l.m56063a());
                                        if (iM56038b == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                            c12384d0.f52658a.set(5);
                                            RemoteServiceBean remoteServiceBeanM56028a = C12376b.m56028a(c12404l.m56063a());
                                            Log.i("PushConnectionClient", "enter bindCoreService.");
                                            ServiceConnectionC12390f0 serviceConnectionC12390f0 = new ServiceConnectionC12390f0(remoteServiceBeanM56028a);
                                            c12384d0.f52661d = serviceConnectionC12390f0;
                                            serviceConnectionC12390f0.f52670b = new C12380c0(c12384d0);
                                            if (remoteServiceBeanM56028a.checkServiceInfo()) {
                                                Intent intent = new Intent();
                                                String packageName = serviceConnectionC12390f0.f52669a.getPackageName();
                                                String packageAction = serviceConnectionC12390f0.f52669a.getPackageAction();
                                                String packageServiceName = serviceConnectionC12390f0.f52669a.getPackageServiceName();
                                                if (TextUtils.isEmpty(packageServiceName)) {
                                                    intent.setAction(packageAction);
                                                    intent.setPackage(packageName);
                                                } else {
                                                    intent.setComponent(new ComponentName(packageName, packageServiceName));
                                                }
                                                synchronized (ServiceConnectionC12390f0.f52668e) {
                                                    if (c12404l.m56063a().bindService(intent, serviceConnectionC12390f0, 1)) {
                                                        Handler handler = serviceConnectionC12390f0.f52671c;
                                                        if (handler != null) {
                                                            handler.removeMessages(1001);
                                                        } else {
                                                            serviceConnectionC12390f0.f52671c = new Handler(Looper.getMainLooper(), new C12387e0(serviceConnectionC12390f0));
                                                        }
                                                        serviceConnectionC12390f0.f52671c.sendEmptyMessageDelayed(1001, 10000L);
                                                    } else {
                                                        serviceConnectionC12390f0.f52672d = true;
                                                        serviceConnectionC12390f0.m56055a(8002001);
                                                    }
                                                }
                                            } else {
                                                Objects.toString(serviceConnectionC12390f0.f52669a);
                                                serviceConnectionC12390f0.m56055a(8002004);
                                            }
                                        } else {
                                            c12384d0.m56052a(iM56038b);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            } finally {
                            }
                        }
                    } else {
                        aVar2.m56076a(aVar2.f52760d);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: com.hihonor.push.sdk.z$a */
    public class a implements InterfaceC12377b0.a {

        /* JADX INFO: renamed from: a */
        public final Queue<AbstractC12391f1<?>> f52757a = new LinkedList();

        /* JADX INFO: renamed from: b */
        public final Queue<AbstractC12391f1<?>> f52758b = new LinkedList();

        /* JADX INFO: renamed from: c */
        public final InterfaceC12377b0 f52759c = new C12384d0(this);

        /* JADX INFO: renamed from: d */
        public HonorPushErrorEnum f52760d = null;

        /* JADX INFO: renamed from: e */
        public final C12426w f52761e;

        public a(C12426w c12426w) {
            this.f52761e = c12426w;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m56076a(HonorPushErrorEnum honorPushErrorEnum) {
            try {
                Log.i("HonorApiManager", "onConnectionFailed");
                C12376b.m56033a(C12432z.this.f52755a);
                Iterator<AbstractC12391f1<?>> it = this.f52757a.iterator();
                while (it.hasNext()) {
                    it.next().m56057b(honorPushErrorEnum.toApiException(), null);
                }
                this.f52757a.clear();
                this.f52760d = honorPushErrorEnum;
                m56074a();
                C12432z.this.f52756b.remove(this.f52761e);
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public final synchronized void m56077b() {
            try {
                Log.i("HonorApiManager", "onConnected");
                C12376b.m56033a(C12432z.this.f52755a);
                this.f52760d = null;
                Iterator<AbstractC12391f1<?>> it = this.f52757a.iterator();
                while (it.hasNext()) {
                    m56075a(it.next());
                }
                this.f52757a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m56075a(AbstractC12391f1<?> abstractC12391f1) {
            Type type;
            try {
                this.f52758b.add(abstractC12391f1);
                InterfaceC12377b0 interfaceC12377b0 = this.f52759c;
                b bVar = new b(abstractC12391f1);
                abstractC12391f1.getClass();
                Object objNewInstance = null;
                try {
                    Type genericSuperclass = abstractC12391f1.getClass().getGenericSuperclass();
                    Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                    if (cls != null && !cls.isPrimitive()) {
                        objNewInstance = cls.newInstance();
                    }
                } catch (Exception e) {
                    C12379c.m56046a("In newResponseInstance, instancing exception." + e.getMessage());
                }
                BinderC12396h0 binderC12396h0 = new BinderC12396h0(objNewInstance, bVar);
                Log.i("IpcTransport", "start transport parse. " + abstractC12391f1.f52674b);
                IPushInvoke iPushInvoke = ((C12384d0) interfaceC12377b0).f52659b;
                String str = abstractC12391f1.f52674b;
                RequestHeader requestHeader = abstractC12391f1.f52677e;
                IMessageEntity iMessageEntity = abstractC12391f1.f52675c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                MessageCodec.formMessageEntity(requestHeader, bundle);
                MessageCodec.formMessageEntity(iMessageEntity, bundle2);
                DataBuffer dataBuffer = new DataBuffer(str, bundle, bundle2);
                if (iPushInvoke != null) {
                    try {
                        iPushInvoke.call(dataBuffer, binderC12396h0);
                    } catch (Exception e2) {
                        e2.toString();
                    }
                }
                Log.i("IpcTransport", "end transport parse.");
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m56074a() {
            C12376b.m56033a(C12432z.this.f52755a);
            C12384d0 c12384d0 = (C12384d0) this.f52759c;
            int i = c12384d0.f52658a.get();
            Log.i("PushConnectionClient", "enter disconnect, connection Status: " + i);
            if (i != 3) {
                if (i != 5) {
                    return;
                }
                c12384d0.f52658a.set(4);
            } else {
                ServiceConnectionC12390f0 serviceConnectionC12390f0 = c12384d0.f52661d;
                if (serviceConnectionC12390f0 != null) {
                    serviceConnectionC12390f0.m56056b();
                }
                c12384d0.f52658a.set(1);
            }
        }
    }
}
