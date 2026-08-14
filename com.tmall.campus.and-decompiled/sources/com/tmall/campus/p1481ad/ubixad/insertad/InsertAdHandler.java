package com.tmall.campus.p1481ad.ubixad.insertad;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InsertAdHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/insertad/InsertAdHandler;", "", "", "currentItem", "", "setMainTabCurrentItem", "(I)V", "getCurrentItem", "()I", "recordProfileInsertAd", "()V", "recordHomeInsertAd", "", "profileShowState", "Z", "getProfileShowState", "()Z", "setProfileShowState", "(Z)V", "homeShowState", "getHomeShowState", "setHomeShowState", "I", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class InsertAdHandler {

    @NotNull
    public static final InsertAdHandler INSTANCE = new InsertAdHandler();
    public static volatile int currentItem;
    public static boolean homeShowState;
    public static boolean profileShowState;

    public final boolean getProfileShowState() {
        return profileShowState;
    }

    public final boolean getHomeShowState() {
        return homeShowState;
    }

    public final void setMainTabCurrentItem(int currentItem2) {
        currentItem = currentItem2;
    }

    public final int getCurrentItem() {
        return currentItem;
    }

    public final void recordProfileInsertAd() {
        profileShowState = true;
    }

    public final void recordHomeInsertAd() {
        homeShowState = true;
    }
}
