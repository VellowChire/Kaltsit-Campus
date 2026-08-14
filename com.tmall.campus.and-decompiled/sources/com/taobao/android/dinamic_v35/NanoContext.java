package com.taobao.android.dinamic_v35;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class NanoContext {
    private Context context;
    private ICoordinator coordinator;
    private NanoEventEmitter eventEmitter;
    private View view;

    public NanoEventEmitter getEventEmitter() {
        return this.eventEmitter;
    }

    public void setEventEmitter(NanoEventEmitter nanoEventEmitter) {
        this.eventEmitter = nanoEventEmitter;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public View getView() {
        return this.view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public void setCoordinator(ICoordinator iCoordinator) {
        this.coordinator = iCoordinator;
    }

    public ICoordinator getCoordinator() {
        return this.coordinator;
    }
}
