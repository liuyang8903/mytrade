package net.metaquotes.channels;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ChatApi {
    static {
        System.loadLibrary("channels");
    }

    public static native void initialize(Context context, long j, int i);
}
