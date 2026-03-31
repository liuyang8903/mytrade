package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qz3 extends e74 implements q84 {
    private static final qz3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private k74 zzh = e74.q();
    private boolean zzi;
    private xz3 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        qz3 qz3Var = new qz3();
        zza = qz3Var;
        e74.u(qz3.class, qz3Var);
    }

    private qz3() {
    }

    public static pz3 B() {
        return (pz3) zza.v();
    }

    static /* synthetic */ void H(qz3 qz3Var, String str) {
        qz3Var.zze |= 2;
        qz3Var.zzg = str;
    }

    static /* synthetic */ void I(qz3 qz3Var, int i, sz3 sz3Var) {
        sz3Var.getClass();
        k74 k74Var = qz3Var.zzh;
        if (!k74Var.c()) {
            qz3Var.zzh = e74.r(k74Var);
        }
        qz3Var.zzh.set(i, sz3Var);
    }

    public final int A() {
        return this.zzf;
    }

    public final sz3 D(int i) {
        return (sz3) this.zzh.get(i);
    }

    public final xz3 E() {
        xz3 xz3Var = this.zzj;
        return xz3Var == null ? xz3.A() : xz3Var;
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

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", sz3.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new qz3();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new pz3(lz3Var);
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
