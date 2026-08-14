package com.nirvana.tools.requestqueue;

import com.nirvana.tools.requestqueue.RequestHandler;
import com.nirvana.tools.requestqueue.strategy.ExecuteStrategy;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class RequestQueue {
    private static volatile RequestQueue mInstance;
    ConcurrentHashMap<String, RequestHandler> mPendingRequests = new ConcurrentHashMap<>();

    private RequestQueue() {
    }

    public static RequestQueue getInstance() {
        if (mInstance == null) {
            synchronized (RequestQueue.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new RequestQueue();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public <T extends Response> void pushRequest(Request<T> request) {
        if (request == null) {
            return;
        }
        RequestHandler requestHandler = this.mPendingRequests.get(request.getID());
        if (requestHandler == null) {
            RequestHandler requestHandler2 = new RequestHandler(request, new RequestHandler.DoneAction() { // from class: com.nirvana.tools.requestqueue.RequestQueue.1
                @Override // com.nirvana.tools.requestqueue.RequestHandler.DoneAction
                public final void run(RequestHandler requestHandler3) {
                    RequestQueue.this.mPendingRequests.remove(requestHandler3.f62219c.getID());
                }
            });
            requestHandler2.m73399a(request);
            this.mPendingRequests.put(request.getID(), requestHandler2);
            requestHandler2.m73398a();
            return;
        }
        requestHandler.m73399a(request);
        if (ExecuteStrategy.USE_NEW == request.getExecuteStrategy()) {
            RequestHandler<T>.RunnableC17045a runnableC17045a = requestHandler.f62218b;
            if (runnableC17045a != null) {
                runnableC17045a.m73401a();
                requestHandler.f62218b = null;
            }
            requestHandler.f62219c = request;
            requestHandler.m73398a();
        }
    }
}
