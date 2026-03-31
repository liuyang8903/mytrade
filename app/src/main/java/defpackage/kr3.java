package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kr3 implements IInterface {
    private final IBinder e;
    private final String f;

    protected kr3(IBinder iBinder, String str) {
        this.e = iBinder;
        this.f = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.e;
    }
}
