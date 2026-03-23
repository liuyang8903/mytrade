package net.metaquotes.channels;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ChatApi {
    static {
        System.loadLibrary("channels");
    }

    public static native void initialize(Context context, long j, int i);
}
