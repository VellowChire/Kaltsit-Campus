package com.tmall.campus.launcher;

import com.didi.drouter.annotation.Service;
import com.tmall.campus.launcher.track.LaunchTracker;
import com.tmall.campus.p1481ad.ILauncher;
import kotlin.Metadata;

/* JADX INFO: compiled from: LauncherService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {ILauncher.class})
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/launcher/LauncherService;", "Lcom/tmall/campus/ad/ILauncher;", "()V", "launchTracker", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LauncherService implements ILauncher {
    @Override // com.tmall.campus.p1481ad.ILauncher
    public void launchTracker() {
        LaunchTracker.INSTANCE.reachAdShow();
    }
}
