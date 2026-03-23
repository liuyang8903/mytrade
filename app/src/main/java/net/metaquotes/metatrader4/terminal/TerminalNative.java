package net.metaquotes.metatrader4.terminal;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
