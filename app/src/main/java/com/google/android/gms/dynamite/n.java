package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.cx3;
import defpackage.u11;
import defpackage.xq3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n extends xq3 implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final u11 V(u11 u11Var, String str, int i, u11 u11Var2) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(i);
        cx3.d(g, u11Var2);
        Parcel e = e(3, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final u11 h(u11 u11Var, String str, int i, u11 u11Var2) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(i);
        cx3.d(g, u11Var2);
        Parcel e = e(2, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }
}
