package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bk3 extends br3 implements ns3 {
    private static final bk3 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private hr3 zzi = br3.q();

    static {
        bk3 bk3Var = new bk3();
        zza = bk3Var;
        br3.u(bk3.class, bk3Var);
    }

    private bk3() {
    }

    public static bk3 B() {
        return zza;
    }

    public final String C() {
        return this.zzg;
    }

    public final List D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    public final boolean G() {
        return (this.zze & 2) != 0;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final int I() {
        int a = ak3.a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zj3.a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new bk3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new xj3(hj3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzi.size();
    }
}
