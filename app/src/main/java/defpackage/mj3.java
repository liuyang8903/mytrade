package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mj3 extends br3 implements ns3 {
    private static final mj3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private hr3 zzh = br3.q();
    private boolean zzi;
    private tj3 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        mj3 mj3Var = new mj3();
        zza = mj3Var;
        br3.u(mj3.class, mj3Var);
    }

    private mj3() {
    }

    public static lj3 B() {
        return (lj3) zza.v();
    }

    static /* synthetic */ void H(mj3 mj3Var, String str) {
        mj3Var.zze |= 2;
        mj3Var.zzg = str;
    }

    static /* synthetic */ void I(mj3 mj3Var, int i, oj3 oj3Var) {
        oj3Var.getClass();
        hr3 hr3Var = mj3Var.zzh;
        if (!hr3Var.c()) {
            mj3Var.zzh = br3.r(hr3Var);
        }
        mj3Var.zzh.set(i, oj3Var);
    }

    public final int A() {
        return this.zzf;
    }

    public final oj3 D(int i) {
        return (oj3) this.zzh.get(i);
    }

    public final tj3 E() {
        tj3 tj3Var = this.zzj;
        return tj3Var == null ? tj3.A() : tj3Var;
    }

    public final String F() {
        return this.zzg;
    }

    public final List G() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzk;
    }

    public final boolean K() {
        return this.zzl;
    }

    public final boolean L() {
        return this.zzm;
    }

    public final boolean M() {
        return (this.zze & 8) != 0;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    public final boolean O() {
        return (this.zze & 64) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", oj3.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new mj3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new lj3(hj3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzh.size();
    }
}
