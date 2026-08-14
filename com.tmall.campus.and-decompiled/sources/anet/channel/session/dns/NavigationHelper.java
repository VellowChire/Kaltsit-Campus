package anet.channel.session.dns;

/* JADX INFO: loaded from: classes.dex */
public class NavigationHelper {

    public interface IBlockingResourceListener {
    }

    public static void setup(IBlockingResourceListener iBlockingResourceListener) {
        DynamicComponentHandler.setupHomeTableMonitor();
        DynamicComponentHandler.registerBlockingResourceListener(iBlockingResourceListener);
    }
}
