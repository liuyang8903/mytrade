package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class nz3 extends e74 implements q84 {
    private static final nz3 zza;
    private int zze;
    private int zzf;
    private k74 zzg = e74.q();
    private k74 zzh = e74.q();
    private boolean zzi;
    private boolean zzj;

    static {
        nz3 nz3Var = new nz3();
        zza = nz3Var;
        e74.u(nz3.class, nz3Var);
    }

    private nz3() {
    }

    static /* synthetic */ void H(nz3 nz3Var, int i, a04 a04Var) {
        a04Var.getClass();
        k74 k74Var = nz3Var.zzg;
        if (!k74Var.c()) {
            nz3Var.zzg = e74.r(k74Var);
        }
        nz3Var.zzg.set(i, a04Var);
    }

    static /* synthetic */ void I(nz3 nz3Var, int i, qz3 qz3Var) {
        qz3Var.getClass();
        k74 k74Var = nz3Var.zzh;
        if (!k74Var.c()) {
            nz3Var.zzh = e74.r(k74Var);
        }
        nz3Var.zzh.set(i, qz3Var);
    }

    public final int A() {
        return this.zzh.size();
    }

    public final int B() {
        return this.zzg.size();
    }

    public final qz3 D(int i) {
        return (qz3) this.zzh.get(i);
    }

    public final a04 E(int i) {
        return (a04) this.zzg.get(i);
    }

    public final List F() {
        return this.zzh;
    }

    public final List G() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", a04.class, "zzh", qz3.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new nz3();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new mz3(lz3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzf;
    }
}
