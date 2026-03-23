package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.ix0;
import defpackage.ta3;
import defpackage.yg3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n extends ta3 implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final ix0 V(ix0 ix0Var, String str, int i, ix0 ix0Var2) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(i);
        yg3.d(g, ix0Var2);
        Parcel e = e(3, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final ix0 h(ix0 ix0Var, String str, int i, ix0 ix0Var2) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(i);
        yg3.d(g, ix0Var2);
        Parcel e = e(2, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }
}
