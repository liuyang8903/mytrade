package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.cx3;
import defpackage.u11;
import defpackage.xq3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m extends xq3 implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int V(u11 u11Var, String str, boolean z) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        Parcel e = e(3, g);
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    public final int W(u11 u11Var, String str, boolean z) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        Parcel e = e(5, g);
        int readInt = e.readInt();
        e.recycle();
        return readInt;
    }

    public final u11 X(u11 u11Var, String str, int i) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(i);
        Parcel e = e(2, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final u11 Y(u11 u11Var, String str, int i, u11 u11Var2) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(i);
        cx3.d(g, u11Var2);
        Parcel e = e(8, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final u11 Z(u11 u11Var, String str, int i) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(i);
        Parcel e = e(4, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
        e.recycle();
        return g2;
    }

    public final u11 a0(u11 u11Var, String str, boolean z, long j) {
        Parcel g = g();
        cx3.d(g, u11Var);
        g.writeString(str);
        g.writeInt(z ? 1 : 0);
        g.writeLong(j);
        Parcel e = e(7, g);
        u11 g2 = u11.a.g(e.readStrongBinder());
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
