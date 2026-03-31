package net.metaquotes.metatrader4.terminal;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalNative {
    protected static Context _sAppContext;

    protected TerminalNative(Context context) {
        _sAppContext = context;
    }

    public static native String getAndroidID();

    public static native String getDeviceID();

    public final native int getBuildVersion();

    public native long getSyncTime();

    protected final native boolean initialize(Context context);

    public native void setUnixTimeDelta(long j);

    protected final native void shutdown();
}
