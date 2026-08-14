package anet.channel.session.dns;

import anet.channel.session.dns.NavigationHelper;
import com.taobao.tao.navigation.ITBOnTabChangeListener;
import com.taobao.tao.navigation.Navigation;

/* JADX INFO: loaded from: classes.dex */
public class DynamicComponentHandler implements ITBOnTabChangeListener {
    public static DynamicComponentHandler instance = new DynamicComponentHandler();
    public NavigationHelper.IBlockingResourceListener blockingResourceListener = null;

    public static void setupHomeTableMonitor() {
        Navigation.addOnTabChangeListener(instance);
    }

    public static void registerBlockingResourceListener(NavigationHelper.IBlockingResourceListener iBlockingResourceListener) {
        instance.blockingResourceListener = iBlockingResourceListener;
    }
}
