package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import defpackage.ix0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tx3 extends ta3 implements jb3 {
    tx3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // defpackage.jb3
    public final int c() {
        Parcel e = e(2, g());
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    @Override // defpackage.jb3
    public final ix0 d() {
        Parcel e = e(1, g());
        ix0 g = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g;
    }
}
