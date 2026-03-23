package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.ix0;
import defpackage.ta3;
import defpackage.yg3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class m extends ta3 implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int V(ix0 ix0Var, String str, boolean z) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        Parcel e = e(3, g);
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    public final int W(ix0 ix0Var, String str, boolean z) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        Parcel e = e(5, g);
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    public final ix0 X(ix0 ix0Var, String str, int i) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(i);
        Parcel e = e(2, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final ix0 Y(ix0 ix0Var, String str, int i, ix0 ix0Var2) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(i);
        yg3.d(g, ix0Var2);
        Parcel e = e(8, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final ix0 Z(ix0 ix0Var, String str, int i) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(i);
        Parcel e = e(4, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final ix0 a0(ix0 ix0Var, String str, boolean z, long j) {
        Parcel g = g();
        yg3.d(g, ix0Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        g.writeLong(j);
        Parcel e = e(7, g);
        ix0 g2 = ix0.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final int h() {
        Parcel e = e(6, g());
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }
}
