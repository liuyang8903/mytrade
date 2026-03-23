package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fk3 extends Handler {
    private final Looper a;

    public fk3(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }

    public fk3(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.a = Looper.getMainLooper();
    }
}
