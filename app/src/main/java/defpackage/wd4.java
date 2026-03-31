package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import defpackage.u11;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wd4 extends xq3 implements nr3 {
    wd4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // defpackage.nr3
    public final int c() {
        Parcel e = e(2, g());
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    @Override // defpackage.nr3
    public final u11 d() {
        Parcel e = e(1, g());
        u11 g = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g;
    }
}
