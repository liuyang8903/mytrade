package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bp3 extends Handler {
    private final Looper a;

    public bp3(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }

    public bp3(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.a = Looper.getMainLooper();
    }
}
