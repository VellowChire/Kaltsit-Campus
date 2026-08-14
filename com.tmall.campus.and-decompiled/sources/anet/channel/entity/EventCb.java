package anet.channel.entity;

import anet.channel.Session;

/* JADX INFO: loaded from: classes.dex */
public interface EventCb {
    void onEvent(Session session, int i, Event event);
}
